package com.xiaomi.push;

import com.xiaomi.p446a.p447a.p448a.AbstractC6186a;

/* renamed from: com.xiaomi.push.de */
/* loaded from: classes2.dex */
public class C6405de implements AbstractC6186a {

    /* renamed from: a */
    private AbstractC6186a f24251a;

    /* renamed from: b */
    private AbstractC6186a f24252b;

    public C6405de(AbstractC6186a aVar, AbstractC6186a aVar2) {
        this.f24251a = null;
        this.f24252b = null;
        this.f24251a = aVar;
        this.f24252b = aVar2;
    }

    @Override // com.xiaomi.p446a.p447a.p448a.AbstractC6186a
    public void log(String str) {
        AbstractC6186a aVar = this.f24251a;
        if (aVar != null) {
            aVar.log(str);
        }
        AbstractC6186a aVar2 = this.f24252b;
        if (aVar2 != null) {
            aVar2.log(str);
        }
    }

    @Override // com.xiaomi.p446a.p447a.p448a.AbstractC6186a
    public void log(String str, Throwable th) {
        AbstractC6186a aVar = this.f24251a;
        if (aVar != null) {
            aVar.log(str, th);
        }
        AbstractC6186a aVar2 = this.f24252b;
        if (aVar2 != null) {
            aVar2.log(str, th);
        }
    }

    public void setTag(String str) {
    }
}
