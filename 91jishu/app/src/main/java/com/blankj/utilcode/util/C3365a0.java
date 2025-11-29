package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.util.Log;
import androidx.lifecycle.AbstractC0618e;
import java.util.Objects;

/* renamed from: com.blankj.utilcode.util.a0 */
/* loaded from: classes.dex */
public final class C3365a0 {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    private static Application f13708a;

    /* renamed from: com.blankj.utilcode.util.a0$a */
    /* loaded from: classes.dex */
    public static class C3366a {
        /* renamed from: a */
        public void mo14474a(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: b */
        public void m14473b(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: c */
        public void m14472c(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: d */
        public void m14471d(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: e */
        public void m14470e(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: f */
        public void m14469f(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: g */
        public void m14468g(Activity activity, AbstractC0618e.EnumC0619a enumC0619a) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: com.blankj.utilcode.util.a0$b */
    /* loaded from: classes.dex */
    public interface AbstractC3367b<T> {
        /* renamed from: a */
        void mo14249a(T t);
    }

    /* renamed from: com.blankj.utilcode.util.a0$c */
    /* loaded from: classes.dex */
    public interface AbstractC3368c {
        /* renamed from: a */
        void m14467a(Activity activity);

        /* renamed from: b */
        void m14466b(Activity activity);
    }

    /* renamed from: a */
    public static Application m14476a() {
        Application application = f13708a;
        if (application != null) {
            return application;
        }
        m14475b(C3376c0.m14416j());
        Objects.requireNonNull(f13708a, "reflect failed.");
        Log.i("Utils", C3376c0.m14415k() + " reflect app success.");
        return f13708a;
    }

    /* renamed from: b */
    public static void m14475b(Application application) {
        if (application == null) {
            Log.e("Utils", "app is null.");
            return;
        }
        Application application2 = f13708a;
        if (application2 == null) {
            f13708a = application;
            C3376c0.m14406t(application);
            C3376c0.m14433C();
        } else if (application2.equals(application)) {
        } else {
            C3376c0.m14428H(f13708a);
            f13708a = application;
            C3376c0.m14406t(application);
        }
    }
}
