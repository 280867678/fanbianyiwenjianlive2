package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C6450ek;
import com.xiaomi.push.service.C6665aq;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.l */
/* loaded from: classes2.dex */
public final class C6275l extends C6665aq.AbstractRunnableC6666a {

    /* renamed from: a */
    final /* synthetic */ Context f23919a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6275l(int i, String str, Context context) {
        super(i, str);
        this.f23919a = context;
    }

    @Override // com.xiaomi.push.service.C6665aq.AbstractRunnableC6666a
    protected void onCallback() {
        C6450ek.m2050a(this.f23919a);
    }
}
