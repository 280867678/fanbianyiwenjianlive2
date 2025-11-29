package com.limit.cache;

import com.arialyy.aria.core.Aria;
import com.basics.frame.base.ApplicationC3387b;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p340c.C5448c;
import com.limit.cache.p340c.C5449d;
import com.limit.cache.p340c.C5450e;
import com.limit.cache.p341d.C5496t;
import com.limit.cache.p346h.C5655d0;
import com.limit.cache.p346h.C5681t;
import p063c.p064a.p065a.p066a.p070d.C1385a;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1476h;
import p063c.p089d.p090a.p093l.C1495y;
import p063c.p089d.p090a.p093l.C1498z;
import p063c.p244l.p245a.p246e.C3182c;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.b */
/* loaded from: classes.dex */
public final class ApplicationC5437b extends ApplicationC3387b {

    /* renamed from: g */
    public static final C5438a f23060g = new C5438a(null);

    /* renamed from: h */
    public static ApplicationC5437b f23061h = new ApplicationC5437b();

    /* renamed from: com.limit.cache.b$a */
    /* loaded from: classes.dex */
    public static final class C5438a {
        private C5438a() {
        }

        public /* synthetic */ C5438a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: t */
    private final void m8485t() {
        this.f13701f = C1476h.m21700a(this, "default_channel");
        if (C5655d0.f23505a.m7680a(this)) {
            this.f13701f = C7603l.m1974k(this.f13701f, "-模拟器");
        }
        String m21697d = C1476h.m21697d(this.f13701f);
        C1474g.C1475a c1475a = C1474g.f6864a;
        c1475a.m21703b("友盟信息", "umKey=" + m21697d + " mChannel=" + ((Object) this.f13701f));
        C1498z c1498z = C1498z.f6887a;
        String str = this.f13701f;
        C7603l.m1981d(str, "mChannel");
        c1498z.m21620a(this, m21697d, str);
    }

    @Override // com.basics.frame.base.ApplicationC3387b, android.app.Application
    public void onCreate() {
        super.onCreate();
        f23061h = this;
        Aria.init(this);
        C1495y.f6883a.m21625c(this);
        C5496t.m8196b();
        m8485t();
        C1385a.m21896d(this);
        LoadSir.beginBuilder().addCallback(new C5447b()).addCallback(new C5446a()).addCallback(new C5449d()).addCallback(new C5450e()).addCallback(new C5448c()).setDefaultCallback(C5448c.class).commit();
        registerActivityLifecycleCallbacks(new C5681t());
        C3182c.f13224a = C1476h.m21695f(f23061h);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        ComponentCallbacks2C3509c.m15100d(this).m15101c();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        C1474g.f6864a.m21704a("onTrimMemory");
        super.onTrimMemory(i);
        if (i == 20) {
            ComponentCallbacks2C3509c.m15100d(this).m15101c();
        }
        ComponentCallbacks2C3509c.m15100d(this).m15085s(i);
    }
}
