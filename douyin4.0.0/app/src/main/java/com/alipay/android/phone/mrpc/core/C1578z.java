package com.alipay.android.phone.mrpc.core;

import android.os.Looper;
import com.alipay.android.phone.mrpc.core.p094a.C1544d;
import com.alipay.android.phone.mrpc.core.p094a.C1545e;
import com.alipay.mobile.framework.service.annotation.OperationType;
import com.alipay.mobile.framework.service.annotation.ResetCookie;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.alipay.android.phone.mrpc.core.z */
/* loaded from: classes.dex */
public final class C1578z {

    /* renamed from: a */
    private static final ThreadLocal<Object> f10988a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Map<String, Object>> f10989b = new ThreadLocal<>();

    /* renamed from: c */
    private byte f10990c = 0;

    /* renamed from: d */
    private AtomicInteger f10991d = new AtomicInteger();

    /* renamed from: e */
    private C1576x f10992e;

    public C1578z(C1576x xVar) {
        this.f10992e = xVar;
    }

    /* renamed from: a */
    public final Object m33061a(Method method, Object[] objArr) {
        if (!(Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper())) {
            OperationType operationType = (OperationType) method.getAnnotation(OperationType.class);
            boolean z = method.getAnnotation(ResetCookie.class) != null;
            Type genericReturnType = method.getGenericReturnType();
            method.getAnnotations();
            f10988a.set(null);
            f10989b.set(null);
            if (operationType != null) {
                String value = operationType.value();
                int incrementAndGet = this.f10991d.incrementAndGet();
                try {
                    if (this.f10990c == 0) {
                        C1545e eVar = new C1545e(incrementAndGet, value, objArr);
                        if (f10989b.get() != null) {
                            eVar.mo33137a(f10989b.get());
                        }
                        byte[] a = eVar.mo33138a();
                        f10989b.set(null);
                        Object a2 = new C1544d(genericReturnType, (byte[]) new C1561j(this.f10992e.m33063a(), method, incrementAndGet, value, a, z).mo33065a()).mo33139a();
                        if (genericReturnType != Void.TYPE) {
                            f10988a.set(a2);
                        }
                    }
                    return f10988a.get();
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
