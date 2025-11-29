package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.C6295ab;
import com.xiaomi.push.C6487fm;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.cc */
/* loaded from: classes2.dex */
public class C6716cc extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ XMPushService f26026a;

    /* renamed from: a */
    final /* synthetic */ String f26027a;

    /* renamed from: a */
    final /* synthetic */ byte[] f26028a;

    /* renamed from: b */
    final /* synthetic */ int f26029b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6716cc(XMPushService xMPushService, int i, int i2, byte[] bArr, String str) {
        super(i);
        this.f26026a = xMPushService;
        this.f26029b = i2;
        this.f26028a = bArr;
        this.f26027a = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "clear account cache.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        C6487fm fmVar;
        C6733m.m485a((Context) this.f26026a);
        C6671av.m655a().m645a("5");
        C6295ab.m2698a(this.f26029b);
        fmVar = this.f26026a.f25777a;
        fmVar.m1848c(C6487fm.m1857a());
        this.f26026a.m858a(this.f26028a, this.f26027a);
    }
}
