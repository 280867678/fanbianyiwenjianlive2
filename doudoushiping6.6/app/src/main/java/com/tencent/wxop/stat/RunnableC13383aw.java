package com.tencent.wxop.stat;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.aw */
/* loaded from: classes5.dex */
public class RunnableC13383aw implements Runnable {

    /* renamed from: a */
    final /* synthetic */ List f46819a;

    /* renamed from: b */
    final /* synthetic */ boolean f46820b;

    /* renamed from: c */
    final /* synthetic */ boolean f46821c;

    /* renamed from: d */
    final /* synthetic */ C13381au f46822d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13383aw(C13381au auVar, List list, boolean z, boolean z2) {
        this.f46822d = auVar;
        this.f46819a = list;
        this.f46820b = z;
        this.f46821c = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f46822d.m26311a(this.f46819a, this.f46820b);
        if (this.f46821c) {
            this.f46819a.clear();
        }
    }
}
