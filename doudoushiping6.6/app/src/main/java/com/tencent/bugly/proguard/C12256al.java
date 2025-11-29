package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* renamed from: com.tencent.bugly.proguard.al */
/* loaded from: classes5.dex */
public final class C12256al extends AbstractC12276k implements Cloneable {

    /* renamed from: c */
    private static ArrayList<String> f41719c;

    /* renamed from: a */
    private String f41720a = "";

    /* renamed from: b */
    private ArrayList<String> f41721b = null;

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30683a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30684a(C12275j jVar) {
        jVar.m30693a(this.f41720a, 0);
        ArrayList<String> arrayList = this.f41721b;
        if (arrayList != null) {
            jVar.m30692a((Collection) arrayList, 1);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30685a(C12273i iVar) {
        this.f41720a = iVar.m30710b(0, true);
        if (f41719c == null) {
            f41719c = new ArrayList<>();
            f41719c.add("");
        }
        this.f41721b = (ArrayList) iVar.m30717a((C12273i) f41719c, 1, false);
    }
}
