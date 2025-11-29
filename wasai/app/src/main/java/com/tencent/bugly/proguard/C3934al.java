package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.al */
/* loaded from: classes.dex */
public final class C3934al extends AbstractC3951k implements Cloneable {

    /* renamed from: b */
    private static ArrayList<C3933ak> f18420b;

    /* renamed from: a */
    public ArrayList<C3933ak> f18421a = null;

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5959a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5960a(C3950j jVar) {
        jVar.m5968a((Collection) this.f18421a, 0);
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5961a(C3948i iVar) {
        if (f18420b == null) {
            f18420b = new ArrayList<>();
            f18420b.add(new C3933ak());
        }
        this.f18421a = (ArrayList) iVar.m5993a((C3948i) f18420b, 0, true);
    }
}
