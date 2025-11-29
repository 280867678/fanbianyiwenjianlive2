package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.util.Log;
import androidx.lifecycle.AbstractC0605e;
import java.util.Objects;

/* renamed from: com.blankj.utilcode.util.a0 */
/* loaded from: classes.dex */
public final class C3347a0 {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    private static Application f13702a;

    /* renamed from: com.blankj.utilcode.util.a0$a */
    /* loaded from: classes.dex */
    public static class C3348a {
        /* renamed from: a */
        public void mo12592a(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: b */
        public void mo12608b(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: c */
        public void mo12609c(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: d */
        public void mo12610d(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: e */
        public void mo12611e(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: f */
        public void mo12612f(Activity activity) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: g */
        public void mo12613g(Activity activity, AbstractC0605e.EnumC0606a enumC0606a) {
            Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: com.blankj.utilcode.util.a0$b */
    /* loaded from: classes.dex */
    public interface AbstractC3349b<T> {
        /* renamed from: a */
        void mo12614a(T t);
    }

    /* renamed from: com.blankj.utilcode.util.a0$c */
    /* loaded from: classes.dex */
    public interface AbstractC3350c {
        /* renamed from: a */
        void mo12615a(Activity activity);

        /* renamed from: b */
        void mo12616b(Activity activity);
    }

    /* renamed from: a */
    public static Application m15347a() {
        Application application = f13702a;
        if (application != null) {
            return application;
        }
        m15348b(C3358c0.m15408j());
        Objects.requireNonNull(f13702a, "reflect failed.");
        Log.i("Utils", C3358c0.m15409k() + " reflect app success.");
        return f13702a;
    }

    /* renamed from: b */
    public static void m15348b(Application application) {
        if (application == null) {
            Log.e("Utils", "app is null.");
            return;
        }
        Application application2 = f13702a;
        if (application2 == null) {
            f13702a = application;
            C3358c0.m15418t(application);
            C3358c0.m15391C();
        } else if (application2.equals(application)) {
        } else {
            C3358c0.m15396H(f13702a);
            f13702a = application;
            C3358c0.m15418t(application);
        }
    }
}
