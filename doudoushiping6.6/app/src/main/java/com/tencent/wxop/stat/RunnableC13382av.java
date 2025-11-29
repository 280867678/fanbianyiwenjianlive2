package com.tencent.wxop.stat;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.av */
/* loaded from: classes5.dex */
public class RunnableC13382av implements Runnable {

    /* renamed from: a */
    final /* synthetic */ List f46814a;

    /* renamed from: b */
    final /* synthetic */ int f46815b;

    /* renamed from: c */
    final /* synthetic */ boolean f46816c;

    /* renamed from: d */
    final /* synthetic */ boolean f46817d;

    /* renamed from: e */
    final /* synthetic */ C13381au f46818e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13382av(C13381au auVar, List list, int i, boolean z, boolean z2) {
        this.f46818e = auVar;
        this.f46814a = list;
        this.f46815b = i;
        this.f46816c = z;
        this.f46817d = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f46818e.m26313a(this.f46814a, this.f46815b, this.f46816c);
        if (this.f46817d) {
            this.f46814a.clear();
        }
    }
}
