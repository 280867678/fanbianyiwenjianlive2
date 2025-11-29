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
import com.google.android.gms.tasks.c;
import com.google.android.gms.tasks.j;
import com.google.android.gms.tasks.k;
import com.google.android.gms.tasks.n;
import com.google.firebase.d;
import com.google.firebase.i.a;
import com.google.firebase.i.b;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.o.g;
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
    private static final long i = TimeUnit.HOURS.toSeconds(8);
    private static z j;
    @VisibleForTesting
    @GuardedBy("FirebaseInstanceId.class")
    private static ScheduledExecutorService k;

    /* renamed from: a  reason: collision with root package name */
    private final Executor f7088a;

    /* renamed from: b  reason: collision with root package name */
    private final d f7089b;

    /* renamed from: c  reason: collision with root package name */
    private final r f7090c;

    /* renamed from: d  reason: collision with root package name */
    private b f7091d;
    private final u e;
    private final d0 f;
    @GuardedBy("this")
    private boolean g;
    private final a h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FirebaseInstanceId(d dVar, com.google.firebase.i.d dVar2, g gVar) {
        this(dVar, new r(dVar.b()), k0.b(), k0.b(), dVar2, gVar);
    }

    @Keep
    public static FirebaseInstanceId getInstance(@NonNull d dVar) {
        return (FirebaseInstanceId) dVar.a(FirebaseInstanceId.class);
    }

    public static FirebaseInstanceId n() {
        return getInstance(d.l());
    }

    private final synchronized void o() {
        if (!this.g) {
            a(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        c0 g = g();
        if (m() || a(g) || this.f.a()) {
            o();
        }
    }

    private static String q() {
        return r.a(j.b("").b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean r() {
        if (!Log.isLoggable("FirebaseInstanceId", 3)) {
            return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseInstanceId", 3);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void a(boolean z) {
        this.g = z;
    }

    public long b() {
        return j.b("").a();
    }

    @WorkerThread
    public String c() {
        p();
        return q();
    }

    @NonNull
    public k<com.google.firebase.iid.a> d() {
        return c(r.a(this.f7089b), "*");
    }

    @Nullable
    @Deprecated
    public String e() {
        c0 g = g();
        if (this.f7091d.b() || a(g)) {
            o();
        }
        return c0.a(g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final d f() {
        return this.f7089b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public final c0 g() {
        return d(r.a(this.f7089b), "*");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String h() throws IOException {
        return b(r.a(this.f7089b), "*");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void i() {
        j.b();
        if (this.h.a()) {
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean j() {
        return this.f7091d.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void k() {
        j.c("");
        o();
    }

    @VisibleForTesting
    public final boolean l() {
        return this.h.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean m() {
        return this.f7091d.b();
    }

    @Nullable
    @VisibleForTesting
    private static c0 d(String str, String str2) {
        return j.a("", str, str2);
    }

    @WorkerThread
    public String b(String str, String str2) throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return ((com.google.firebase.iid.a) a(c(str, str2))).b();
        }
        throw new IOException("MAIN_THREAD");
    }

    private final k<com.google.firebase.iid.a> c(final String str, String str2) {
        final String d2 = d(str2);
        return n.a((Object) null).b(this.f7088a, new c(this, str, d2) { // from class: com.google.firebase.iid.q0

            /* renamed from: a  reason: collision with root package name */
            private final FirebaseInstanceId f7132a;

            /* renamed from: b  reason: collision with root package name */
            private final String f7133b;

            /* renamed from: c  reason: collision with root package name */
            private final String f7134c;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7132a = this;
                this.f7133b = str;
                this.f7134c = d2;
            }

            @Override // com.google.android.gms.tasks.c
            public final Object a(k kVar) {
                return this.f7132a.a(this.f7133b, this.f7134c, kVar);
            }
        });
    }

    private static String d(String str) {
        return (str.isEmpty() || str.equalsIgnoreCase("fcm") || str.equalsIgnoreCase("gcm")) ? "*" : str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void a(long j2) {
        a(new b0(this, this.f7090c, this.f, Math.min(Math.max(30L, j2 << 1), i)), j2);
        this.g = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: b  reason: collision with root package name */
        private final com.google.firebase.i.d f7093b;
        @Nullable
        @GuardedBy("this")

        /* renamed from: c  reason: collision with root package name */
        private b<com.google.firebase.b> f7094c;

        /* renamed from: a  reason: collision with root package name */
        private final boolean f7092a = c();
        @Nullable
        @GuardedBy("this")

        /* renamed from: d  reason: collision with root package name */
        private Boolean f7095d = b();

        a(com.google.firebase.i.d dVar) {
            this.f7093b = dVar;
            if (this.f7095d == null && this.f7092a) {
                this.f7094c = new b(this) { // from class: com.google.firebase.iid.s0

                    /* renamed from: a  reason: collision with root package name */
                    private final FirebaseInstanceId.a f7144a;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7144a = this;
                    }

                    @Override // com.google.firebase.i.b
                    public final void a(a aVar) {
                        FirebaseInstanceId.a aVar2 = this.f7144a;
                        synchronized (aVar2) {
                            if (aVar2.a()) {
                                FirebaseInstanceId.this.p();
                            }
                        }
                    }
                };
                dVar.a(com.google.firebase.b.class, this.f7094c);
            }
        }

        @Nullable
        private final Boolean b() {
            ApplicationInfo applicationInfo;
            Context b2 = FirebaseInstanceId.this.f7089b.b();
            SharedPreferences sharedPreferences = b2.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = b2.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(b2.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        private final boolean c() {
            try {
                Class.forName("com.google.firebase.messaging.FirebaseMessaging");
                return true;
            } catch (ClassNotFoundException unused) {
                Context b2 = FirebaseInstanceId.this.f7089b.b();
                Intent intent = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent.setPackage(b2.getPackageName());
                ResolveInfo resolveService = b2.getPackageManager().resolveService(intent, 0);
                return (resolveService == null || resolveService.serviceInfo == null) ? false : true;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final synchronized boolean a() {
            if (this.f7095d == null) {
                return this.f7092a && FirebaseInstanceId.this.f7089b.f();
            }
            return this.f7095d.booleanValue();
        }

        final synchronized void a(boolean z) {
            if (this.f7094c != null) {
                this.f7093b.b(com.google.firebase.b.class, this.f7094c);
                this.f7094c = null;
            }
            SharedPreferences.Editor edit = FirebaseInstanceId.this.f7089b.b().getSharedPreferences("com.google.firebase.messaging", 0).edit();
            edit.putBoolean("auto_init", z);
            edit.apply();
            if (z) {
                FirebaseInstanceId.this.p();
            }
            this.f7095d = Boolean.valueOf(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(String str) throws IOException {
        c0 g = g();
        if (!a(g)) {
            a(this.f7091d.b(q(), g.f7105a, str));
            return;
        }
        throw new IOException("token not available");
    }

    private FirebaseInstanceId(d dVar, r rVar, Executor executor, Executor executor2, com.google.firebase.i.d dVar2, g gVar) {
        this.g = false;
        if (r.a(dVar) != null) {
            synchronized (FirebaseInstanceId.class) {
                if (j == null) {
                    j = new z(dVar.b());
                }
            }
            this.f7089b = dVar;
            this.f7090c = rVar;
            if (this.f7091d == null) {
                b bVar = (b) dVar.a(b.class);
                if (bVar == null || !bVar.c()) {
                    this.f7091d = new u0(dVar, rVar, executor, gVar);
                } else {
                    this.f7091d = bVar;
                }
            }
            this.f7091d = this.f7091d;
            this.f7088a = executor2;
            this.f = new d0(j);
            this.h = new a(dVar2);
            this.e = new u(executor);
            if (this.h.a()) {
                p();
                return;
            }
            return;
        }
        throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(String str) throws IOException {
        c0 g = g();
        if (!a(g)) {
            a(this.f7091d.a(q(), g.f7105a, str));
            return;
        }
        throw new IOException("token not available");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Runnable runnable, long j2) {
        synchronized (FirebaseInstanceId.class) {
            if (k == null) {
                k = new ScheduledThreadPoolExecutor(1, new com.google.android.gms.common.util.d0.b("FirebaseInstanceId"));
            }
            k.schedule(runnable, j2, TimeUnit.SECONDS);
        }
    }

    @VisibleForTesting
    public final void b(boolean z) {
        this.h.a(z);
    }

    @WorkerThread
    public void a() throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            a(this.f7091d.b(q()));
            i();
            return;
        }
        throw new IOException("MAIN_THREAD");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ k b(String str, String str2, String str3, String str4) throws Exception {
        j.a("", str, str2, str4, this.f7090c.b());
        return n.a(new z0(str3, str4));
    }

    private final <T> T a(k<T> kVar) throws IOException {
        try {
            return (T) n.a(kVar, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    i();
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
    public void a(String str, String str2) throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            String d2 = d(str2);
            a(this.f7091d.b(q(), c0.a(d(str, d2)), str, d2));
            j.b("", str, d2);
            return;
        }
        throw new IOException("MAIN_THREAD");
    }

    public final synchronized k<Void> a(String str) {
        k<Void> a2;
        a2 = this.f.a(str);
        o();
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a(@Nullable c0 c0Var) {
        return c0Var == null || c0Var.a(this.f7090c.b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ k a(final String str, final String str2, k kVar) throws Exception {
        final String q = q();
        c0 d2 = d(str, str2);
        if (!this.f7091d.b() && !a(d2)) {
            return n.a(new z0(q, d2.f7105a));
        }
        final String a2 = c0.a(d2);
        return this.e.a(str, str2, new v(this, q, a2, str, str2) { // from class: com.google.firebase.iid.p0

            /* renamed from: a  reason: collision with root package name */
            private final FirebaseInstanceId f7128a;

            /* renamed from: b  reason: collision with root package name */
            private final String f7129b;

            /* renamed from: c  reason: collision with root package name */
            private final String f7130c;

            /* renamed from: d  reason: collision with root package name */
            private final String f7131d;
            private final String e;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7128a = this;
                this.f7129b = q;
                this.f7130c = a2;
                this.f7131d = str;
                this.e = str2;
            }

            @Override // com.google.firebase.iid.v
            public final k t() {
                return this.f7128a.a(this.f7129b, this.f7130c, this.f7131d, this.e);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ k a(final String str, String str2, final String str3, final String str4) {
        return this.f7091d.a(str, str2, str3, str4).a(this.f7088a, new j(this, str3, str4, str) { // from class: com.google.firebase.iid.r0

            /* renamed from: a  reason: collision with root package name */
            private final FirebaseInstanceId f7139a;

            /* renamed from: b  reason: collision with root package name */
            private final String f7140b;

            /* renamed from: c  reason: collision with root package name */
            private final String f7141c;

            /* renamed from: d  reason: collision with root package name */
            private final String f7142d;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7139a = this;
                this.f7140b = str3;
                this.f7141c = str4;
                this.f7142d = str;
            }

            @Override // com.google.android.gms.tasks.j
            public final k a(Object obj) {
                return this.f7139a.b(this.f7140b, this.f7141c, this.f7142d, (String) obj);
            }
        });
    }
}
