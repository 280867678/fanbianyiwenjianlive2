package kotlin.coroutines.experimental;

import android.support.p014f.C0460a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19741t;
import kotlin.coroutines.experimental.p497a.C19348a;
import kotlin.jvm.AbstractC19547h;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0001\u0018\u0000 \u0015*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\u0015\u0016B\u0015\b\u0011\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0004B\u001f\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\n\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0001J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m10020e = {"Lkotlin/coroutines/experimental/SafeContinuation;", C0460a.f1912er, "Lkotlin/coroutines/experimental/Continuation;", "delegate", "(Lkotlin/coroutines/experimental/Continuation;)V", "initialResult", "", "(Lkotlin/coroutines/experimental/Continuation;Ljava/lang/Object;)V", "context", "Lkotlin/coroutines/experimental/CoroutineContext;", "getContext", "()Lkotlin/coroutines/experimental/CoroutineContext;", "result", "getResult", "resume", "", "value", "(Ljava/lang/Object;)V", "resumeWithException", "exception", "", "Companion", "Fail", "kotlin-stdlib-coroutines"})
@AbstractC19145ae
/* renamed from: kotlin.coroutines.experimental.i */
/* loaded from: classes.dex */
public final class C19379i<T> implements AbstractC19367c<T> {

    /* renamed from: a */
    public static final C19380a f59935a = new C19380a(null);

    /* renamed from: d */
    private static final Object f59936d = new Object();

    /* renamed from: e */
    private static final Object f59937e = new Object();

    /* renamed from: f */
    private static final AtomicReferenceFieldUpdater<C19379i<?>, Object> f59938f = AtomicReferenceFieldUpdater.newUpdater(C19379i.class, Object.class, "b");

    /* renamed from: b */
    private volatile Object f59939b;

    /* renamed from: c */
    private final AbstractC19367c<T> f59940c;

    /* JADX WARN: Multi-variable type inference failed */
    public C19379i(@AbstractC21186d AbstractC19367c<? super T> delegate, @AbstractC21187e Object obj) {
        C19563ae.m10736f(delegate, "delegate");
        this.f59940c = delegate;
        this.f59939b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @AbstractC19145ae
    public C19379i(@AbstractC21186d AbstractC19367c<? super T> delegate) {
        this(delegate, f59936d);
        C19563ae.m10736f(delegate, "delegate");
    }

    @Override // kotlin.coroutines.experimental.AbstractC19367c
    @AbstractC21186d
    public AbstractC19371e getContext() {
        return this.f59940c.getContext();
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002RZ\u0010\u0003\u001aF\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001 \u0006*\"\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00040\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m10020e = {"Lkotlin/coroutines/experimental/SafeContinuation$Companion;", "", "()V", "RESULT", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "Lkotlin/coroutines/experimental/SafeContinuation;", "kotlin.jvm.PlatformType", "RESULT$annotations", "RESUMED", "UNDECIDED", "kotlin-stdlib-coroutines"})
    /* renamed from: kotlin.coroutines.experimental.i$a */
    /* loaded from: classes.dex */
    public static final class C19380a {
        @AbstractC19547h
        /* renamed from: a */
        private static /* synthetic */ void m11408a() {
        }

        private C19380a() {
        }

        public /* synthetic */ C19380a(C19599u uVar) {
            this();
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m10020e = {"Lkotlin/coroutines/experimental/SafeContinuation$Fail;", "", "exception", "", "(Ljava/lang/Throwable;)V", "getException", "()Ljava/lang/Throwable;", "kotlin-stdlib-coroutines"})
    /* renamed from: kotlin.coroutines.experimental.i$b */
    /* loaded from: classes.dex */
    private static final class C19381b {
        @AbstractC21186d

        /* renamed from: a */
        private final Throwable f59941a;

        public C19381b(@AbstractC21186d Throwable exception) {
            C19563ae.m10736f(exception, "exception");
            this.f59941a = exception;
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Throwable m11407a() {
            return this.f59941a;
        }
    }

    @Override // kotlin.coroutines.experimental.AbstractC19367c
    public void resume(T t) {
        while (true) {
            Object obj = this.f59939b;
            Object obj2 = f59936d;
            if (obj == obj2) {
                if (f59938f.compareAndSet(this, obj2, t)) {
                    return;
                }
            } else if (obj != C19348a.m11471b()) {
                throw new IllegalStateException("Already resumed");
            } else if (f59938f.compareAndSet(this, C19348a.m11471b(), f59937e)) {
                this.f59940c.resume(t);
                return;
            }
        }
    }

    @Override // kotlin.coroutines.experimental.AbstractC19367c
    public void resumeWithException(@AbstractC21186d Throwable exception) {
        C19563ae.m10736f(exception, "exception");
        while (true) {
            Object obj = this.f59939b;
            Object obj2 = f59936d;
            if (obj == obj2) {
                if (f59938f.compareAndSet(this, obj2, new C19381b(exception))) {
                    return;
                }
            } else if (obj != C19348a.m11471b()) {
                throw new IllegalStateException("Already resumed");
            } else if (f59938f.compareAndSet(this, C19348a.m11471b(), f59937e)) {
                this.f59940c.resumeWithException(exception);
                return;
            }
        }
    }

    @AbstractC21187e
    @AbstractC19145ae
    /* renamed from: a */
    public final Object m11409a() {
        Object obj = this.f59939b;
        Object obj2 = f59936d;
        if (obj == obj2) {
            if (f59938f.compareAndSet(this, obj2, C19348a.m11471b())) {
                return C19348a.m11471b();
            }
            obj = this.f59939b;
        }
        if (obj == f59937e) {
            return C19348a.m11471b();
        }
        if (!(obj instanceof C19381b)) {
            return obj;
        }
        throw ((C19381b) obj).m11407a();
    }
}
