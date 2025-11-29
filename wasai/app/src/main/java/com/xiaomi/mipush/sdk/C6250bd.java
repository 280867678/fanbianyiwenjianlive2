package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C6440ea;
import com.xiaomi.push.EnumC6549hk;
import com.xiaomi.push.service.C6665aq;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.bd */
/* loaded from: classes2.dex */
public final class C6250bd extends C6665aq.AbstractRunnableC6666a {

    /* renamed from: a */
    final /* synthetic */ Context f23890a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6250bd(int i, String str, Context context) {
        super(i, str);
        this.f23890a = context;
    }

    @Override // com.xiaomi.push.service.C6665aq.AbstractRunnableC6666a
    protected void onCallback() {
        C6440ea.m2075a(this.f23890a).m2076a(C6665aq.m676a(this.f23890a).m679a(EnumC6549hk.AwakeInfoUploadWaySwitch.m1596a(), 0));
    }
}
