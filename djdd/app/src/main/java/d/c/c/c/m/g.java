package d.c.c.c.m;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.os.Build;

/* compiled from: JellyBeanV16Compat.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    static final b f7640a;

    /* compiled from: JellyBeanV16Compat.java */
    /* loaded from: classes.dex */
    private static class b {
        private b() {
        }

        public long a(ActivityManager.MemoryInfo memoryInfo) {
            return 0L;
        }
    }

    /* compiled from: JellyBeanV16Compat.java */
    @TargetApi(16)
    /* loaded from: classes.dex */
    private static class c extends b {
        private c() {
            super();
        }

        @Override // d.c.c.c.m.g.b
        public long a(ActivityManager.MemoryInfo memoryInfo) {
            return memoryInfo.totalMem;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 16) {
            f7640a = new c();
        } else {
            f7640a = new b();
        }
    }

    public static long a(ActivityManager.MemoryInfo memoryInfo) {
        return f7640a.a(memoryInfo);
    }
}
