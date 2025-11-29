package tencent.p250h9;

import android.os.Bundle;
import tencent.p343k9.CrashlyticsAnalyticsListener;
import tencent.p527q7.C4479a;

/* compiled from: com.google.android.gms:play-services-measurement-api@@20.1.2 */
/* renamed from: tencent.h9.e */
/* loaded from: classes.dex */
public final class C2241e implements C4479a.AbstractC4480a {

    /* renamed from: a */
    public final /* synthetic */ C2242f f10166a;

    public C2241e(C2242f fVar) {
        this.f10166a = fVar;
    }

    @Override // tencent.p558r7.AbstractC4867i6
    /* renamed from: a */
    public final void mo3944a(String str, String str2, Bundle bundle, long j) {
        if (str != null && !str.equals("crash") && (!C2238b.f10155a.contains(str2))) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("name", str2);
            bundle2.putLong("timestampInMillis", j);
            bundle2.putBundle("params", bundle);
            ((CrashlyticsAnalyticsListener) this.f10166a.f10167a).m7399a(3, bundle2);
        }
    }
}
