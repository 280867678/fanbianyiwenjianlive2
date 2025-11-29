package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import com.blankj.utilcode.util.ThreadUtils;

/* compiled from: Utils.java */
/* renamed from: com.blankj.utilcode.util.bg */
/* loaded from: classes.dex */
public final class C1973bg {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    private static Application f12786a;

    /* compiled from: Utils.java */
    /* renamed from: com.blankj.utilcode.util.bg$b */
    /* loaded from: classes.dex */
    public interface AbstractC1975b<T> {
        /* renamed from: a */
        void mo29983a(T t);
    }

    /* compiled from: Utils.java */
    /* renamed from: com.blankj.utilcode.util.bg$c */
    /* loaded from: classes.dex */
    public interface AbstractC1976c<Ret, Par> {
        /* renamed from: a */
        Ret m29982a(Par par);
    }

    /* compiled from: Utils.java */
    /* renamed from: com.blankj.utilcode.util.bg$d */
    /* loaded from: classes.dex */
    public interface AbstractC1977d {
        /* renamed from: a */
        void m29981a(Activity activity);

        /* renamed from: b */
        void m29980b(Activity activity);
    }

    /* compiled from: Utils.java */
    /* renamed from: com.blankj.utilcode.util.bg$e */
    /* loaded from: classes.dex */
    public interface AbstractC1978e<T> {
        /* renamed from: a */
        T m29979a();
    }

    private C1973bg() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m29991a(Application application) {
        if (application == null) {
            Log.e("Utils", "app is null.");
            return;
        }
        Application application2 = f12786a;
        if (application2 == null) {
            f12786a = application;
            UtilsBridge.m29946a(f12786a);
            UtilsBridge.m29952a();
        } else if (!application2.equals(application)) {
            UtilsBridge.m29906b(f12786a);
            f12786a = application;
            UtilsBridge.m29946a(f12786a);
        }
    }

    /* renamed from: a */
    public static Application m29992a() {
        Application application = f12786a;
        if (application != null) {
            return application;
        }
        m29991a(UtilsBridge.m29890d());
        if (f12786a != null) {
            Log.i("Utils", UtilsBridge.m29850r() + " reflect app success.");
            return f12786a;
        }
        throw new NullPointerException("reflect failed.");
    }

    /* compiled from: Utils.java */
    /* renamed from: com.blankj.utilcode.util.bg$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1979f<Result> extends ThreadUtils.AbstractC1943b<Result> {

        /* renamed from: a */
        private AbstractC1975b<Result> f12787a;

        public AbstractC1979f(AbstractC1975b<Result> bVar) {
            this.f12787a = bVar;
        }

        @Override // com.blankj.utilcode.util.ThreadUtils.AbstractRunnableC1945d
        /* renamed from: a */
        public void mo29978a(Result result) {
            AbstractC1975b<Result> bVar = this.f12787a;
            if (bVar != null) {
                bVar.mo29983a(result);
            }
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: com.blankj.utilcode.util.bg$a */
    /* loaded from: classes.dex */
    public static class C1974a {
        /* renamed from: b */
        public void m29988b(@NonNull Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }

        /* renamed from: c */
        public void m29987c(@NonNull Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }

        /* renamed from: d */
        public void m29986d(@NonNull Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }

        /* renamed from: e */
        public void m29985e(@NonNull Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }

        /* renamed from: f */
        public void m29984f(@NonNull Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }

        /* renamed from: a */
        public void mo29990a(@NonNull Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }

        /* renamed from: a */
        public void m29989a(@NonNull Activity activity, Lifecycle.Event event) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }
    }
}
