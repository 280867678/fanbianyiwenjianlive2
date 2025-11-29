package io.reactivex.disposables;

import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.p468c.AbstractC17767a;
import java.util.concurrent.Future;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.disposables.c */
/* loaded from: classes3.dex */
public final class C17790c {
    private C17790c() {
        throw new IllegalStateException("No instances!");
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17789b m17126a(@AbstractC17758e Runnable runnable) {
        C17871a.m16931a(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17789b m17127a(@AbstractC17758e AbstractC17767a aVar) {
        C17871a.m16931a(aVar, "run is null");
        return new ActionDisposable(aVar);
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17789b m17125a(@AbstractC17758e Future<?> future) {
        C17871a.m16931a(future, "future is null");
        return m17124a(future, true);
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17789b m17124a(@AbstractC17758e Future<?> future, boolean z) {
        C17871a.m16931a(future, "future is null");
        return new FutureDisposable(future, z);
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17789b m17123a(@AbstractC17758e AbstractC20361d dVar) {
        C17871a.m16931a(dVar, "subscription is null");
        return new SubscriptionDisposable(dVar);
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17789b m17128a() {
        return m17126a(Functions.f56465b);
    }

    @AbstractC17758e
    /* renamed from: b */
    public static AbstractC17789b m17122b() {
        return EmptyDisposable.INSTANCE;
    }
}
