package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C16903dq;
import com.xiaomi.push.service.C17219s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.p */
/* loaded from: classes3.dex */
public final class C16757p extends C17219s.AbstractRunnableC17220a {

    /* renamed from: a */
    final /* synthetic */ Context f52649a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16757p(int i, String str, Context context) {
        super(i, str);
        this.f52649a = context;
    }

    @Override // com.xiaomi.push.service.C17219s.AbstractRunnableC17220a
    /* renamed from: a */
    protected void mo19091a() {
        C16903dq.m20802b(this.f52649a);
    }
}
