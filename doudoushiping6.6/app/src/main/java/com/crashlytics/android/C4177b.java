package com.crashlytics.android;

import com.crashlytics.android.answers.C4144b;
import com.crashlytics.android.core.AbstractC4199aj;
import com.crashlytics.android.core.AbstractC4295o;
import com.crashlytics.android.core.C4287m;
import com.crashlytics.android.p136a.C4118a;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17569j;
import io.fabric.sdk.android.C17558d;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

/* renamed from: com.crashlytics.android.b */
/* loaded from: classes2.dex */
public class C4177b extends AbstractC17568i<Void> implements AbstractC17569j {

    /* renamed from: a */
    public static final String f12224a = "Crashlytics";

    /* renamed from: b */
    public final C4144b f12225b;

    /* renamed from: c */
    public final C4118a f12226c;

    /* renamed from: d */
    public final C4287m f12227d;

    /* renamed from: e */
    public final Collection<? extends AbstractC17568i> f12228e;

    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: a */
    public String mo18019a() {
        return "2.9.5.27";
    }

    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: b */
    public String mo18014b() {
        return "com.crashlytics.sdk.android:crashlytics";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public Void mo18008i() {
        return null;
    }

    public C4177b() {
        this(new C4144b(), new C4118a(), new C4287m());
    }

    C4177b(C4144b bVar, C4118a aVar, C4287m mVar) {
        this.f12225b = bVar;
        this.f12226c = aVar;
        this.f12227d = mVar;
        this.f12228e = Collections.unmodifiableCollection(Arrays.asList(bVar, aVar, mVar));
    }

    /* renamed from: com.crashlytics.android.b$a */
    /* loaded from: classes2.dex */
    public static class C4178a {

        /* renamed from: a */
        private C4144b f12229a;

        /* renamed from: b */
        private C4118a f12230b;

        /* renamed from: c */
        private C4287m f12231c;

        /* renamed from: d */
        private C4287m.C4291a f12232d;

        @Deprecated
        /* renamed from: a */
        public C4178a m56699a(float f) {
            m56692b().m56283a(f);
            return this;
        }

        @Deprecated
        /* renamed from: a */
        public C4178a m56694a(AbstractC4295o oVar) {
            m56692b().m56281a(oVar);
            return this;
        }

        @Deprecated
        /* renamed from: a */
        public C4178a m56696a(AbstractC4199aj ajVar) {
            m56692b().m56282a(ajVar);
            return this;
        }

        @Deprecated
        /* renamed from: a */
        public C4178a m56693a(boolean z) {
            m56692b().m56280a(z);
            return this;
        }

        /* renamed from: a */
        public C4178a m56697a(C4144b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Answers Kit must not be null.");
            } else if (this.f12229a == null) {
                this.f12229a = bVar;
                return this;
            } else {
                throw new IllegalStateException("Answers Kit already set.");
            }
        }

        /* renamed from: a */
        public C4178a m56698a(C4118a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Beta Kit must not be null.");
            } else if (this.f12230b == null) {
                this.f12230b = aVar;
                return this;
            } else {
                throw new IllegalStateException("Beta Kit already set.");
            }
        }

        /* renamed from: a */
        public C4178a m56695a(C4287m mVar) {
            if (mVar == null) {
                throw new NullPointerException("CrashlyticsCore Kit must not be null.");
            } else if (this.f12231c == null) {
                this.f12231c = mVar;
                return this;
            } else {
                throw new IllegalStateException("CrashlyticsCore Kit already set.");
            }
        }

        /* renamed from: a */
        public C4177b m56700a() {
            C4287m.C4291a aVar = this.f12232d;
            if (aVar != null) {
                if (this.f12231c == null) {
                    this.f12231c = aVar.m56284a();
                } else {
                    throw new IllegalStateException("Must not use Deprecated methods delay(), disabled(), listener(), pinningInfoProvider() with core()");
                }
            }
            if (this.f12229a == null) {
                this.f12229a = new C4144b();
            }
            if (this.f12230b == null) {
                this.f12230b = new C4118a();
            }
            if (this.f12231c == null) {
                this.f12231c = new C4287m();
            }
            return new C4177b(this.f12229a, this.f12230b, this.f12231c);
        }

        /* renamed from: b */
        private synchronized C4287m.C4291a m56692b() {
            if (this.f12232d == null) {
                this.f12232d = new C4287m.C4291a();
            }
            return this.f12232d;
        }
    }

    @Override // io.fabric.sdk.android.AbstractC17569j
    /* renamed from: c */
    public Collection<? extends AbstractC17568i> mo18023c() {
        return this.f12228e;
    }

    /* renamed from: e */
    public static C4177b m56705e() {
        return (C4177b) C17558d.m18081a(C4177b.class);
    }

    /* renamed from: f */
    public static AbstractC4199aj m56704f() {
        m56701j();
        return m56705e().f12227d.m56301f();
    }

    /* renamed from: a */
    public static void m56712a(Throwable th) {
        m56701j();
        m56705e().f12227d.m56313a(th);
    }

    /* renamed from: a */
    public static void m56719a(String str) {
        m56701j();
        m56705e().f12227d.m56320a(str);
    }

    /* renamed from: a */
    public static void m56722a(int i, String str, String str2) {
        m56701j();
        m56705e().f12227d.m56325a(i, str, str2);
    }

    /* renamed from: b */
    public static void m56709b(String str) {
        m56701j();
        m56705e().f12227d.m56310b(str);
    }

    /* renamed from: c */
    public static void m56708c(String str) {
        m56701j();
        m56705e().f12227d.m56305c(str);
    }

    /* renamed from: d */
    public static void m56706d(String str) {
        m56701j();
        m56705e().f12227d.m56304d(str);
    }

    /* renamed from: a */
    public static void m56714a(String str, String str2) {
        m56701j();
        m56705e().f12227d.m56315a(str, str2);
    }

    /* renamed from: a */
    public static void m56713a(String str, boolean z) {
        m56701j();
        m56705e().f12227d.m56314a(str, z);
    }

    /* renamed from: a */
    public static void m56718a(String str, double d) {
        m56701j();
        m56705e().f12227d.m56319a(str, d);
    }

    /* renamed from: a */
    public static void m56717a(String str, float f) {
        m56701j();
        m56705e().f12227d.m56318a(str, f);
    }

    /* renamed from: a */
    public static void m56716a(String str, int i) {
        m56701j();
        m56705e().f12227d.m56317a(str, i);
    }

    /* renamed from: a */
    public static void m56715a(String str, long j) {
        m56701j();
        m56705e().f12227d.m56316a(str, j);
    }

    /* renamed from: g */
    public void m56703g() {
        this.f12227d.m56299g();
    }

    /* renamed from: a */
    public boolean m56711a(URL url) {
        return this.f12227d.m56312a(url);
    }

    @Deprecated
    /* renamed from: a */
    public synchronized void m56720a(AbstractC4295o oVar) {
        this.f12227d.m56322a(oVar);
    }

    @Deprecated
    /* renamed from: a */
    public void m56710a(boolean z) {
        C17558d.m18063i().mo17995d(f12224a, "Use of Crashlytics.setDebugMode is deprecated.");
    }

    @Deprecated
    /* renamed from: h */
    public boolean m56702h() {
        C17558d.m18063i().mo17995d(f12224a, "Use of Crashlytics.getDebugMode is deprecated.");
        m18027v();
        return C17558d.m18062j();
    }

    @Deprecated
    /* renamed from: a */
    public static void m56721a(AbstractC4199aj ajVar) {
        C17558d.m18063i().mo17995d(f12224a, "Use of Crashlytics.setPinningInfoProvider is deprecated");
    }

    /* renamed from: j */
    private static void m56701j() {
        if (m56705e() == null) {
            throw new IllegalStateException("Crashlytics must be initialized by calling Fabric.with(Context) prior to calling Crashlytics.getInstance()");
        }
    }
}
