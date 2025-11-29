package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ObjectArrays;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public final class SimpleTimeLimiter implements TimeLimiter {

    /* renamed from: a */
    public final ExecutorService f26664a;

    /* renamed from: com.google.common.util.concurrent.SimpleTimeLimiter$1 */
    /* loaded from: classes2.dex */
    public class C39401 implements InvocationHandler {

        /* renamed from: a */
        public final /* synthetic */ Object f26665a;

        /* renamed from: b */
        public final /* synthetic */ long f26666b;

        /* renamed from: c */
        public final /* synthetic */ TimeUnit f26667c;

        /* renamed from: d */
        public final /* synthetic */ Set f26668d;
        public final /* synthetic */ SimpleTimeLimiter this$0;

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, final Method method, final Object[] objArr) throws Throwable {
            return this.this$0.m16727a(new Callable<Object>() { // from class: com.google.common.util.concurrent.SimpleTimeLimiter.1.1
                @Override // java.util.concurrent.Callable
                public Object call() throws Exception {
                    try {
                        return method.invoke(C39401.this.f26665a, objArr);
                    } catch (InvocationTargetException e) {
                        SimpleTimeLimiter.m16728a(e, false);
                        throw null;
                    }
                }
            }, this.f26666b, this.f26667c, this.f26668d.contains(method));
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Exception m16728a(Exception exc, boolean z) throws Exception {
        m16726b(exc, z);
        throw null;
    }

    /* renamed from: b */
    public static Exception m16726b(Exception exc, boolean z) throws Exception {
        Throwable cause = exc.getCause();
        if (cause != null) {
            if (z) {
                cause.setStackTrace((StackTraceElement[]) ObjectArrays.m17886a(cause.getStackTrace(), exc.getStackTrace(), StackTraceElement.class));
            }
            if (cause instanceof Exception) {
                throw ((Exception) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw exc;
            }
        } else {
            throw exc;
        }
    }

    /* renamed from: a */
    public final <T> T m16727a(Callable<T> callable, long j, TimeUnit timeUnit, boolean z) throws Exception {
        Preconditions.m19035a(callable);
        Preconditions.m19035a(timeUnit);
        m16730a(j);
        Future<T> submit = this.f26664a.submit(callable);
        try {
            if (!z) {
                return (T) Uninterruptibles.m16703a(submit, j, timeUnit);
            }
            try {
                return submit.get(j, timeUnit);
            } catch (InterruptedException e) {
                submit.cancel(true);
                throw e;
            }
        } catch (ExecutionException e2) {
            m16726b(e2, true);
            throw null;
        } catch (TimeoutException e3) {
            submit.cancel(true);
            throw new UncheckedTimeoutException(e3);
        }
    }

    /* renamed from: a */
    public static void m16730a(long j) {
        Preconditions.m19027a(j > 0, "timeout must be positive: %s", j);
    }
}
