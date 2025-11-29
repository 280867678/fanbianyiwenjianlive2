package skin.support.app;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.view.i;
import android.view.LayoutInflater;
import j.a.c;
import j.a.e.a.d;
import j.a.e.a.e;
import j.a.h.b;
import j.a.i.f;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.WeakHashMap;
import skin.support.widget.g;

/* compiled from: SkinActivityLifecycle.java */
/* loaded from: classes.dex */
public class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d  reason: collision with root package name */
    private static final String f13233d = "SkinActivityLifecycle";

    /* renamed from: e  reason: collision with root package name */
    private static volatile a f13234e;

    /* renamed from: a  reason: collision with root package name */
    private WeakHashMap<Context, b> f13235a;

    /* renamed from: b  reason: collision with root package name */
    private WeakHashMap<Context, C0353a> f13236b;

    /* renamed from: c  reason: collision with root package name */
    private WeakReference<Activity> f13237c;

    private a(Application application) {
        application.registerActivityLifecycleCallbacks(this);
        c(application);
        c.n().a((b) a((Context) application));
    }

    private void c(Context context) {
        LayoutInflater from = LayoutInflater.from(context);
        try {
            Field declaredField = LayoutInflater.class.getDeclaredField("mFactorySet");
            declaredField.setAccessible(true);
            declaredField.setBoolean(from, false);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            i.a(from, b(context));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(Context context) {
        return c.n().i() || context.getClass().getAnnotation(j.a.d.a.class) != null || (context instanceof g);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (d(activity)) {
            c(activity);
            a(activity);
            b(activity);
            if (activity instanceof g) {
                ((g) activity).a();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (d(activity)) {
            c.n().b(a((Context) activity));
            this.f13236b.remove(activity);
            this.f13235a.remove(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f13237c = new WeakReference<>(activity);
        if (d(activity)) {
            C0353a a2 = a((Context) activity);
            c.n().a((b) a2);
            a2.b();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b b(Context context) {
        if (this.f13235a == null) {
            this.f13235a = new WeakHashMap<>();
        }
        b bVar = this.f13235a.get(context);
        if (bVar != null) {
            return bVar;
        }
        b a2 = b.a(context);
        this.f13235a.put(context, a2);
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SkinActivityLifecycle.java */
    /* renamed from: skin.support.app.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0353a implements b {

        /* renamed from: a  reason: collision with root package name */
        private final Context f13238a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f13239b = false;

        C0353a(Context context) {
            this.f13238a = context;
        }

        @Override // j.a.h.b
        public void a(j.a.h.a aVar, Object obj) {
            if (a.this.f13237c == null || this.f13238a == a.this.f13237c.get() || !(this.f13238a instanceof Activity)) {
                a();
            } else {
                this.f13239b = true;
            }
        }

        void b() {
            if (this.f13239b) {
                a();
            }
        }

        void a() {
            if (f.DEBUG) {
                f.a(a.f13233d, "Context: " + this.f13238a + " updateSkinForce");
            }
            Context context = this.f13238a;
            if (context != null) {
                if ((context instanceof Activity) && a.this.d(context)) {
                    a.this.a((Activity) this.f13238a);
                    a.this.b((Activity) this.f13238a);
                }
                a.this.b(this.f13238a).a();
                Context context2 = this.f13238a;
                if (context2 instanceof g) {
                    ((g) context2).a();
                }
                this.f13239b = false;
            }
        }
    }

    public static a a(Application application) {
        if (f13234e == null) {
            synchronized (a.class) {
                if (f13234e == null) {
                    f13234e = new a(application);
                }
            }
        }
        return f13234e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Activity activity) {
        Drawable d2;
        if (c.n().k()) {
            int f2 = e.f(activity);
            if (skin.support.widget.c.a(f2) != 0 && (d2 = d.d(activity, f2)) != null) {
                activity.getWindow().setBackgroundDrawable(d2);
            }
        }
    }

    private C0353a a(Context context) {
        if (this.f13236b == null) {
            this.f13236b = new WeakHashMap<>();
        }
        C0353a aVar = this.f13236b.get(context);
        if (aVar != null) {
            return aVar;
        }
        C0353a aVar2 = new C0353a(context);
        this.f13236b.put(context, aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity) {
        if (c.n().j() && Build.VERSION.SDK_INT >= 21) {
            int d2 = e.d(activity);
            int b2 = e.b(activity);
            if (skin.support.widget.c.a(d2) != 0) {
                activity.getWindow().setStatusBarColor(d.a(activity, d2));
            } else if (skin.support.widget.c.a(b2) != 0) {
                activity.getWindow().setStatusBarColor(d.a(activity, b2));
            }
        }
    }
}
