package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.util.Log;
import androidx.lifecycle.AbstractC0618e;
import java.util.Objects;

/* renamed from: com.blankj.utilcode.util.a0 */
/* loaded from: classes.dex */
public final class C3438a0 {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    private static Application f13881a;

    /* renamed from: com.blankj.utilcode.util.a0$a */
    /* loaded from: classes.dex */
    public static class C3439a {
        /* renamed from: a */
        public void mo15384a(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: b */
        public void m15383b(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: c */
        public void m15382c(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: d */
        public void m15381d(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: e */
        public void m15380e(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: f */
        public void m15379f(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: g */
        public void m15378g(Activity activity, AbstractC0618e.EnumC0619a enumC0619a) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: com.blankj.utilcode.util.a0$b */
    /* loaded from: classes.dex */
    public interface AbstractC3440b<T> {
        /* renamed from: a */
        void mo15160a(T t);
    }

    /* renamed from: com.blankj.utilcode.util.a0$c */
    /* loaded from: classes.dex */
    public interface AbstractC3441c {
        /* renamed from: a */
        void m15377a(Activity activity);

        /* renamed from: b */
        void m15376b(Activity activity);
    }

    /* renamed from: a */
    public static Application m15386a() {
        Application application = f13881a;
        if (application != null) {
            return application;
        }
        m15385b(C3449c0.m15325j());
        Objects.requireNonNull(f13881a, "reflect failed.");
        Log.i("Utils", C3449c0.m15324k() + " reflect app success.");
        return f13881a;
    }

    /* renamed from: b */
    public static void m15385b(Application application) {
        if (application == null) {
            Log.e("Utils", "app is null.");
            return;
        }
        Application application2 = f13881a;
        if (application2 == null) {
            f13881a = application;
            C3449c0.m15314u(application);
            C3449c0.m15342D();
        } else if (application2.equals(application)) {
        } else {
            C3449c0.m15337I(f13881a);
            f13881a = application;
            C3449c0.m15314u(application);
        }
    }
}
