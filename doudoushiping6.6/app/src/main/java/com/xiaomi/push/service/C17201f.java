package com.xiaomi.push.service;

import com.xiaomi.push.C17088m;

/* renamed from: com.xiaomi.push.service.f */
/* loaded from: classes3.dex */
final class C17201f extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    final /* synthetic */ String f54762a;

    /* renamed from: b */
    final /* synthetic */ C17216q f54763b;

    /* renamed from: c */
    final /* synthetic */ int f54764c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17201f(String str, C17216q qVar, int i) {
        this.f54762a = str;
        this.f54763b = qVar;
        this.f54764c = i;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return this.f54762a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f54763b.m19137a(this.f54764c);
    }
}
