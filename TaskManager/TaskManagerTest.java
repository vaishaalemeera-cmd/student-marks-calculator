import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class TaskManagerTest {
    @TempDir Path dir;
    TaskManager make() { return new TaskManager(dir.resolve("t.csv")); }

    @Test void addIsSavedAndReloaded() {
        make().add("Study");
        assertEquals("Study", make().getTasks().get(0).title);
    }
    @Test void completeAndDelete() {
        TaskManager m = make();
        m.add("A");
        m.complete(1);
        assertTrue(m.getTasks().get(0).done);
        m.delete(1);
        assertTrue(m.getTasks().isEmpty());
    }
    @Test void rejectsBadInput() {
        assertThrows(InvalidTaskException.class, () -> make().add(" "));
        assertThrows(InvalidTaskException.class, () -> make().delete(5));
    }
}