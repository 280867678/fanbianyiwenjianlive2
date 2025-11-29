package com.alipay.android.phone.mrpc.core;

import android.os.Looper;
import com.alipay.android.phone.mrpc.core.p181a.C1772d;
import com.alipay.android.phone.mrpc.core.p181a.C1773e;
import com.alipay.mobile.framework.service.annotation.OperationType;
import com.alipay.mobile.framework.service.annotation.ResetCookie;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.alipay.android.phone.mrpc.core.z */
/* loaded from: classes.dex */
public final class C1806z {

    /* renamed from: a */
    private static final ThreadLocal<Object> f8052a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Map<String, Object>> f8053b = new ThreadLocal<>();

    /* renamed from: c */
    private byte f8054c = 0;

    /* renamed from: d */
    private AtomicInteger f8055d = new AtomicInteger();

    /* renamed from: e */
    private C1804x f8056e;

    public C1806z(C1804x xVar) {
        this.f8056e = xVar;
    }

    /* renamed from: a */
    public final Object m16732a(Method method, Object[] objArr) {
        if (!(Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper())) {
            OperationType operationType = (OperationType) method.getAnnotation(OperationType.class);
            boolean z = method.getAnnotation(ResetCookie.class) != null;
            Type genericReturnType = method.getGenericReturnType();
            method.getAnnotations();
            f8052a.set(null);
            f8053b.set(null);
            if (operationType != null) {
                String value = operationType.value();
                int incrementAndGet = this.f8055d.incrementAndGet();
                try {
                    if (this.f8054c == 0) {
                        C1773e eVar = new C1773e(incrementAndGet, value, objArr);
                        if (f8053b.get() != null) {
                            eVar.mo16808a(f8053b.get());
                        }
                        byte[] a = eVar.mo16809a();
                        f8053b.set(null);
                        Object a2 = new C1772d(genericReturnType, (byte[]) new C1789j(this.f8056e.m16734a(), method, incrementAndGet, value, a, z).mo16736a()).mo16810a();
                        if (genericReturnType != Void.TYPE) {
                            f8052a.set(a2);
                        }
                    }
                    return f8052a.get();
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
