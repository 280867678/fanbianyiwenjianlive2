package com.tencent.qmsp.sdk.g.d;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.base.b;
import com.tencent.qmsp.sdk.base.f;

/* loaded from: classes2.dex */
public class e implements b, c {

    /* renamed from: a  reason: collision with root package name */
    public b f6664a;

    /* renamed from: b  reason: collision with root package name */
    public Context f6665b;

    /* renamed from: c  reason: collision with root package name */
    public IVendorCallback f6666c;

    @Override // com.tencent.qmsp.sdk.base.b
    public String a() {
        String b2;
        return (!e() || (b2 = this.f6664a.b()) == null) ? "" : b2;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        if (b.a(context)) {
            String a2 = f.a(context);
            if (!TextUtils.isEmpty(a2)) {
                b.a(context, a2);
            }
            this.f6664a = new b(context, this);
            this.f6666c = iVendorCallback;
            this.f6665b = context;
        }
    }

    @Override // com.tencent.qmsp.sdk.g.d.c
    public void a(boolean z) {
        IVendorCallback iVendorCallback = this.f6666c;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(e(), b(), a());
        }
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public String b() {
        String a2;
        return (!e() || (a2 = this.f6664a.a()) == null) ? "" : a2;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void c() {
        b bVar = this.f6664a;
        if (bVar != null) {
            bVar.a(f.a(this.f6665b));
        } else {
            g();
        }
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public boolean d() {
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public boolean e() {
        b bVar = this.f6664a;
        if (bVar != null) {
            return bVar.c();
        }
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void f() {
        b bVar = this.f6664a;
        if (bVar != null) {
            bVar.d();
        }
    }

    @Override // com.tencent.qmsp.sdk.g.d.c
    public void g() {
        IVendorCallback iVendorCallback = this.f6666c;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(false, "", "");
        }
    }
}
