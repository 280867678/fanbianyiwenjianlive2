package com.google.android.gms.p183b.p184a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.alipay.sdk.util.C1493g;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.C2777g;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.ServiceConnectionC2746b;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.stats.C2933a;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.p196a.AbstractBinderC3028f;
import com.google.android.gms.internal.p196a.AbstractC3027e;
import com.lzy.okgo.model.Progress;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@KeepForSdk
@ParametersAreNonnullByDefault
/* renamed from: com.google.android.gms.b.a.a */
/* loaded from: classes.dex */
public class C2534a {
    @Nullable
    @GuardedBy("this")

    /* renamed from: a */
    private ServiceConnectionC2746b f18743a;
    @Nullable
    @GuardedBy("this")

    /* renamed from: b */
    private AbstractC3027e f18744b;
    @GuardedBy("this")

    /* renamed from: c */
    private boolean f18745c;

    /* renamed from: d */
    private final Object f18746d;
    @Nullable
    @GuardedBy("mAutoDisconnectTaskLock")

    /* renamed from: e */
    private C2536b f18747e;
    @GuardedBy("this")

    /* renamed from: f */
    private final Context f18748f;

    /* renamed from: g */
    private final boolean f18749g;

    /* renamed from: h */
    private final long f18750h;

    @KeepForSdkWithMembers
    /* renamed from: com.google.android.gms.b.a.a$a */
    /* loaded from: classes.dex */
    public static final class C2535a {

        /* renamed from: a */
        private final String f18751a;

        /* renamed from: b */
        private final boolean f18752b;

        public C2535a(String str, boolean z) {
            this.f18751a = str;
            this.f18752b = z;
        }

        /* renamed from: a */
        public final String m19908a() {
            return this.f18751a;
        }

        /* renamed from: b */
        public final boolean m19907b() {
            return this.f18752b;
        }

        public final String toString() {
            String str = this.f18751a;
            boolean z = this.f18752b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append(C1493g.f10008d);
            sb.append(z);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: com.google.android.gms.b.a.a$b */
    /* loaded from: classes.dex */
    public static class C2536b extends Thread {

        /* renamed from: a */
        CountDownLatch f18753a = new CountDownLatch(1);

        /* renamed from: b */
        boolean f18754b = false;

        /* renamed from: c */
        private WeakReference<C2534a> f18755c;

        /* renamed from: d */
        private long f18756d;

        public C2536b(C2534a aVar, long j) {
            this.f18755c = new WeakReference<>(aVar);
            this.f18756d = j;
            start();
        }

        /* renamed from: a */
        private final void m19906a() {
            C2534a aVar = this.f18755c.get();
            if (aVar != null) {
                aVar.m19911c();
                this.f18754b = true;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                if (!this.f18753a.await(this.f18756d, TimeUnit.MILLISECONDS)) {
                    m19906a();
                }
            } catch (InterruptedException unused) {
                m19906a();
            }
        }
    }

    @KeepForSdk
    public C2534a(Context context) {
        this(context, 30000L, false, false);
    }

    @VisibleForTesting
    private C2534a(Context context, long j, boolean z, boolean z2) {
        Context applicationContext;
        this.f18746d = new Object();
        C2793aa.m19050a(context);
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f18748f = context;
        this.f18745c = false;
        this.f18750h = j;
        this.f18749g = z2;
    }

    @KeepForSdk
    /* renamed from: a */
    public static C2535a m19919a(Context context) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        C2538c cVar = new C2538c(context);
        boolean a = cVar.m19903a("gads:ad_id_app_context:enabled", false);
        float a2 = cVar.m19905a("gads:ad_id_app_context:ping_ratio", 0.0f);
        String a3 = cVar.m19904a("gads:ad_id_use_shared_preference:experiment_id", "");
        C2534a aVar = new C2534a(context, -1L, a, cVar.m19903a("gads:ad_id_use_persistent_service:enabled", false));
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            aVar.m19912b(false);
            C2535a b = aVar.m19914b();
            aVar.m19916a(b, a, a2, SystemClock.elapsedRealtime() - elapsedRealtime, a3, null);
            return b;
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: a */
    private static ServiceConnectionC2746b m19917a(Context context, boolean z) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            int b = C2772e.m19193b().mo19190b(context, C2777g.f19336e);
            if (b == 0 || b == 2) {
                String str = z ? "com.google.android.gms.ads.identifier.service.PERSISTENT_START" : "com.google.android.gms.ads.identifier.service.START";
                ServiceConnectionC2746b bVar = new ServiceConnectionC2746b();
                Intent intent = new Intent(str);
                intent.setPackage("com.google.android.gms");
                try {
                    if (C2933a.m18536a().m18535a(context, intent, bVar, 1)) {
                        return bVar;
                    }
                    throw new IOException("Connection failure");
                } catch (Throwable th) {
                    throw new IOException(th);
                }
            } else {
                throw new IOException("Google Play services not available");
            }
        } catch (PackageManager.NameNotFoundException unused) {
            throw new GooglePlayServicesNotAvailableException(9);
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private static AbstractC3027e m19918a(Context context, ServiceConnectionC2746b bVar) throws IOException {
        try {
            return AbstractBinderC3028f.m18270a(bVar.m19312a(WorkRequest.f8541e, TimeUnit.MILLISECONDS));
        } catch (InterruptedException unused) {
            throw new IOException("Interrupted exception");
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m19915a(boolean z) {
    }

    @VisibleForTesting
    /* renamed from: a */
    private final boolean m19916a(C2535a aVar, boolean z, float f, long j, String str, Throwable th) {
        if (Math.random() > f) {
            return false;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("app_context", z ? "1" : "0");
        if (aVar != null) {
            hashMap.put("limit_ad_tracking", aVar.m19907b() ? "1" : "0");
        }
        if (!(aVar == null || aVar.m19908a() == null)) {
            hashMap.put("ad_id_size", Integer.toString(aVar.m19908a().length()));
        }
        if (th != null) {
            hashMap.put(IjkMediaPlayer.AbstractC6581e.f34281n, th.getClass().getName());
        }
        if (str != null && !str.isEmpty()) {
            hashMap.put("experiment_id", str);
        }
        hashMap.put(Progress.TAG, "AdvertisingIdClient");
        hashMap.put("time_spent", Long.toString(j));
        new C2537b(this, hashMap).start();
        return true;
    }

    @VisibleForTesting
    /* renamed from: b */
    private final void m19912b(boolean z) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        C2793aa.m19039c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f18745c) {
                m19911c();
            }
            this.f18743a = m19917a(this.f18748f, this.f18749g);
            this.f18744b = m19918a(this.f18748f, this.f18743a);
            this.f18745c = true;
            if (z) {
                m19910d();
            }
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public static boolean m19913b(Context context) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        C2538c cVar = new C2538c(context);
        C2534a aVar = new C2534a(context, -1L, cVar.m19903a("gads:ad_id_app_context:enabled", false), cVar.m19903a("com.google.android.gms.ads.identifier.service.PERSISTENT_START", false));
        try {
            aVar.m19912b(false);
            return aVar.m19909e();
        } finally {
            aVar.m19911c();
        }
    }

    /* renamed from: d */
    private final void m19910d() {
        synchronized (this.f18746d) {
            if (this.f18747e != null) {
                this.f18747e.f18753a.countDown();
                try {
                    this.f18747e.join();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f18750h > 0) {
                this.f18747e = new C2536b(this, this.f18750h);
            }
        }
    }

    /* renamed from: e */
    private final boolean m19909e() throws IOException {
        boolean b;
        C2793aa.m19039c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (!this.f18745c) {
                synchronized (this.f18746d) {
                    if (this.f18747e == null || !this.f18747e.f18754b) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    m19912b(false);
                    if (!this.f18745c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                }
            }
            C2793aa.m19050a(this.f18743a);
            C2793aa.m19050a(this.f18744b);
            try {
                b = this.f18744b.mo18267b();
            } catch (RemoteException e2) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                throw new IOException("Remote exception");
            }
        }
        m19910d();
        return b;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19920a() throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        m19912b(true);
    }

    @KeepForSdk
    /* renamed from: b */
    public C2535a m19914b() throws IOException {
        C2535a aVar;
        C2793aa.m19039c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (!this.f18745c) {
                synchronized (this.f18746d) {
                    if (this.f18747e == null || !this.f18747e.f18754b) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    m19912b(false);
                    if (!this.f18745c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                }
            }
            C2793aa.m19050a(this.f18743a);
            C2793aa.m19050a(this.f18744b);
            try {
                aVar = new C2535a(this.f18744b.mo18269a(), this.f18744b.mo18268a(true));
            } catch (RemoteException e2) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                throw new IOException("Remote exception");
            }
        }
        m19910d();
        return aVar;
    }

    /* renamed from: c */
    public final void m19911c() {
        C2793aa.m19039c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f18748f != null && this.f18743a != null) {
                if (this.f18745c) {
                    C2933a.m18536a().m18534a(this.f18748f, this.f18743a);
                }
                this.f18745c = false;
                this.f18744b = null;
                this.f18743a = null;
            }
        }
    }

    protected void finalize() throws Throwable {
        m19911c();
        super.finalize();
    }
}
