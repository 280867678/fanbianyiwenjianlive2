package com.tencent.qmsp.sdk.g.e;

import android.content.Context;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.base.b;

/* loaded from: classes2.dex */
public class f implements b {

    /* renamed from: a  reason: collision with root package name */
    public Context f6681a;

    @Override // com.tencent.qmsp.sdk.base.b
    public String a() {
        return d.b(this.f6681a);
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f6681a = context;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public String b() {
        return d.a(this.f6681a);
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void c() {
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public boolean d() {
        return true;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public boolean e() {
        return d.a();
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void f() {
    }
}
