package com.tencent.qmsp.sdk.p046g.p050d;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.qmsp.sdk.base.AbstractC3502b;
import com.tencent.qmsp.sdk.base.C3507f;
import com.tencent.qmsp.sdk.base.IVendorCallback;

/* renamed from: com.tencent.qmsp.sdk.g.d.e */
/* loaded from: classes2.dex */
public class C3605e implements AbstractC3502b, AbstractC3603c {

    /* renamed from: a */
    public C3601b f10681a;

    /* renamed from: b */
    public Context f10682b;

    /* renamed from: c */
    public IVendorCallback f10683c;

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public String mo12009a() {
        String b;
        return (!mo12003e() || (b = this.f10681a.m12057b()) == null) ? "" : b;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public void mo12008a(Context context, IVendorCallback iVendorCallback) {
        if (C3601b.m12062a(context)) {
            String a = C3507f.m12327a(context);
            if (!TextUtils.isEmpty(a)) {
                C3601b.m12061a(context, a);
            }
            this.f10681a = new C3601b(context, this);
            this.f10683c = iVendorCallback;
            this.f10682b = context;
        }
    }

    @Override // com.tencent.qmsp.sdk.p046g.p050d.AbstractC3603c
    /* renamed from: a */
    public void mo12052a(boolean z) {
        IVendorCallback iVendorCallback = this.f10683c;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(mo12003e(), mo12006b(), mo12009a());
        }
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: b */
    public String mo12006b() {
        String a;
        return (!mo12003e() || (a = this.f10681a.m12063a()) == null) ? "" : a;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: c */
    public void mo12005c() {
        C3601b bVar = this.f10681a;
        if (bVar != null) {
            bVar.m12058a(C3507f.m12327a(this.f10682b));
        } else {
            mo12051g();
        }
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: d */
    public boolean mo12004d() {
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: e */
    public boolean mo12003e() {
        C3601b bVar = this.f10681a;
        if (bVar != null) {
            return bVar.m12056c();
        }
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: f */
    public void mo12002f() {
        C3601b bVar = this.f10681a;
        if (bVar != null) {
            bVar.m12055d();
        }
    }

    @Override // com.tencent.qmsp.sdk.p046g.p050d.AbstractC3603c
    /* renamed from: g */
    public void mo12051g() {
        IVendorCallback iVendorCallback = this.f10683c;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(false, "", "");
        }
    }
}
