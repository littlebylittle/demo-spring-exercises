package features.aaa;

import demo.BootstrapAAAConfiguration;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE,
        classes = {BootstrapAAAConfiguration.class})
@ActiveProfiles({"test-feature-aaa"})
class ScheduledLogicTest {
    @Autowired
    private ScheduledLogic scheduledLogic;

    @Test
    @SneakyThrows
    void nameTest() {
        Thread.sleep(200L);
        long countPrintedMessages = scheduledLogic.getCountPrintedMessages();
        assertTrue(countPrintedMessages == 0, ()->String.format("Current msg count is: %s", countPrintedMessages));
    }
}