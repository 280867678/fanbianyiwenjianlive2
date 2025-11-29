package io.reactivex.android.plugins;

import io.reactivex.Scheduler;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class RxAndroidPlugins {

    /* renamed from: a */
    public static volatile Function<Callable<Scheduler>, Scheduler> f35536a;

    /* renamed from: b */
    public static volatile Function<Scheduler, Scheduler> f35537b;

    public RxAndroidPlugins() {
        throw new AssertionError("No instances.");
    }

    /* renamed from: a */
    public static Scheduler m5653a(Scheduler scheduler) {
        if (scheduler != null) {
            Function<Scheduler, Scheduler> function = f35537b;
            return function == null ? scheduler : (Scheduler) m5652a(function, scheduler);
        }
        throw new NullPointerException("scheduler == null");
    }

    /* renamed from: b */
    public static Scheduler m5649b(Callable<Scheduler> callable) {
        if (callable != null) {
            Function<Callable<Scheduler>, Scheduler> function = f35536a;
            if (function == null) {
                return m5650a(callable);
            }
            return m5651a(function, callable);
        }
        throw new NullPointerException("scheduler == null");
    }

    /* renamed from: a */
    public static Scheduler m5650a(Callable<Scheduler> callable) {
        try {
            Scheduler call = callable.call();
            if (call != null) {
                return call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            Exceptions.m5629a(th);
            throw null;
        }
    }

    /* renamed from: a */
    public static Scheduler m5651a(Function<Callable<Scheduler>, Scheduler> function, Callable<Scheduler> callable) {
        Scheduler scheduler = (Scheduler) m5652a((Function<Callable<Scheduler>, Object>) function, callable);
        if (scheduler != null) {
            return scheduler;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    /* renamed from: a */
    public static <T, R> R m5652a(Function<T, R> function, T t) {
        try {
            return function.apply(t);
        } catch (Throwable th) {
            Exceptions.m5629a(th);
            throw null;
        }
    }
}
