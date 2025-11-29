package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.EnumC6549hk;
import com.xiaomi.push.service.C6665aq;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.at */
/* loaded from: classes2.dex */
public class C6238at extends C6665aq.AbstractRunnableC6666a {

    /* renamed from: a */
    final /* synthetic */ C6237as f23874a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6238at(C6237as asVar, int i, String str) {
        super(i, str);
        this.f23874a = asVar;
    }

    @Override // com.xiaomi.push.service.C6665aq.AbstractRunnableC6666a
    protected void onCallback() {
        Context context;
        boolean z;
        Context context2;
        context = this.f23874a.f23870b;
        boolean a = C6665aq.m676a(context).m677a(EnumC6549hk.AggregatePushSwitch.m1596a(), true);
        z = this.f23874a.f23872d;
        if (z != a) {
            this.f23874a.f23872d = a;
            context2 = this.f23874a.f23870b;
            C6240av.m2913b(context2);
        }
    }
}
