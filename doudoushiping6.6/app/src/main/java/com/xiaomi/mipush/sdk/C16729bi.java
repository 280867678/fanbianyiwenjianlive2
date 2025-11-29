package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C16894dh;
import com.xiaomi.push.EnumC17027hk;
import com.xiaomi.push.service.C17219s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.bi */
/* loaded from: classes3.dex */
public final class C16729bi extends C17219s.AbstractRunnableC17220a {

    /* renamed from: a */
    final /* synthetic */ Context f52561a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16729bi(int i, String str, Context context) {
        super(i, str);
        this.f52561a = context;
    }

    @Override // com.xiaomi.push.service.C17219s.AbstractRunnableC17220a
    /* renamed from: a */
    protected void mo19091a() {
        C16894dh.m20838a(this.f52561a).m20839a(C17219s.m19098a(this.f52561a).m19101a(EnumC17027hk.AwakeInfoUploadWaySwitch.m20262a(), 0));
    }
}
