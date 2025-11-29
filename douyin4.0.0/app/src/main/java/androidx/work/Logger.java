package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.j */
/* loaded from: classes.dex */
public abstract class Logger {

    /* renamed from: a */
    private static Logger f10046a = null;

    /* renamed from: b */
    private static final String f10047b = "WM-";

    /* renamed from: c */
    private static final int f10048c = 23;

    /* renamed from: d */
    private static final int f10049d = 20;

    /* renamed from: a */
    public abstract void mo34416a(String str, String str2, Throwable... thArr);

    /* renamed from: b */
    public abstract void mo34415b(String str, String str2, Throwable... thArr);

    /* renamed from: c */
    public abstract void mo34414c(String str, String str2, Throwable... thArr);

    /* renamed from: d */
    public abstract void mo34413d(String str, String str2, Throwable... thArr);

    /* renamed from: e */
    public abstract void mo34412e(String str, String str2, Throwable... thArr);

    /* renamed from: a */
    public static synchronized void m34418a(Logger jVar) {
        synchronized (Logger.class) {
            f10046a = jVar;
        }
    }

    /* renamed from: a */
    public static String m34417a(@NonNull String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append(f10047b);
        int i = f10049d;
        if (length >= i) {
            sb.append(str.substring(0, i));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static synchronized Logger m34419a() {
        Logger jVar;
        synchronized (Logger.class) {
            if (f10046a == null) {
                f10046a = new C1411a(3);
            }
            jVar = f10046a;
        }
        return jVar;
    }

    public Logger(int i) {
    }

    /* compiled from: Logger.java */
    /* renamed from: androidx.work.j$a */
    /* loaded from: classes.dex */
    public static class C1411a extends Logger {

        /* renamed from: a */
        private int f10050a;

        public C1411a(int i) {
            super(i);
            this.f10050a = i;
        }

        @Override // androidx.work.Logger
        /* renamed from: a */
        public void mo34416a(String str, String str2, Throwable... thArr) {
            if (this.f10050a > 2) {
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
        public void mo34415b(String str, String str2, Throwable... thArr) {
            if (this.f10050a > 3) {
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
        public void mo34414c(String str, String str2, Throwable... thArr) {
            if (this.f10050a > 4) {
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
        public void mo34413d(String str, String str2, Throwable... thArr) {
            if (this.f10050a > 5) {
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
        public void mo34412e(String str, String str2, Throwable... thArr) {
            if (this.f10050a > 6) {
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
