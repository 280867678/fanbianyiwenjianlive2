package com.tencent.bugly.proguard;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.aj */
/* loaded from: classes.dex */
public final class C3932aj extends AbstractC3951k implements Cloneable {

    /* renamed from: d */
    private static byte[] f18387d;

    /* renamed from: a */
    private byte f18388a;

    /* renamed from: b */
    private String f18389b;

    /* renamed from: c */
    private byte[] f18390c;

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5959a(StringBuilder sb, int i) {
    }

    public C3932aj() {
        this.f18388a = (byte) 0;
        this.f18389b = "";
        this.f18390c = null;
    }

    public C3932aj(byte b, String str, byte[] bArr) {
        this.f18388a = (byte) 0;
        this.f18389b = "";
        this.f18390c = null;
        this.f18388a = b;
        this.f18389b = str;
        this.f18390c = bArr;
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5960a(C3950j jVar) {
        jVar.m5976a(this.f18388a, 0);
        jVar.m5969a(this.f18389b, 1);
        byte[] bArr = this.f18390c;
        if (bArr != null) {
            jVar.m5964a(bArr, 2);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5961a(C3948i iVar) {
        this.f18388a = iVar.m6002a(this.f18388a, 0, true);
        this.f18389b = iVar.m5986b(1, true);
        if (f18387d == null) {
            f18387d = r0;
            byte[] bArr = {0};
        }
        byte[] bArr2 = f18387d;
        this.f18390c = iVar.m5984c(2, false);
    }
}
