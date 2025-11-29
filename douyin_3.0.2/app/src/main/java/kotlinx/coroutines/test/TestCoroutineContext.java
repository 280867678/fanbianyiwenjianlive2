package kotlinx.coroutines.test;

import androidx.exifinterface.media.ExifInterface;
import com.lzy.okgo.cache.CacheEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContextImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.DebugStrings;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.EventLoop;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TestCoroutineContext.kt */
@Annotations(level = DeprecationLevel.WARNING, message = "This API has been deprecated to integrate with Structured Concurrency.", replaceWith = @ReplaceWith(expression = "TestCoroutineScope", imports = {"kotlin.coroutines.test"}))
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001<B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0019J$\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0 J$\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0 J*\u0010#\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020!0 J$\u0010$\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0 J\u0006\u0010%\u001a\u00020\u001bJ\u0014\u0010&\u001a\u00020\u001b2\n\u0010'\u001a\u00060(j\u0002`)H\u0002J5\u0010*\u001a\u0002H+\"\u0004\b\u0000\u0010+2\u0006\u0010,\u001a\u0002H+2\u0018\u0010-\u001a\u0014\u0012\u0004\u0012\u0002H+\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002H+0.H\u0016¢\u0006\u0002\u00100J(\u00101\u001a\u0004\u0018\u0001H2\"\b\b\u0000\u00102*\u00020/2\f\u00103\u001a\b\u0012\u0004\u0012\u0002H204H\u0096\u0002¢\u0006\u0002\u00105J\u0014\u00106\u001a\u00020\u00012\n\u00103\u001a\u0006\u0012\u0002\b\u000304H\u0016J\u0010\u00107\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0019J\u001c\u00108\u001a\u00020\u00122\n\u0010'\u001a\u00060(j\u0002`)2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\b\u00109\u001a\u00020\u0006H\u0002J\b\u0010:\u001a\u00020\u0003H\u0016J\u0006\u0010;\u001a\u00020\u001bJ\u0010\u0010;\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00060\bR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, m3936d2 = {"Lkotlinx/coroutines/test/TestCoroutineContext;", "Lkotlin/coroutines/CoroutineContext;", "name", "", "(Ljava/lang/String;)V", "counter", "", "ctxDispatcher", "Lkotlinx/coroutines/test/TestCoroutineContext$Dispatcher;", "ctxHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptions", "", "", "getExceptions", "()Ljava/util/List;", "queue", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/test/TimedRunnableObsolete;", "time", "uncaughtExceptions", "", "advanceTimeBy", "delayTime", "unit", "Ljava/util/concurrent/TimeUnit;", "advanceTimeTo", "", "targetTime", "assertAllUnhandledExceptions", "message", "predicate", "Lkotlin/Function1;", "", "assertAnyUnhandledException", "assertExceptions", "assertUnhandledException", "cancelAllActions", "enqueue", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "get", ExifInterface.f4742eg, CacheEntity.KEY, "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "minusKey", "now", "postDelayed", "processNextEvent", "toString", "triggerActions", "Dispatcher", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.b.a  reason: from Kotlin metadata and invalid package */
/* loaded from: classes2.dex */
public final class TestCoroutineContext implements CoroutineContext {

    /* renamed from: a */
    private final List<Throwable> f31921a;

    /* renamed from: b */
    private final C5964b f31922b;

    /* renamed from: c */
    private final CoroutineExceptionHandler f31923c;

    /* renamed from: d */
    private final ThreadSafeHeap<TimedRunnableObsolete> f31924d;

    /* renamed from: e */
    private long f31925e;

    /* renamed from: f */
    private long f31926f;

    /* renamed from: g */
    private final String f31927g;

    public TestCoroutineContext() {
        this(null, 1, null);
    }

    /* compiled from: TestCoroutineContext.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016¨\u0006\u0017"}, m3936d2 = {"Lkotlinx/coroutines/test/TestCoroutineContext$Dispatcher;", "Lkotlinx/coroutines/EventLoop;", "Lkotlinx/coroutines/Delay;", "(Lkotlinx/coroutines/test/TestCoroutineContext;)V", "dispatch", "", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "", "processNextEvent", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "shouldBeProcessedFromContext", "", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.b.a$b */
    /* loaded from: classes2.dex */
    private final class C5964b extends EventLoop implements Delay {
        @Override // kotlinx.coroutines.EventLoop
        /* renamed from: g */
        public boolean mo3738g() {
            return true;
        }

        /* compiled from: Runnable.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, m3936d2 = {"<anonymous>", "", "run", "kotlinx/coroutines/RunnableKt$Runnable$1"}, m3935k = 3, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.b.a$b$b */
        /* loaded from: classes2.dex */
        public static final class RunnableC5966b implements Runnable {

            /* renamed from: b */
            final /* synthetic */ CancellableContinuation f31933b;

            public RunnableC5966b(CancellableContinuation nVar) {
                this.f31933b = nVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f31933b.mo2228a((CoroutineDispatcher) C5964b.this, (C5964b) Unit.INSTANCE);
            }
        }

        public C5964b() {
            EventLoop.m3744a(this, false, 1, null);
        }

        @Override // kotlinx.coroutines.Delay
        @Nullable
        /* renamed from: a */
        public Object mo2266a(long j, @NotNull Continuation<? super Unit> continuation) {
            return Delay.C5961a.m3813a(this, j, continuation);
        }

        @Override // kotlinx.coroutines.CoroutineDispatcher
        /* renamed from: a */
        public void mo1971a(@NotNull CoroutineContext context, @NotNull Runnable block) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(block, "block");
            TestCoroutineContext.this.m3807a(block);
        }

        @Override // kotlinx.coroutines.Delay
        /* renamed from: a */
        public void mo2265a(long j, @NotNull CancellableContinuation<? super Unit> continuation) {
            Intrinsics.checkParameterIsNotNull(continuation, "continuation");
            TestCoroutineContext.this.m3806a(new RunnableC5966b(continuation), j);
        }

        /* compiled from: TestCoroutineContext.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3936d2 = {"kotlinx/coroutines/test/TestCoroutineContext$Dispatcher$invokeOnTimeout$1", "Lkotlinx/coroutines/DisposableHandle;", "dispose", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.b.a$b$a */
        /* loaded from: classes2.dex */
        public static final class C5965a implements DisposableHandle {

            /* renamed from: b */
            final /* synthetic */ TimedRunnableObsolete f31931b;

            C5965a(TimedRunnableObsolete cVar) {
                this.f31931b = cVar;
            }

            @Override // kotlinx.coroutines.DisposableHandle
            /* renamed from: a */
            public void mo2037a() {
                TestCoroutineContext.this.f31924d.m2400b((ThreadSafeHeap) this.f31931b);
            }
        }

        @Override // kotlinx.coroutines.Delay
        @NotNull
        /* renamed from: a */
        public DisposableHandle mo2267a(long j, @NotNull Runnable block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            return new C5965a(TestCoroutineContext.this.m3806a(block, j));
        }

        @Override // kotlinx.coroutines.EventLoop
        /* renamed from: c */
        public long mo3726c() {
            return TestCoroutineContext.this.m3787d();
        }

        @Override // kotlinx.coroutines.CoroutineDispatcher
        @NotNull
        public String toString() {
            return "Dispatcher(" + TestCoroutineContext.this + ')';
        }
    }

    public TestCoroutineContext(@Nullable String str) {
        this.f31927g = str;
        this.f31921a = new ArrayList();
        this.f31922b = new C5964b();
        this.f31923c = new C5963a(CoroutineExceptionHandler.f31867a, this);
        this.f31924d = new ThreadSafeHeap<>();
    }

    public /* synthetic */ TestCoroutineContext(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return CoroutineContext.DefaultImpls.plus(this, context);
    }

    /* compiled from: CoroutineExceptionHandler.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", "exception", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C5963a extends CoroutineContextImpl implements CoroutineExceptionHandler {

        /* renamed from: b */
        final /* synthetic */ TestCoroutineContext f31928b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5963a(CoroutineContext.Key key, TestCoroutineContext aVar) {
            super(key);
            this.f31928b = aVar;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(exception, "exception");
            this.f31928b.f31921a.add(exception);
        }
    }

    @NotNull
    /* renamed from: a */
    public final List<Throwable> m3810a() {
        return this.f31921a;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
        Intrinsics.checkParameterIsNotNull(operation, "operation");
        return (R) operation.invoke((Object) operation.invoke(r, this.f31922b), this.f31923c);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        if (key == ContinuationInterceptor.Key) {
            C5964b bVar = this.f31922b;
            if (bVar != null) {
                return bVar;
            }
            throw new TypeCastException("null cannot be cast to non-null type E");
        } else if (key != CoroutineExceptionHandler.f31867a) {
            return null;
        } else {
            CoroutineExceptionHandler coroutineExceptionHandler = this.f31923c;
            if (coroutineExceptionHandler != null) {
                return coroutineExceptionHandler;
            }
            throw new TypeCastException("null cannot be cast to non-null type E");
        }
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.Key<?> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return key == ContinuationInterceptor.Key ? this.f31923c : key == CoroutineExceptionHandler.f31867a ? this.f31922b : this;
    }

    /* renamed from: a */
    public static /* synthetic */ long m3798a(TestCoroutineContext aVar, TimeUnit timeUnit, int i, Object obj) {
        if ((i & 1) != 0) {
            timeUnit = TimeUnit.MILLISECONDS;
        }
        return aVar.m3804a(timeUnit);
    }

    /* renamed from: a */
    public final long m3804a(@NotNull TimeUnit unit) {
        Intrinsics.checkParameterIsNotNull(unit, "unit");
        return unit.convert(this.f31926f, TimeUnit.NANOSECONDS);
    }

    /* renamed from: a */
    public static /* synthetic */ long m3802a(TestCoroutineContext aVar, long j, TimeUnit timeUnit, int i, Object obj) {
        if ((i & 2) != 0) {
            timeUnit = TimeUnit.MILLISECONDS;
        }
        return aVar.m3808a(j, timeUnit);
    }

    /* renamed from: a */
    public final long m3808a(long j, @NotNull TimeUnit unit) {
        Intrinsics.checkParameterIsNotNull(unit, "unit");
        long j2 = this.f31926f;
        m3796b(unit.toNanos(j) + j2, TimeUnit.NANOSECONDS);
        return unit.convert(this.f31926f - j2, TimeUnit.NANOSECONDS);
    }

    /* renamed from: b */
    public static /* synthetic */ void m3793b(TestCoroutineContext aVar, long j, TimeUnit timeUnit, int i, Object obj) {
        if ((i & 2) != 0) {
            timeUnit = TimeUnit.MILLISECONDS;
        }
        aVar.m3796b(j, timeUnit);
    }

    /* renamed from: b */
    public final void m3796b(long j, @NotNull TimeUnit unit) {
        Intrinsics.checkParameterIsNotNull(unit, "unit");
        long nanos = unit.toNanos(j);
        m3809a(nanos);
        if (nanos > this.f31926f) {
            this.f31926f = nanos;
        }
    }

    /* renamed from: b */
    public final void m3797b() {
        m3809a(this.f31926f);
    }

    /* renamed from: c */
    public final void m3791c() {
        if (!this.f31924d.m2402b()) {
            this.f31924d.m2399c();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m3799a(TestCoroutineContext aVar, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        aVar.m3805a(str, function1);
    }

    /* renamed from: a */
    public final void m3805a(@NotNull String message, @NotNull Function1<? super Throwable, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        if (this.f31921a.size() != 1 || !predicate.invoke(this.f31921a.get(0)).booleanValue()) {
            throw new AssertionError(message);
        }
        this.f31921a.clear();
    }

    /* renamed from: b */
    public static /* synthetic */ void m3792b(TestCoroutineContext aVar, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        aVar.m3795b(str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m3795b(@NotNull String message, @NotNull Function1<? super Throwable, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        List<Throwable> list = this.f31921a;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!predicate.invoke(it.next()).booleanValue()) {
                        z = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z) {
            this.f31921a.clear();
            return;
        }
        throw new AssertionError(message);
    }

    /* renamed from: c */
    public static /* synthetic */ void m3788c(TestCoroutineContext aVar, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        aVar.m3790c(str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final void m3790c(@NotNull String message, @NotNull Function1<? super Throwable, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        List<Throwable> list = this.f31921a;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (predicate.invoke(it.next()).booleanValue()) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z) {
            this.f31921a.clear();
            return;
        }
        throw new AssertionError(message);
    }

    /* renamed from: d */
    public static /* synthetic */ void m3785d(TestCoroutineContext aVar, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        aVar.m3786d(str, function1);
    }

    /* renamed from: d */
    public final void m3786d(@NotNull String message, @NotNull Function1<? super List<? extends Throwable>, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        if (predicate.invoke(this.f31921a).booleanValue()) {
            this.f31921a.clear();
            return;
        }
        throw new AssertionError(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m3807a(Runnable runnable) {
        ThreadSafeHeap<TimedRunnableObsolete> akVar = this.f31924d;
        long j = this.f31925e;
        this.f31925e = 1 + j;
        akVar.m2404a((ThreadSafeHeap<TimedRunnableObsolete>) new TimedRunnableObsolete(runnable, j, 0L, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final TimedRunnableObsolete m3806a(Runnable runnable, long j) {
        long j2 = this.f31925e;
        this.f31925e = 1 + j2;
        TimedRunnableObsolete cVar = new TimedRunnableObsolete(runnable, j2, this.f31926f + TimeUnit.MILLISECONDS.toNanos(j));
        this.f31924d.m2404a((ThreadSafeHeap<TimedRunnableObsolete>) cVar);
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final long m3787d() {
        TimedRunnableObsolete d = this.f31924d.m2396d();
        if (d != null) {
            m3809a(d.f31934a);
        }
        return this.f31924d.m2402b() ? Long.MAX_VALUE : 0L;
    }

    /* renamed from: a */
    private final void m3809a(long j) {
        TimedRunnableObsolete cVar;
        while (true) {
            ThreadSafeHeap<TimedRunnableObsolete> akVar = this.f31924d;
            synchronized (akVar) {
                TimedRunnableObsolete f = akVar.m2393f();
                cVar = null;
                if (f != null) {
                    if (f.f31934a <= j) {
                        cVar = akVar.m2407a(0);
                    }
                }
            }
            TimedRunnableObsolete cVar2 = cVar;
            if (cVar2 != null) {
                if (cVar2.f31934a != 0) {
                    this.f31926f = cVar2.f31934a;
                }
                cVar2.run();
            } else {
                return;
            }
        }
    }

    @NotNull
    public String toString() {
        String str = this.f31927g;
        if (str != null) {
            return str;
        }
        return "TestCoroutineContext@" + DebugStrings.m3833a(this);
    }
}
