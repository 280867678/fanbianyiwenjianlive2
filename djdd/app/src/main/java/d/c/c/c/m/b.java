package d.c.c.c.m;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Debug;

/* compiled from: DebugMemInfoCompat.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    static final C0195b f7637a;

    /* compiled from: DebugMemInfoCompat.java */
    /* renamed from: d.c.c.c.m.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0195b {
        private C0195b() {
        }

        public int a(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        public int b(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        public int c(Debug.MemoryInfo memoryInfo) {
            return -1;
        }
    }

    /* compiled from: DebugMemInfoCompat.java */
    @TargetApi(19)
    /* loaded from: classes.dex */
    private static class c extends C0195b {
        private c() {
            super();
        }

        @Override // d.c.c.c.m.b.C0195b
        public int a(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalPrivateClean();
        }

        @Override // d.c.c.c.m.b.C0195b
        public int b(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSharedClean();
        }

        @Override // d.c.c.c.m.b.C0195b
        public int c(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSwappablePss();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            f7637a = new c();
        } else {
            f7637a = new C0195b();
        }
    }

    public static int a(Debug.MemoryInfo memoryInfo) {
        return f7637a.a(memoryInfo);
    }

    public static int b(Debug.MemoryInfo memoryInfo) {
        return f7637a.b(memoryInfo);
    }

    public static int c(Debug.MemoryInfo memoryInfo) {
        return f7637a.c(memoryInfo);
    }
}
