package com.tencent.qmsp.sdk.p046g.p054h;

import android.content.Context;
import com.tencent.qmsp.sdk.base.AbstractC3502b;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.p046g.p054h.C3626b;

/* renamed from: com.tencent.qmsp.sdk.g.h.c */
/* loaded from: classes2.dex */
public class C3629c implements AbstractC3502b, C3626b.AbstractC3628b {

    /* renamed from: a */
    public IVendorCallback f10722a;

    /* renamed from: b */
    public C3626b f10723b;

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public String mo12009a() {
        String b;
        return (mo12003e() && (b = this.f10723b.m12016b()) != null) ? b : "";
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public void mo12008a(Context context, IVendorCallback iVendorCallback) {
        this.f10722a = iVendorCallback;
        this.f10723b = new C3626b(context, this);
        this.f10723b.m12015c();
    }

    @Override // com.tencent.qmsp.sdk.p046g.p054h.C3626b.AbstractC3628b
    /* renamed from: a */
    public void mo12012a(C3626b bVar) {
        IVendorCallback iVendorCallback = this.f10722a;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(mo12003e(), mo12006b(), mo12009a());
        }
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: b */
    public String mo12006b() {
        String a;
        return (mo12003e() && (a = this.f10723b.m12017a()) != null) ? a : "";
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
        C3626b bVar = this.f10723b;
        if (bVar != null) {
            return bVar.m12014d();
        }
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: f */
    public void mo12002f() {
        C3626b bVar = this.f10723b;
        if (bVar != null) {
            bVar.m12013e();
        }
    }
}
