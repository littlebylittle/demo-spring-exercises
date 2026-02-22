package features.aaa;


import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.Trigger;
import org.springframework.scheduling.TriggerContext;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.concurrent.ConcurrentTaskScheduler;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.Executors;

@Service
@Slf4j
@RequiredArgsConstructor
class ScheduledLogic implements SchedulingConfigurer {
    private final AAAConfiguration.Properties properties;
    @Getter
    private long countPrintedMessages = 0;

    @Override
    public void configureTasks(@NonNull final ScheduledTaskRegistrar taskRegistrar) {
        TaskScheduler scheduler =
                new ConcurrentTaskScheduler(Executors.newSingleThreadScheduledExecutor(r -> {
                    Thread t = new Thread(r, "aaa-feature-scheduler");
                    t.setDaemon(true);
                    return t;
                }));
        taskRegistrar.setTaskScheduler(scheduler);

        taskRegistrar.addTriggerTask(this::runLogic, new Trigger() {
            @Override
            public @Nullable Instant nextExecution(final TriggerContext triggerContext) {
                var lastCompletion = triggerContext.lastCompletion();
                @NonNull var now = lastCompletion == null ? Instant.now() : lastCompletion;
                return now.plus(properties.timeout(), ChronoUnit.MILLIS);
            }
        });
    }

    private void runLogic() {
        log.info("Message: {}", properties.message());
        countPrintedMessages += 1;
    }
}
