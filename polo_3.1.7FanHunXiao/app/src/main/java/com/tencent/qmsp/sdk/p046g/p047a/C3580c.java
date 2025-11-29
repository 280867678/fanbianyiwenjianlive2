package com.tencent.qmsp.sdk.p046g.p047a;

import android.content.Context;
import android.os.IBinder;
import com.tencent.qmsp.sdk.base.AbstractC3502b;
import com.tencent.qmsp.sdk.base.IVendorCallback;

/* renamed from: com.tencent.qmsp.sdk.g.a.c */
/* loaded from: classes2.dex */
public class C3580c implements AbstractC3502b, AbstractC3579b {

    /* renamed from: a */
    public IVendorCallback f10640a;

    /* renamed from: d */
    public C3581d f10643d;

    /* renamed from: b */
    public String f10641b = "";

    /* renamed from: c */
    public String f10642c = "";

    /* renamed from: e */
    public boolean f10644e = false;

    /* renamed from: f */
    public boolean f10645f = false;

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public String mo12009a() {
        return this.f10641b;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public void mo12008a(Context context, IVendorCallback iVendorCallback) {
        this.f10640a = iVendorCallback;
        this.f10643d = new C3581d(context);
        this.f10643d.m12100a(this);
    }

    @Override // com.tencent.qmsp.sdk.p046g.p047a.AbstractC3579b
    /* renamed from: a */
    public void mo12103a(AbstractC3576a aVar) {
        try {
            this.f10641b = aVar.mo12106c();
            if (this.f10641b == null) {
                this.f10641b = "";
            }
        } catch (Exception unused) {
        }
        try {
            this.f10642c = aVar.mo12104h();
            if (this.f10642c == null) {
                this.f10642c = "";
            }
        } catch (Exception unused2) {
        }
        try {
            this.f10645f = aVar.mo12105g();
        } catch (Exception unused3) {
        }
        this.f10644e = true;
        IVendorCallback iVendorCallback = this.f10640a;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(this.f10645f, this.f10642c, this.f10641b);
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: b */
    public String mo12006b() {
        return this.f10642c;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: c */
    public void mo12005c() {
        this.f10643d.m12100a(this);
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: d */
    public boolean mo12004d() {
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: e */
    public boolean mo12003e() {
        return this.f10645f;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: f */
    public void mo12002f() {
        C3581d dVar;
        if (this.f10644e && (dVar = this.f10643d) != null) {
            dVar.m12101a();
        }
    }

    @Override // com.tencent.qmsp.sdk.p046g.p047a.AbstractC3579b
    /* renamed from: g */
    public void mo12102g() {
        IVendorCallback iVendorCallback = this.f10640a;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(false, null, null);
        }
    }
}
