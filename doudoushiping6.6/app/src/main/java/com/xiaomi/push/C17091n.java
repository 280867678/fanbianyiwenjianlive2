package com.xiaomi.push;

import android.content.SharedPreferences;
import com.xiaomi.push.C17088m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.n */
/* loaded from: classes3.dex */
public class C17091n extends C17088m.RunnableC17090b {

    /* renamed from: b */
    final /* synthetic */ boolean f54436b;

    /* renamed from: c */
    final /* synthetic */ String f54437c;

    /* renamed from: d */
    final /* synthetic */ C17088m f54438d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17091n(C17088m mVar, C17088m.AbstractRunnableC17089a aVar, boolean z, String str) {
        super(aVar);
        this.f54438d = mVar;
        this.f54436b = z;
        this.f54437c = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xiaomi.push.C17088m.RunnableC17090b
    /* renamed from: a */
    public void mo19599a() {
        super.mo19599a();
    }

    @Override // com.xiaomi.push.C17088m.RunnableC17090b
    /* renamed from: b */
    void mo19598b() {
        SharedPreferences sharedPreferences;
        if (!this.f54436b) {
            sharedPreferences = this.f54438d.f54434e;
            sharedPreferences.edit().putLong(this.f54437c, System.currentTimeMillis()).commit();
        }
    }
}
