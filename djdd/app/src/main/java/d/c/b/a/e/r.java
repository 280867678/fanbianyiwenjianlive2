package d.c.b.a.e;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: VNetLog.java */
/* loaded from: classes.dex */
public class r {

    /* renamed from: b  reason: collision with root package name */
    private static String f7470b = "VNetLog";

    /* renamed from: a  reason: collision with root package name */
    public static boolean f7469a = Log.isLoggable(f7470b, 2);

    public static void a(String str, Object... objArr) {
        if (f7469a) {
            Log.v(f7470b, e(str, objArr));
        }
    }

    public static void b(String str, Object... objArr) {
        Log.d(f7470b, e(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e(f7470b, e(str, objArr));
    }

    public static void d(String str, Object... objArr) {
        Log.wtf(f7470b, e(str, objArr));
    }

    private static String e(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i2 = 2;
        while (true) {
            if (i2 >= stackTrace.length) {
                str2 = "<unknown>";
                break;
            } else if (!stackTrace[i2].getClassName().equals("com.bytedance.sdk.adnet.VNetLog")) {
                String className = stackTrace[i2].getClassName();
                String substring = className.substring(className.lastIndexOf(46) + 1);
                str2 = substring.substring(substring.lastIndexOf(36) + 1) + "." + stackTrace[i2].getMethodName();
                break;
            } else {
                i2++;
            }
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    public static void a(Throwable th, String str, Object... objArr) {
        Log.e(f7470b, e(str, objArr), th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VNetLog.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final boolean f7471a = r.f7469a;

        /* renamed from: b  reason: collision with root package name */
        private final List<C0191a> f7472b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private boolean f7473c = false;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: VNetLog.java */
        /* renamed from: d.c.b.a.e.r$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0191a {

            /* renamed from: a  reason: collision with root package name */
            public final String f7474a;

            /* renamed from: b  reason: collision with root package name */
            public final long f7475b;

            /* renamed from: c  reason: collision with root package name */
            public final long f7476c;

            public C0191a(String str, long j2, long j3) {
                this.f7474a = str;
                this.f7475b = j2;
                this.f7476c = j3;
            }
        }

        public synchronized void a(String str, long j2) {
            if (!this.f7473c) {
                this.f7472b.add(new C0191a(str, j2, SystemClock.elapsedRealtime()));
            } else {
                throw new IllegalStateException("Marker added to finished log");
            }
        }

        protected void finalize() throws Throwable {
            if (!this.f7473c) {
                a("Request on the loose");
                r.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
            }
        }

        public synchronized void a(String str) {
            this.f7473c = true;
            long a2 = a();
            if (a2 > 0) {
                long j2 = this.f7472b.get(0).f7476c;
                r.b("(%-4d ms) %s", Long.valueOf(a2), str);
                for (C0191a aVar : this.f7472b) {
                    long j3 = aVar.f7476c;
                    r.b("(+%-4d) [%2d] %s", Long.valueOf(j3 - j2), Long.valueOf(aVar.f7475b), aVar.f7474a);
                    j2 = j3;
                }
            }
        }

        private long a() {
            if (this.f7472b.size() == 0) {
                return 0L;
            }
            long j2 = this.f7472b.get(0).f7476c;
            List<C0191a> list = this.f7472b;
            return list.get(list.size() - 1).f7476c - j2;
        }
    }
}
