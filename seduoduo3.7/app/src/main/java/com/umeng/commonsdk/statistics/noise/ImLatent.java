package com.umeng.commonsdk.statistics.noise;

import com.umeng.commonsdk.statistics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.OnImprintChangedListener;

/* loaded from: classes2.dex */
public class ImLatent implements OnImprintChangedListener {

    /* renamed from: a */
    public long f34884a;

    /* renamed from: b */
    public int f34885b;

    @Override // com.umeng.commonsdk.statistics.internal.OnImprintChangedListener
    /* renamed from: a */
    public void mo6477a(ImprintHandler.C5065a aVar) {
        int i = 360;
        int intValue = Integer.valueOf(aVar.m6557a("latent_hours", String.valueOf(360))).intValue();
        if (intValue > 36) {
            i = intValue;
        }
        this.f34884a = i * 3600000;
        int intValue2 = Integer.valueOf(aVar.m6557a("latent", "0")).intValue();
        if (intValue2 < 1 || intValue2 > 1800) {
            intValue2 = 0;
        }
        if (intValue2 == 0) {
            int i2 = AnalyticsConfig.f34734c;
            if (i2 <= 0 || i2 > 1800000) {
                this.f34885b = 10;
            } else {
                this.f34885b = i2;
            }
        } else {
            this.f34885b = intValue2;
        }
    }
}
