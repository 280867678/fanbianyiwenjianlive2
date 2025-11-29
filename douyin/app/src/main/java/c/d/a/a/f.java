package c.d.a.a;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import c.d.a.a.c;
import com.huxq17.floatball.libarary.floatball.FloatBallCfg;

/* compiled from: MyFloatBallManager.java */
/* loaded from: classes2.dex */
public class f {
    private static final f g = new f();

    /* renamed from: a  reason: collision with root package name */
    private c.d.a.a.c f2743a;

    /* renamed from: b  reason: collision with root package name */
    private c.d.a.a.h.a f2744b;

    /* renamed from: c  reason: collision with root package name */
    private c.d.a.a.a f2745c;

    /* renamed from: d  reason: collision with root package name */
    private Activity f2746d;
    private e e;
    private String[] f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFloatBallManager.java */
    /* loaded from: classes2.dex */
    public class a extends com.huxq17.floatball.libarary.menu.b {
        a(Drawable drawable) {
            super(drawable);
        }

        @Override // com.huxq17.floatball.libarary.menu.b
        public void a() {
            if (f.this.e != null) {
                f.this.e.a("charge");
            }
            f.this.f2743a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFloatBallManager.java */
    /* loaded from: classes2.dex */
    public class b extends com.huxq17.floatball.libarary.menu.b {
        b(Drawable drawable) {
            super(drawable);
        }

        @Override // com.huxq17.floatball.libarary.menu.b
        public void a() {
            if (f.this.e != null) {
                f.this.e.a("reload");
            }
            f.this.f2743a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFloatBallManager.java */
    /* loaded from: classes2.dex */
    public class c extends com.huxq17.floatball.libarary.menu.b {
        c(Drawable drawable) {
            super(drawable);
        }

        @Override // com.huxq17.floatball.libarary.menu.b
        public void a() {
            if (f.this.e != null) {
                f.this.e.a(com.alipay.sdk.widget.d.N0);
            }
            f.this.f2743a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFloatBallManager.java */
    /* loaded from: classes2.dex */
    public class d implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f2750a;

        d(Activity activity) {
            this.f2750a = activity;
        }

        @Override // c.d.a.a.c.a
        public boolean a() {
            a(this.f2750a);
            return true;
        }

        @Override // c.d.a.a.c.a
        public boolean a(Context context) {
            return f.this.f2744b.c(context);
        }

        @Override // c.d.a.a.c.a
        public void a(Activity activity) {
            f.this.f2744b.b(activity);
        }
    }

    /* compiled from: MyFloatBallManager.java */
    /* loaded from: classes2.dex */
    public interface e {
        void a(String str);
    }

    public static f d() {
        f fVar = g;
        return fVar == null ? new f() : fVar;
    }

    public void a(boolean z, Activity activity) {
        this.f2746d = activity;
        FloatBallCfg floatBallCfg = new FloatBallCfg(c.d.a.a.j.b.a(activity, 45.0f), c.d.a.a.j.a.c("ic_floatball", activity), FloatBallCfg.Gravity.RIGHT_CENTER);
        floatBallCfg.a(false);
        if (z) {
            this.f2743a = new c.d.a.a.c(activity.getApplicationContext(), floatBallCfg, new com.huxq17.floatball.libarary.menu.a(c.d.a.a.j.b.a(activity, 180.0f), c.d.a.a.j.b.a(activity, 40.0f)));
            a(activity);
        } else {
            this.f2743a = new c.d.a.a.c(activity.getApplicationContext(), floatBallCfg);
        }
        b(activity);
    }

    public void b(boolean z, Activity activity) {
        FloatBallCfg floatBallCfg = new FloatBallCfg(c.d.a.a.j.b.a(activity, 45.0f), c.d.a.a.j.a.c("ic_floatball", activity), FloatBallCfg.Gravity.RIGHT_CENTER);
        floatBallCfg.a(false);
        if (z) {
            this.f2743a = new c.d.a.a.c(activity, floatBallCfg, new com.huxq17.floatball.libarary.menu.a(c.d.a.a.j.b.a(activity, 180.0f), c.d.a.a.j.b.a(activity, 40.0f)));
            a(activity);
            return;
        }
        this.f2743a = new c.d.a.a.c(activity, floatBallCfg);
    }

    public void c() {
        Activity activity = this.f2746d;
        if (activity != null) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this.f2745c);
            this.f2746d = null;
        }
    }

    private void b(Activity activity) {
        this.f2744b = new c.d.a.a.h.a();
        this.f2745c = new c.d.a.a.a(this.f2743a);
        this.f2743a.a(new d(activity));
    }

    private void a(Activity activity) {
        a aVar = new a(c.d.a.a.j.a.c("game_charge", activity));
        b bVar = new b(c.d.a.a.j.a.c("game_reload", activity));
        this.f2743a.a(aVar).a(bVar).a(new c(c.d.a.a.j.a.c("game_exit", activity))).a();
    }

    public void b() {
        c.d.a.a.c cVar = this.f2743a;
        if (cVar != null) {
            cVar.k();
        }
    }

    public void a() {
        c.d.a.a.c cVar = this.f2743a;
        if (cVar != null) {
            cVar.g();
        }
    }

    public void a(e eVar) {
        this.e = eVar;
    }
}
