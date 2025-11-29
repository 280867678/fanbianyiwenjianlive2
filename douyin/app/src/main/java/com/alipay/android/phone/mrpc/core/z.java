package com.alipay.android.phone.mrpc.core;

import android.os.Looper;
import com.alipay.android.phone.mrpc.core.a.d;
import com.alipay.android.phone.mrpc.core.a.e;
import com.alipay.mobile.framework.service.annotation.OperationType;
import com.alipay.mobile.framework.service.annotation.ResetCookie;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<Object> f3084a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<Map<String, Object>> f3085b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    private byte f3086c = 0;

    /* renamed from: d  reason: collision with root package name */
    private AtomicInteger f3087d = new AtomicInteger();
    private x e;

    public z(x xVar) {
        this.e = xVar;
    }

    public final Object a(Method method, Object[] objArr) {
        if (!(Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper())) {
            OperationType operationType = (OperationType) method.getAnnotation(OperationType.class);
            boolean z = method.getAnnotation(ResetCookie.class) != null;
            Type genericReturnType = method.getGenericReturnType();
            method.getAnnotations();
            f3084a.set(null);
            f3085b.set(null);
            if (operationType != null) {
                String value = operationType.value();
                int incrementAndGet = this.f3087d.incrementAndGet();
                try {
                    if (this.f3086c == 0) {
                        e eVar = new e(incrementAndGet, value, objArr);
                        if (f3085b.get() != null) {
                            eVar.a(f3085b.get());
                        }
                        byte[] a2 = eVar.a();
                        f3085b.set(null);
                        Object a3 = new d(genericReturnType, (byte[]) new j(this.e.a(), method, incrementAndGet, value, a2, z).a()).a();
                        if (genericReturnType != Void.TYPE) {
                            f3084a.set(a3);
                        }
                    }
                    return f3084a.get();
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
