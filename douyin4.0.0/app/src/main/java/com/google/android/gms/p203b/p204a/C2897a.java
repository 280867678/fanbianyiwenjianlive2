package com.google.android.gms.p203b.p204a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.alipay.sdk.util.C1705g;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.C3140g;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.ServiceConnectionC3109b;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.stats.C3296a;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.p216a.AbstractBinderC3391f;
import com.google.android.gms.internal.p216a.AbstractC3390e;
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
public class C2897a {
    @Nullable
    @GuardedBy("this")

    /* renamed from: a */
    private ServiceConnectionC3109b f20769a;
    @Nullable
    @GuardedBy("this")

    /* renamed from: b */
    private AbstractC3390e f20770b;
    @GuardedBy("this")

    /* renamed from: c */
    private boolean f20771c;

    /* renamed from: d */
    private final Object f20772d;
    @Nullable
    @GuardedBy("mAutoDisconnectTaskLock")

    /* renamed from: e */
    private C2899b f20773e;
    @GuardedBy("this")

    /* renamed from: f */
    private final Context f20774f;

    /* renamed from: g */
    private final boolean f20775g;

    /* renamed from: h */
    private final long f20776h;

    @KeepForSdkWithMembers
    /* renamed from: com.google.android.gms.b.a.a$a */
    /* loaded from: classes.dex */
    public static final class C2898a {

        /* renamed from: a */
        private final String f20777a;

        /* renamed from: b */
        private final boolean f20778b;

        public C2898a(String str, boolean z) {
            this.f20777a = str;
            this.f20778b = z;
        }

        /* renamed from: a */
        public final String m22493a() {
            return this.f20777a;
        }

        /* renamed from: b */
        public final boolean m22492b() {
            return this.f20778b;
        }

        public final String toString() {
            String str = this.f20777a;
            boolean z = this.f20778b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append(C1705g.f11538d);
            sb.append(z);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: com.google.android.gms.b.a.a$b */
    /* loaded from: classes.dex */
    public static class C2899b extends Thread {

        /* renamed from: a */
        CountDownLatch f20779a = new CountDownLatch(1);

        /* renamed from: b */
        boolean f20780b = false;

        /* renamed from: c */
        private WeakReference<C2897a> f20781c;

        /* renamed from: d */
        private long f20782d;

        public C2899b(C2897a aVar, long j) {
            this.f20781c = new WeakReference<>(aVar);
            this.f20782d = j;
            start();
        }

        /* renamed from: a */
        private final void m22491a() {
            C2897a aVar = this.f20781c.get();
            if (aVar != null) {
                aVar.m22496c();
                this.f20780b = true;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                if (!this.f20779a.await(this.f20782d, TimeUnit.MILLISECONDS)) {
                    m22491a();
                }
            } catch (InterruptedException unused) {
                m22491a();
            }
        }
    }

    @KeepForSdk
    public C2897a(Context context) {
        this(context, 30000L, false, false);
    }

    @VisibleForTesting
    private C2897a(Context context, long j, boolean z, boolean z2) {
        Context applicationContext;
        this.f20772d = new Object();
        C3156aa.m21635a(context);
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f20774f = context;
        this.f20771c = false;
        this.f20776h = j;
        this.f20775g = z2;
    }

    @KeepForSdk
    /* renamed from: a */
    public static C2898a m22504a(Context context) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        C2901c cVar = new C2901c(context);
        boolean a = cVar.m22488a("gads:ad_id_app_context:enabled", false);
        float a2 = cVar.m22490a("gads:ad_id_app_context:ping_ratio", 0.0f);
        String a3 = cVar.m22489a("gads:ad_id_use_shared_preference:experiment_id", "");
        C2897a aVar = new C2897a(context, -1L, a, cVar.m22488a("gads:ad_id_use_persistent_service:enabled", false));
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            aVar.m22497b(false);
            C2898a b = aVar.m22499b();
            aVar.m22501a(b, a, a2, SystemClock.elapsedRealtime() - elapsedRealtime, a3, null);
            return b;
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: a */
    private static ServiceConnectionC3109b m22502a(Context context, boolean z) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            int b = C3135e.m21778b().mo21775b(context, C3140g.f21362e);
            if (b == 0 || b == 2) {
                String str = z ? "com.google.android.gms.ads.identifier.service.PERSISTENT_START" : "com.google.android.gms.ads.identifier.service.START";
                ServiceConnectionC3109b bVar = new ServiceConnectionC3109b();
                Intent intent = new Intent(str);
                intent.setPackage("com.google.android.gms");
                try {
                    if (C3296a.m21121a().m21120a(context, intent, bVar, 1)) {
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
    private static AbstractC3390e m22503a(Context context, ServiceConnectionC3109b bVar) throws IOException {
        try {
            return AbstractBinderC3391f.m20855a(bVar.m21897a(WorkRequest.f10064e, TimeUnit.MILLISECONDS));
        } catch (InterruptedException unused) {
            throw new IOException("Interrupted exception");
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m22500a(boolean z) {
    }

    @VisibleForTesting
    /* renamed from: a */
    private final boolean m22501a(C2898a aVar, boolean z, float f, long j, String str, Throwable th) {
        if (Math.random() > f) {
            return false;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("app_context", z ? "1" : "0");
        if (aVar != null) {
            hashMap.put("limit_ad_tracking", aVar.m22492b() ? "1" : "0");
        }
        if (!(aVar == null || aVar.m22493a() == null)) {
            hashMap.put("ad_id_size", Integer.toString(aVar.m22493a().length()));
        }
        if (th != null) {
            hashMap.put(IjkMediaPlayer.AbstractC7649e.f37799n, th.getClass().getName());
        }
        if (str != null && !str.isEmpty()) {
            hashMap.put("experiment_id", str);
        }
        hashMap.put(Progress.TAG, "AdvertisingIdClient");
        hashMap.put("time_spent", Long.toString(j));
        new C2900b(this, hashMap).start();
        return true;
    }

    @VisibleForTesting
    /* renamed from: b */
    private final void m22497b(boolean z) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        C3156aa.m21624c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f20771c) {
                m22496c();
            }
            this.f20769a = m22502a(this.f20774f, this.f20775g);
            this.f20770b = m22503a(this.f20774f, this.f20769a);
            this.f20771c = true;
            if (z) {
                m22495d();
            }
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public static boolean m22498b(Context context) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        C2901c cVar = new C2901c(context);
        C2897a aVar = new C2897a(context, -1L, cVar.m22488a("gads:ad_id_app_context:enabled", false), cVar.m22488a("com.google.android.gms.ads.identifier.service.PERSISTENT_START", false));
        try {
            aVar.m22497b(false);
            return aVar.m22494e();
        } finally {
            aVar.m22496c();
        }
    }

    /* renamed from: d */
    private final void m22495d() {
        synchronized (this.f20772d) {
            if (this.f20773e != null) {
                this.f20773e.f20779a.countDown();
                try {
                    this.f20773e.join();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f20776h > 0) {
                this.f20773e = new C2899b(this, this.f20776h);
            }
        }
    }

    /* renamed from: e */
    private final boolean m22494e() throws IOException {
        boolean b;
        C3156aa.m21624c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (!this.f20771c) {
                synchronized (this.f20772d) {
                    if (this.f20773e == null || !this.f20773e.f20780b) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    m22497b(false);
                    if (!this.f20771c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                }
            }
            C3156aa.m21635a(this.f20769a);
            C3156aa.m21635a(this.f20770b);
            try {
                b = this.f20770b.mo20852b();
            } catch (RemoteException e2) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                throw new IOException("Remote exception");
            }
        }
        m22495d();
        return b;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m22505a() throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        m22497b(true);
    }

    @KeepForSdk
    /* renamed from: b */
    public C2898a m22499b() throws IOException {
        C2898a aVar;
        C3156aa.m21624c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (!this.f20771c) {
                synchronized (this.f20772d) {
                    if (this.f20773e == null || !this.f20773e.f20780b) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    m22497b(false);
                    if (!this.f20771c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                }
            }
            C3156aa.m21635a(this.f20769a);
            C3156aa.m21635a(this.f20770b);
            try {
                aVar = new C2898a(this.f20770b.mo20854a(), this.f20770b.mo20853a(true));
            } catch (RemoteException e2) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                throw new IOException("Remote exception");
            }
        }
        m22495d();
        return aVar;
    }

    /* renamed from: c */
    public final void m22496c() {
        C3156aa.m21624c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f20774f != null && this.f20769a != null) {
                if (this.f20771c) {
                    C3296a.m21121a().m21119a(this.f20774f, this.f20769a);
                }
                this.f20771c = false;
                this.f20770b = null;
                this.f20769a = null;
            }
        }
    }

    protected void finalize() throws Throwable {
        m22496c();
        super.finalize();
    }
}
