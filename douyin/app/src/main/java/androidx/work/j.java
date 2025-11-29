package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* compiled from: Logger.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    private static j f2402a = null;

    /* renamed from: b  reason: collision with root package name */
    private static final String f2403b = "WM-";

    /* renamed from: c  reason: collision with root package name */
    private static final int f2404c = 23;

    /* renamed from: d  reason: collision with root package name */
    private static final int f2405d = 20;

    /* compiled from: Logger.java */
    /* loaded from: classes.dex */
    public static class a extends j {
        private int e;

        public a(int i) {
            super(i);
            this.e = i;
        }

        @Override // androidx.work.j
        public void a(String str, String str2, Throwable... thArr) {
            if (this.e > 3) {
                return;
            }
            if (thArr == null || thArr.length < 1) {
                Log.d(str, str2);
            } else {
                Log.d(str, str2, thArr[0]);
            }
        }

        @Override // androidx.work.j
        public void b(String str, String str2, Throwable... thArr) {
            if (this.e > 6) {
                return;
            }
            if (thArr == null || thArr.length < 1) {
                Log.e(str, str2);
            } else {
                Log.e(str, str2, thArr[0]);
            }
        }

        @Override // androidx.work.j
        public void c(String str, String str2, Throwable... thArr) {
            if (this.e > 4) {
                return;
            }
            if (thArr == null || thArr.length < 1) {
                Log.i(str, str2);
            } else {
                Log.i(str, str2, thArr[0]);
            }
        }

        @Override // androidx.work.j
        public void d(String str, String str2, Throwable... thArr) {
            if (this.e > 2) {
                return;
            }
            if (thArr == null || thArr.length < 1) {
                Log.v(str, str2);
            } else {
                Log.v(str, str2, thArr[0]);
            }
        }

        @Override // androidx.work.j
        public void e(String str, String str2, Throwable... thArr) {
            if (this.e > 5) {
                return;
            }
            if (thArr == null || thArr.length < 1) {
                Log.w(str, str2);
            } else {
                Log.w(str, str2, thArr[0]);
            }
        }
    }

    public j(int i) {
    }

    public static synchronized void a(j jVar) {
        synchronized (j.class) {
            f2402a = jVar;
        }
    }

    public abstract void a(String str, String str2, Throwable... thArr);

    public abstract void b(String str, String str2, Throwable... thArr);

    public abstract void c(String str, String str2, Throwable... thArr);

    public abstract void d(String str, String str2, Throwable... thArr);

    public abstract void e(String str, String str2, Throwable... thArr);

    public static String a(@NonNull String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append(f2403b);
        int i = f2405d;
        if (length >= i) {
            sb.append(str.substring(0, i));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public static synchronized j a() {
        j jVar;
        synchronized (j.class) {
            if (f2402a == null) {
                f2402a = new a(3);
            }
            jVar = f2402a;
        }
        return jVar;
    }
}
