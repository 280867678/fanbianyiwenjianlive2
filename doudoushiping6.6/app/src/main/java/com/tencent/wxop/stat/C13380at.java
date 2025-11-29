package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.event.AbstractC13417e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.at */
/* loaded from: classes5.dex */
public class C13380at implements AbstractC13426h {

    /* renamed from: a */
    final /* synthetic */ C13377aq f46799a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C13380at(C13377aq aqVar) {
        this.f46799a = aqVar;
    }

    @Override // com.tencent.wxop.stat.AbstractC13426h
    /* renamed from: a */
    public void mo26157a() {
        Context context;
        StatServiceImpl.m26368c();
        if (C13381au.m26308b().f46803a > 0) {
            context = this.f46799a.f46795d;
            StatServiceImpl.commitEvents(context, -1);
        }
    }

    @Override // com.tencent.wxop.stat.AbstractC13426h
    /* renamed from: b */
    public void mo26156b() {
        AbstractC13417e eVar;
        boolean z;
        C13381au b = C13381au.m26308b();
        eVar = this.f46799a.f46792a;
        z = this.f46799a.f46794c;
        b.m26316a(eVar, (AbstractC13426h) null, z, true);
        StatServiceImpl.m26365d();
    }
}
