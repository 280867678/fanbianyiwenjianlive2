package com.tencent.qmsp.sdk.g.g;

import android.content.Context;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.base.b;

/* loaded from: classes2.dex */
public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    public Context f6686a = null;

    /* renamed from: b  reason: collision with root package name */
    public IVendorCallback f6687b = null;

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(1000L);
                if (c.this.f6687b != null) {
                    c.this.f6687b.onResult(b.a(), b.a(c.this.f6686a), b.b(c.this.f6686a));
                }
            } catch (Exception e2) {
                if (c.this.f6687b != null) {
                    c.this.f6687b.onResult(false, null, null);
                }
                e2.printStackTrace();
            }
        }
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public String a() {
        return "";
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f6686a = context;
        this.f6687b = iVendorCallback;
        b.c(context);
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public String b() {
        return "";
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void c() {
        new Thread(new a()).start();
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public boolean d() {
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public boolean e() {
        return b.a();
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void f() {
    }
}
