package com.google.android.exoplayer2.util;

import android.content.SharedPreferences;
import com.google.android.exoplayer2.util.C1996wb;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.exoplayer2.util.t8 */
/* loaded from: classes6.dex */
public final class C1885t8 extends C2106zb {
    public AtomicBoolean OooOOO = new AtomicBoolean(false);
    public String OooOO0o = "";
    public boolean OooOOO0 = false;

    public C1885t8() {
        super("AdvertisingIdProvider", C1996wb.OooO00o(C1996wb.OooO0O0.PROVIDER));
    }

    public static AdvertisingIdClient.Info OooOOo0() {
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(C1742p9.OooO00o());
            return new AdvertisingIdClient.Info(advertisingIdInfo.getId(), advertisingIdInfo.isLimitAdTrackingEnabled());
        } catch (Exception e) {
            C1779qa.OooOOOO("AdvertisingIdProvider", "GOOGLE PLAY SERVICES ERROR: " + e.getMessage());
            C1779qa.OooOOOO("AdvertisingIdProvider", "There is a problem with the Google Play Services library, which is required for Android Advertising ID support. The Google Play Services library is recommended to be integrated in any app shipping in the Play Store that uses analytics or advertising.");
            return null;
        } catch (NoClassDefFoundError unused) {
            C1779qa.OooOOOO("AdvertisingIdProvider", "There is a problem with the Google Play Services library, which is required for Android Advertising ID support. The Google Play Services library is recommended to be integrated in any app shipping in the Play Store that uses analytics or advertising.");
            return null;
        }
    }

    /* renamed from: a */
    public final void m953a() {
        AdvertisingIdClient.Info OooOOo0 = OooOOo0();
        if (OooOOo0 != null) {
            this.OooOO0o = OooOOo0.getId();
            this.OooOOO0 = !OooOOo0.isLimitAdTrackingEnabled();
            this.OooOOO.set(true);
            if (OooOOo0 != null) {
                C1318dc.OooO0Oo("advertising_id", OooOOo0.getId());
                boolean isLimitAdTrackingEnabled = OooOOo0.isLimitAdTrackingEnabled();
                SharedPreferences.Editor edit = C1742p9.OooO00o().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
                edit.putBoolean(String.format(Locale.US, "com.flurry.sdk.%s", "ad_tracking_enabled"), isLimitAdTrackingEnabled);
                edit.apply();
            }
        }
    }
}
