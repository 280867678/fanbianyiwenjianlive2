package com.xiaomi.push.service;

import com.xiaomi.push.C6302ai;

/* renamed from: com.xiaomi.push.service.ad */
/* loaded from: classes2.dex */
final class C6648ad extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    final /* synthetic */ int f25842a;

    /* renamed from: a */
    final /* synthetic */ C6663ao f25843a;

    /* renamed from: a */
    final /* synthetic */ String f25844a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6648ad(String str, C6663ao aoVar, int i) {
        this.f25844a = str;
        this.f25843a = aoVar;
        this.f25842a = i;
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return this.f25844a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f25843a.m708a(this.f25842a);
    }
}
