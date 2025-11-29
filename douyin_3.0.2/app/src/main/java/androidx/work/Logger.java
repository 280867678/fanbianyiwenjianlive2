package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.f */
/* loaded from: classes.dex */
public abstract class Logger {

    /* renamed from: a */
    private static Logger f8091a = null;

    /* renamed from: b */
    private static final String f8092b = "WM-";

    /* renamed from: c */
    private static final int f8093c = 23;

    /* renamed from: d */
    private static final int f8094d = 20;

    /* renamed from: a */
    public abstract void mo30897a(String str, String str2, Throwable... thArr);

    /* renamed from: b */
    public abstract void mo30896b(String str, String str2, Throwable... thArr);

    /* renamed from: c */
    public abstract void mo30895c(String str, String str2, Throwable... thArr);

    /* renamed from: d */
    public abstract void mo30894d(String str, String str2, Throwable... thArr);

    /* renamed from: e */
    public abstract void mo30893e(String str, String str2, Throwable... thArr);

    /* renamed from: a */
    public static synchronized void m30899a(Logger fVar) {
        synchronized (Logger.class) {
            f8091a = fVar;
        }
    }

    /* renamed from: a */
    public static String m30898a(@NonNull String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append(f8092b);
        int i = f8094d;
        if (length >= i) {
            sb.append(str.substring(0, i));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static synchronized Logger m30900a() {
        Logger fVar;
        synchronized (Logger.class) {
            if (f8091a == null) {
                f8091a = new C1117a(3);
            }
            fVar = f8091a;
        }
        return fVar;
    }

    public Logger(int i) {
    }

    /* compiled from: Logger.java */
    /* renamed from: androidx.work.f$a */
    /* loaded from: classes.dex */
    public static class C1117a extends Logger {

        /* renamed from: a */
        private int f8095a;

        public C1117a(int i) {
            super(i);
            this.f8095a = i;
        }

        @Override // androidx.work.Logger
        /* renamed from: a */
        public void mo30897a(String str, String str2, Throwable... thArr) {
            if (this.f8095a > 2) {
                return;
            }
            if (thArr == null || thArr.length < 1) {
                Log.v(str, str2);
            } else {
                Log.v(str, str2, thArr[0]);
            }
        }

        @Override // androidx.work.Logger
        /* renamed from: b */
        public void mo30896b(String str, String str2, Throwable... thArr) {
            if (this.f8095a > 3) {
                return;
            }
            if (thArr == null || thArr.length < 1) {
                Log.d(str, str2);
            } else {
                Log.d(str, str2, thArr[0]);
            }
        }

        @Override // androidx.work.Logger
        /* renamed from: c */
        public void mo30895c(String str, String str2, Throwable... thArr) {
            if (this.f8095a > 4) {
                return;
            }
            if (thArr == null || thArr.length < 1) {
                Log.i(str, str2);
            } else {
                Log.i(str, str2, thArr[0]);
            }
        }

        @Override // androidx.work.Logger
        /* renamed from: d */
        public void mo30894d(String str, String str2, Throwable... thArr) {
            if (this.f8095a > 5) {
                return;
            }
            if (thArr == null || thArr.length < 1) {
                Log.w(str, str2);
            } else {
                Log.w(str, str2, thArr[0]);
            }
        }

        @Override // androidx.work.Logger
        /* renamed from: e */
        public void mo30893e(String str, String str2, Throwable... thArr) {
            if (this.f8095a > 6) {
                return;
            }
            if (thArr == null || thArr.length < 1) {
                Log.e(str, str2);
            } else {
                Log.e(str, str2, thArr[0]);
            }
        }
    }
}
