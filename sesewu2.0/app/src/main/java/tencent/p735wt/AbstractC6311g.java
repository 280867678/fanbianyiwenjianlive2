package tencent.p735wt;

import android.util.Log;
import java.io.PrintStream;
import java.util.logging.Level;
import tencent.p583s1.outline;

/* compiled from: Logger.java */
/* renamed from: tencent.wt.g */
/* loaded from: classes.dex */
public interface AbstractC6311g {

    /* compiled from: Logger.java */
    /* renamed from: tencent.wt.g$a */
    /* loaded from: classes.dex */
    public static class C6312a implements AbstractC6311g {

        /* renamed from: a */
        public static final boolean f23981a;

        static {
            boolean z;
            try {
                Class.forName("android.util.Log");
                z = true;
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            f23981a = z;
        }

        public C6312a(String str) {
        }

        @Override // tencent.p735wt.AbstractC6311g
        /* renamed from: a */
        public void mo1713a(Level level, String str) {
            if (level != Level.OFF) {
                Log.println(m1714c(level), "EventBus", str);
            }
        }

        @Override // tencent.p735wt.AbstractC6311g
        /* renamed from: b */
        public void mo1712b(Level level, String str, Throwable th) {
            if (level != Level.OFF) {
                int c = m1714c(level);
                StringBuilder V = outline.m3644V(str, "\n");
                V.append(Log.getStackTraceString(th));
                Log.println(c, "EventBus", V.toString());
            }
        }

        /* renamed from: c */
        public int m1714c(Level level) {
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

    /* compiled from: Logger.java */
    /* renamed from: tencent.wt.g$b */
    /* loaded from: classes.dex */
    public static class C6313b implements AbstractC6311g {
        @Override // tencent.p735wt.AbstractC6311g
        /* renamed from: a */
        public void mo1713a(Level level, String str) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
        }

        @Override // tencent.p735wt.AbstractC6311g
        /* renamed from: b */
        public void mo1712b(Level level, String str, Throwable th) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    /* renamed from: a */
    void mo1713a(Level level, String str);

    /* renamed from: b */
    void mo1712b(Level level, String str, Throwable th);
}
