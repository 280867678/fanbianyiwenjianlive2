package com.tencent.bugly.proguard;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.ah */
/* loaded from: classes.dex */
public final class C3930ah extends AbstractC3951k implements Cloneable {

    /* renamed from: a */
    public String f18379a = "";

    /* renamed from: d */
    private String f18382d = "";

    /* renamed from: b */
    public String f18380b = "";

    /* renamed from: e */
    private String f18383e = "";

    /* renamed from: c */
    public String f18381c = "";

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5959a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5960a(C3950j jVar) {
        jVar.m5969a(this.f18379a, 0);
        String str = this.f18382d;
        if (str != null) {
            jVar.m5969a(str, 1);
        }
        String str2 = this.f18380b;
        if (str2 != null) {
            jVar.m5969a(str2, 2);
        }
        String str3 = this.f18383e;
        if (str3 != null) {
            jVar.m5969a(str3, 3);
        }
        String str4 = this.f18381c;
        if (str4 != null) {
            jVar.m5969a(str4, 4);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5961a(C3948i iVar) {
        this.f18379a = iVar.m5986b(0, true);
        this.f18382d = iVar.m5986b(1, false);
        this.f18380b = iVar.m5986b(2, false);
        this.f18383e = iVar.m5986b(3, false);
        this.f18381c = iVar.m5986b(4, false);
    }
}
