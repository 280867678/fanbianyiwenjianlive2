package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.lzy.okgo.model.HttpHeaders;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.Debug;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.p318a.Undispatched;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ConflatedBroadcastChannel.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 B*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0004CBDEB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005B\u0007¢\u0006\u0004\b\u0004\u0010\u0006J?\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u00072\u0014\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0018\u00010\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0010\u001a\u00020\u00142\u000e\u0010\u000e\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u0013H\u0016¢\u0006\u0004\b\u0010\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00142\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001c\u001a\u00020\u00142\u0018\u0010\u001b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00140\u0019j\u0002`\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00028\u0000H\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0016¢\u0006\u0004\b'\u0010(JX\u00101\u001a\u00020\u0014\"\u0004\b\u0001\u0010)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00010*2\u0006\u0010 \u001a\u00028\u00002(\u00100\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000-\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010.\u0012\u0006\u0012\u0004\u0018\u00010/0,H\u0002ø\u0001\u0000¢\u0006\u0004\b1\u00102J?\u00103\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0018\u00010\u00072\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b3\u0010\fJ\u001b\u00104\u001a\u00020\u00142\u0006\u0010 \u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u000f8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u000f8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00107R(\u0010<\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000-098V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0019\u0010\u0003\u001a\u00028\u00008F@\u0006¢\u0006\f\u0012\u0004\b?\u0010\u0006\u001a\u0004\b=\u0010>R\u0015\u0010A\u001a\u0004\u0018\u00018\u00008F@\u0006¢\u0006\u0006\u001a\u0004\b@\u0010>\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006F"}, m3936d2 = {"Lkotlinx/coroutines/channels/ConflatedBroadcastChannel;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/BroadcastChannel;", "value", "<init>", "(Ljava/lang/Object;)V", "()V", "", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", "list", "subscriber", "addSubscriber", "([Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;)[Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", "", "cause", "", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "", "(Ljava/util/concurrent/CancellationException;)V", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "closeSubscriber", "(Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/channels/Handler;", "handler", "invokeOnClose", "(Lkotlin/jvm/functions/Function1;)V", "invokeOnCloseHandler", "(Ljava/lang/Throwable;)V", "element", "offer", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Closed;", "offerInternal", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Closed;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "openSubscription", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/SendChannel;", "Lkotlin/coroutines/Continuation;", "", "block", "registerSelectSend", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "removeSubscriber", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isClosedForSend", "()Z", "isFull", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSend", "getValue", "()Ljava/lang/Object;", "value$annotations", "getValueOrNull", "valueOrNull", "Companion", "Closed", "State", "Subscriber", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
@ExperimentalCoroutinesApi
/* renamed from: kotlinx.coroutines.channels.u  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ConflatedBroadcastChannel<E> implements BroadcastChannel<E> {
    private volatile Object _state;
    private volatile int _updating;
    private volatile Object onCloseHandler;

    /* renamed from: g */
    private static final C6063b f32101g = new C6063b(null);

    /* renamed from: d */
    private static final C6062a f32098d = new C6062a(null);

    /* renamed from: e */
    private static final Symbol f32099e = new Symbol("UNDEFINED");

    /* renamed from: f */
    private static final C6064c<Object> f32100f = new C6064c<>(f32099e, null);

    /* renamed from: a */
    private static final AtomicReferenceFieldUpdater f32095a = AtomicReferenceFieldUpdater.newUpdater(ConflatedBroadcastChannel.class, Object.class, "_state");

    /* renamed from: b */
    private static final AtomicIntegerFieldUpdater f32096b = AtomicIntegerFieldUpdater.newUpdater(ConflatedBroadcastChannel.class, "_updating");

    /* renamed from: c */
    private static final AtomicReferenceFieldUpdater f32097c = AtomicReferenceFieldUpdater.newUpdater(ConflatedBroadcastChannel.class, Object.class, "onCloseHandler");

    /* renamed from: b */
    public static /* synthetic */ void m3136b() {
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: y */
    public boolean mo3132y() {
        return false;
    }

    public ConflatedBroadcastChannel() {
        this._state = f32100f;
        this._updating = 0;
        this.onCloseHandler = null;
    }

    public ConflatedBroadcastChannel(E e) {
        this();
        f32095a.lazySet(this, new C6064c(e, null));
    }

    /* compiled from: ConflatedBroadcastChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0002¨\u0006\u000b"}, m3936d2 = {"Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Companion;", "", "()V", "CLOSED", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Closed;", "CLOSED$annotations", "INITIAL_STATE", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$State;", "UNDEFINED", "Lkotlinx/coroutines/internal/Symbol;", "UNDEFINED$annotations", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.u$b */
    /* loaded from: classes2.dex */
    private static final class C6063b {
        /* renamed from: a */
        private static /* synthetic */ void m3129a() {
        }

        /* renamed from: b */
        private static /* synthetic */ void m3128b() {
        }

        private C6063b() {
        }

        public /* synthetic */ C6063b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConflatedBroadcastChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007R \u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m3936d2 = {"Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$State;", ExifInterface.f4742eg, "", "value", "subscribers", "", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", "(Ljava/lang/Object;[Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;)V", "[Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.u$c */
    /* loaded from: classes2.dex */
    public static final class C6064c<E> {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: a */
        public final Object f32103a;
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: b */
        public final C6065d<E>[] f32104b;

        public C6064c(@Nullable Object obj, @Nullable C6065d<E>[] dVarArr) {
            this.f32103a = obj;
            this.f32104b = dVarArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConflatedBroadcastChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, m3936d2 = {"Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Closed;", "", "closeCause", "", "(Ljava/lang/Throwable;)V", "sendException", "getSendException", "()Ljava/lang/Throwable;", "valueException", "getValueException", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.u$a */
    /* loaded from: classes2.dex */
    public static final class C6062a {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: a */
        public final Throwable f32102a;

        public C6062a(@Nullable Throwable th) {
            this.f32102a = th;
        }

        @NotNull
        /* renamed from: a */
        public final Throwable m3131a() {
            Throwable th = this.f32102a;
            return th != null ? th : new ClosedSendChannelException(C6020q.f32077a);
        }

        @NotNull
        /* renamed from: b */
        public final Throwable m3130b() {
            Throwable th = this.f32102a;
            return th != null ? th : new IllegalStateException(C6020q.f32077a);
        }
    }

    @Nullable
    /* renamed from: d */
    public final E m3133d() {
        Object obj = this._state;
        if (obj instanceof C6062a) {
            return null;
        }
        if (obj instanceof C6064c) {
            Symbol abVar = f32099e;
            E e = (E) ((C6064c) obj).f32103a;
            if (e == abVar) {
                return null;
            }
            return e;
        }
        throw new IllegalStateException(("Invalid state " + obj).toString());
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean ag_() {
        return this._state instanceof C6062a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.BroadcastChannel
    @NotNull
    public ReceiveChannel<E> ao_() {
        Object obj;
        C6064c cVar;
        Object obj2;
        C6065d dVar = new C6065d(this);
        do {
            obj = this._state;
            if (obj instanceof C6062a) {
                dVar.mo3122b_(((C6062a) obj).f32102a);
                return dVar;
            } else if (obj instanceof C6064c) {
                cVar = (C6064c) obj;
                if (cVar.f32103a != f32099e) {
                    dVar.mo3118a((C6065d) cVar.f32103a);
                }
                obj2 = cVar.f32103a;
                if (obj != null) {
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
                }
            } else {
                throw new IllegalStateException(("Invalid state " + obj).toString());
            }
        } while (!f32095a.compareAndSet(this, obj, new C6064c(obj2, m3137a(cVar.f32104b, dVar))));
        return dVar;
    }

    /* renamed from: a */
    private final C6065d<E>[] m3137a(C6065d<E>[] dVarArr, C6065d<E> dVar) {
        if (dVarArr != null) {
            return (C6065d[]) ArraysKt.plus(dVarArr, dVar);
        }
        C6065d<E>[] dVarArr2 = new C6065d[1];
        for (int i = 0; i < 1; i++) {
            dVarArr2[i] = dVar;
        }
        return dVarArr2;
    }

    /* renamed from: b */
    private final C6065d<E>[] m3135b(C6065d<E>[] dVarArr, C6065d<E> dVar) {
        int length = dVarArr.length;
        int indexOf = ArraysKt.indexOf(dVarArr, dVar);
        if (Debug.m3839a()) {
            if (!(indexOf >= 0)) {
                throw new AssertionError();
            }
        }
        if (length == 1) {
            return null;
        }
        C6065d<E>[] dVarArr2 = new C6065d[length - 1];
        ArraysKt.copyInto$default(dVarArr, dVarArr2, 0, 0, indexOf, 6, (Object) null);
        ArraysKt.copyInto$default(dVarArr, dVarArr2, indexOf, indexOf + 1, 0, 8, (Object) null);
        return dVarArr2;
    }

    /* renamed from: a */
    private final void m3143a(Throwable th) {
        Object obj = this.onCloseHandler;
        if (obj != null && obj != C6002b.f32036l && f32097c.compareAndSet(this, obj, C6002b.f32036l)) {
            ((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 1)).invoke(th);
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: a */
    public void mo3142a(@NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        if (!f32097c.compareAndSet(this, null, handler)) {
            Object obj = this.onCloseHandler;
            if (obj == C6002b.f32036l) {
                throw new IllegalStateException("Another handler was already registered and successfully invoked");
            }
            throw new IllegalStateException("Another handler was already registered: " + obj);
        }
        Object obj2 = this._state;
        if ((obj2 instanceof C6062a) && f32097c.compareAndSet(this, handler, C6002b.f32036l)) {
            handler.invoke(((C6062a) obj2).f32102a);
        }
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    /* renamed from: a */
    public void mo3004a(@Nullable CancellationException cancellationException) {
        mo2998b(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @Nullable
    /* renamed from: a */
    public Object mo3123a(E e, @NotNull Continuation<? super Unit> continuation) {
        C6062a a = m3144a((ConflatedBroadcastChannel<E>) e);
        if (a == null) {
            return Unit.INSTANCE;
        }
        throw a.m3131a();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: e */
    public boolean mo3121e(E e) {
        C6062a a = m3144a((ConflatedBroadcastChannel<E>) e);
        if (a == null) {
            return true;
        }
        throw a.m3131a();
    }

    /* renamed from: a */
    private final C6062a m3144a(E e) {
        Object obj;
        if (!f32096b.compareAndSet(this, 0, 1)) {
            return null;
        }
        do {
            try {
                obj = this._state;
                if (obj instanceof C6062a) {
                    return (C6062a) obj;
                }
                if (!(obj instanceof C6064c)) {
                    throw new IllegalStateException(("Invalid state " + obj).toString());
                } else if (obj == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
                }
            } finally {
                this._updating = 0;
            }
        } while (!f32095a.compareAndSet(this, obj, new C6064c(e, ((C6064c) obj).f32104b)));
        C6065d<E>[] dVarArr = ((C6064c) obj).f32104b;
        if (dVarArr != null) {
            for (C6065d<E> dVar : dVarArr) {
                dVar.mo3118a((C6065d<E>) e);
            }
        }
        return null;
    }

    /* compiled from: ConflatedBroadcastChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001JV\u0010\u0003\u001a\u00020\u0004\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0006\u0010\b\u001a\u00028\u00002(\u0010\t\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m3936d2 = {"kotlinx/coroutines/channels/ConflatedBroadcastChannel$onSend$1", "Lkotlinx/coroutines/selects/SelectClause2;", "Lkotlinx/coroutines/channels/SendChannel;", "registerSelectClause2", "", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "param", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.u$e */
    /* loaded from: classes2.dex */
    public static final class C6066e implements SelectClause2<E, SendChannel<? super E>> {
        C6066e() {
        }

        @Override // kotlinx.coroutines.selects.SelectClause2
        /* renamed from: a */
        public <R> void mo2043a(@NotNull SelectInstance<? super R> select, E e, @NotNull Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            ConflatedBroadcastChannel.this.m3138a(select, e, block);
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @NotNull
    /* renamed from: z */
    public SelectClause2<E, SendChannel<E>> mo3120z() {
        return new C6066e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final <R> void m3138a(SelectInstance<? super R> fVar, E e, Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ? extends Object> function2) {
        if (fVar.mo2080a((Object) null)) {
            C6062a a = m3144a((ConflatedBroadcastChannel<E>) e);
            if (a != null) {
                fVar.mo2079a(a.m3131a());
            } else {
                Undispatched.m3903a((Function2<? super ConflatedBroadcastChannel<E>, ? super Continuation<? super T>, ? extends Object>) function2, this, (Continuation) fVar.mo2081a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConflatedBroadcastChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0010¢\u0006\u0002\b\u000bJ\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m3936d2 = {"Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/ConflatedChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "broadcastChannel", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel;", "(Lkotlinx/coroutines/channels/ConflatedBroadcastChannel;)V", "cancelInternal", "", "cause", "", "cancelInternal$kotlinx_coroutines_core", "offerInternal", "", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.u$d */
    /* loaded from: classes2.dex */
    public static final class C6065d<E> extends ConflatedChannel<E> implements ReceiveChannel<E> {

        /* renamed from: h */
        private final ConflatedBroadcastChannel<E> f32105h;

        public C6065d(@NotNull ConflatedBroadcastChannel<E> broadcastChannel) {
            Intrinsics.checkParameterIsNotNull(broadcastChannel, "broadcastChannel");
            this.f32105h = broadcastChannel;
        }

        @Override // kotlinx.coroutines.channels.AbstractChannel
        /* renamed from: a */
        public boolean mo3127a(@Nullable Throwable th) {
            boolean b_ = mo3122b_(th);
            if (b_) {
                this.f32105h.m3141a((C6065d) this);
            }
            return b_;
        }

        @Override // kotlinx.coroutines.channels.ConflatedChannel, kotlinx.coroutines.channels.AbstractSendChannel
        @NotNull
        /* renamed from: a */
        public Object mo3118a(E e) {
            return super.mo3118a((C6065d<E>) e);
        }
    }

    /* renamed from: c */
    public final E m3134c() {
        Object obj = this._state;
        if (obj instanceof C6062a) {
            throw ((C6062a) obj).m3130b();
        } else if (obj instanceof C6064c) {
            C6064c cVar = (C6064c) obj;
            if (cVar.f32103a != f32099e) {
                return (E) cVar.f32103a;
            }
            throw new IllegalStateException("No value");
        } else {
            throw new IllegalStateException(("Invalid state " + obj).toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m3141a(C6065d<E> dVar) {
        Object obj;
        Object obj2;
        C6065d<E>[] dVarArr;
        do {
            obj = this._state;
            if (!(obj instanceof C6062a)) {
                if (obj instanceof C6064c) {
                    C6064c cVar = (C6064c) obj;
                    obj2 = cVar.f32103a;
                    if (obj != null) {
                        dVarArr = cVar.f32104b;
                        if (dVarArr == null) {
                            Intrinsics.throwNpe();
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
                    }
                } else {
                    throw new IllegalStateException(("Invalid state " + obj).toString());
                }
            } else {
                return;
            }
        } while (!f32095a.compareAndSet(this, obj, new C6064c(obj2, m3135b(dVarArr, dVar))));
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: b_ */
    public boolean mo2998b(@Nullable Throwable th) {
        Object obj;
        int i;
        do {
            obj = this._state;
            if (obj instanceof C6062a) {
                return false;
            }
            if (!(obj instanceof C6064c)) {
                throw new IllegalStateException(("Invalid state " + obj).toString());
            }
        } while (!f32095a.compareAndSet(this, obj, th == null ? f32098d : new C6062a(th)));
        if (obj != null) {
            C6065d<E>[] dVarArr = ((C6064c) obj).f32104b;
            if (dVarArr != null) {
                for (C6065d<E> dVar : dVarArr) {
                    dVar.mo3122b_(th);
                }
            }
            m3143a(th);
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
    }
}
