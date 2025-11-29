package com.tencent.wxop.stat;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.k */
/* loaded from: classes5.dex */
public class RunnableC13429k implements Runnable {

    /* renamed from: a */
    final /* synthetic */ List f46982a;

    /* renamed from: b */
    final /* synthetic */ AbstractC13426h f46983b;

    /* renamed from: c */
    final /* synthetic */ C13427i f46984c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13429k(C13427i iVar, List list, AbstractC13426h hVar) {
        this.f46984c = iVar;
        this.f46982a = list;
        this.f46983b = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f46984c.m26161a(this.f46982a, this.f46983b);
    }
}
