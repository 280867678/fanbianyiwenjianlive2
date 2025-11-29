package com.xiaomi.mipush.sdk;

import com.xiaomi.push.service.module.PushChannelRegion;

/* renamed from: com.xiaomi.mipush.sdk.q */
/* loaded from: classes2.dex */
public class C6283q {

    /* renamed from: a */
    private PushChannelRegion f23954a = PushChannelRegion.China;

    /* renamed from: b */
    private boolean f23955b = false;

    /* renamed from: c */
    private boolean f23956c = false;

    /* renamed from: d */
    private boolean f23957d = false;

    /* renamed from: e */
    private boolean f23958e = false;

    /* renamed from: a */
    public boolean m2736a() {
        return this.f23955b;
    }

    /* renamed from: b */
    public boolean m2735b() {
        return this.f23956c;
    }

    /* renamed from: c */
    public boolean m2734c() {
        return this.f23957d;
    }

    /* renamed from: d */
    public boolean m2733d() {
        return this.f23958e;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("PushConfiguration{");
        stringBuffer.append("Region:");
        PushChannelRegion pushChannelRegion = this.f23954a;
        stringBuffer.append(pushChannelRegion == null ? "null" : pushChannelRegion.name());
        stringBuffer.append(",mOpenHmsPush:" + this.f23955b);
        stringBuffer.append(",mOpenFCMPush:" + this.f23956c);
        stringBuffer.append(",mOpenCOSPush:" + this.f23957d);
        stringBuffer.append(",mOpenFTOSPush:" + this.f23958e);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
