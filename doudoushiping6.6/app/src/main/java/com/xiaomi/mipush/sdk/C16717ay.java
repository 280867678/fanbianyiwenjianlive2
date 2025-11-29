package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.EnumC17027hk;
import com.xiaomi.push.service.C17219s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.ay */
/* loaded from: classes3.dex */
public class C16717ay extends C17219s.AbstractRunnableC17220a {

    /* renamed from: a */
    final /* synthetic */ C16716ax f52545a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16717ay(C16716ax axVar, int i, String str) {
        super(i, str);
        this.f52545a = axVar;
    }

    @Override // com.xiaomi.push.service.C17219s.AbstractRunnableC17220a
    /* renamed from: a */
    protected void mo19091a() {
        Context context;
        boolean z;
        Context context2;
        context = this.f52545a.f52541b;
        boolean a = C17219s.m19098a(context).m19099a(EnumC17027hk.AggregatePushSwitch.m20262a(), true);
        z = this.f52545a.f52543d;
        if (z != a) {
            this.f52545a.f52543d = a;
            context2 = this.f52545a.f52541b;
            C16720ba.m21706d(context2);
        }
    }
}
