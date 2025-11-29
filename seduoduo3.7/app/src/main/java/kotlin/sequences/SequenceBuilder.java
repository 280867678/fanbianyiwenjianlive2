package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlin.sequences.SequenceBuilderIterator */
/* loaded from: classes.dex */
public final class SequenceBuilder<T> extends SequenceScope<T> implements Iterator<T>, Continuation<Unit>, KMarkers {

    /* renamed from: a */
    public int f40747a;

    /* renamed from: b */
    public T f40748b;

    /* renamed from: c */
    public Iterator<? extends T> f40749c;
    @Nullable

    /* renamed from: d */
    public Continuation<? super Unit> f40750d;

    /* renamed from: a */
    public final void m3782a(@Nullable Continuation<? super Unit> continuation) {
        this.f40750d = continuation;
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    /* renamed from: c */
    public CoroutineContext mo3781c() {
        return EmptyCoroutineContext.f40429a;
    }

    /* renamed from: d */
    public final T m3780d() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i = this.f40747a;
            if (i != 0) {
                if (i == 1) {
                    Iterator<? extends T> it = this.f40749c;
                    Intrinsics.m3934a(it);
                    if (it.hasNext()) {
                        this.f40747a = 2;
                        return true;
                    }
                    this.f40749c = null;
                } else if (i == 2 || i == 3) {
                    return true;
                } else {
                    if (i == 4) {
                        return false;
                    }
                    throw m3784a();
                }
            }
            this.f40747a = 5;
            Continuation<? super Unit> continuation = this.f40750d;
            Intrinsics.m3934a(continuation);
            this.f40750d = null;
            Unit unit = Unit.f40224a;
            Result.Companion companion = Result.f40189a;
            Result.m4415b(unit);
            continuation.mo3783a(unit);
        }
    }

    @Override // java.util.Iterator
    public T next() {
        int i = this.f40747a;
        if (i == 0 || i == 1) {
            return m3780d();
        }
        if (i == 2) {
            this.f40747a = 1;
            Iterator<? extends T> it = this.f40749c;
            Intrinsics.m3934a(it);
            return it.next();
        } else if (i == 3) {
            this.f40747a = 0;
            T t = this.f40748b;
            this.f40748b = null;
            return t;
        } else {
            throw m3784a();
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: a */
    public final Throwable m3784a() {
        int i = this.f40747a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f40747a);
    }

    @Override // kotlin.sequences.SequenceScope
    @Nullable
    /* renamed from: a */
    public Object mo3779a(T t, @NotNull Continuation<? super Unit> continuation) {
        this.f40748b = t;
        this.f40747a = 3;
        this.f40750d = continuation;
        Object a = IntrinsicsKt__IntrinsicsKt.m4014a();
        if (a == IntrinsicsKt__IntrinsicsKt.m4014a()) {
            DebugProbes.m3997c(continuation);
        }
        return a == IntrinsicsKt__IntrinsicsKt.m4014a() ? a : Unit.f40224a;
    }

    @Override // kotlin.sequences.SequenceScope
    @Nullable
    /* renamed from: a */
    public Object mo3778a(@NotNull Iterator<? extends T> it, @NotNull Continuation<? super Unit> continuation) {
        if (!it.hasNext()) {
            return Unit.f40224a;
        }
        this.f40749c = it;
        this.f40747a = 2;
        this.f40750d = continuation;
        Object a = IntrinsicsKt__IntrinsicsKt.m4014a();
        if (a == IntrinsicsKt__IntrinsicsKt.m4014a()) {
            DebugProbes.m3997c(continuation);
        }
        return a == IntrinsicsKt__IntrinsicsKt.m4014a() ? a : Unit.f40224a;
    }

    @Override // kotlin.coroutines.Continuation
    /* renamed from: a */
    public void mo3783a(@NotNull Object obj) {
        ResultKt.m4412a(obj);
        this.f40747a = 4;
    }
}
