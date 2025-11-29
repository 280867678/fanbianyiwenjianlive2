package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.BlockingServiceConnection;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads_identifier.zze;
import com.google.android.gms.internal.ads_identifier.zzf;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@KeepForSdk
/* loaded from: classes.dex */
public class AdvertisingIdClient {
    @Nullable

    /* renamed from: a */
    public BlockingServiceConnection f19855a;
    @Nullable

    /* renamed from: b */
    public zze f19856b;

    /* renamed from: c */
    public boolean f19857c;

    /* renamed from: d */
    public final Object f19858d = new Object();
    @Nullable

    /* renamed from: e */
    public zza f19859e;

    /* renamed from: f */
    public final Context f19860f;

    /* renamed from: g */
    public final boolean f19861g;

    /* renamed from: h */
    public final long f19862h;

    @KeepForSdkWithMembers
    /* loaded from: classes.dex */
    public static final class Info {

        /* renamed from: a */
        public final String f19863a;

        /* renamed from: b */
        public final boolean f19864b;

        public Info(String str, boolean z) {
            this.f19863a = str;
            this.f19864b = z;
        }

        /* renamed from: a */
        public final String m24999a() {
            return this.f19863a;
        }

        /* renamed from: b */
        public final boolean m24998b() {
            return this.f19864b;
        }

        public final String toString() {
            String str = this.f19863a;
            boolean z = this.f19864b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class zza extends Thread {

        /* renamed from: a */
        public WeakReference<AdvertisingIdClient> f19865a;

        /* renamed from: b */
        public long f19866b;

        /* renamed from: c */
        public CountDownLatch f19867c = new CountDownLatch(1);

        /* renamed from: d */
        public boolean f19868d = false;

        public zza(AdvertisingIdClient advertisingIdClient, long j) {
            this.f19865a = new WeakReference<>(advertisingIdClient);
            this.f19866b = j;
            start();
        }

        /* renamed from: a */
        public final void m24997a() {
            AdvertisingIdClient advertisingIdClient = this.f19865a.get();
            if (advertisingIdClient != null) {
                advertisingIdClient.m25008a();
                this.f19868d = true;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                if (!this.f19867c.await(this.f19866b, TimeUnit.MILLISECONDS)) {
                    m24997a();
                }
            } catch (InterruptedException unused) {
                m24997a();
            }
        }
    }

    @VisibleForTesting
    public AdvertisingIdClient(Context context, long j, boolean z, boolean z2) {
        Context applicationContext;
        Preconditions.m24858a(context);
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f19860f = context;
        this.f19857c = false;
        this.f19862h = j;
        this.f19861g = z2;
    }

    @KeepForSdk
    /* renamed from: a */
    public static Info m25007a(Context context) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        zzb zzbVar = new zzb(context);
        boolean a = zzbVar.m24994a("gads:ad_id_app_context:enabled", false);
        float a2 = zzbVar.m24996a("gads:ad_id_app_context:ping_ratio", 0.0f);
        String a3 = zzbVar.m24995a("gads:ad_id_use_shared_preference:experiment_id", "");
        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(context, -1L, a, zzbVar.m24994a("gads:ad_id_use_persistent_service:enabled", false));
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            advertisingIdClient.m25001b(false);
            Info b = advertisingIdClient.m25002b();
            advertisingIdClient.m25004a(b, a, a2, SystemClock.elapsedRealtime() - elapsedRealtime, a3, null);
            return b;
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: a */
    public static BlockingServiceConnection m25005a(Context context, boolean z) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            int a = GoogleApiAvailabilityLight.m24985a().m24983a(context, GooglePlayServicesUtilLight.f19885a);
            if (a == 0 || a == 2) {
                String str = z ? "com.google.android.gms.ads.identifier.service.PERSISTENT_START" : "com.google.android.gms.ads.identifier.service.START";
                BlockingServiceConnection blockingServiceConnection = new BlockingServiceConnection();
                Intent intent = new Intent(str);
                intent.setPackage("com.google.android.gms");
                try {
                    if (ConnectionTracker.m24775a().m24774a(context, intent, blockingServiceConnection, 1)) {
                        return blockingServiceConnection;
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
    public static zze m25006a(Context context, BlockingServiceConnection blockingServiceConnection) throws IOException {
        try {
            return zzf.m24640a(blockingServiceConnection.m24993a(10000L, TimeUnit.MILLISECONDS));
        } catch (InterruptedException unused) {
            throw new IOException("Interrupted exception");
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m25003a(boolean z) {
    }

    /* renamed from: a */
    public final void m25008a() {
        Preconditions.m24848c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f19860f != null && this.f19855a != null) {
                if (this.f19857c) {
                    ConnectionTracker.m24775a().m24773a(this.f19860f, this.f19855a);
                }
                this.f19857c = false;
                this.f19856b = null;
                this.f19855a = null;
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public final boolean m25004a(Info info, boolean z, float f, long j, String str, Throwable th) {
        if (Math.random() > f) {
            return false;
        }
        HashMap hashMap = new HashMap();
        String str2 = "1";
        hashMap.put("app_context", z ? str2 : "0");
        if (info != null) {
            if (!info.m24998b()) {
                str2 = "0";
            }
            hashMap.put("limit_ad_tracking", str2);
        }
        if (!(info == null || info.m24999a() == null)) {
            hashMap.put("ad_id_size", Integer.toString(info.m24999a().length()));
        }
        if (th != null) {
            hashMap.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, th.getClass().getName());
        }
        if (str != null && !str.isEmpty()) {
            hashMap.put("experiment_id", str);
        }
        hashMap.put("tag", "AdvertisingIdClient");
        hashMap.put("time_spent", Long.toString(j));
        new com.google.android.gms.ads.identifier.zza(this, hashMap).start();
        return true;
    }

    @KeepForSdk
    /* renamed from: b */
    public Info m25002b() throws IOException {
        Info info;
        Preconditions.m24848c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (!this.f19857c) {
                synchronized (this.f19858d) {
                    if (this.f19859e == null || !this.f19859e.f19868d) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    m25001b(false);
                    if (!this.f19857c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                }
            }
            Preconditions.m24858a(this.f19855a);
            Preconditions.m24858a(this.f19856b);
            try {
                info = new Info(this.f19856b.getId(), this.f19856b.mo24639c(true));
            } catch (RemoteException e2) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                throw new IOException("Remote exception");
            }
        }
        m25000c();
        return info;
    }

    @VisibleForTesting
    /* renamed from: b */
    public final void m25001b(boolean z) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        Preconditions.m24848c("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f19857c) {
                m25008a();
            }
            this.f19855a = m25005a(this.f19860f, this.f19861g);
            this.f19856b = m25006a(this.f19860f, this.f19855a);
            this.f19857c = true;
            if (z) {
                m25000c();
            }
        }
    }

    /* renamed from: c */
    public final void m25000c() {
        synchronized (this.f19858d) {
            if (this.f19859e != null) {
                this.f19859e.f19867c.countDown();
                try {
                    this.f19859e.join();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f19862h > 0) {
                this.f19859e = new zza(this, this.f19862h);
            }
        }
    }

    public void finalize() throws Throwable {
        m25008a();
        super.finalize();
    }
}
