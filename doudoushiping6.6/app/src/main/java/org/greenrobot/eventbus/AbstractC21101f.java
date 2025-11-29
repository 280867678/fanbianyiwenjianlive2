package org.greenrobot.eventbus;

import android.util.Log;
import java.io.PrintStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: org.greenrobot.eventbus.f */
/* loaded from: classes3.dex */
public interface AbstractC21101f {
    /* renamed from: a */
    void mo2858a(Level level, String str);

    /* renamed from: a */
    void mo2857a(Level level, String str, Throwable th);

    /* renamed from: org.greenrobot.eventbus.f$a */
    /* loaded from: classes3.dex */
    public static class C21102a implements AbstractC21101f {

        /* renamed from: a */
        static final boolean f65533a;

        /* renamed from: b */
        private final String f65534b;

        static {
            boolean z = false;
            try {
                if (Class.forName("android.util.Log") != null) {
                    z = true;
                }
            } catch (ClassNotFoundException unused) {
            }
            f65533a = z;
        }

        /* renamed from: a */
        public static boolean m2860a() {
            return f65533a;
        }

        public C21102a(String str) {
            this.f65534b = str;
        }

        @Override // org.greenrobot.eventbus.AbstractC21101f
        /* renamed from: a */
        public void mo2858a(Level level, String str) {
            if (level != Level.OFF) {
                Log.println(m2859a(level), this.f65534b, str);
            }
        }

        @Override // org.greenrobot.eventbus.AbstractC21101f
        /* renamed from: a */
        public void mo2857a(Level level, String str, Throwable th) {
            if (level != Level.OFF) {
                int a = m2859a(level);
                String str2 = this.f65534b;
                Log.println(a, str2, str + "\n" + Log.getStackTraceString(th));
            }
        }

        /* renamed from: a */
        protected int m2859a(Level level) {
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

    /* renamed from: org.greenrobot.eventbus.f$b */
    /* loaded from: classes.dex */
    public static class C21103b implements AbstractC21101f {

        /* renamed from: a */
        protected final Logger f65535a;

        public C21103b(String str) {
            this.f65535a = Logger.getLogger(str);
        }

        @Override // org.greenrobot.eventbus.AbstractC21101f
        /* renamed from: a */
        public void mo2858a(Level level, String str) {
            this.f65535a.log(level, str);
        }

        @Override // org.greenrobot.eventbus.AbstractC21101f
        /* renamed from: a */
        public void mo2857a(Level level, String str, Throwable th) {
            this.f65535a.log(level, str, th);
        }
    }

    /* renamed from: org.greenrobot.eventbus.f$c */
    /* loaded from: classes3.dex */
    public static class C21104c implements AbstractC21101f {
        @Override // org.greenrobot.eventbus.AbstractC21101f
        /* renamed from: a */
        public void mo2858a(Level level, String str) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
        }

        @Override // org.greenrobot.eventbus.AbstractC21101f
        /* renamed from: a */
        public void mo2857a(Level level, String str, Throwable th) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }
}
