package com.tencent.bugly.proguard;

/* renamed from: com.tencent.bugly.proguard.ak */
/* loaded from: classes5.dex */
public final class C12255ak extends AbstractC12276k implements Cloneable {

    /* renamed from: a */
    public String f41714a = "";

    /* renamed from: b */
    public String f41715b = "";

    /* renamed from: c */
    public String f41716c = "";

    /* renamed from: e */
    private String f41718e = "";

    /* renamed from: d */
    public String f41717d = "";

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30683a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30684a(C12275j jVar) {
        jVar.m30693a(this.f41714a, 0);
        String str = this.f41715b;
        if (str != null) {
            jVar.m30693a(str, 1);
        }
        String str2 = this.f41716c;
        if (str2 != null) {
            jVar.m30693a(str2, 2);
        }
        String str3 = this.f41718e;
        if (str3 != null) {
            jVar.m30693a(str3, 3);
        }
        String str4 = this.f41717d;
        if (str4 != null) {
            jVar.m30693a(str4, 4);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30685a(C12273i iVar) {
        this.f41714a = iVar.m30710b(0, true);
        this.f41715b = iVar.m30710b(1, false);
        this.f41716c = iVar.m30710b(2, false);
        this.f41718e = iVar.m30710b(3, false);
        this.f41717d = iVar.m30710b(4, false);
    }
}
