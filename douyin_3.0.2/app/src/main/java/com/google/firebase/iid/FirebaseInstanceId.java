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
import com.google.android.gms.common.util.p193a.ThreadFactoryC2942b;
import com.google.android.gms.tasks.AbstractC3818c;
import com.google.android.gms.tasks.AbstractC3825j;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3830n;
import com.google.firebase.C4032b;
import com.google.firebase.C4034c;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.p211a.AbstractC4008b;
import com.google.firebase.p211a.AbstractC4010d;
import com.google.firebase.p211a.C4007a;
import com.google.firebase.p217g.AbstractC4082g;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes.dex */
public class FirebaseInstanceId {

    /* renamed from: a */
    private static final long f23115a = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: b */
    private static C4141y f23116b;
    @VisibleForTesting
    @GuardedBy("FirebaseInstanceId.class")

    /* renamed from: c */
    private static ScheduledExecutorService f23117c;

    /* renamed from: d */
    private final Executor f23118d;

    /* renamed from: e */
    private final C4034c f23119e;

    /* renamed from: f */
    private final C4133q f23120f;

    /* renamed from: g */
    private AbstractC4117b f23121g;

    /* renamed from: h */
    private final C4136t f23122h;

    /* renamed from: i */
    private final C4093ac f23123i;
    @GuardedBy("this")

    /* renamed from: j */
    private boolean f23124j;

    /* renamed from: k */
    private final C4086a f23125k;

    /* renamed from: a */
    public static FirebaseInstanceId m14069a() {
        return getInstance(C4034c.m14210d());
    }

    @Keep
    public static FirebaseInstanceId getInstance(@NonNull C4034c cVar) {
        return (FirebaseInstanceId) cVar.m14223a(FirebaseInstanceId.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FirebaseInstanceId(C4034c cVar, AbstractC4010d dVar, AbstractC4082g gVar) {
        this(cVar, new C4133q(cVar.m14232a()), C4100aj.m14003b(), C4100aj.m14003b(), dVar, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.firebase.iid.FirebaseInstanceId$a */
    /* loaded from: classes.dex */
    public class C4086a {

        /* renamed from: c */
        private final AbstractC4010d f23128c;
        @Nullable
        @GuardedBy("this")

        /* renamed from: d */
        private AbstractC4008b<C4032b> f23129d;

        /* renamed from: b */
        private final boolean f23127b = m14029c();
        @Nullable
        @GuardedBy("this")

        /* renamed from: e */
        private Boolean f23130e = m14030b();

        C4086a(AbstractC4010d dVar) {
            this.f23128c = dVar;
            if (this.f23130e == null && this.f23127b) {
                this.f23129d = new AbstractC4008b(this) { // from class: com.google.firebase.iid.ar

                    /* renamed from: a */
                    private final FirebaseInstanceId.C4086a f23178a;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23178a = this;
                    }

                    @Override // com.google.firebase.p211a.AbstractC4008b
                    /* renamed from: a */
                    public final void mo13997a(C4007a aVar) {
                        FirebaseInstanceId.C4086a aVar2 = this.f23178a;
                        synchronized (aVar2) {
                            if (aVar2.m14032a()) {
                                FirebaseInstanceId.this.m14035p();
                            }
                        }
                    }
                };
                dVar.mo14125a(C4032b.class, this.f23129d);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public final synchronized boolean m14032a() {
            if (this.f23130e == null) {
                return this.f23127b && FirebaseInstanceId.this.f23119e.m14208f();
            }
            return this.f23130e.booleanValue();
        }

        /* renamed from: a */
        final synchronized void m14031a(boolean z) {
            if (this.f23129d != null) {
                this.f23128c.mo14121b(C4032b.class, this.f23129d);
                this.f23129d = null;
            }
            SharedPreferences.Editor edit = FirebaseInstanceId.this.f23119e.m14232a().getSharedPreferences("com.google.firebase.messaging", 0).edit();
            edit.putBoolean("auto_init", z);
            edit.apply();
            if (z) {
                FirebaseInstanceId.this.m14035p();
            }
            this.f23130e = Boolean.valueOf(z);
        }

        @Nullable
        /* renamed from: b */
        private final Boolean m14030b() {
            ApplicationInfo applicationInfo;
            Context a = FirebaseInstanceId.this.f23119e.m14232a();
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
        private final boolean m14029c() {
            try {
                Class.forName("com.google.firebase.messaging.FirebaseMessaging");
                return true;
            } catch (ClassNotFoundException unused) {
                Context a = FirebaseInstanceId.this.f23119e.m14232a();
                Intent intent = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent.setPackage(a.getPackageName());
                ResolveInfo resolveService = a.getPackageManager().resolveService(intent, 0);
                return (resolveService == null || resolveService.serviceInfo == null) ? false : true;
            }
        }
    }

    private FirebaseInstanceId(C4034c cVar, C4133q qVar, Executor executor, Executor executor2, AbstractC4010d dVar, AbstractC4082g gVar) {
        this.f23124j = false;
        if (C4133q.m13932a(cVar) != null) {
            synchronized (FirebaseInstanceId.class) {
                if (f23116b == null) {
                    f23116b = new C4141y(cVar.m14232a());
                }
            }
            this.f23119e = cVar;
            this.f23120f = qVar;
            if (this.f23121g == null) {
                AbstractC4117b bVar = (AbstractC4117b) cVar.m14223a(AbstractC4117b.class);
                if (bVar == null || !bVar.mo13975b()) {
                    this.f23121g = new C4110at(cVar, qVar, executor, gVar);
                } else {
                    this.f23121g = bVar;
                }
            }
            this.f23121g = this.f23121g;
            this.f23118d = executor2;
            this.f23123i = new C4093ac(f23116b);
            this.f23125k = new C4086a(dVar);
            this.f23122h = new C4136t(executor);
            if (this.f23125k.m14032a()) {
                m14035p();
                return;
            }
            return;
        }
        throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public final void m14035p() {
        C4092ab h = m14043h();
        if (m14036o() || m14065a(h) || this.f23123i.m14015a()) {
            m14034q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final C4034c m14058b() {
        return this.f23119e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m14059a(boolean z) {
        this.f23124j = z;
    }

    /* renamed from: q */
    private final synchronized void m14034q() {
        if (!this.f23124j) {
            m14068a(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m14068a(long j) {
        m14064a(new RunnableC4091aa(this, this.f23120f, this.f23123i, Math.min(Math.max(30L, j << 1), f23115a)), j);
        this.f23124j = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14064a(Runnable runnable, long j) {
        synchronized (FirebaseInstanceId.class) {
            if (f23117c == null) {
                f23117c = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC2942b("FirebaseInstanceId"));
            }
            f23117c.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    @WorkerThread
    /* renamed from: c */
    public String m14052c() {
        m14035p();
        return m14033r();
    }

    /* renamed from: r */
    private static String m14033r() {
        return C4133q.m13930a(f23116b.m13906b("").m13987a());
    }

    /* renamed from: d */
    public long m14049d() {
        return f23116b.m13906b("").m13985b();
    }

    @NonNull
    /* renamed from: e */
    public AbstractC3826k<AbstractC4088a> m14046e() {
        return m14050c(C4133q.m13932a(this.f23119e), "*");
    }

    /* renamed from: c */
    private final AbstractC3826k<AbstractC4088a> m14050c(final String str, String str2) {
        final String d = m14048d(str2);
        return C3830n.m15556a((Object) null).mo15571b(this.f23118d, new AbstractC3818c(this, str, d) { // from class: com.google.firebase.iid.ap

            /* renamed from: a */
            private final FirebaseInstanceId f23171a;

            /* renamed from: b */
            private final String f23172b;

            /* renamed from: c */
            private final String f23173c;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23171a = this;
                this.f23172b = str;
                this.f23173c = d;
            }

            @Override // com.google.android.gms.tasks.AbstractC3818c
            /* renamed from: a */
            public final Object mo13921a(AbstractC3826k kVar) {
                return this.f23171a.m14061a(this.f23172b, this.f23173c, kVar);
            }
        });
    }

    @WorkerThread
    /* renamed from: f */
    public void m14045f() throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            m14067a(this.f23121g.mo13979a(m14033r()));
            m14040k();
            return;
        }
        throw new IOException("MAIN_THREAD");
    }

    @Nullable
    @Deprecated
    /* renamed from: g */
    public String m14044g() {
        C4092ab h = m14043h();
        if (this.f23121g.mo13971c() || m14065a(h)) {
            m14034q();
        }
        return C4092ab.m14019a(h);
    }

    @WorkerThread
    /* renamed from: a */
    public String m14062a(String str, String str2) throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return ((AbstractC4088a) m14067a(m14050c(str, str2))).mo13988b();
        }
        throw new IOException("MAIN_THREAD");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: h */
    public final C4092ab m14043h() {
        return m14047d(C4133q.m13932a(this.f23119e), "*");
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: d */
    private static C4092ab m14047d(String str, String str2) {
        return f23116b.m13909a("", str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public final String m14042i() throws IOException {
        return m14062a(C4133q.m13932a(this.f23119e), "*");
    }

    /* renamed from: a */
    private final <T> T m14067a(AbstractC3826k<T> kVar) throws IOException {
        try {
            return (T) C3830n.m15559a(kVar, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    m14040k();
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
    public void m14055b(String str, String str2) throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            String d = m14048d(str2);
            m14067a(this.f23121g.mo13972b(m14033r(), C4092ab.m14019a(m14047d(str, d)), str, d));
            f23116b.m13905b("", str, d);
            return;
        }
        throw new IOException("MAIN_THREAD");
    }

    /* renamed from: a */
    public final synchronized AbstractC3826k<Void> m14063a(String str) {
        AbstractC3826k<Void> a;
        a = this.f23123i.m14012a(str);
        m14034q();
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m14056b(String str) throws IOException {
        C4092ab h = m14043h();
        if (!m14065a(h)) {
            m14067a(this.f23121g.mo13977a(m14033r(), h.f23138a, str));
            return;
        }
        throw new IOException("token not available");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m14051c(String str) throws IOException {
        C4092ab h = m14043h();
        if (!m14065a(h)) {
            m14067a(this.f23121g.mo13973b(m14033r(), h.f23138a, str));
            return;
        }
        throw new IOException("token not available");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static boolean m14041j() {
        if (!Log.isLoggable("FirebaseInstanceId", 3)) {
            return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseInstanceId", 3);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public final synchronized void m14040k() {
        f23116b.m13907b();
        if (this.f23125k.m14032a()) {
            m14034q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public final boolean m14039l() {
        return this.f23121g.mo13975b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public final void m14038m() {
        f23116b.m13903c("");
        m14034q();
    }

    @VisibleForTesting
    /* renamed from: n */
    public final boolean m14037n() {
        return this.f23125k.m14032a();
    }

    @VisibleForTesting
    /* renamed from: b */
    public final void m14053b(boolean z) {
        this.f23125k.m14031a(z);
    }

    /* renamed from: d */
    private static String m14048d(String str) {
        return (str.isEmpty() || str.equalsIgnoreCase("fcm") || str.equalsIgnoreCase("gcm")) ? "*" : str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m14065a(@Nullable C4092ab abVar) {
        return abVar == null || abVar.m14016b(this.f23120f.m13929b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public final boolean m14036o() {
        return this.f23121g.mo13971c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ AbstractC3826k m14061a(final String str, final String str2, AbstractC3826k kVar) throws Exception {
        final String r = m14033r();
        C4092ab d = m14047d(str, str2);
        if (!this.f23121g.mo13971c() && !m14065a(d)) {
            return C3830n.m15556a(new C4115ay(r, d.f23138a));
        }
        final String a = C4092ab.m14019a(d);
        return this.f23122h.m13923a(str, str2, new AbstractC4137u(this, r, a, str, str2) { // from class: com.google.firebase.iid.ao

            /* renamed from: a */
            private final FirebaseInstanceId f23166a;

            /* renamed from: b */
            private final String f23167b;

            /* renamed from: c */
            private final String f23168c;

            /* renamed from: d */
            private final String f23169d;

            /* renamed from: e */
            private final String f23170e;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23166a = this;
                this.f23167b = r;
                this.f23168c = a;
                this.f23169d = str;
                this.f23170e = str2;
            }

            @Override // com.google.firebase.iid.AbstractC4137u
            /* renamed from: a */
            public final AbstractC3826k mo13922a() {
                return this.f23166a.m14060a(this.f23167b, this.f23168c, this.f23169d, this.f23170e);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ AbstractC3826k m14060a(final String str, String str2, final String str3, final String str4) {
        return this.f23121g.mo13976a(str, str2, str3, str4).mo15574a(this.f23118d, new AbstractC3825j(this, str3, str4, str) { // from class: com.google.firebase.iid.aq

            /* renamed from: a */
            private final FirebaseInstanceId f23174a;

            /* renamed from: b */
            private final String f23175b;

            /* renamed from: c */
            private final String f23176c;

            /* renamed from: d */
            private final String f23177d;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23174a = this;
                this.f23175b = str3;
                this.f23176c = str4;
                this.f23177d = str;
            }

            @Override // com.google.android.gms.tasks.AbstractC3825j
            /* renamed from: a */
            public final AbstractC3826k mo13998a(Object obj) {
                return this.f23174a.m14054b(this.f23175b, this.f23176c, this.f23177d, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final /* synthetic */ AbstractC3826k m14054b(String str, String str2, String str3, String str4) throws Exception {
        f23116b.m13908a("", str, str2, str4, this.f23120f.m13929b());
        return C3830n.m15556a(new C4115ay(str3, str4));
    }
}
