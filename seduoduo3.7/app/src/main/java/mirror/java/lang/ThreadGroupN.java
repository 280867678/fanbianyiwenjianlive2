package mirror.java.lang;

import mirror.RefClass;
import mirror.RefObject;

/* loaded from: classes.dex */
public class ThreadGroupN {
    public static Class<?> Class = ThreadGroup.class;
    public static RefObject<ThreadGroup[]> groups;
    public static RefObject<Integer> ngroups;
    public static RefObject<ThreadGroup> parent;

    static {
        RefClass.load(ThreadGroupN.class, ThreadGroup.class);
    }
}
