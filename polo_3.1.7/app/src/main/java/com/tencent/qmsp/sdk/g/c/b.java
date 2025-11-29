package com.tencent.qmsp.sdk.g.c;

import android.content.Context;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.g.c.c;

/* loaded from: classes2.dex */
public class b implements com.tencent.qmsp.sdk.base.b, c.b {

    /* renamed from: a  reason: collision with root package name */
    public c f6646a;

    /* renamed from: b  reason: collision with root package name */
    public IVendorCallback f6647b;

    @Override // com.tencent.qmsp.sdk.base.b
    public String a() {
        String a2;
        return (e() && (a2 = this.f6646a.a()) != null) ? a2 : "";
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f6647b = iVendorCallback;
        this.f6646a = new c(context, this);
    }

    @Override // com.tencent.qmsp.sdk.g.c.c.b
    public void a(c cVar) {
        try {
            if (this.f6647b != null) {
                this.f6647b.onResult(e(), b(), a());
            }
        } catch (Exception unused) {
            IVendorCallback iVendorCallback = this.f6647b;
            if (iVendorCallback != null) {
                iVendorCallback.onResult(false, null, null);
            }
        }
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public String b() {
        String c2;
        return (e() && (c2 = this.f6646a.c()) != null) ? c2 : "";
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
        c cVar = this.f6646a;
        if (cVar != null) {
            return cVar.b();
        }
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void f() {
        c cVar = this.f6646a;
        if (cVar != null) {
            cVar.d();
        }
    }
}
