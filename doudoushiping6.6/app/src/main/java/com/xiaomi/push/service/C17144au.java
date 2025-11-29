package com.xiaomi.push.service;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.au */
/* loaded from: classes5.dex */
public class C17144au extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ String f54610a;

    /* renamed from: b */
    final /* synthetic */ byte[] f54611b;

    /* renamed from: c */
    final /* synthetic */ XMPushService f54612c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17144au(XMPushService xMPushService, int i, String str, byte[] bArr) {
        super(i);
        this.f54612c = xMPushService;
        this.f54610a = str;
        this.f54611b = bArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        try {
            C17194cc.m19253a(this.f54612c, this.f54610a, this.f54611b);
        } catch (C16973fw e) {
            AbstractC16662c.m22020a(e);
            this.f54612c.m19583a(10, e);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "send mi push message";
    }
}
