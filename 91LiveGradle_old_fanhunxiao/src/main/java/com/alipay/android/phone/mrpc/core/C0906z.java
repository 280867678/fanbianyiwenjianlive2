package com.alipay.android.phone.mrpc.core;

import android.os.Looper;
import com.alipay.android.phone.mrpc.core.p039a.C0872d;
import com.alipay.android.phone.mrpc.core.p039a.C0873e;
import com.alipay.mobile.framework.service.annotation.OperationType;
import com.alipay.mobile.framework.service.annotation.ResetCookie;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.alipay.android.phone.mrpc.core.z */
public final class C0906z {

    /* renamed from: a */
    private static final ThreadLocal<Object> f850a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Map<String, Object>> f851b = new ThreadLocal<>();

    /* renamed from: c */
    private byte f852c = 0;

    /* renamed from: d */
    private AtomicInteger f853d;

    /* renamed from: e */
    private C0904x f854e;

    public C0906z(C0904x xVar) {
        this.f854e = xVar;
        this.f853d = new AtomicInteger();
    }

    /* renamed from: a */
    public final Object mo12588a(Method method, Object[] objArr) {
        if (!(Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper())) {
            OperationType operationType = (OperationType) method.getAnnotation(OperationType.class);
            boolean z = method.getAnnotation(ResetCookie.class) != null;
            Type genericReturnType = method.getGenericReturnType();
            method.getAnnotations();
            f850a.set(null);
            f851b.set(null);
            if (operationType != null) {
                String value = operationType.value();
                int incrementAndGet = this.f853d.incrementAndGet();
                try {
                    if (this.f852c == 0) {
                        C0873e eVar = new C0873e(incrementAndGet, value, objArr);
                        if (f851b.get() != null) {
                            eVar.mo12521a(f851b.get());
                        }
                        byte[] a = eVar.mo12522a();
                        f851b.set(null);
                        Object a2 = new C0872d(genericReturnType, (byte[]) new C0889j(this.f854e.mo12585a(), method, incrementAndGet, value, a, z).mo12553a()).mo12520a();
                        if (genericReturnType != Void.TYPE) {
                            f850a.set(a2);
                        }
                    }
                    return f850a.get();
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
