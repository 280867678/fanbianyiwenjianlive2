package com.tencent.wxop.stat;

import com.tencent.wxop.stat.event.AbstractC13417e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.ay */
/* loaded from: classes5.dex */
public class RunnableC13385ay implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AbstractC13417e f46824a;

    /* renamed from: b */
    final /* synthetic */ AbstractC13426h f46825b;

    /* renamed from: c */
    final /* synthetic */ boolean f46826c;

    /* renamed from: d */
    final /* synthetic */ boolean f46827d;

    /* renamed from: e */
    final /* synthetic */ C13381au f46828e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13385ay(C13381au auVar, AbstractC13417e eVar, AbstractC13426h hVar, boolean z, boolean z2) {
        this.f46828e = auVar;
        this.f46824a = eVar;
        this.f46825b = hVar;
        this.f46826c = z;
        this.f46827d = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f46828e.m26305b(this.f46824a, this.f46825b, this.f46826c, this.f46827d);
    }
}
