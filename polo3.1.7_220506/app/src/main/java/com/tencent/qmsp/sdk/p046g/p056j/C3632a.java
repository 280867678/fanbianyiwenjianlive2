package com.tencent.qmsp.sdk.p046g.p056j;

import android.content.Context;
import com.tencent.qmsp.sdk.base.AbstractC3502b;
import com.tencent.qmsp.sdk.base.C3503c;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import java.lang.reflect.Method;

/* renamed from: com.tencent.qmsp.sdk.g.j.a */
/* loaded from: classes2.dex */
public class C3632a implements AbstractC3502b {

    /* renamed from: b */
    public static Class f10726b;

    /* renamed from: c */
    public static Object f10727c;

    /* renamed from: d */
    public static Method f10728d;

    /* renamed from: e */
    public static Method f10729e;

    /* renamed from: a */
    public Context f10730a;

    public C3632a() {
        try {
            C3503c.m12334c("xm start");
            f10726b = Class.forName("com.android.id.impl.IdProviderImpl");
            f10727c = f10726b.newInstance();
            f10728d = f10726b.getMethod("getOAID", Context.class);
            f10729e = f10726b.getMethod("getAAID", Context.class);
        } catch (Exception e) {
            C3503c.m12337a("xm reflect exception!" + e);
        }
    }

    /* renamed from: a */
    private String m12007a(Context context, Object obj, Method method) {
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

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public String mo12009a() {
        Method method;
        Object obj = f10727c;
        if (obj == null || (method = f10728d) == null) {
            return null;
        }
        return m12007a(this.f10730a, obj, method);
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public void mo12008a(Context context, IVendorCallback iVendorCallback) {
        this.f10730a = context;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: b */
    public String mo12006b() {
        Method method;
        Object obj = f10727c;
        if (obj == null || (method = f10729e) == null) {
            return null;
        }
        return m12007a(this.f10730a, obj, method);
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: c */
    public void mo12005c() {
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: d */
    public boolean mo12004d() {
        return true;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: e */
    public boolean mo12003e() {
        return (f10726b == null || f10727c == null) ? false : true;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: f */
    public void mo12002f() {
    }
}
