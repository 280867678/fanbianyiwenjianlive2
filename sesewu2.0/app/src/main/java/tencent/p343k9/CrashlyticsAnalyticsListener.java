package tencent.p343k9;

import android.os.Bundle;
import java.util.Locale;
import tencent.p219g9.AbstractC2142a;
import tencent.p374l9.Logger;
import tencent.p405m9.AnalyticsEventReceiver;

/* renamed from: tencent.k9.f */
/* loaded from: classes.dex */
public class CrashlyticsAnalyticsListener implements AbstractC2142a.AbstractC2144b {

    /* renamed from: a */
    public AnalyticsEventReceiver f12742a;

    /* renamed from: b */
    public AnalyticsEventReceiver f12743b;

    /* renamed from: a */
    public void m7399a(int i, Bundle bundle) {
        AnalyticsEventReceiver bVar;
        Logger.f13258a.m7184e(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i), bundle));
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            if ("clx".equals(bundle2.getString("_o"))) {
                bVar = this.f12742a;
            } else {
                bVar = this.f12743b;
            }
            if (bVar != null) {
                bVar.mo7057b(string, bundle2);
            }
        }
    }
}
