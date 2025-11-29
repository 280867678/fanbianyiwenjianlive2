package com.flurry.sdk;

import android.content.SharedPreferences;
import com.flurry.sdk.C1222ex;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.flurry.sdk.ae */
/* loaded from: classes.dex */
public final class C0986ae extends C1232f {

    /* renamed from: d */
    public AtomicBoolean f2198d = new AtomicBoolean(false);

    /* renamed from: a */
    public String f2196a = "";

    /* renamed from: b */
    public boolean f2197b = false;

    public C0986ae() {
        super("AdvertisingIdProvider", C1222ex.m19477a(C1222ex.EnumC1224a.PROVIDER));
    }

    /* renamed from: b */
    public static AdvertisingIdClient.Info m19887b() {
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(C1038b.m19815a());
            return new AdvertisingIdClient.Info(advertisingIdInfo.getId(), advertisingIdInfo.isLimitAdTrackingEnabled());
        } catch (Exception e) {
            C1150cy.m19601b("AdvertisingIdProvider", "GOOGLE PLAY SERVICES ERROR: " + e.getMessage());
            C1150cy.m19601b("AdvertisingIdProvider", "There is a problem with the Google Play Services library, which is required for Android Advertising ID support. The Google Play Services library should be integrated in any app shipping in the Play Store that uses analytics or advertising.");
            return null;
        } catch (NoClassDefFoundError unused) {
            C1150cy.m19601b("AdvertisingIdProvider", "There is a problem with the Google Play Services library, which is required for Android Advertising ID support. The Google Play Services library should be integrated in any app shipping in the Play Store that uses analytics or advertising.");
            return null;
        }
    }

    /* renamed from: a */
    public final void m19888a() {
        AdvertisingIdClient.Info b = m19887b();
        if (b != null) {
            this.f2196a = b.getId();
            this.f2197b = !b.isLimitAdTrackingEnabled();
            this.f2198d.set(true);
            if (b != null) {
                C1241fe.m19452a("advertising_id", b.getId());
                boolean isLimitAdTrackingEnabled = b.isLimitAdTrackingEnabled();
                SharedPreferences.Editor edit = C1038b.m19815a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
                edit.putBoolean(String.format(Locale.US, "com.flurry.sdk.%s", "ad_tracking_enabled"), isLimitAdTrackingEnabled);
                edit.apply();
            }
        }
    }
}
