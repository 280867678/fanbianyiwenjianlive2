package com.tencent.wxop.stat;

import java.util.List;

/* renamed from: com.tencent.wxop.stat.ba */
/* loaded from: classes5.dex */
class C13388ba implements AbstractC13426h {

    /* renamed from: a */
    final /* synthetic */ List f46832a;

    /* renamed from: b */
    final /* synthetic */ boolean f46833b;

    /* renamed from: c */
    final /* synthetic */ C13381au f46834c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C13388ba(C13381au auVar, List list, boolean z) {
        this.f46834c = auVar;
        this.f46832a = list;
        this.f46833b = z;
    }

    @Override // com.tencent.wxop.stat.AbstractC13426h
    /* renamed from: a */
    public void mo26157a() {
        StatServiceImpl.m26368c();
        this.f46834c.m26310a(this.f46832a, this.f46833b, true);
    }

    @Override // com.tencent.wxop.stat.AbstractC13426h
    /* renamed from: b */
    public void mo26156b() {
        StatServiceImpl.m26365d();
        this.f46834c.m26312a(this.f46832a, 1, this.f46833b, true);
    }
}
