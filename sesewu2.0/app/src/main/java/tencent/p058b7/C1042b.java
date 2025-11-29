package tencent.p058b7;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* renamed from: tencent.b7.b */
/* loaded from: classes.dex */
public final class C1042b extends Thread {

    /* renamed from: a */
    public final WeakReference<AdvertisingIdClient> f5941a;

    /* renamed from: b */
    public final long f5942b;

    /* renamed from: c */
    public final CountDownLatch f5943c = new CountDownLatch(1);

    /* renamed from: d */
    public boolean f5944d = false;

    public C1042b(AdvertisingIdClient advertisingIdClient, long j) {
        this.f5941a = new WeakReference<>(advertisingIdClient);
        this.f5942b = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AdvertisingIdClient advertisingIdClient;
        try {
            if (!this.f5943c.await(this.f5942b, TimeUnit.MILLISECONDS) && (advertisingIdClient = this.f5941a.get()) != null) {
                advertisingIdClient.zza();
                this.f5944d = true;
            }
        } catch (InterruptedException unused) {
            AdvertisingIdClient advertisingIdClient2 = this.f5941a.get();
            if (advertisingIdClient2 != null) {
                advertisingIdClient2.zza();
                this.f5944d = true;
            }
        }
    }
}
