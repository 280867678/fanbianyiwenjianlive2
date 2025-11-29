package com.tencent.qmsp.sdk.g.f;

import android.content.Context;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.base.b;
import com.tencent.qmsp.sdk.base.f;

/* loaded from: classes2.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    public Context f6682a;

    @Override // com.tencent.qmsp.sdk.base.b
    public String a() {
        return b.b(this.f6682a);
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f6682a = context;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public String b() {
        Context context = this.f6682a;
        return b.a(context, f.a(context));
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
        return b.a(this.f6682a);
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void f() {
    }
}
