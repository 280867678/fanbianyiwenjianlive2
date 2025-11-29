package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\b\u0007\u0018\u0000 A*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000F:\u0004BACDB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0007¢\u0006\u0004\b\u0003\u0010\u0005J?\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u00062\u0014\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u000f\u001a\u00020\u00132\u000e\u0010\r\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0016¢\u0006\u0004\b\u000f\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u00132\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u00020\u00132\u0018\u0010\u001a\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00130\u0018j\u0002`\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016¢\u0006\u0004\b&\u0010'JX\u00100\u001a\u00020\u0013\"\u0004\b\u0001\u0010(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00010)2\u0006\u0010\u001f\u001a\u00028\u00002(\u0010/\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010-\u0012\u0006\u0012\u0004\u0018\u00010.0+H\u0002ø\u0001\u0000¢\u0006\u0004\b0\u00101J?\u00102\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0018\u00010\u00062\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b2\u0010\u000bJ\u001b\u00103\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u000e8V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u000e8V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\b7\u00106R(\u0010;\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,088V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0019\u0010\u0002\u001a\u00028\u00008F@\u0006¢\u0006\f\u0012\u0004\b>\u0010\u0005\u001a\u0004\b<\u0010=R\u0015\u0010@\u001a\u0004\u0018\u00018\u00008F@\u0006¢\u0006\u0006\u001a\u0004\b?\u0010=\u0002\u0004\n\u0002\b\u0019¨\u0006E"}, d2 = {"Lkotlinx/coroutines/channels/ConflatedBroadcastChannel;", "E", "value", "<init>", "(Ljava/lang/Object;)V", "()V", "", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", "list", "subscriber", "addSubscriber", "([Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;)[Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;", "", "cause", "", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "", "(Ljava/util/concurrent/CancellationException;)V", "close", "closeSubscriber", "(Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Subscriber;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/channels/Handler;", "handler", "invokeOnClose", "(Lkotlin/jvm/functions/Function1;)V", "invokeOnCloseHandler", "(Ljava/lang/Throwable;)V", "element", "offer", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Closed;", "offerInternal", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ConflatedBroadcastChannel$Closed;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "openSubscription", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/SendChannel;", "Lkotlin/coroutines/Continuation;", "", "block", "registerSelectSend", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "removeSubscriber", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isClosedForSend", "()Z", "isFull", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSend", "getValue", "()Ljava/lang/Object;", "value$annotations", "getValueOrNull", "valueOrNull", "Companion", "Closed", "State", "Subscriber", "kotlinx-coroutines-core", "Lkotlinx/coroutines/channels/BroadcastChannel;"}, k = 1, mv = {1, 1, 16})
@ExperimentalCoroutinesApi
public final class ConflatedBroadcastChannel<E> implements BroadcastChannel<E> {
    private static final ConflatedBroadcastChannel$Closed CLOSED = new ConflatedBroadcastChannel$Closed(null);
    private static final ConflatedBroadcastChannel$Companion Companion = new ConflatedBroadcastChannel$Companion(null);
    private static final ConflatedBroadcastChannel$State<Object> INITIAL_STATE = new ConflatedBroadcastChannel$State(UNDEFINED, null);
    private static final Symbol UNDEFINED = new Symbol("UNDEFINED");
    private static final AtomicReferenceFieldUpdater _state$FU;
    private static final AtomicIntegerFieldUpdater _updating$FU;
    private static final AtomicReferenceFieldUpdater onCloseHandler$FU;
    private volatile Object _state;
    private volatile int _updating;
    private volatile Object onCloseHandler;

    public static /* synthetic */ void value$annotations() {
    }

    public boolean isFull() {
        return false;
    }

    public ConflatedBroadcastChannel() {
        this._state = INITIAL_STATE;
        this._updating = 0;
        this.onCloseHandler = null;
    }

    public ConflatedBroadcastChannel(E e) {
        this();
        _state$FU.lazySet(this, new ConflatedBroadcastChannel$State(e, null));
    }

    static {
        Class cls = Object.class;
        Class cls2 = ConflatedBroadcastChannel.class;
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_state");
        _updating$FU = AtomicIntegerFieldUpdater.newUpdater(cls2, "_updating");
        onCloseHandler$FU = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "onCloseHandler");
    }

    @Nullable
    public final E getValueOrNull() {
        Object obj = this._state;
        if (obj instanceof ConflatedBroadcastChannel$Closed) {
            return null;
        }
        if (obj instanceof ConflatedBroadcastChannel$State) {
            E e = UNDEFINED;
            E e2 = ((ConflatedBroadcastChannel$State) obj).value;
            if (e2 == e) {
                return null;
            }
            return e2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid state ");
        stringBuilder.append(obj);
        throw new IllegalStateException(stringBuilder.toString().toString());
    }

    public boolean isClosedForSend() {
        return this._state instanceof ConflatedBroadcastChannel$Closed;
    }

    @NotNull
    public ReceiveChannel<E> openSubscription() {
        ReceiveChannel<E> conflatedBroadcastChannel$Subscriber = new ConflatedBroadcastChannel$Subscriber(this);
        Object obj;
        Object obj2;
        ConflatedBroadcastChannel$State conflatedBroadcastChannel$State;
        do {
            obj = this._state;
            if (obj instanceof ConflatedBroadcastChannel$Closed) {
                conflatedBroadcastChannel$Subscriber.close(((ConflatedBroadcastChannel$Closed) obj).closeCause);
                return conflatedBroadcastChannel$Subscriber;
            } else if (obj instanceof ConflatedBroadcastChannel$State) {
                conflatedBroadcastChannel$State = (ConflatedBroadcastChannel$State) obj;
                Symbol symbol = conflatedBroadcastChannel$State.value;
                if (symbol != UNDEFINED) {
                    conflatedBroadcastChannel$Subscriber.offerInternal(symbol);
                }
                obj2 = conflatedBroadcastChannel$State.value;
                if (obj != null) {
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
                }
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid state ");
                stringBuilder.append(obj);
                throw new IllegalStateException(stringBuilder.toString().toString());
            }
        } while (!_state$FU.compareAndSet(this, obj, new ConflatedBroadcastChannel$State(obj2, addSubscriber(conflatedBroadcastChannel$State.subscribers, conflatedBroadcastChannel$Subscriber))));
        return conflatedBroadcastChannel$Subscriber;
    }

    private final ConflatedBroadcastChannel$Subscriber<E>[] addSubscriber(ConflatedBroadcastChannel$Subscriber<E>[] conflatedBroadcastChannel$SubscriberArr, ConflatedBroadcastChannel$Subscriber<E> conflatedBroadcastChannel$Subscriber) {
        if (conflatedBroadcastChannel$SubscriberArr != null) {
            return (ConflatedBroadcastChannel$Subscriber[]) ArraysKt.plus(conflatedBroadcastChannel$SubscriberArr, conflatedBroadcastChannel$Subscriber);
        }
        ConflatedBroadcastChannel$Subscriber<E>[] conflatedBroadcastChannel$SubscriberArr2 = new ConflatedBroadcastChannel$Subscriber[1];
        for (int i = 0; i < 1; i++) {
            conflatedBroadcastChannel$SubscriberArr2[i] = conflatedBroadcastChannel$Subscriber;
        }
        return conflatedBroadcastChannel$SubscriberArr2;
    }

    private final ConflatedBroadcastChannel$Subscriber<E>[] removeSubscriber(ConflatedBroadcastChannel$Subscriber<E>[] conflatedBroadcastChannel$SubscriberArr, ConflatedBroadcastChannel$Subscriber<E> conflatedBroadcastChannel$Subscriber) {
        int length = conflatedBroadcastChannel$SubscriberArr.length;
        conflatedBroadcastChannel$Subscriber = ArraysKt.indexOf(conflatedBroadcastChannel$SubscriberArr, conflatedBroadcastChannel$Subscriber);
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if ((conflatedBroadcastChannel$Subscriber >= null ? 1 : null) == null) {
                throw new AssertionError();
            }
        }
        if (length == 1) {
            return null;
        }
        ConflatedBroadcastChannel$Subscriber<E>[] conflatedBroadcastChannel$SubscriberArr2 = new ConflatedBroadcastChannel$Subscriber[(length - 1)];
        ConflatedBroadcastChannel$Subscriber<E>[] conflatedBroadcastChannel$SubscriberArr3 = conflatedBroadcastChannel$SubscriberArr;
        ConflatedBroadcastChannel$Subscriber<E>[] conflatedBroadcastChannel$SubscriberArr4 = conflatedBroadcastChannel$SubscriberArr2;
        ArraysKt.copyInto$default(conflatedBroadcastChannel$SubscriberArr3, conflatedBroadcastChannel$SubscriberArr4, 0, 0, conflatedBroadcastChannel$Subscriber, 6, null);
        ArraysKt.copyInto$default(conflatedBroadcastChannel$SubscriberArr3, conflatedBroadcastChannel$SubscriberArr4, conflatedBroadcastChannel$Subscriber, conflatedBroadcastChannel$Subscriber + 1, 0, 8, null);
        return conflatedBroadcastChannel$SubscriberArr2;
    }

    private final void invokeOnCloseHandler(Throwable th) {
        Object obj = this.onCloseHandler;
        if (obj != null) {
            Object obj2 = AbstractChannelKt.HANDLER_INVOKED;
            if (obj != obj2 && onCloseHandler$FU.compareAndSet(this, obj, obj2)) {
                ((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 1)).invoke(th);
            }
        }
    }

    public void invokeOnClose(@NotNull Function1<? super Throwable, Unit> function1) {
        if (onCloseHandler$FU.compareAndSet(this, null, function1)) {
            Object obj = this._state;
            if ((obj instanceof ConflatedBroadcastChannel$Closed) && onCloseHandler$FU.compareAndSet(this, function1, AbstractChannelKt.HANDLER_INVOKED)) {
                function1.invoke(((ConflatedBroadcastChannel$Closed) obj).closeCause);
                return;
            }
            return;
        }
        function1 = this.onCloseHandler;
        if (function1 == AbstractChannelKt.HANDLER_INVOKED) {
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Another handler was already registered: ");
        stringBuilder.append(function1);
        throw new IllegalStateException(stringBuilder.toString());
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean cancel(@Nullable Throwable th) {
        return close(th);
    }

    public void cancel(@Nullable CancellationException cancellationException) {
        close(cancellationException);
    }

    @Nullable
    public Object send(E e, @NotNull Continuation<? super Unit> continuation) {
        e = offerInternal(e);
        if (e != null) {
            throw e.getSendException();
        } else if (e == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return e;
        } else {
            return Unit.INSTANCE;
        }
    }

    public boolean offer(E e) {
        e = offerInternal(e);
        if (e == null) {
            return true;
        }
        throw e.getSendException();
    }

    private final ConflatedBroadcastChannel$Closed offerInternal(E e) {
        if (!_updating$FU.compareAndSet(this, 0, 1)) {
            return null;
        }
        Object obj;
        do {
            obj = this._state;
            if (obj instanceof ConflatedBroadcastChannel$Closed) {
                ConflatedBroadcastChannel$Closed conflatedBroadcastChannel$Closed = (ConflatedBroadcastChannel$Closed) obj;
                this._updating = 0;
                return conflatedBroadcastChannel$Closed;
            }
            try {
                if (!(obj instanceof ConflatedBroadcastChannel$State)) {
                    e = new StringBuilder();
                    e.append("Invalid state ");
                    e.append(obj);
                    throw new IllegalStateException(e.toString().toString());
                } else if (obj != null) {
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
                }
            } catch (Throwable th) {
                this._updating = 0;
            }
        } while (!_state$FU.compareAndSet(this, obj, new ConflatedBroadcastChannel$State(e, ((ConflatedBroadcastChannel$State) obj).subscribers)));
        ConflatedBroadcastChannel$Subscriber[] conflatedBroadcastChannel$SubscriberArr = ((ConflatedBroadcastChannel$State) obj).subscribers;
        if (conflatedBroadcastChannel$SubscriberArr != null) {
            for (ConflatedBroadcastChannel$Subscriber offerInternal : conflatedBroadcastChannel$SubscriberArr) {
                offerInternal.offerInternal(e);
            }
        }
        this._updating = 0;
        return null;
    }

    @NotNull
    public SelectClause2<E, SendChannel<E>> getOnSend() {
        return new ConflatedBroadcastChannel$onSend$1(this);
    }

    private final <R> void registerSelectSend(SelectInstance<? super R> selectInstance, E e, Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ? extends Object> function2) {
        if (selectInstance.trySelect()) {
            e = offerInternal(e);
            if (e != null) {
                selectInstance.resumeSelectWithException(e.getSendException());
            } else {
                UndispatchedKt.startCoroutineUnintercepted(function2, this, selectInstance.getCompletion());
            }
        }
    }

    public final E getValue() {
        Object obj = this._state;
        if (obj instanceof ConflatedBroadcastChannel$Closed) {
            throw ((ConflatedBroadcastChannel$Closed) obj).getValueException();
        } else if (obj instanceof ConflatedBroadcastChannel$State) {
            E e = ((ConflatedBroadcastChannel$State) obj).value;
            if (e != UNDEFINED) {
                return e;
            }
            throw new IllegalStateException("No value");
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid state ");
            stringBuilder.append(obj);
            throw new IllegalStateException(stringBuilder.toString().toString());
        }
    }

    private final void closeSubscriber(ConflatedBroadcastChannel$Subscriber<E> conflatedBroadcastChannel$Subscriber) {
        Object obj;
        Object obj2;
        ConflatedBroadcastChannel$Subscriber[] conflatedBroadcastChannel$SubscriberArr;
        do {
            obj = this._state;
            if (!(obj instanceof ConflatedBroadcastChannel$Closed)) {
                if (obj instanceof ConflatedBroadcastChannel$State) {
                    ConflatedBroadcastChannel$State conflatedBroadcastChannel$State = (ConflatedBroadcastChannel$State) obj;
                    obj2 = conflatedBroadcastChannel$State.value;
                    if (obj != null) {
                        conflatedBroadcastChannel$SubscriberArr = conflatedBroadcastChannel$State.subscribers;
                        if (conflatedBroadcastChannel$SubscriberArr == null) {
                            Intrinsics.throwNpe();
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
                    }
                }
                conflatedBroadcastChannel$Subscriber = new StringBuilder();
                conflatedBroadcastChannel$Subscriber.append("Invalid state ");
                conflatedBroadcastChannel$Subscriber.append(obj);
                throw new IllegalStateException(conflatedBroadcastChannel$Subscriber.toString().toString());
            }
            return;
        } while (!_state$FU.compareAndSet(this, obj, new ConflatedBroadcastChannel$State(obj2, removeSubscriber(conflatedBroadcastChannel$SubscriberArr, conflatedBroadcastChannel$Subscriber))));
    }

    public boolean close(@Nullable Throwable th) {
        Object obj;
        do {
            obj = this._state;
            int i = 0;
            if (obj instanceof ConflatedBroadcastChannel$Closed) {
                return false;
            }
            if (!(obj instanceof ConflatedBroadcastChannel$State)) {
                th = new StringBuilder();
                th.append("Invalid state ");
                th.append(obj);
                throw new IllegalStateException(th.toString().toString());
            }
        } while (!_state$FU.compareAndSet(this, obj, th == null ? CLOSED : new ConflatedBroadcastChannel$Closed(th)));
        if (obj != null) {
            ConflatedBroadcastChannel$Subscriber[] conflatedBroadcastChannel$SubscriberArr = ((ConflatedBroadcastChannel$State) obj).subscribers;
            if (conflatedBroadcastChannel$SubscriberArr != null) {
                int length = conflatedBroadcastChannel$SubscriberArr.length;
                while (i < length) {
                    conflatedBroadcastChannel$SubscriberArr[i].close(th);
                    i++;
                }
            }
            invokeOnCloseHandler(th);
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ConflatedBroadcastChannel.State<E>");
    }
}
