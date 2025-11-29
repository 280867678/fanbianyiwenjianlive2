package com.alipay.android.phone.mrpc.core;

import android.os.Looper;
import com.alipay.android.phone.mrpc.core.p010a.C0918d;
import com.alipay.android.phone.mrpc.core.p010a.C0919e;
import com.alipay.mobile.framework.service.annotation.OperationType;
import com.alipay.mobile.framework.service.annotation.ResetCookie;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.alipay.android.phone.mrpc.core.z */
/* loaded from: classes.dex */
public final class C0952z {

    /* renamed from: a */
    private static final ThreadLocal<Object> f183a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Map<String, Object>> f184b = new ThreadLocal<>();

    /* renamed from: c */
    private byte f185c = 0;

    /* renamed from: d */
    private AtomicInteger f186d = new AtomicInteger();

    /* renamed from: e */
    private C0950x f187e;

    public C0952z(C0950x xVar) {
        this.f187e = xVar;
    }

    /* renamed from: a */
    public final Object m2413a(Method method, Object[] objArr) {
        if (!(Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper())) {
            OperationType operationType = (OperationType) method.getAnnotation(OperationType.class);
            boolean z = method.getAnnotation(ResetCookie.class) != null;
            Type genericReturnType = method.getGenericReturnType();
            method.getAnnotations();
            f183a.set(null);
            f184b.set(null);
            if (operationType != null) {
                String value = operationType.value();
                int incrementAndGet = this.f186d.incrementAndGet();
                try {
                    if (this.f185c == 0) {
                        C0919e eVar = new C0919e(incrementAndGet, value, objArr);
                        if (f184b.get() != null) {
                            eVar.mo2489a(f184b.get());
                        }
                        byte[] a = eVar.mo2490a();
                        f184b.set(null);
                        Object a2 = new C0918d(genericReturnType, (byte[]) new C0935j(this.f187e.m2415a(), method, incrementAndGet, value, a, z).mo2417a()).mo2491a();
                        if (genericReturnType != Void.TYPE) {
                            f183a.set(a2);
                        }
                    }
                    return f183a.get();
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
