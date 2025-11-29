package com.xiaomi.push.service;

import com.xiaomi.push.C16915e;
import com.xiaomi.push.C16938eq;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.bg */
/* loaded from: classes5.dex */
public class C17163bg extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ int f54672a;

    /* renamed from: b */
    final /* synthetic */ byte[] f54673b;

    /* renamed from: c */
    final /* synthetic */ String f54674c;

    /* renamed from: d */
    final /* synthetic */ XMPushService f54675d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17163bg(XMPushService xMPushService, int i, int i2, byte[] bArr, String str) {
        super(i);
        this.f54675d = xMPushService;
        this.f54672a = i2;
        this.f54673b = bArr;
        this.f54674c = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        C16938eq eqVar;
        C17180bq.m19298c(this.f54675d);
        C17145av.m19409a().m19404a("5");
        C16915e.m20736a(this.f54672a);
        eqVar = this.f54675d.f54470c;
        eqVar.m20636c(C16938eq.m20642a());
        this.f54675d.m19560a(this.f54673b, this.f54674c);
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "clear account cache.";
    }
}
