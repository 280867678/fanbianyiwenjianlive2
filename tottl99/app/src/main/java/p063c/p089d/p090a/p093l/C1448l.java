package p063c.p089d.p090a.p093l;

import com.basics.frame.base.ApplicationC3307b;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import p423f.p437x.p439c.C7234l;

/* renamed from: c.d.a.l.l */
/* loaded from: classes.dex */
public final class C1448l {

    /* renamed from: a */
    public static final C1448l f6860a = new C1448l();

    private C1448l() {
    }

    /* renamed from: a */
    public static final String m7389a() {
        String deviceIdUmengMD5 = DeviceConfig.getDeviceIdUmengMD5(ApplicationC3307b.f13548a);
        C7234l.m30616d(deviceIdUmengMD5, "getDeviceIdUmengMD5(BaseApplication.appContext)");
        return deviceIdUmengMD5;
    }
}
