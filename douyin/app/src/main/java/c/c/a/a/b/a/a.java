package c.c.a.a.b.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.work.s;
import c.c.a.a.d.a.e;
import c.c.a.a.d.a.f;
import com.alipay.sdk.util.g;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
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
/* loaded from: classes.dex */
public class a {
    @Nullable
    @GuardedBy("this")

    /* renamed from: a  reason: collision with root package name */
    private com.google.android.gms.common.b f2694a;
    @Nullable
    @GuardedBy("this")

    /* renamed from: b  reason: collision with root package name */
    private e f2695b;
    @GuardedBy("this")

    /* renamed from: c  reason: collision with root package name */
    private boolean f2696c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f2697d;
    @Nullable
    @GuardedBy("mAutoDisconnectTaskLock")
    private b e;
    @GuardedBy("this")
    private final Context f;
    private final boolean g;
    private final long h;

    @KeepForSdkWithMembers
    /* renamed from: c.c.a.a.b.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0094a {

        /* renamed from: a  reason: collision with root package name */
        private final String f2698a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f2699b;

        public C0094a(String str, boolean z) {
            this.f2698a = str;
            this.f2699b = z;
        }

        public final String a() {
            return this.f2698a;
        }

        public final boolean b() {
            return this.f2699b;
        }

        public final String toString() {
            String str = this.f2698a;
            boolean z = this.f2699b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append(g.f3195d);
            sb.append(z);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class b extends Thread {
        private WeakReference<a> o0;
        private long p0;
        CountDownLatch q0 = new CountDownLatch(1);
        boolean r0 = false;

        public b(a aVar, long j) {
            this.o0 = new WeakReference<>(aVar);
            this.p0 = j;
            start();
        }

        private final void a() {
            a aVar = this.o0.get();
            if (aVar != null) {
                aVar.a();
                this.r0 = true;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                if (!this.q0.await(this.p0, TimeUnit.MILLISECONDS)) {
                    a();
                }
            } catch (InterruptedException unused) {
                a();
            }
        }
    }

    @KeepForSdk
    public a(Context context) {
        this(context, 30000L, false, false);
    }

    @VisibleForTesting
    private a(Context context, long j, boolean z, boolean z2) {
        Context applicationContext;
        this.f2697d = new Object();
        a0.a(context);
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f = context;
        this.f2696c = false;
        this.h = j;
        this.g = z2;
    }

    @KeepForSdk
    public static C0094a a(Context context) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        c cVar = new c(context);
        boolean a2 = cVar.a("gads:ad_id_app_context:enabled", false);
        float a3 = cVar.a("gads:ad_id_app_context:ping_ratio", 0.0f);
        String a4 = cVar.a("gads:ad_id_use_shared_preference:experiment_id", "");
        a aVar = new a(context, -1L, a2, cVar.a("gads:ad_id_use_persistent_service:enabled", false));
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            aVar.b(false);
            C0094a b2 = aVar.b();
            aVar.a(b2, a2, a3, SystemClock.elapsedRealtime() - elapsedRealtime, a4, null);
            return b2;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @VisibleForTesting
    private static e a(Context context, com.google.android.gms.common.b bVar) throws IOException {
        try {
            return f.a(bVar.a(s.f, TimeUnit.MILLISECONDS));
        } catch (InterruptedException unused) {
            throw new IOException("Interrupted exception");
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    private static com.google.android.gms.common.b a(Context context, boolean z) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            int a2 = com.google.android.gms.common.e.a().a(context, com.google.android.gms.common.g.f5948a);
            if (a2 == 0 || a2 == 2) {
                String str = z ? "com.google.android.gms.ads.identifier.service.PERSISTENT_START" : "com.google.android.gms.ads.identifier.service.START";
                com.google.android.gms.common.b bVar = new com.google.android.gms.common.b();
                Intent intent = new Intent(str);
                intent.setPackage("com.google.android.gms");
                try {
                    if (com.google.android.gms.common.stats.a.a().a(context, intent, bVar, 1)) {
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

    @KeepForSdk
    public static void a(boolean z) {
    }

    @VisibleForTesting
    private final boolean a(C0094a aVar, boolean z, float f, long j, String str, Throwable th) {
        if (Math.random() > f) {
            return false;
        }
        HashMap hashMap = new HashMap();
        String str2 = "1";
        hashMap.put("app_context", z ? str2 : "0");
        if (aVar != null) {
            if (!aVar.b()) {
                str2 = "0";
            }
            hashMap.put("limit_ad_tracking", str2);
        }
        if (!(aVar == null || aVar.a() == null)) {
            hashMap.put("ad_id_size", Integer.toString(aVar.a().length()));
        }
        if (th != null) {
            hashMap.put(IjkMediaPlayer.f.m, th.getClass().getName());
        }
        if (str != null && !str.isEmpty()) {
            hashMap.put("experiment_id", str);
        }
        hashMap.put(Progress.TAG, "AdvertisingIdClient");
        hashMap.put("time_spent", Long.toString(j));
        new c.c.a.a.b.a.b(this, hashMap).start();
        return true;
    }

    @VisibleForTesting
    private final void b(boolean z) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        a0.c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f2696c) {
                a();
            }
            this.f2694a = a(this.f, this.g);
            this.f2695b = a(this.f, this.f2694a);
            this.f2696c = true;
            if (z) {
                d();
            }
        }
    }

    @KeepForSdk
    public static boolean b(Context context) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        c cVar = new c(context);
        a aVar = new a(context, -1L, cVar.a("gads:ad_id_app_context:enabled", false), cVar.a("com.google.android.gms.ads.identifier.service.PERSISTENT_START", false));
        try {
            aVar.b(false);
            return aVar.e();
        } finally {
            aVar.a();
        }
    }

    private final void d() {
        synchronized (this.f2697d) {
            if (this.e != null) {
                this.e.q0.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused) {
                }
            }
            if (this.h > 0) {
                this.e = new b(this, this.h);
            }
        }
    }

    private final boolean e() throws IOException {
        boolean c2;
        a0.c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (!this.f2696c) {
                synchronized (this.f2697d) {
                    if (this.e == null || !this.e.r0) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    b(false);
                    if (!this.f2696c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                }
            }
            a0.a(this.f2694a);
            a0.a(this.f2695b);
            try {
                c2 = this.f2695b.c();
            } catch (RemoteException e2) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                throw new IOException("Remote exception");
            }
        }
        d();
        return c2;
    }

    public final void a() {
        a0.c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f != null && this.f2694a != null) {
                if (this.f2696c) {
                    com.google.android.gms.common.stats.a.a().a(this.f, this.f2694a);
                }
                this.f2696c = false;
                this.f2695b = null;
                this.f2694a = null;
            }
        }
    }

    @KeepForSdk
    public C0094a b() throws IOException {
        C0094a aVar;
        a0.c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (!this.f2696c) {
                synchronized (this.f2697d) {
                    if (this.e == null || !this.e.r0) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    b(false);
                    if (!this.f2696c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                }
            }
            a0.a(this.f2694a);
            a0.a(this.f2695b);
            try {
                aVar = new C0094a(this.f2695b.a(), this.f2695b.b(true));
            } catch (RemoteException e2) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                throw new IOException("Remote exception");
            }
        }
        d();
        return aVar;
    }

    @KeepForSdk
    public void c() throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        b(true);
    }

    protected void finalize() throws Throwable {
        a();
        super.finalize();
    }
}
