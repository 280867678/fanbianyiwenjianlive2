package p063c.p120j.p121a.p122a.p131i2.p132e0;

import android.net.Uri;
import java.util.Map;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.C2007n;

/* renamed from: c.j.a.a.i2.e0.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1902a implements AbstractC2062o {

    /* renamed from: b */
    public static final /* synthetic */ C1902a f8061b = new C1902a();

    private /* synthetic */ C1902a() {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2062o
    /* renamed from: a */
    public final AbstractC1941j[] mo19956a() {
        return C1903b.m20524l();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2062o
    /* renamed from: b */
    public /* synthetic */ AbstractC1941j[] mo19955b(Uri uri, Map map) {
        return C2007n.m20143a(this, uri, map);
    }
}= context.getApplicationContext();
        }
        return C6782a.f26771a;
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    public void onConnectionAvailable() {
        C6922o.m3731a(f26770a).m3734a();
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    public void onSenderIdle() {
        C6922o.m3731a(f26770a).m3722b();
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
        C6922o.m3731a(f26770a).m3730a(obj);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j) {
        return C6922o.m3731a(f26770a).m3733a(j);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void workEvent(Object obj, int i) {
        C6922o.m3731a(f26770a).m3729a(obj, i);
    }
}
