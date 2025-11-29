package com.alipay.android.phone.mrpc.core;

import android.os.Looper;
import com.alipay.android.phone.mrpc.core.p318a.C2495d;
import com.alipay.android.phone.mrpc.core.p318a.C2496e;
import com.alipay.mobile.framework.service.annotation.OperationType;
import com.alipay.mobile.framework.service.annotation.ResetCookie;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.alipay.android.phone.mrpc.core.z */
/* loaded from: classes.dex */
public final class C2529z {

    /* renamed from: a */
    public static final ThreadLocal<Object> f8701a = new ThreadLocal<>();

    /* renamed from: b */
    public static final ThreadLocal<Map<String, Object>> f8702b = new ThreadLocal<>();

    /* renamed from: c */
    public byte f8703c = 0;

    /* renamed from: d */
    public AtomicInteger f8704d = new AtomicInteger();

    /* renamed from: e */
    public C2527x f8705e;

    public C2529z(C2527x xVar) {
        this.f8705e = xVar;
    }

    /* renamed from: a */
    public final Object m35824a(Method method, Object[] objArr) {
        if (!(Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper())) {
            OperationType operationType = (OperationType) method.getAnnotation(OperationType.class);
            boolean z = method.getAnnotation(ResetCookie.class) != null;
            Type genericReturnType = method.getGenericReturnType();
            method.getAnnotations();
            f8701a.set(null);
            f8702b.set(null);
            if (operationType != null) {
                String value = operationType.value();
                int incrementAndGet = this.f8704d.incrementAndGet();
                try {
                    if (this.f8703c == 0) {
                        C2496e eVar = new C2496e(incrementAndGet, value, objArr);
                        if (f8702b.get() != null) {
                            eVar.mo35900a(f8702b.get());
                        }
                        byte[] a = eVar.mo35901a();
                        f8702b.set(null);
                        Object a2 = new C2495d(genericReturnType, (byte[]) new C2512j(this.f8705e.m35826a(), method, incrementAndGet, value, a, z).mo35828a()).mo35902a();
                        if (genericReturnType != Void.TYPE) {
                            f8701a.set(a2);
                        }
                    }
                    return f8701a.get();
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
