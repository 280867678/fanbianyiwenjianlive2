package com.amap.api.p215b.p216a;

/* compiled from: LogJsonDataStrategy.java */
/* renamed from: com.amap.api.b.a.ca */
/* loaded from: classes.dex */
public class C2309ca extends AbstractC2312cd {

    /* renamed from: a */
    private StringBuilder f11208a = new StringBuilder();

    /* renamed from: b */
    private boolean f11209b = true;

    public C2309ca() {
    }

    public C2309ca(AbstractC2312cd cdVar) {
        super(cdVar);
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2312cd
    /* renamed from: a */
    protected byte[] mo13339a(byte[] bArr) {
        byte[] a = C2369s.m13085a(this.f11208a.toString());
        m13340c(a);
        this.f11209b = true;
        StringBuilder sb = this.f11208a;
        sb.delete(0, sb.length());
        return a;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2312cd
    /* renamed from: b */
    public void mo13341b(byte[] bArr) {
        String a = C2369s.m13081a(bArr);
        if (this.f11209b) {
            this.f11209b = false;
        } else {
            this.f11208a.append(",");
        }
        StringBuilder sb = this.f11208a;
        sb.append("{\"log\":\"");
        sb.append(a);
        sb.append("\"}");
    }
}
