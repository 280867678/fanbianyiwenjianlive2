package tencent.p740x3;

import android.content.SharedPreferences;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import tencent.p676v1.C5708a;
import tencent.p740x3.C6506n2;

/* renamed from: tencent.x3.f */
/* loaded from: classes.dex */
public final class C6402f extends C6543p2 {

    /* renamed from: k */
    public AtomicBoolean f24226k = new AtomicBoolean(false);

    /* renamed from: i */
    public String f24224i = "";

    /* renamed from: j */
    public boolean f24225j = false;

    public C6402f() {
        super("AdvertisingIdProvider", C6506n2.m1565a(C6506n2.EnumC6508b.PROVIDER));
    }

    /* renamed from: a */
    public final void m1607a() {
        AdvertisingIdClient.Info info = null;
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(C6431h0.f24264a);
            info = new AdvertisingIdClient.Info(advertisingIdInfo.getId(), advertisingIdInfo.isLimitAdTrackingEnabled());
        } catch (Exception e) {
            C6483l1.m1574a(5, "AdvertisingIdProvider", "GOOGLE PLAY SERVICES ERROR: " + e.getMessage());
            C6483l1.m1574a(5, "AdvertisingIdProvider", "There is a problem with the Google Play Services library, which is required for Android Advertising ID support. The Google Play Services library is recommended to be integrated in any app shipping in the Play Store that uses analytics or advertising.");
        } catch (NoClassDefFoundError unused) {
            C6483l1.m1574a(5, "AdvertisingIdProvider", "There is a problem with the Google Play Services library, which is required for Android Advertising ID support. The Google Play Services library is recommended to be integrated in any app shipping in the Play Store that uses analytics or advertising.");
        }
        if (info != null) {
            this.f24224i = info.getId();
            this.f24225j = !info.isLimitAdTrackingEnabled();
            this.f24226k.set(true);
            C5708a.m2883m("advertising_id", info.getId());
            boolean isLimitAdTrackingEnabled = info.isLimitAdTrackingEnabled();
            SharedPreferences.Editor edit = C6431h0.f24264a.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
            edit.putBoolean(String.format(Locale.US, "com.flurry.sdk.%s", "ad_tracking_enabled"), isLimitAdTrackingEnabled);
            edit.apply();
        }
    }
}
