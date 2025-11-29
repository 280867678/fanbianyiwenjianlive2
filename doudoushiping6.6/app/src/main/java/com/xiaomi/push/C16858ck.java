package com.xiaomi.push;

import com.xiaomi.p442a.p443a.p444a.AbstractC16660a;

/* renamed from: com.xiaomi.push.ck */
/* loaded from: classes3.dex */
public class C16858ck implements AbstractC16660a {

    /* renamed from: a */
    private AbstractC16660a f52912a;

    /* renamed from: b */
    private AbstractC16660a f52913b;

    public C16858ck(AbstractC16660a aVar, AbstractC16660a aVar2) {
        this.f52912a = null;
        this.f52913b = null;
        this.f52912a = aVar;
        this.f52913b = aVar2;
    }

    @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
    /* renamed from: a */
    public void mo21114a(String str) {
    }

    @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
    /* renamed from: a */
    public void mo21113a(String str, Throwable th) {
        AbstractC16660a aVar = this.f52912a;
        if (aVar != null) {
            aVar.mo21113a(str, th);
        }
        AbstractC16660a aVar2 = this.f52913b;
        if (aVar2 != null) {
            aVar2.mo21113a(str, th);
        }
    }

    @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
    /* renamed from: b */
    public void mo21110b(String str) {
        AbstractC16660a aVar = this.f52912a;
        if (aVar != null) {
            aVar.mo21110b(str);
        }
        AbstractC16660a aVar2 = this.f52913b;
        if (aVar2 != null) {
            aVar2.mo21110b(str);
        }
    }
}
