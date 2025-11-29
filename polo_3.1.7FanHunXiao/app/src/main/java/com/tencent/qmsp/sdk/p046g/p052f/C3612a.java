package com.tencent.qmsp.sdk.p046g.p052f;

import android.content.Context;
import com.tencent.qmsp.sdk.base.AbstractC3502b;
import com.tencent.qmsp.sdk.base.C3507f;
import com.tencent.qmsp.sdk.base.IVendorCallback;

/* renamed from: com.tencent.qmsp.sdk.g.f.a */
/* loaded from: classes2.dex */
public class C3612a implements AbstractC3502b {

    /* renamed from: a */
    public Context f10699a;

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public String mo12009a() {
        return C3613b.m12033b(this.f10699a);
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public void mo12008a(Context context, IVendorCallback iVendorCallback) {
        this.f10699a = context;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: b */
    public String mo12006b() {
        Context context = this.f10699a;
        return C3613b.m12034a(context, C3507f.m12327a(context));
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: c */
    public void mo12005c() {
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: d */
    public boolean mo12004d() {
        return true;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: e */
    public boolean mo12003e() {
        return C3613b.m12035a(this.f10699a);
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: f */
    public void mo12002f() {
    }
}
