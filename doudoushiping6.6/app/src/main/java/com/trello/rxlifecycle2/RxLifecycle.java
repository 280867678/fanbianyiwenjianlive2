package com.trello.rxlifecycle2;

import com.trello.rxlifecycle2.internal.Preconditions;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p468c.AbstractC17784r;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nonnull;

/* loaded from: classes3.dex */
public class RxLifecycle {
    private RxLifecycle() {
        throw new AssertionError("No instances");
    }

    @Nonnull
    @CheckReturnValue
    public static <T, R> LifecycleTransformer<T> bindUntilEvent(@Nonnull AbstractC18590z<R> zVar, @Nonnull R r) {
        Preconditions.checkNotNull(zVar, "lifecycle == null");
        Preconditions.checkNotNull(r, "event == null");
        return bind(takeUntilEvent(zVar, r));
    }

    private static <R> AbstractC18590z<R> takeUntilEvent(AbstractC18590z<R> zVar, final R r) {
        return zVar.m15241c((AbstractC17784r<? super R>) new AbstractC17784r<R>() { // from class: com.trello.rxlifecycle2.RxLifecycle.1
            @Override // io.reactivex.p468c.AbstractC17784r
            public boolean test(R r2) throws Exception {
                return r2.equals(r);
            }
        });
    }

    @Nonnull
    @CheckReturnValue
    public static <T, R> LifecycleTransformer<T> bind(@Nonnull AbstractC18590z<R> zVar) {
        return new LifecycleTransformer<>(zVar);
    }

    @Nonnull
    @CheckReturnValue
    public static <T, R> LifecycleTransformer<T> bind(@Nonnull AbstractC18590z<R> zVar, @Nonnull AbstractC17774h<R, R> hVar) {
        Preconditions.checkNotNull(zVar, "lifecycle == null");
        Preconditions.checkNotNull(hVar, "correspondingEvents == null");
        return bind(takeUntilCorrespondingEvent(zVar.m15515H(), hVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <R> AbstractC18590z<Boolean> takeUntilCorrespondingEvent(AbstractC18590z<R> zVar, AbstractC17774h<R, R> hVar) {
        return AbstractC18590z.m15442a((AbstractC17740ae) zVar.m15181f(1L).m15073u((AbstractC17774h<? super R, ? extends R>) hVar), (AbstractC17740ae) zVar.m15203e(1L), (AbstractC17769c) new AbstractC17769c<R, R, Boolean>() { // from class: com.trello.rxlifecycle2.RxLifecycle.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.reactivex.p468c.AbstractC17769c
            public Boolean apply(R r, R r2) throws Exception {
                return Boolean.valueOf(r2.equals(r));
            }
        }).m15068w(Functions.RESUME_FUNCTION).m15241c((AbstractC17784r) Functions.SHOULD_COMPLETE);
    }
}
