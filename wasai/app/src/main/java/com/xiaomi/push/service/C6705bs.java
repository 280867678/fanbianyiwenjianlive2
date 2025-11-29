package com.xiaomi.push.service;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.bs */
/* loaded from: classes2.dex */
public class C6705bs extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ XMPushService f26011a;

    /* renamed from: a */
    final /* synthetic */ String f26012a;

    /* renamed from: a */
    final /* synthetic */ byte[] f26013a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6705bs(XMPushService xMPushService, int i, String str, byte[] bArr) {
        super(i);
        this.f26011a = xMPushService;
        this.f26012a = str;
        this.f26013a = bArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "send mi push message";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        try {
            C6747y.m433a(this.f26011a, this.f26012a, this.f26013a);
        } catch (C6497fw e) {
            AbstractC6188c.m3170a(e);
            this.f26011a.m888a(10, e);
        }
    }
}
