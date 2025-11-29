package mirror.java.lang;

import java.util.List;
import mirror.RefClass;
import mirror.RefObject;

/* loaded from: classes.dex */
public class ThreadGroup {
    public static Class<?> TYPE = ThreadGroup.class;
    public static RefObject<List<ThreadGroup>> groups;
    public static RefObject<ThreadGroup> parent;

    static {
        RefClass.load(ThreadGroup.class, ThreadGroup.class);
    }
}
