package com.tencent.bugly.proguard;

/* renamed from: com.tencent.bugly.proguard.am */
/* loaded from: classes5.dex */
public final class C12257am extends AbstractC12276k implements Cloneable {

    /* renamed from: d */
    private static byte[] f41722d;

    /* renamed from: a */
    private byte f41723a;

    /* renamed from: b */
    private String f41724b;

    /* renamed from: c */
    private byte[] f41725c;

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30683a(StringBuilder sb, int i) {
    }

    public C12257am() {
        this.f41723a = (byte) 0;
        this.f41724b = "";
        this.f41725c = null;
    }

    public C12257am(byte b, String str, byte[] bArr) {
        this.f41723a = (byte) 0;
        this.f41724b = "";
        this.f41725c = null;
        this.f41723a = b;
        this.f41724b = str;
        this.f41725c = bArr;
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30684a(C12275j jVar) {
        jVar.m30700a(this.f41723a, 0);
        jVar.m30693a(this.f41724b, 1);
        byte[] bArr = this.f41725c;
        if (bArr != null) {
            jVar.m30688a(bArr, 2);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30685a(C12273i iVar) {
        this.f41723a = iVar.m30726a(this.f41723a, 0, true);
        this.f41724b = iVar.m30710b(1, true);
        if (f41722d == null) {
            f41722d = r0;
            byte[] bArr = {0};
        }
        byte[] bArr2 = f41722d;
        this.f41725c = iVar.m30708c(2, false);
    }
}
