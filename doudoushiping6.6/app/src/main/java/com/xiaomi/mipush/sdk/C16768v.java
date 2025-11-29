package com.xiaomi.mipush.sdk;

import com.amazonaws.services.p092s3.internal.Constants;
import com.xiaomi.push.service.module.PushChannelRegion;

/* renamed from: com.xiaomi.mipush.sdk.v */
/* loaded from: classes3.dex */
public class C16768v {

    /* renamed from: a */
    private PushChannelRegion f52671a;

    /* renamed from: b */
    private boolean f52672b;

    /* renamed from: c */
    private boolean f52673c;

    /* renamed from: d */
    private boolean f52674d;

    /* renamed from: e */
    private boolean f52675e;

    /* renamed from: f */
    private boolean f52676f;

    /* renamed from: com.xiaomi.mipush.sdk.v$a */
    /* loaded from: classes3.dex */
    public static class C16769a {

        /* renamed from: a */
        private PushChannelRegion f52677a;

        /* renamed from: b */
        private boolean f52678b;

        /* renamed from: c */
        private boolean f52679c;

        /* renamed from: d */
        private boolean f52680d;

        /* renamed from: e */
        private boolean f52681e;

        /* renamed from: f */
        private boolean f52682f;

        /* renamed from: a */
        public C16769a m21488a(PushChannelRegion pushChannelRegion) {
            this.f52677a = pushChannelRegion;
            return this;
        }

        /* renamed from: a */
        public C16769a m21487a(boolean z) {
            this.f52679c = z;
            return this;
        }

        /* renamed from: a */
        public C16768v m21490a() {
            return new C16768v(this);
        }

        /* renamed from: b */
        public C16769a m21485b(boolean z) {
            this.f52680d = z;
            return this;
        }

        /* renamed from: c */
        public C16769a m21483c(boolean z) {
            this.f52681e = z;
            return this;
        }

        /* renamed from: d */
        public C16769a m21481d(boolean z) {
            this.f52682f = z;
            return this;
        }
    }

    public C16768v() {
        this.f52671a = PushChannelRegion.China;
        this.f52673c = false;
        this.f52674d = false;
        this.f52675e = false;
        this.f52676f = false;
    }

    private C16768v(C16769a aVar) {
        this.f52671a = aVar.f52677a == null ? PushChannelRegion.China : aVar.f52677a;
        this.f52673c = aVar.f52679c;
        this.f52674d = aVar.f52680d;
        this.f52675e = aVar.f52681e;
        this.f52676f = aVar.f52682f;
    }

    /* renamed from: a */
    public PushChannelRegion m21500a() {
        return this.f52671a;
    }

    /* renamed from: a */
    public void m21499a(PushChannelRegion pushChannelRegion) {
        this.f52671a = pushChannelRegion;
    }

    /* renamed from: a */
    public void m21498a(boolean z) {
        this.f52673c = z;
    }

    /* renamed from: b */
    public void m21496b(boolean z) {
        this.f52674d = z;
    }

    /* renamed from: b */
    public boolean m21497b() {
        return this.f52673c;
    }

    /* renamed from: c */
    public void m21494c(boolean z) {
        this.f52675e = z;
    }

    /* renamed from: c */
    public boolean m21495c() {
        return this.f52674d;
    }

    /* renamed from: d */
    public void m21492d(boolean z) {
        this.f52676f = z;
    }

    /* renamed from: d */
    public boolean m21493d() {
        return this.f52675e;
    }

    /* renamed from: e */
    public boolean m21491e() {
        return this.f52676f;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("PushConfiguration{");
        stringBuffer.append("Region:");
        PushChannelRegion pushChannelRegion = this.f52671a;
        stringBuffer.append(pushChannelRegion == null ? Constants.f8361n : pushChannelRegion.name());
        stringBuffer.append(",mOpenHmsPush:" + this.f52673c);
        stringBuffer.append(",mOpenFCMPush:" + this.f52674d);
        stringBuffer.append(",mOpenCOSPush:" + this.f52675e);
        stringBuffer.append(",mOpenFTOSPush:" + this.f52676f);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
