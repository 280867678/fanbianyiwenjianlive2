package com.xiaomi.push;

import android.content.SharedPreferences;
import com.xiaomi.push.C6302ai;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.aj */
/* loaded from: classes2.dex */
public class C6305aj extends C6302ai.RunnableC6304b {

    /* renamed from: a */
    final /* synthetic */ C6302ai f23996a;

    /* renamed from: a */
    final /* synthetic */ String f23997a;

    /* renamed from: a */
    final /* synthetic */ boolean f23998a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6305aj(C6302ai aiVar, C6302ai.AbstractRunnableC6303a aVar, boolean z, String str) {
        super(aVar);
        this.f23996a = aiVar;
        this.f23998a = z;
        this.f23997a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xiaomi.push.C6302ai.RunnableC6304b
    /* renamed from: a */
    public void mo2673a() {
        super.mo2673a();
    }

    @Override // com.xiaomi.push.C6302ai.RunnableC6304b
    /* renamed from: b */
    void mo2672b() {
        SharedPreferences sharedPreferences;
        if (!this.f23998a) {
            sharedPreferences = this.f23996a.f23991a;
            sharedPreferences.edit().putLong(this.f23997a, System.currentTimeMillis()).commit();
        }
    }
}
