package com.lody.virtual.client.ipc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class LocalProxyUtils {

    /* renamed from: com.lody.virtual.client.ipc.LocalProxyUtils$1 */
    /* loaded from: classes2.dex */
    static class C44341 implements InvocationHandler {
        public final /* synthetic */ Object val$base;

        public C44341(Object obj) {
            this.val$base = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Throwable cause;
            Throwable cause2;
            try {
                return method.invoke(this.val$base, objArr);
            } finally {
                if (cause == null) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T genProxy(Class<T> cls, Object obj) {
        return obj;
    }
}
