package com.limit.cache;

import com.arialyy.aria.core.Aria;
import com.basics.frame.base.ApplicationC3307b;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p336c.C5330c;
import com.limit.cache.p336c.C5331d;
import com.limit.cache.p336c.C5332e;
import com.limit.cache.p337d.C5368q;
import com.limit.cache.p341h.C5512o;
import com.limit.cache.p341h.C5526y;
import p063c.p064a.p065a.p066a.p070d.C1359a;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1443h;
import p063c.p089d.p090a.p093l.C1460w;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p242k.p243a.p244e.C3140c;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.b */
/* loaded from: classes.dex */
public final class ApplicationC5319b extends ApplicationC3307b {

    /* renamed from: g */
    public static final C5320a f20657g = new C5320a(null);

    /* renamed from: h */
    public static ApplicationC5319b f20658h = new ApplicationC5319b();

    /* renamed from: com.limit.cache.b$a */
    /* loaded from: classes.dex */
    public static final class C5320a {
        private C5320a() {
        }

        public /* synthetic */ C5320a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: t */
    private final void m23601t() {
        this.f13553f = C1443h.m7361a(this, "default_channel");
        if (C5526y.f21069a.mo21176a(this)) {
            this.f13553f = C7234l.m30623k(this.f13553f, "-模拟器");
        }
        String m7364d = C1443h.m7364d(this.f13553f);
        C1441g.C1442a c1442a = C1441g.f6854a;
        c1442a.mo6766b("友盟信息", "umKey=" + m7364d + " mChannel=" + ((Object) this.f13553f));
        C1463x c1463x = C1463x.f6874a;
        String str = this.f13553f;
        C7234l.m30616d(str, "mChannel");
        c1463x.mo6784a(this, m7364d, str);
    }

    @Override // com.basics.frame.base.ApplicationC3307b, android.app.Application
    public void onCreate() {
        super.onCreate();
        f20658h = this;
        Aria.init(this);
        C1460w.f6870a.mo6780c(this);
        C5368q.m23930b();
        m23601t();
        C1359a.m7178d(this);
        LoadSir.beginBuilder().addCallback(new C5329b()).addCallback(new C5328a()).addCallback(new C5331d()).addCallback(new C5332e()).addCallback(new C5330c()).setDefaultCallback(C5330c.class).commit();
        registerActivityLifecycleCallbacks(new C5512o());
        C3140c.f13169a = C1443h.m7366f(f20658h);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        ComponentCallbacks2C3418c.m15641d(this).mo12713c();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        C1441g.f6854a.mo6765a("onTrimMemory");
        super.onTrimMemory(i);
        if (i == 20) {
            ComponentCallbacks2C3418c.m15641d(this).mo12713c();
        }
        ComponentCallbacks2C3418c.m15641d(this).mo12726s(i);
    }
}
