package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.p213a.ThreadFactoryC3305b;
import com.google.android.gms.tasks.AbstractC4181c;
import com.google.android.gms.tasks.AbstractC4188j;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4193n;
import com.google.firebase.C4395b;
import com.google.firebase.C4397c;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.p231a.AbstractC4371b;
import com.google.firebase.p231a.AbstractC4373d;
import com.google.firebase.p231a.C4370a;
import com.google.firebase.p237g.AbstractC4445g;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes2.dex */
public class FirebaseInstanceId {

    /* renamed from: a */
    private static final long f25141a = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: b */
    private static C4504y f25142b;
    @VisibleForTesting
    @GuardedBy("FirebaseInstanceId.class")

    /* renamed from: c */
    private static ScheduledExecutorService f25143c;

    /* renamed from: d */
    private final Executor f25144d;

    /* renamed from: e */
    private final C4397c f25145e;

    /* renamed from: f */
    private final C4496q f25146f;

    /* renamed from: g */
    private AbstractC4480b f25147g;

    /* renamed from: h */
    private final C4499t f25148h;

    /* renamed from: i */
    private final C4456ac f25149i;
    @GuardedBy("this")

    /* renamed from: j */
    private boolean f25150j;

    /* renamed from: k */
    private final C4449a f25151k;

    /* renamed from: a */
    public static FirebaseInstanceId m16654a() {
        return getInstance(C4397c.m16795d());
    }

    @Keep
    public static FirebaseInstanceId getInstance(@NonNull C4397c cVar) {
        return (FirebaseInstanceId) cVar.m16808a(FirebaseInstanceId.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FirebaseInstanceId(C4397c cVar, AbstractC4373d dVar, AbstractC4445g gVar) {
        this(cVar, new C4496q(cVar.m16817a()), C4463aj.m16588b(), C4463aj.m16588b(), dVar, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.firebase.iid.FirebaseInstanceId$a */
    /* loaded from: classes2.dex */
    public class C4449a {

        /* renamed from: c */
        private final AbstractC4373d f25154c;
        @Nullable
        @GuardedBy("this")

        /* renamed from: d */
        private AbstractC4371b<C4395b> f25155d;

        /* renamed from: b */
        private final boolean f25153b = m16614c();
        @Nullable
        @GuardedBy("this")

        /* renamed from: e */
        private Boolean f25156e = m16615b();

        C4449a(AbstractC4373d dVar) {
            this.f25154c = dVar;
            if (this.f25156e == null && this.f25153b) {
                this.f25155d = new AbstractC4371b(this) { // from class: com.google.firebase.iid.ar

                    /* renamed from: a */
                    private final FirebaseInstanceId.C4449a f25204a;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25204a = this;
                    }

                    @Override // com.google.firebase.p231a.AbstractC4371b
                    /* renamed from: a */
                    public final void mo16582a(C4370a aVar) {
                        FirebaseInstanceId.C4449a aVar2 = this.f25204a;
                        synchronized (aVar2) {
                            if (aVar2.m16617a()) {
                                FirebaseInstanceId.this.m16620p();
                            }
                        }
                    }
                };
                dVar.mo16710a(C4395b.class, this.f25155d);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public final synchronized boolean m16617a() {
            if (this.f25156e == null) {
                return this.f25153b && FirebaseInstanceId.this.f25145e.m16793f();
            }
            return this.f25156e.booleanValue();
        }

        /* renamed from: a */
        final synchronized void m16616a(boolean z) {
            if (this.f25155d != null) {
                this.f25154c.mo16706b(C4395b.class, this.f25155d);
                this.f25155d = null;
            }
            SharedPreferences.Editor edit = FirebaseInstanceId.this.f25145e.m16817a().getSharedPreferences("com.google.firebase.messaging", 0).edit();
            edit.putBoolean("auto_init", z);
            edit.apply();
            if (z) {
                FirebaseInstanceId.this.m16620p();
            }
            this.f25156e = Boolean.valueOf(z);
        }

        @Nullable
        /* renamed from: b */
        private final Boolean m16615b() {
            ApplicationInfo applicationInfo;
            Context a = FirebaseInstanceId.this.f25145e.m16817a();
            SharedPreferences sharedPreferences = a.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = a.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(a.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        /* renamed from: c */
        private final boolean m16614c() {
            try {
                Class.forName("com.google.firebase.messaging.FirebaseMessaging");
                return true;
            } catch (ClassNotFoundException unused) {
                Context a = FirebaseInstanceId.this.f25145e.m16817a();
                Intent intent = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent.setPackage(a.getPackageName());
                ResolveInfo resolveService = a.getPackageManager().resolveService(intent, 0);
                return (resolveService == null || resolveService.serviceInfo == null) ? false : true;
            }
        }
    }

    private FirebaseInstanceId(C4397c cVar, C4496q qVar, Executor executor, Executor executor2, AbstractC4373d dVar, AbstractC4445g gVar) {
        this.f25150j = false;
        if (C4496q.m16517a(cVar) != null) {
            synchronized (FirebaseInstanceId.class) {
                if (f25142b == null) {
                    f25142b = new C4504y(cVar.m16817a());
                }
            }
            this.f25145e = cVar;
            this.f25146f = qVar;
            if (this.f25147g == null) {
                AbstractC4480b bVar = (AbstractC4480b) cVar.m16808a(AbstractC4480b.class);
                if (bVar == null || !bVar.mo16560b()) {
                    this.f25147g = new C4473at(cVar, qVar, executor, gVar);
                } else {
                    this.f25147g = bVar;
                }
            }
            this.f25147g = this.f25147g;
            this.f25144d = executor2;
            this.f25149i = new C4456ac(f25142b);
            this.f25151k = new C4449a(dVar);
            this.f25148h = new C4499t(executor);
            if (this.f25151k.m16617a()) {
                m16620p();
                return;
            }
            return;
        }
        throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public final void m16620p() {
        C4455ab h = m16628h();
        if (m16621o() || m16650a(h) || this.f25149i.m16600a()) {
            m16619q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final C4397c m16643b() {
        return this.f25145e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m16644a(boolean z) {
        this.f25150j = z;
    }

    /* renamed from: q */
    private final synchronized void m16619q() {
        if (!this.f25150j) {
            m16653a(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m16653a(long j) {
        m16649a(new RunnableC4454aa(this, this.f25146f, this.f25149i, Math.min(Math.max(30L, j << 1), f25141a)), j);
        this.f25150j = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m16649a(Runnable runnable, long j) {
        synchronized (FirebaseInstanceId.class) {
            if (f25143c == null) {
                f25143c = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC3305b("FirebaseInstanceId"));
            }
            f25143c.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    @WorkerThread
    /* renamed from: c */
    public String m16637c() {
        m16620p();
        return m16618r();
    }

    /* renamed from: r */
    private static String m16618r() {
        return C4496q.m16515a(f25142b.m16491b("").m16572a());
    }

    /* renamed from: d */
    public long m16634d() {
        return f25142b.m16491b("").m16570b();
    }

    @NonNull
    /* renamed from: e */
    public AbstractC4189k<AbstractC4451a> m16631e() {
        return m16635c(C4496q.m16517a(this.f25145e), "*");
    }

    /* renamed from: c */
    private final AbstractC4189k<AbstractC4451a> m16635c(final String str, String str2) {
        final String d = m16633d(str2);
        return C4193n.m18141a((Object) null).mo18156b(this.f25144d, new AbstractC4181c(this, str, d) { // from class: com.google.firebase.iid.ap

            /* renamed from: a */
            private final FirebaseInstanceId f25197a;

            /* renamed from: b */
            private final String f25198b;

            /* renamed from: c */
            private final String f25199c;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25197a = this;
                this.f25198b = str;
                this.f25199c = d;
            }

            @Override // com.google.android.gms.tasks.AbstractC4181c
            /* renamed from: a */
            public final Object mo16506a(AbstractC4189k kVar) {
                return this.f25197a.m16646a(this.f25198b, this.f25199c, kVar);
            }
        });
    }

    @WorkerThread
    /* renamed from: f */
    public void m16630f() throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            m16652a(this.f25147g.mo16564a(m16618r()));
            m16625k();
            return;
        }
        throw new IOException("MAIN_THREAD");
    }

    @Nullable
    @Deprecated
    /* renamed from: g */
    public String m16629g() {
        C4455ab h = m16628h();
        if (this.f25147g.mo16556c() || m16650a(h)) {
            m16619q();
        }
        return C4455ab.m16604a(h);
    }

    @WorkerThread
    /* renamed from: a */
    public String m16647a(String str, String str2) throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return ((AbstractC4451a) m16652a(m16635c(str, str2))).mo16573b();
        }
        throw new IOException("MAIN_THREAD");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: h */
    public final C4455ab m16628h() {
        return m16632d(C4496q.m16517a(this.f25145e), "*");
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: d */
    private static C4455ab m16632d(String str, String str2) {
        return f25142b.m16494a("", str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public final String m16627i() throws IOException {
        return m16647a(C4496q.m16517a(this.f25145e), "*");
    }

    /* renamed from: a */
    private final <T> T m16652a(AbstractC4189k<T> kVar) throws IOException {
        try {
            return (T) C4193n.m18144a(kVar, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    m16625k();
                }
                throw ((IOException) cause);
            } else if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else {
                throw new IOException(e);
            }
        }
    }

    @WorkerThread
    /* renamed from: b */
    public void m16640b(String str, String str2) throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            String d = m16633d(str2);
            m16652a(this.f25147g.mo16557b(m16618r(), C4455ab.m16604a(m16632d(str, d)), str, d));
            f25142b.m16490b("", str, d);
            return;
        }
        throw new IOException("MAIN_THREAD");
    }

    /* renamed from: a */
    public final synchronized AbstractC4189k<Void> m16648a(String str) {
        AbstractC4189k<Void> a;
        a = this.f25149i.m16597a(str);
        m16619q();
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m16641b(String str) throws IOException {
        C4455ab h = m16628h();
        if (!m16650a(h)) {
            m16652a(this.f25147g.mo16562a(m16618r(), h.f25164a, str));
            return;
        }
        throw new IOException("token not available");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m16636c(String str) throws IOException {
        C4455ab h = m16628h();
        if (!m16650a(h)) {
            m16652a(this.f25147g.mo16558b(m16618r(), h.f25164a, str));
            return;
        }
        throw new IOException("token not available");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static boolean m16626j() {
        if (!Log.isLoggable("FirebaseInstanceId", 3)) {
            return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseInstanceId", 3);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public final synchronized void m16625k() {
        f25142b.m16492b();
        if (this.f25151k.m16617a()) {
            m16619q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public final boolean m16624l() {
        return this.f25147g.mo16560b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public final void m16623m() {
        f25142b.m16488c("");
        m16619q();
    }

    @VisibleForTesting
    /* renamed from: n */
    public final boolean m16622n() {
        return this.f25151k.m16617a();
    }

    @VisibleForTesting
    /* renamed from: b */
    public final void m16638b(boolean z) {
        this.f25151k.m16616a(z);
    }

    /* renamed from: d */
    private static String m16633d(String str) {
        return (str.isEmpty() || str.equalsIgnoreCase("fcm") || str.equalsIgnoreCase("gcm")) ? "*" : str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m16650a(@Nullable C4455ab abVar) {
        return abVar == null || abVar.m16601b(this.f25146f.m16514b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public final boolean m16621o() {
        return this.f25147g.mo16556c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ AbstractC4189k m16646a(final String str, final String str2, AbstractC4189k kVar) throws Exception {
        final String r = m16618r();
        C4455ab d = m16632d(str, str2);
        if (!this.f25147g.mo16556c() && !m16650a(d)) {
            return C4193n.m18141a(new C4478ay(r, d.f25164a));
        }
        final String a = C4455ab.m16604a(d);
        return this.f25148h.m16508a(str, str2, new AbstractC4500u(this, r, a, str, str2) { // from class: com.google.firebase.iid.ao

            /* renamed from: a */
            private final FirebaseInstanceId f25192a;

            /* renamed from: b */
            private final String f25193b;

            /* renamed from: c */
            private final String f25194c;

            /* renamed from: d */
            private final String f25195d;

            /* renamed from: e */
            private final String f25196e;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25192a = this;
                this.f25193b = r;
                this.f25194c = a;
                this.f25195d = str;
                this.f25196e = str2;
            }

            @Override // com.google.firebase.iid.AbstractC4500u
            /* renamed from: a */
            public final AbstractC4189k mo16507a() {
                return this.f25192a.m16645a(this.f25193b, this.f25194c, this.f25195d, this.f25196e);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ AbstractC4189k m16645a(final String str, String str2, final String str3, final String str4) {
        return this.f25147g.mo16561a(str, str2, str3, str4).mo18159a(this.f25144d, new AbstractC4188j(this, str3, str4, str) { // from class: com.google.firebase.iid.aq

            /* renamed from: a */
            private final FirebaseInstanceId f25200a;

            /* renamed from: b */
            private final String f25201b;

            /* renamed from: c */
            private final String f25202c;

            /* renamed from: d */
            private final String f25203d;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25200a = this;
                this.f25201b = str3;
                this.f25202c = str4;
                this.f25203d = str;
            }

            @Override // com.google.android.gms.tasks.AbstractC4188j
            /* renamed from: a */
            public final AbstractC4189k mo16583a(Object obj) {
                return this.f25200a.m16639b(this.f25201b, this.f25202c, this.f25203d, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final /* synthetic */ AbstractC4189k m16639b(String str, String str2, String str3, String str4) throws Exception {
        f25142b.m16493a("", str, str2, str4, this.f25146f.m16514b());
        return C4193n.m18141a(new C4478ay(str3, str4));
    }
}
