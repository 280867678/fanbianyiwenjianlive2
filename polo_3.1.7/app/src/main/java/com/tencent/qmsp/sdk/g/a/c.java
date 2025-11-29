package com.tencent.qmsp.sdk.g.a;

import android.content.Context;
import android.os.IBinder;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.base.b;

/* loaded from: classes2.dex */
public class c implements b, b {

    /* renamed from: a  reason: collision with root package name */
    public IVendorCallback f6623a;

    /* renamed from: d  reason: collision with root package name */
    public d f6626d;

    /* renamed from: b  reason: collision with root package name */
    public String f6624b = "";

    /* renamed from: c  reason: collision with root package name */
    public String f6625c = "";

    /* renamed from: e  reason: collision with root package name */
    public boolean f6627e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6628f = false;

    @Override // com.tencent.qmsp.sdk.base.b
    public String a() {
        return this.f6624b;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f6623a = iVendorCallback;
        this.f6626d = new d(context);
        this.f6626d.a(this);
    }

    @Override // com.tencent.qmsp.sdk.g.a.b
    public void a(a aVar) {
        try {
            this.f6624b = aVar.c();
            if (this.f6624b == null) {
                this.f6624b = "";
            }
        } catch (Exception unused) {
        }
        try {
            this.f6625c = aVar.h();
            if (this.f6625c == null) {
                this.f6625c = "";
            }
        } catch (Exception unused2) {
        }
        try {
            this.f6628f = aVar.g();
        } catch (Exception unused3) {
        }
        this.f6627e = true;
        IVendorCallback iVendorCallback = this.f6623a;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(this.f6628f, this.f6625c, this.f6624b);
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public String b() {
        return this.f6625c;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void c() {
        this.f6626d.a(this);
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public boolean d() {
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public boolean e() {
        return this.f6628f;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void f() {
        d dVar;
        if (this.f6627e && (dVar = this.f6626d) != null) {
            dVar.a();
        }
    }

    @Override // com.tencent.qmsp.sdk.g.a.b
    public void g() {
        IVendorCallback iVendorCallback = this.f6623a;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(false, null, null);
        }
    }
}
