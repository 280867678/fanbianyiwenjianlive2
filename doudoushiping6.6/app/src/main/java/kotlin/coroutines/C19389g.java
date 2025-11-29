package kotlin.coroutines;

import android.support.p014f.C0460a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.Result;
import kotlin.coroutines.intrinsics.C19397a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.AbstractC19402c;
import kotlin.jvm.AbstractC19547h;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u0000 \u001a*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003:\u0001\u001aB\u0015\b\u0011\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0005B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\n\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0001J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, m10020e = {"Lkotlin/coroutines/SafeContinuation;", C0460a.f1912er, "Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "delegate", "(Lkotlin/coroutines/Continuation;)V", "initialResult", "", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "result", "getOrThrow", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "resumeWith", "", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "toString", "", "Companion", "kotlin-stdlib"})
@AbstractC19145ae
@AbstractC19148ah(m14484a = "1.3")
/* renamed from: kotlin.coroutines.g */
/* loaded from: classes.dex */
public final class C19389g<T> implements AbstractC19336b<T>, AbstractC19402c {
    @Deprecated

    /* renamed from: a */
    public static final C19390a f59953a = new C19390a(null);

    /* renamed from: d */
    private static final AtomicReferenceFieldUpdater<C19389g<?>, Object> f59954d = AtomicReferenceFieldUpdater.newUpdater(C19389g.class, Object.class, "b");

    /* renamed from: b */
    private volatile Object f59955b;

    /* renamed from: c */
    private final AbstractC19336b<T> f59956c;

    @Override // kotlin.coroutines.jvm.internal.AbstractC19402c
    @AbstractC21187e
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19389g(@AbstractC21186d AbstractC19336b<? super T> delegate, @AbstractC21187e Object obj) {
        C19563ae.m10736f(delegate, "delegate");
        this.f59956c = delegate;
        this.f59955b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @AbstractC19145ae
    public C19389g(@AbstractC21186d AbstractC19336b<? super T> delegate) {
        this(delegate, CoroutineSingletons.UNDECIDED);
        C19563ae.m10736f(delegate, "delegate");
    }

    @Override // kotlin.coroutines.AbstractC19336b
    @AbstractC21186d
    public AbstractC19342e getContext() {
        return this.f59956c.getContext();
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002RZ\u0010\u0003\u001aF\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001 \u0006*\"\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00040\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0002¨\u0006\b"}, m10020e = {"Lkotlin/coroutines/SafeContinuation$Companion;", "", "()V", "RESULT", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "Lkotlin/coroutines/SafeContinuation;", "kotlin.jvm.PlatformType", "RESULT$annotations", "kotlin-stdlib"})
    /* renamed from: kotlin.coroutines.g$a */
    /* loaded from: classes.dex */
    private static final class C19390a {
        @AbstractC19547h
        /* renamed from: a */
        private static /* synthetic */ void m11392a() {
        }

        private C19390a() {
        }

        public /* synthetic */ C19390a(C19599u uVar) {
            this();
        }
    }

    @Override // kotlin.coroutines.AbstractC19336b
    public void resumeWith(@AbstractC21186d Object obj) {
        while (true) {
            Object obj2 = this.f59955b;
            if (obj2 == CoroutineSingletons.UNDECIDED) {
                if (f59954d.compareAndSet(this, CoroutineSingletons.UNDECIDED, obj)) {
                    return;
                }
            } else if (obj2 != C19397a.m11384b()) {
                throw new IllegalStateException("Already resumed");
            } else if (f59954d.compareAndSet(this, C19397a.m11384b(), CoroutineSingletons.RESUMED)) {
                this.f59956c.resumeWith(obj);
                return;
            }
        }
    }

    @AbstractC21187e
    @AbstractC19145ae
    /* renamed from: a */
    public final Object m11393a() {
        Object obj = this.f59955b;
        if (obj == CoroutineSingletons.UNDECIDED) {
            if (f59954d.compareAndSet(this, CoroutineSingletons.UNDECIDED, C19397a.m11384b())) {
                return C19397a.m11384b();
            }
            obj = this.f59955b;
        }
        if (obj == CoroutineSingletons.RESUMED) {
            return C19397a.m11384b();
        }
        if (!(obj instanceof Result.Failure)) {
            return obj;
        }
        throw ((Result.Failure) obj).exception;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC19402c
    @AbstractC21187e
    public AbstractC19402c getCallerFrame() {
        AbstractC19336b<T> bVar = this.f59956c;
        if (!(bVar instanceof AbstractC19402c)) {
            bVar = null;
        }
        return (AbstractC19402c) bVar;
    }

    @AbstractC21186d
    public String toString() {
        return "SafeContinuation for " + this.f59956c;
    }
}
