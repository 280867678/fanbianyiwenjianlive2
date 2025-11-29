package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.ai */
/* loaded from: classes.dex */
public final class C3931ai extends AbstractC3951k implements Cloneable {

    /* renamed from: c */
    private static ArrayList<String> f18384c;

    /* renamed from: a */
    private String f18385a = "";

    /* renamed from: b */
    private ArrayList<String> f18386b = null;

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5959a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5960a(C3950j jVar) {
        jVar.m5969a(this.f18385a, 0);
        ArrayList<String> arrayList = this.f18386b;
        if (arrayList != null) {
            jVar.m5968a((Collection) arrayList, 1);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5961a(C3948i iVar) {
        this.f18385a = iVar.m5986b(0, true);
        if (f18384c == null) {
            f18384c = new ArrayList<>();
            f18384c.add("");
        }
        this.f18386b = (ArrayList) iVar.m5993a((C3948i) f18384c, 1, false);
    }
}
