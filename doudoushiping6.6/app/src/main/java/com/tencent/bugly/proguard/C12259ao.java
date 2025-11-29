package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* renamed from: com.tencent.bugly.proguard.ao */
/* loaded from: classes5.dex */
public final class C12259ao extends AbstractC12276k implements Cloneable {

    /* renamed from: b */
    private static ArrayList<C12258an> f41755b;

    /* renamed from: a */
    public ArrayList<C12258an> f41756a = null;

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30683a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30684a(C12275j jVar) {
        jVar.m30692a((Collection) this.f41756a, 0);
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30685a(C12273i iVar) {
        if (f41755b == null) {
            f41755b = new ArrayList<>();
            f41755b.add(new C12258an());
        }
        this.f41756a = (ArrayList) iVar.m30717a((C12273i) f41755b, 0, true);
    }
}
