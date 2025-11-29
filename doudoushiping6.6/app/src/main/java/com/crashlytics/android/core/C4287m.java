package com.crashlytics.android.core;

import android.content.Context;
import android.util.Log;
import com.crashlytics.android.answers.AbstractC4169s;
import com.crashlytics.android.answers.C4159k;
import com.tomatolive.library.utils.ConstantUtils;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.C17617g;
import io.fabric.sdk.android.services.common.C17624l;
import io.fabric.sdk.android.services.common.C17630o;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.common.IdManager;
import io.fabric.sdk.android.services.concurrency.AbstractC17654c;
import io.fabric.sdk.android.services.concurrency.AbstractC17672k;
import io.fabric.sdk.android.services.concurrency.AbstractCallableC17658e;
import io.fabric.sdk.android.services.concurrency.Priority;
import io.fabric.sdk.android.services.concurrency.UnmetDependencyException;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import io.fabric.sdk.android.services.network.C17689b;
import io.fabric.sdk.android.services.network.HttpMethod;
import io.fabric.sdk.android.services.network.HttpRequest;
import io.fabric.sdk.android.services.p463c.C17600b;
import io.fabric.sdk.android.services.p463c.C17603e;
import io.fabric.sdk.android.services.settings.C17714r;
import io.fabric.sdk.android.services.settings.C17719t;
import java.net.URL;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.HttpsURLConnection;

@AbstractC17654c(m17726a = {AbstractC4297q.class})
/* renamed from: com.crashlytics.android.core.m */
/* loaded from: classes2.dex */
public class C4287m extends AbstractC17568i<Void> {

    /* renamed from: a */
    public static final String f12538a = "CrashlyticsCore";

    /* renamed from: b */
    static final float f12539b = 1.0f;

    /* renamed from: c */
    static final String f12540c = "com.crashlytics.RequireBuildId";

    /* renamed from: d */
    static final boolean f12541d = true;

    /* renamed from: e */
    static final int f12542e = 64;

    /* renamed from: f */
    static final int f12543f = 1024;

    /* renamed from: g */
    static final int f12544g = 4;

    /* renamed from: h */
    static final String f12545h = "crash_marker";

    /* renamed from: o */
    private static final String f12546o = "This app relies on Crashlytics. Please sign up for access at https://fabric.io/sign_up,\ninstall an Android build tool and ask a team member to invite you to this app's organization.";

    /* renamed from: p */
    private static final String f12547p = "com.crashlytics.android.core.CrashlyticsCore";

    /* renamed from: q */
    private static final String f12548q = "initialization_marker";

    /* renamed from: A */
    private float f12549A;

    /* renamed from: B */
    private boolean f12550B;

    /* renamed from: C */
    private final AbstractC4199aj f12551C;

    /* renamed from: D */
    private AbstractC17691c f12552D;

    /* renamed from: E */
    private C4244k f12553E;

    /* renamed from: F */
    private AbstractC4297q f12554F;

    /* renamed from: r */
    private final long f12555r;

    /* renamed from: s */
    private final ConcurrentHashMap<String, String> f12556s;

    /* renamed from: t */
    private C4294n f12557t;

    /* renamed from: u */
    private C4294n f12558u;

    /* renamed from: v */
    private AbstractC4295o f12559v;

    /* renamed from: w */
    private C4247l f12560w;

    /* renamed from: x */
    private String f12561x;

    /* renamed from: y */
    private String f12562y;

    /* renamed from: z */
    private String f12563z;

    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: a */
    public String mo18019a() {
        return "2.6.4.27";
    }

    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: b */
    public String mo18014b() {
        return "com.crashlytics.sdk.android.crashlytics-core";
    }

    /* renamed from: com.crashlytics.android.core.m$a */
    /* loaded from: classes2.dex */
    public static class C4291a {

        /* renamed from: b */
        private AbstractC4295o f12568b;

        /* renamed from: c */
        private AbstractC4199aj f12569c;

        /* renamed from: a */
        private float f12567a = -1.0f;

        /* renamed from: d */
        private boolean f12570d = false;

        /* renamed from: a */
        public C4291a m56283a(float f) {
            if (f <= 0.0f) {
                throw new IllegalArgumentException("delay must be greater than 0");
            } else if (this.f12567a <= 0.0f) {
                this.f12567a = f;
                return this;
            } else {
                throw new IllegalStateException("delay already set.");
            }
        }

        /* renamed from: a */
        public C4291a m56281a(AbstractC4295o oVar) {
            if (oVar == null) {
                throw new IllegalArgumentException("listener must not be null.");
            } else if (this.f12568b == null) {
                this.f12568b = oVar;
                return this;
            } else {
                throw new IllegalStateException("listener already set.");
            }
        }

        @Deprecated
        /* renamed from: a */
        public C4291a m56282a(AbstractC4199aj ajVar) {
            if (ajVar == null) {
                throw new IllegalArgumentException("pinningInfoProvider must not be null.");
            } else if (this.f12569c == null) {
                this.f12569c = ajVar;
                return this;
            } else {
                throw new IllegalStateException("pinningInfoProvider already set.");
            }
        }

        /* renamed from: a */
        public C4291a m56280a(boolean z) {
            this.f12570d = z;
            return this;
        }

        /* renamed from: a */
        public C4287m m56284a() {
            if (this.f12567a < 0.0f) {
                this.f12567a = 1.0f;
            }
            return new C4287m(this.f12567a, this.f12568b, this.f12569c, this.f12570d);
        }
    }

    public C4287m() {
        this(1.0f, null, null, false);
    }

    C4287m(float f, AbstractC4295o oVar, AbstractC4199aj ajVar, boolean z) {
        this(f, oVar, ajVar, z, C17624l.m17807a("Crashlytics Exception Handler"));
    }

    C4287m(float f, AbstractC4295o oVar, AbstractC4199aj ajVar, boolean z, ExecutorService executorService) {
        this.f12561x = null;
        this.f12562y = null;
        this.f12563z = null;
        this.f12549A = f;
        this.f12559v = oVar == null ? new C4293c() : oVar;
        this.f12551C = ajVar;
        this.f12550B = z;
        this.f12553E = new C4244k(executorService);
        this.f12556s = new ConcurrentHashMap<>();
        this.f12555r = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: p_ */
    public boolean mo18007p_() {
        return m56324a(super.m18028u());
    }

    /* renamed from: a */
    boolean m56324a(Context context) {
        String b;
        if (!new C17630o().m17795c(context)) {
            C17558d.m18063i().mo18001a(f12538a, "Crashlytics is disabled, because data collection is disabled by Firebase.");
            this.f12550B = true;
        }
        if (this.f12550B || (b = new C17617g().m17815b(context)) == null) {
            return false;
        }
        String n = CommonUtils.m17869n(context);
        if (m56309b(n, CommonUtils.m17911a(context, f12540c, true))) {
            C4298r rVar = null;
            try {
                AbstractC17571l i = C17558d.m18063i();
                i.mo17997c(f12538a, "Initializing Crashlytics " + mo18019a());
                C17600b bVar = new C17600b(this);
                this.f12558u = new C4294n(f12545h, bVar);
                this.f12557t = new C4294n(f12548q, bVar);
                C4200ak a = C4200ak.m56560a(new C17603e(m18028u(), f12547p), this);
                if (this.f12551C != null) {
                    rVar = new C4298r(this.f12551C);
                }
                this.f12552D = new C17689b(C17558d.m18063i());
                this.f12552D.mo17495a(rVar);
                IdManager t = m18029t();
                C4185a a2 = C4185a.m56597a(context, t, b, n);
                C4191ac acVar = new C4191ac(context, a2.f12261d);
                AbstractC4223b a3 = C4304v.m56268a(this);
                AbstractC4169s a4 = C4159k.m56768a(context);
                AbstractC17571l i2 = C17558d.m18063i();
                i2.mo18001a(f12538a, "Installer package name is: " + a2.f12260c);
                this.f12560w = new C4247l(this, this.f12553E, this.f12552D, t, a, bVar, a2, acVar, a3, a4);
                boolean p = m56291p();
                m56326A();
                this.f12560w.m56398a(Thread.getDefaultUncaughtExceptionHandler(), new C17630o().m17796b(context));
                if (!p || !CommonUtils.m17868o(context)) {
                    C17558d.m18063i().mo18001a(f12538a, "Exception handling initialization successful");
                    return true;
                }
                C17558d.m18063i().mo18001a(f12538a, "Crashlytics did not finish previous background initialization. Initializing synchronously.");
                m56288z();
                return false;
            } catch (Exception e) {
                C17558d.m18063i().mo17992e(f12538a, "Crashlytics was not started due to an exception during initialization", e);
                this.f12560w = null;
                return false;
            }
        } else {
            throw new UnmetDependencyException(f12546o);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public Void mo18008i() {
        C17719t c;
        m56293n();
        this.f12560w.m56363f();
        try {
            try {
                this.f12560w.m56353l();
                c = C17714r.m17441a().m17435c();
            } catch (Exception e) {
                C17558d.m18063i().mo17992e(f12538a, "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (c == null) {
                C17558d.m18063i().mo17995d(f12538a, "Received null settings, skipping report submission!");
                return null;
            }
            this.f12560w.m56414a(c);
            if (!c.f56261d.f56230c) {
                C17558d.m18063i().mo18001a(f12538a, "Collection of crash reports disabled in Crashlytics settings.");
                return null;
            } else if (!new C17630o().m17795c(m18028u())) {
                C17558d.m18063i().mo18001a(f12538a, "Automatic collection of crash reports disabled by Firebase settings.");
                return null;
            } else {
                C4296p q = m56290q();
                if (q != null && !this.f12560w.m56418a(q)) {
                    C17558d.m18063i().mo18001a(f12538a, "Could not finalize previous NDK sessions.");
                }
                if (!this.f12560w.m56416a(c.f56259b)) {
                    C17558d.m18063i().mo18001a(f12538a, "Could not finalize previous sessions.");
                }
                this.f12560w.m56436a(this.f12549A, c);
                return null;
            }
        } finally {
            m56292o();
        }
    }

    /* renamed from: e */
    public static C4287m m56303e() {
        return (C4287m) C17558d.m18081a(C4287m.class);
    }

    /* renamed from: f */
    public AbstractC4199aj m56301f() {
        if (!this.f12550B) {
            return this.f12551C;
        }
        return null;
    }

    /* renamed from: a */
    public void m56313a(Throwable th) {
        if (this.f12550B || !m56302e("prior to logging exceptions.")) {
            return;
        }
        if (th == null) {
            C17558d.m18063i().mo18004a(5, f12538a, "Crashlytics is ignoring a request to log a null exception.");
        } else {
            this.f12560w.m56397a(Thread.currentThread(), th);
        }
    }

    /* renamed from: a */
    public void m56320a(String str) {
        m56311b(3, f12538a, str);
    }

    /* renamed from: b */
    private void m56311b(int i, String str, String str2) {
        if (!this.f12550B && m56302e("prior to logging messages.")) {
            this.f12560w.m56433a(System.currentTimeMillis() - this.f12555r, m56306c(i, str, str2));
        }
    }

    /* renamed from: a */
    public void m56325a(int i, String str, String str2) {
        m56311b(i, str, str2);
        C17558d.m18063i().mo18003a(i, "" + str, "" + str2, true);
    }

    /* renamed from: b */
    public void m56310b(String str) {
        if (!this.f12550B && m56302e("prior to setting user data.")) {
            this.f12561x = m56300f(str);
            this.f12560w.m56401a(this.f12561x, this.f12563z, this.f12562y);
        }
    }

    /* renamed from: c */
    public void m56305c(String str) {
        if (!this.f12550B && m56302e("prior to setting user data.")) {
            this.f12563z = m56300f(str);
            this.f12560w.m56401a(this.f12561x, this.f12563z, this.f12562y);
        }
    }

    /* renamed from: d */
    public void m56304d(String str) {
        if (!this.f12550B && m56302e("prior to setting user data.")) {
            this.f12562y = m56300f(str);
            this.f12560w.m56401a(this.f12561x, this.f12563z, this.f12562y);
        }
    }

    /* renamed from: a */
    public void m56315a(String str, String str2) {
        if (this.f12550B || !m56302e("prior to setting keys.")) {
            return;
        }
        if (str == null) {
            Context u = m18028u();
            if (u == null || !CommonUtils.m17873j(u)) {
                C17558d.m18063i().mo17992e(f12538a, "Attempting to set custom attribute with null key, ignoring.", null);
                return;
            }
            throw new IllegalArgumentException("Custom attribute key must not be null.");
        }
        String f = m56300f(str);
        if (this.f12556s.size() < 64 || this.f12556s.containsKey(f)) {
            this.f12556s.put(f, str2 == null ? "" : m56300f(str2));
            this.f12560w.m56395a(this.f12556s);
            return;
        }
        C17558d.m18063i().mo18001a(f12538a, "Exceeded maximum number of custom attributes (64)");
    }

    /* renamed from: a */
    public void m56314a(String str, boolean z) {
        m56315a(str, Boolean.toString(z));
    }

    /* renamed from: a */
    public void m56319a(String str, double d) {
        m56315a(str, Double.toString(d));
    }

    /* renamed from: a */
    public void m56318a(String str, float f) {
        m56315a(str, Float.toString(f));
    }

    /* renamed from: a */
    public void m56317a(String str, int i) {
        m56315a(str, Integer.toString(i));
    }

    /* renamed from: a */
    public void m56316a(String str, long j) {
        m56315a(str, Long.toString(j));
    }

    /* renamed from: g */
    public void m56299g() {
        new C4242j().m56444b();
    }

    /* renamed from: a */
    public boolean m56312a(URL url) {
        try {
            return m56308b(url);
        } catch (Exception e) {
            C17558d.m18063i().mo17992e(f12538a, "Could not verify SSL pinning", e);
            return false;
        }
    }

    @Deprecated
    /* renamed from: a */
    public synchronized void m56322a(AbstractC4295o oVar) {
        C17558d.m18063i().mo17995d(f12538a, "Use of setListener is deprecated.");
        if (oVar != null) {
            this.f12559v = oVar;
        } else {
            throw new IllegalArgumentException("listener must not be null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public Map<String, String> m56298h() {
        return Collections.unmodifiableMap(this.f12556s);
    }

    /* renamed from: j */
    C4247l m56297j() {
        return this.f12560w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public String m56296k() {
        if (m18029t().m17866a()) {
            return this.f12561x;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public String m56295l() {
        if (m18029t().m17866a()) {
            return this.f12562y;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public String m56294m() {
        if (m18029t().m17866a()) {
            return this.f12563z;
        }
        return null;
    }

    /* renamed from: z */
    private void m56288z() {
        AbstractCallableC17658e<Void> eVar = new AbstractCallableC17658e<Void>() { // from class: com.crashlytics.android.core.m.1
            /* renamed from: a */
            public Void call() throws Exception {
                return C4287m.this.mo18008i();
            }

            @Override // io.fabric.sdk.android.services.concurrency.C17662i, io.fabric.sdk.android.services.concurrency.AbstractC17660g
            /* renamed from: b */
            public Priority mo17717b() {
                return Priority.IMMEDIATE;
            }
        };
        for (AbstractC17672k kVar : m18024y()) {
            eVar.mo17716c(kVar);
        }
        Future submit = m18027v().m18066f().submit(eVar);
        C17558d.m18063i().mo18001a(f12538a, "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            submit.get(4L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            C17558d.m18063i().mo17992e(f12538a, "Crashlytics was interrupted during initialization.", e);
        } catch (ExecutionException e2) {
            C17558d.m18063i().mo17992e(f12538a, "Problem encountered during Crashlytics initialization.", e2);
        } catch (TimeoutException e3) {
            C17558d.m18063i().mo17992e(f12538a, "Crashlytics timed out during initialization.", e3);
        }
    }

    /* renamed from: n */
    void m56293n() {
        this.f12553E.m56439a(new Callable<Void>() { // from class: com.crashlytics.android.core.m.2
            /* renamed from: a */
            public Void call() throws Exception {
                C4287m.this.f12557t.m56278a();
                C17558d.m18063i().mo18001a(C4287m.f12538a, "Initialization marker file created.");
                return null;
            }
        });
    }

    /* renamed from: o */
    void m56292o() {
        this.f12553E.m56438b(new Callable<Boolean>() { // from class: com.crashlytics.android.core.m.3
            /* renamed from: a */
            public Boolean call() throws Exception {
                try {
                    boolean c = C4287m.this.f12557t.m56276c();
                    AbstractC17571l i = C17558d.m18063i();
                    i.mo18001a(C4287m.f12538a, "Initialization marker file removed: " + c);
                    return Boolean.valueOf(c);
                } catch (Exception e) {
                    C17558d.m18063i().mo17992e(C4287m.f12538a, "Problem encountered deleting Crashlytics initialization marker.", e);
                    return false;
                }
            }
        });
    }

    /* renamed from: p */
    boolean m56291p() {
        return this.f12557t.m56277b();
    }

    /* renamed from: a */
    void m56321a(AbstractC4297q qVar) {
        this.f12554F = qVar;
    }

    /* renamed from: q */
    C4296p m56290q() {
        AbstractC4297q qVar = this.f12554F;
        if (qVar != null) {
            return qVar.m56273a();
        }
        return null;
    }

    /* renamed from: b */
    boolean m56308b(URL url) {
        if (m56301f() == null) {
            return false;
        }
        HttpRequest a = this.f12552D.mo17497a(HttpMethod.GET, url.toString());
        ((HttpsURLConnection) a.m17662a()).setInstanceFollowRedirects(false);
        a.m17600c();
        return true;
    }

    /* renamed from: A */
    private void m56326A() {
        if (Boolean.TRUE.equals((Boolean) this.f12553E.m56439a(new CallableC4292b(this.f12558u)))) {
            try {
                this.f12559v.mo56274a();
            } catch (Exception e) {
                C17558d.m18063i().mo17992e(f12538a, "Exception thrown by CrashlyticsListener while notifying of previous crash.", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m56289r() {
        this.f12558u.m56278a();
    }

    /* renamed from: c */
    private static String m56306c(int i, String str, String str2) {
        return CommonUtils.m17894b(i) + "/" + str + ConstantUtils.PLACEHOLDER_STR_ONE + str2;
    }

    /* renamed from: e */
    private static boolean m56302e(String str) {
        C4287m e = m56303e();
        if (e != null && e.f12560w != null) {
            return true;
        }
        AbstractC17571l i = C17558d.m18063i();
        i.mo17992e(f12538a, "Crashlytics must be initialized by calling Fabric.with(Context) " + str, null);
        return false;
    }

    /* renamed from: f */
    private static String m56300f(String str) {
        if (str == null) {
            return str;
        }
        String trim = str.trim();
        return trim.length() > 1024 ? trim.substring(0, 1024) : trim;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.crashlytics.android.core.m$b */
    /* loaded from: classes2.dex */
    public static final class CallableC4292b implements Callable<Boolean> {

        /* renamed from: a */
        private final C4294n f12571a;

        public CallableC4292b(C4294n nVar) {
            this.f12571a = nVar;
        }

        /* renamed from: a */
        public Boolean call() throws Exception {
            if (!this.f12571a.m56277b()) {
                return Boolean.FALSE;
            }
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Found previous crash marker.");
            this.f12571a.m56276c();
            return Boolean.TRUE;
        }
    }

    /* renamed from: com.crashlytics.android.core.m$c */
    /* loaded from: classes2.dex */
    private static final class C4293c implements AbstractC4295o {
        @Override // com.crashlytics.android.core.AbstractC4295o
        /* renamed from: a */
        public void mo56274a() {
        }

        private C4293c() {
        }
    }

    /* renamed from: b */
    static boolean m56309b(String str, boolean z) {
        if (!z) {
            C17558d.m18063i().mo18001a(f12538a, "Configured not to require a build ID.");
            return true;
        } else if (!CommonUtils.m17878e(str)) {
            return true;
        } else {
            Log.e(f12538a, ".");
            Log.e(f12538a, ".     |  | ");
            Log.e(f12538a, ".     |  |");
            Log.e(f12538a, ".     |  |");
            Log.e(f12538a, ".   \\ |  | /");
            Log.e(f12538a, ".    \\    /");
            Log.e(f12538a, ".     \\  /");
            Log.e(f12538a, ".      \\/");
            Log.e(f12538a, ".");
            Log.e(f12538a, f12546o);
            Log.e(f12538a, ".");
            Log.e(f12538a, ".      /\\");
            Log.e(f12538a, ".     /  \\");
            Log.e(f12538a, ".    /    \\");
            Log.e(f12538a, ".   / |  | \\");
            Log.e(f12538a, ".     |  |");
            Log.e(f12538a, ".     |  |");
            Log.e(f12538a, ".     |  |");
            Log.e(f12538a, ".");
            return false;
        }
    }
}
