package com.limit.cache;

import com.arialyy.aria.core.Aria;
import com.basics.frame.base.ApplicationC3325b;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p335c.C5355c;
import com.limit.cache.p335c.C5356d;
import com.limit.cache.p335c.C5357e;
import com.limit.cache.p336d.C5393q;
import com.limit.cache.p340h.C5538o;
import com.limit.cache.p340h.C5552y;
import p063c.p064a.p065a.p066a.p070d.C1377a;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1461h;
import p063c.p089d.p090a.p093l.C1478w;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p242k.p243a.p244e.C3158c;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.b */
/* loaded from: classes.dex */
public final class ApplicationC5344b extends ApplicationC3325b {

    /* renamed from: g */
    public static final C5345a f22810g = new C5345a(null);

    /* renamed from: h */
    public static ApplicationC5344b f22811h = new ApplicationC5344b();

    /* renamed from: com.limit.cache.b$a */
    /* loaded from: classes.dex */
    public static final class C5345a {
        private C5345a() {
        }

        public /* synthetic */ C5345a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: t */
    private final void m7667t() {
        this.f13559f = C1461h.m20679a(this, "default_channel");
        if (C5552y.f23221a.m6926a(this)) {
            this.f13559f = C7261l.m1857k(this.f13559f, "-模拟器");
        }
        String m20676d = C1461h.m20676d(this.f13559f);
        C1459g.C1460a c1460a = C1459g.f6860a;
        c1460a.m20682b("友盟信息", "umKey=" + m20676d + " mChannel=" + ((Object) this.f13559f));
        C1481x c1481x = C1481x.f6880a;
        String str = this.f13559f;
        C7261l.m1864d(str, "mChannel");
        c1481x.m20608a(this, m20676d, str);
    }

    @Override // com.basics.frame.base.ApplicationC3325b, android.app.Application
    public void onCreate() {
        super.onCreate();
        f22811h = this;
        Aria.init(this);
        C1478w.f6876a.m20613c(this);
        C5393q.m7406b();
        m7667t();
        C1377a.m20851d(this);
        LoadSir.beginBuilder().addCallback(new C5354b()).addCallback(new C5353a()).addCallback(new C5356d()).addCallback(new C5357e()).addCallback(new C5355c()).setDefaultCallback(C5355c.class).commit();
        registerActivityLifecycleCallbacks(new C5538o());
        C3158c.f13175a = C1461h.m20674f(f22811h);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        ComponentCallbacks2C3436c.m14189d(this).m14190c();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        C1459g.f6860a.m20683a("onTrimMemory");
        super.onTrimMemory(i);
        if (i == 20) {
            ComponentCallbacks2C3436c.m14189d(this).m14190c();
        }
        ComponentCallbacks2C3436c.m14189d(this).m14174s(i);
    }
}
