package com.alipay.android.phone.mrpc.core;

import android.os.Looper;
import com.alipay.android.phone.mrpc.core.p059a.C2629d;
import com.alipay.android.phone.mrpc.core.p059a.C2630e;
import com.alipay.mobile.framework.service.annotation.OperationType;
import com.alipay.mobile.framework.service.annotation.ResetCookie;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.alipay.android.phone.mrpc.core.z */
/* loaded from: classes2.dex */
public final class C2663z {

    /* renamed from: a */
    private static final ThreadLocal<Object> f5230a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Map<String, Object>> f5231b = new ThreadLocal<>();

    /* renamed from: c */
    private byte f5232c = 0;

    /* renamed from: d */
    private AtomicInteger f5233d = new AtomicInteger();

    /* renamed from: e */
    private C2661x f5234e;

    public C2663z(C2661x xVar) {
        this.f5234e = xVar;
    }

    /* renamed from: a */
    public final Object m67107a(Method method, Object[] objArr) {
        if (!(Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper())) {
            OperationType operationType = (OperationType) method.getAnnotation(OperationType.class);
            boolean z = method.getAnnotation(ResetCookie.class) != null;
            Type genericReturnType = method.getGenericReturnType();
            method.getAnnotations();
            f5230a.set(null);
            f5231b.set(null);
            if (operationType != null) {
                String value = operationType.value();
                int incrementAndGet = this.f5233d.incrementAndGet();
                try {
                    if (this.f5232c == 0) {
                        C2630e eVar = new C2630e(incrementAndGet, value, objArr);
                        if (f5231b.get() != null) {
                            eVar.mo67183a(f5231b.get());
                        }
                        byte[] a = eVar.mo67184a();
                        f5231b.set(null);
                        Object a2 = new C2629d(genericReturnType, (byte[]) new C2646j(this.f5234e.m67109a(), method, incrementAndGet, value, a, z).mo67111a()).mo67185a();
                        if (genericReturnType != Void.TYPE) {
                            f5230a.set(a2);
                        }
                    }
                    return f5230a.get();
                } catch (RpcException e) {
                    e.setOperationType(value);
                    throw e;
                }
            } else {
                throw new IllegalStateException("OperationType must be set.");
            }
        } else {
            throw new IllegalThreadStateException("can't in main thread call rpc .");
        }
    }
}
