package com.xiaomi.push;

import com.xiaomi.push.C16852ch;
import com.xiaomi.push.C17095q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.cj */
/* loaded from: classes5.dex */
public class C16857cj extends C17095q.AbstractC17097b {

    /* renamed from: a */
    C17095q.AbstractC17097b f52910a;

    /* renamed from: b */
    final /* synthetic */ C16852ch f52911b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16857cj(C16852ch chVar) {
        this.f52911b = chVar;
    }

    @Override // com.xiaomi.push.C17095q.AbstractC17097b
    /* renamed from: b */
    public void mo19434b() {
        C16852ch.C16854b bVar = (C16852ch.C16854b) this.f52911b.f52890a.peek();
        if (bVar != null && bVar.mo21118d()) {
            if (this.f52911b.f52890a.remove(bVar)) {
                this.f52910a = bVar;
            }
            C17095q.AbstractC17097b bVar2 = this.f52910a;
            if (bVar2 != null) {
                bVar2.mo19434b();
            }
        }
    }

    @Override // com.xiaomi.push.C17095q.AbstractC17097b
    /* renamed from: c */
    public void mo19433c() {
        C17095q.AbstractC17097b bVar = this.f52910a;
        if (bVar != null) {
            bVar.mo19433c();
        }
    }
}
