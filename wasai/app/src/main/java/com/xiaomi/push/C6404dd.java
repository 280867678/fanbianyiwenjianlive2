package com.xiaomi.push;

import com.xiaomi.push.C6307al;
import com.xiaomi.push.C6399db;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.dd */
/* loaded from: classes2.dex */
public class C6404dd extends C6307al.AbstractC6309b {

    /* renamed from: a */
    C6307al.AbstractC6309b f24249a;

    /* renamed from: a */
    final /* synthetic */ C6399db f24250a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6404dd(C6399db dbVar) {
        this.f24250a = dbVar;
    }

    @Override // com.xiaomi.push.C6307al.AbstractC6309b
    /* renamed from: b */
    public void mo26296b() {
        C6399db.C6401b bVar = (C6399db.C6401b) this.f24250a.f24230a.peek();
        if (bVar != null && bVar.mo2284a()) {
            if (this.f24250a.f24230a.remove(bVar)) {
                this.f24249a = bVar;
            }
            C6307al.AbstractC6309b bVar2 = this.f24249a;
            if (bVar2 != null) {
                bVar2.mo26296b();
            }
        }
    }

    @Override // com.xiaomi.push.C6307al.AbstractC6309b
    /* renamed from: c */
    public void mo579c() {
        C6307al.AbstractC6309b bVar = this.f24249a;
        if (bVar != null) {
            bVar.mo579c();
        }
    }
}
