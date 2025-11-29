package com.alipay.android.phone.mrpc.core;

import android.os.Looper;
import com.alipay.android.phone.mrpc.core.p087a.C1332d;
import com.alipay.android.phone.mrpc.core.p087a.C1333e;
import com.alipay.mobile.framework.service.annotation.OperationType;
import com.alipay.mobile.framework.service.annotation.ResetCookie;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.alipay.android.phone.mrpc.core.z */
/* loaded from: classes.dex */
public final class C1366z {

    /* renamed from: a */
    private static final ThreadLocal<Object> f9458a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Map<String, Object>> f9459b = new ThreadLocal<>();

    /* renamed from: c */
    private byte f9460c = 0;

    /* renamed from: d */
    private AtomicInteger f9461d = new AtomicInteger();

    /* renamed from: e */
    private C1364x f9462e;

    public C1366z(C1364x xVar) {
        this.f9462e = xVar;
    }

    /* renamed from: a */
    public final Object m29217a(Method method, Object[] objArr) {
        if (!(Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper())) {
            OperationType operationType = (OperationType) method.getAnnotation(OperationType.class);
            boolean z = method.getAnnotation(ResetCookie.class) != null;
            Type genericReturnType = method.getGenericReturnType();
            method.getAnnotations();
            f9458a.set(null);
            f9459b.set(null);
            if (operationType != null) {
                String value = operationType.value();
                int incrementAndGet = this.f9461d.incrementAndGet();
                try {
                    if (this.f9460c == 0) {
                        C1333e eVar = new C1333e(incrementAndGet, value, objArr);
                        if (f9459b.get() != null) {
                            eVar.mo29293a(f9459b.get());
                        }
                        byte[] a = eVar.mo29294a();
                        f9459b.set(null);
                        Object a2 = new C1332d(genericReturnType, (byte[]) new C1349j(this.f9462e.m29219a(), method, incrementAndGet, value, a, z).mo29221a()).mo29295a();
                        if (genericReturnType != Void.TYPE) {
                            f9458a.set(a2);
                        }
                    }
                    return f9458a.get();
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
