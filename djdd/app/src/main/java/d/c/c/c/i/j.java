package d.c.c.c.i;

import android.os.Build;
import android.system.Os;
import android.system.OsConstants;

/* compiled from: ProcessCpuTracker.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private static long f7624a = -1;

    /* compiled from: ProcessCpuTracker.java */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static long f7625a = -1;

        public static long a(long j2) {
            long j3;
            long j4 = f7625a;
            if (j4 > 0) {
                return j4;
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 21) {
                j3 = Os.sysconf(OsConstants._SC_CLK_TCK);
            } else {
                j3 = i2 >= 14 ? a("_SC_CLK_TCK", j2) : j2;
            }
            if (j3 > 0) {
                j2 = j3;
            }
            f7625a = j2;
            return f7625a;
        }

        public static long b() {
            return a(100L);
        }

        public static long a() {
            if (j.f7624a == -1) {
                long unused = j.f7624a = 1000 / b();
            }
            return j.f7624a;
        }

        private static long a(String str, long j2) {
            try {
                int i2 = Class.forName("libcore.io.OsConstants").getField(str).getInt(null);
                Class<?> cls = Class.forName("libcore.io.Libcore");
                Class<?> cls2 = Class.forName("libcore.io.Os");
                return ((Long) cls2.getMethod("sysconf", Integer.TYPE).invoke(cls.getField("os").get(null), Integer.valueOf(i2))).longValue();
            } catch (Throwable th) {
                th.printStackTrace();
                return j2;
            }
        }
    }
}
