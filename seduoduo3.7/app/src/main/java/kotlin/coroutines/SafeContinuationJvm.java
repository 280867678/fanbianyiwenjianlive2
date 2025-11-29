package kotlin.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.PublishedApi;
import kotlin.coroutines.intrinsics.Intrinsics;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@PublishedApi
/* renamed from: kotlin.coroutines.SafeContinuation */
/* loaded from: classes.dex */
public final class SafeContinuationJvm<T> implements Continuation<T>, CoroutineStackFrame {

    /* renamed from: c */
    public volatile Object f40432c;

    /* renamed from: d */
    public final Continuation<T> f40433d;
    @NotNull

    /* renamed from: b */
    public static final Companion f40431b = new Companion(null);
    @Deprecated

    /* renamed from: a */
    public static final AtomicReferenceFieldUpdater<SafeContinuationJvm<?>, Object> f40430a = AtomicReferenceFieldUpdater.newUpdater(SafeContinuationJvm.class, Object.class, "c");

    /* compiled from: SafeContinuationJvm.kt */
    /* renamed from: kotlin.coroutines.SafeContinuation$Companion */
    /* loaded from: classes.dex */
    private static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // kotlin.coroutines.Continuation
    /* renamed from: a */
    public void mo3783a(@NotNull Object obj) {
        while (true) {
            Object obj2 = this.f40432c;
            Intrinsics coroutineSingletons = Intrinsics.UNDECIDED;
            if (obj2 == coroutineSingletons) {
                if (f40430a.compareAndSet(this, coroutineSingletons, obj)) {
                    return;
                }
            } else if (obj2 != IntrinsicsKt__IntrinsicsKt.m4014a()) {
                throw new IllegalStateException("Already resumed");
            } else if (f40430a.compareAndSet(this, IntrinsicsKt__IntrinsicsKt.m4014a(), Intrinsics.RESUMED)) {
                this.f40433d.mo3783a(obj);
                return;
            }
        }
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    /* renamed from: c */
    public CoroutineContext mo3781c() {
        return this.f40433d.mo3781c();
    }

    @NotNull
    public String toString() {
        return "SafeContinuation for " + this.f40433d;
    }
}
