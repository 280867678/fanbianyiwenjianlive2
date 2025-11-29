package tencent.p250h9;

import android.os.Bundle;
import com.umeng.analytics.pro.UContent;
import java.util.Set;
import tencent.p343k9.CrashlyticsAnalyticsListener;
import tencent.p527q7.C4479a;
import tencent.p558r7.C4831f6;

/* compiled from: com.google.android.gms:play-services-measurement-api@@20.1.2 */
/* renamed from: tencent.h9.c */
/* loaded from: classes.dex */
public final class C2239c implements C4479a.AbstractC4480a {

    /* renamed from: a */
    public final /* synthetic */ C2240d f10161a;

    public C2239c(C2240d dVar) {
        this.f10161a = dVar;
    }

    @Override // tencent.p558r7.AbstractC4867i6
    /* renamed from: a */
    public final void mo3944a(String str, String str2, Bundle bundle, long j) {
        if (this.f10161a.f10162a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            Set set = C2238b.f10155a;
            String a = C4831f6.m4258a(str2);
            if (a != null) {
                str2 = a;
            }
            bundle2.putString(UContent.f3514ao, str2);
            ((CrashlyticsAnalyticsListener) this.f10161a.f10163b).m7399a(2, bundle2);
        }
    }
}
