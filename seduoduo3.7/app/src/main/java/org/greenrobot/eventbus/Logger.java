package org.greenrobot.eventbus;

import android.util.Log;
import java.io.PrintStream;
import java.util.logging.Level;

/* loaded from: classes3.dex */
public interface Logger {

    /* loaded from: classes3.dex */
    public static class AndroidLogger implements Logger {

        /* renamed from: a */
        public static final boolean f44276a;

        /* renamed from: b */
        public final String f44277b;

        static {
            boolean z = false;
            try {
                if (Class.forName("android.util.Log") != null) {
                    z = true;
                }
            } catch (ClassNotFoundException unused) {
            }
            f44276a = z;
        }

        public AndroidLogger(String str) {
            this.f44277b = str;
        }

        /* renamed from: a */
        public static boolean m399a() {
            return f44276a;
        }

        @Override // org.greenrobot.eventbus.Logger
        /* renamed from: a */
        public void mo397a(Level level, String str) {
            if (level != Level.OFF) {
                Log.println(m398a(level), this.f44277b, str);
            }
        }

        @Override // org.greenrobot.eventbus.Logger
        /* renamed from: a */
        public void mo396a(Level level, String str, Throwable th) {
            if (level != Level.OFF) {
                int a = m398a(level);
                String str2 = this.f44277b;
                Log.println(a, str2, str + "\n" + Log.getStackTraceString(th));
            }
        }

        /* renamed from: a */
        public int m398a(Level level) {
            int intValue = level.intValue();
            if (intValue < 800) {
                return intValue < 500 ? 2 : 3;
            }
            if (intValue < 900) {
                return 4;
            }
            return intValue < 1000 ? 5 : 6;
        }
    }

    /* loaded from: classes3.dex */
    public static class JavaLogger implements Logger {

        /* renamed from: a */
        public final java.util.logging.Logger f44278a;

        @Override // org.greenrobot.eventbus.Logger
        /* renamed from: a */
        public void mo397a(Level level, String str) {
            this.f44278a.log(level, str);
        }

        @Override // org.greenrobot.eventbus.Logger
        /* renamed from: a */
        public void mo396a(Level level, String str, Throwable th) {
            this.f44278a.log(level, str, th);
        }
    }

    /* loaded from: classes3.dex */
    public static class SystemOutLogger implements Logger {
        @Override // org.greenrobot.eventbus.Logger
        /* renamed from: a */
        public void mo397a(Level level, String str) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
        }

        @Override // org.greenrobot.eventbus.Logger
        /* renamed from: a */
        public void mo396a(Level level, String str, Throwable th) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    /* renamed from: a */
    void mo397a(Level level, String str);

    /* renamed from: a */
    void mo396a(Level level, String str, Throwable th);
}
