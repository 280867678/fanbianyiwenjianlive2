package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.jr */
/* loaded from: classes.dex */
public class LogJsonDataStrategy extends UpdateDataStrategy {

    /* renamed from: a */
    private StringBuilder f10372a = new StringBuilder();

    /* renamed from: b */
    private boolean f10373b = true;

    public LogJsonDataStrategy() {
    }

    public LogJsonDataStrategy(UpdateDataStrategy juVar) {
        super(juVar);
    }

    @Override // com.amap.api.p213a.p214a.UpdateDataStrategy
    /* renamed from: a */
    protected byte[] mo14329a(byte[] bArr) {
        byte[] a = C2109gm.m14882a(this.f10372a.toString());
        m14330c(a);
        this.f10373b = true;
        StringBuilder sb = this.f10372a;
        sb.delete(0, sb.length());
        return a;
    }

    @Override // com.amap.api.p213a.p214a.UpdateDataStrategy
    /* renamed from: b */
    public void mo14331b(byte[] bArr) {
        String a = C2109gm.m14878a(bArr);
        if (this.f10373b) {
            this.f10373b = false;
        } else {
            this.f10372a.append(",");
        }
        StringBuilder sb = this.f10372a;
        sb.append("{\"log\":\"");
        sb.append(a);
        sb.append("\"}");
    }
}
