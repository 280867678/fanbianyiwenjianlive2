package com.tencent.qmsp.sdk.g.j;

import android.content.Context;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.base.b;
import com.tencent.qmsp.sdk.base.c;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class a implements b {

    /* renamed from: b  reason: collision with root package name */
    public static Class f6709b;

    /* renamed from: c  reason: collision with root package name */
    public static Object f6710c;

    /* renamed from: d  reason: collision with root package name */
    public static Method f6711d;

    /* renamed from: e  reason: collision with root package name */
    public static Method f6712e;

    /* renamed from: a  reason: collision with root package name */
    public Context f6713a;

    public a() {
        try {
            c.c("xm start");
            f6709b = Class.forName("com.android.id.impl.IdProviderImpl");
            f6710c = f6709b.newInstance();
            f6711d = f6709b.getMethod("getOAID", Context.class);
            f6712e = f6709b.getMethod("getAAID", Context.class);
        } catch (Exception e2) {
            c.a("xm reflect exception!" + e2);
        }
    }

    private String a(Context context, Object obj, Method method) {
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(obj, context);
            if (invoke != null) {
                return (String) invoke;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public String a() {
        Method method;
        Object obj = f6710c;
        if (obj == null || (method = f6711d) == null) {
            return null;
        }
        return a(this.f6713a, obj, method);
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f6713a = context;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public String b() {
        Method method;
        Object obj = f6710c;
        if (obj == null || (method = f6712e) == null) {
            return null;
        }
        return a(this.f6713a, obj, method);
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
        return (f6709b == null || f6710c == null) ? false : true;
    }

    @Override // com.tencent.qmsp.sdk.base.b
    public void f() {
    }
}
