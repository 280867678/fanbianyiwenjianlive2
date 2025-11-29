package com.tencent.qmsp.sdk.p046g.p049c;

import android.content.Context;
import com.tencent.qmsp.sdk.base.AbstractC3502b;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.p046g.p049c.C3595c;

/* renamed from: com.tencent.qmsp.sdk.g.c.b */
/* loaded from: classes2.dex */
public class C3594b implements AbstractC3502b, C3595c.AbstractC3597b {

    /* renamed from: a */
    public C3595c f10663a;

    /* renamed from: b */
    public IVendorCallback f10664b;

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public String mo12009a() {
        String a;
        return (mo12003e() && (a = this.f10663a.m12077a()) != null) ? a : "";
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public void mo12008a(Context context, IVendorCallback iVendorCallback) {
        this.f10664b = iVendorCallback;
        this.f10663a = new C3595c(context, this);
    }

    @Override // com.tencent.qmsp.sdk.p046g.p049c.C3595c.AbstractC3597b
    /* renamed from: a */
    public void mo12070a(C3595c cVar) {
        try {
            if (this.f10664b != null) {
                this.f10664b.onResult(mo12003e(), mo12006b(), mo12009a());
            }
        } catch (Exception unused) {
            IVendorCallback iVendorCallback = this.f10664b;
            if (iVendorCallback != null) {
                iVendorCallback.onResult(false, null, null);
            }
        }
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: b */
    public String mo12006b() {
        String c;
        return (mo12003e() && (c = this.f10663a.m12072c()) != null) ? c : "";
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: c */
    public void mo12005c() {
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: d */
    public boolean mo12004d() {
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: e */
    public boolean mo12003e() {
        C3595c cVar = this.f10663a;
        if (cVar != null) {
            return cVar.m12074b();
        }
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: f */
    public void mo12002f() {
        C3595c cVar = this.f10663a;
        if (cVar != null) {
            cVar.m12071d();
        }
    }
}
