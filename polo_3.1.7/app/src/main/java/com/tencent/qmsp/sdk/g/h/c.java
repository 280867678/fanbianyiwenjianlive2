package com.tencent.qmsp.sdk.g.h;

import android.content.Context;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.base.b;
import com.tencent.qmsp.sdk.g.h.b;

/* loaded from: classes2.dex */
public class c implements b, b.AbstractC0062b {

    /* renamed from: a  reason: collision with root package name */
    public IVendorCallback f6705a;

    /* renamed from: b  reason: collision with root package name */
    public b f6706b;

    @Override // com.tencent.qmsp.sdk.base.b
    public String a() {
        String b2;
        return (e() && (b2 = this.f6706b.b()) != null) ? b2 : "";
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f6705a = iVendorCallback;
        this.f6706b = new b(context, this);
        this.f6706b.c();
    }

    @Override // com.tencent.qmsp.sdk.g.h.b.AbstractC0062b
    public void a(b bVar) {
        IVendorCallback iVendorCallback = this.f6705a;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(e(), b(), a());
        }
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public String b() {
        String a2;
        return (e() && (a2 = this.f6706b.a()) != null) ? a2 : "";
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void c() {
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public boolean d() {
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public boolean e() {
        b bVar = this.f6706b;
        if (bVar != null) {
            return bVar.d();
        }
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void f() {
        b bVar = this.f6706b;
        if (bVar != null) {
            bVar.e();
        }
    }
}
