package tencent.p405m9;

import android.os.Bundle;
import tencent.p219g9.AbstractC2142a;

/* renamed from: tencent.m9.e */
/* loaded from: classes.dex */
public class CrashlyticsOriginAnalyticsEventLogger implements AnalyticsEventLogger {

    /* renamed from: a */
    public final AbstractC2142a f13719a;

    public CrashlyticsOriginAnalyticsEventLogger(AbstractC2142a aVar) {
        this.f13719a = aVar;
    }

    @Override // tencent.p405m9.AnalyticsEventLogger
    /* renamed from: a */
    public void mo7055a(String str, Bundle bundle) {
        this.f13719a.mo8435b("clx", str, bundle);
    }
}
