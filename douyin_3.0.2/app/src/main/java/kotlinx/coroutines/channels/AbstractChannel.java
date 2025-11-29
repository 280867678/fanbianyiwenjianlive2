package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.C1496j;
import java.util.concurrent.CancellationException;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.coroutines.jvm.internal.boxing;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancelHandler;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Debug;
import kotlinx.coroutines.DebugStrings;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ValueOrClosed;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.LockFreeLinkedList;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.StackTraceRecovery;
import kotlinx.coroutines.p318a.Undispatched;
import kotlinx.coroutines.selects.Select;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AbstractChannel.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0007IJKLMNOB\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u0016\u0010\u0016\u001a\u00020\u00192\u000e\u0010\u0017\u001a\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0010¢\u0006\u0002\b\u001dJ\b\u0010\u001e\u001a\u00020\u0019H\u0014J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0004J\u0016\u0010!\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0002JR\u0010$\u001a\u00020\u0006\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2$\u0010(\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)2\u0006\u0010,\u001a\u00020-H\u0002ø\u0001\u0000¢\u0006\u0002\u0010.J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0086\u0002J\b\u00101\u001a\u00020\u0019H\u0014J\b\u00102\u001a\u00020\u0019H\u0014J\r\u00103\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u00104J\n\u00105\u001a\u0004\u0018\u00010*H\u0014J\u0016\u00106\u001a\u0004\u0018\u00010*2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030'H\u0014J\u0011\u0010\"\u001a\u00028\u0000H\u0086@ø\u0001\u0000¢\u0006\u0002\u00107J\u001a\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0086@ø\u0001\u0000ø\u0001\u0000¢\u0006\u0002\u00107J\u0013\u00109\u001a\u0004\u0018\u00018\u0000H\u0086@ø\u0001\u0000¢\u0006\u0002\u00107J\u0019\u0010:\u001a\u0004\u0018\u00018\u00002\b\u0010;\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0002\u0010<J\u0017\u0010=\u001a\u00028\u00002\b\u0010;\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0002\u0010<J\u001f\u0010>\u001a\u0002H%\"\u0004\b\u0001\u0010%2\u0006\u0010,\u001a\u00020-H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010?JH\u0010@\u001a\u00020\u0019\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2\"\u0010(\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002ø\u0001\u0000¢\u0006\u0002\u0010AJQ\u0010B\u001a\u00020\u0019\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2(\u0010(\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0002\u0010AJJ\u0010C\u001a\u00020\u0019\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2$\u0010(\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002ø\u0001\u0000¢\u0006\u0002\u0010AJ \u0010D\u001a\u00020\u00192\n\u0010E\u001a\u0006\u0012\u0002\b\u00030F2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#H\u0002J\u0010\u0010G\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010HH\u0014R\u0014\u0010\u0005\u001a\u00020\u00068DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0006X¤\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u0012\u0010\n\u001a\u00020\u0006X¤\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR\u0011\u0010\f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u000e8VX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000e8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractChannel;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/AbstractSendChannel;", "Lkotlinx/coroutines/channels/Channel;", "()V", "hasReceiveOrClosed", "", "getHasReceiveOrClosed", "()Z", "isBufferAlwaysEmpty", "isBufferEmpty", "isClosedForReceive", "isEmpty", "onReceive", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveOrClosed", "Lkotlinx/coroutines/channels/ValueOrClosed;", "getOnReceiveOrClosed", "onReceiveOrNull", "getOnReceiveOrNull", "cancel", "cause", "", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelInternal", "cancelInternal$kotlinx_coroutines_core", "cleanupSendQueueOnCancel", "describeTryPoll", "Lkotlinx/coroutines/channels/AbstractChannel$TryPollDesc;", "enqueueReceive", "receive", "Lkotlinx/coroutines/channels/Receive;", "enqueueReceiveSelect", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "receiveMode", "", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;I)Z", "iterator", "Lkotlinx/coroutines/channels/ChannelIterator;", "onReceiveDequeued", "onReceiveEnqueued", "poll", "()Ljava/lang/Object;", "pollInternal", "pollSelectInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveOrClosed", "receiveOrNull", "receiveOrNullResult", C1496j.f10018c, "(Ljava/lang/Object;)Ljava/lang/Object;", "receiveResult", "receiveSuspend", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerSelectReceive", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "registerSelectReceiveOrClosed", "registerSelectReceiveOrNull", "removeReceiveOnCancel", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "takeFirstReceiveOrPeekClosed", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "IdempotentTokenValue", "Itr", "ReceiveElement", "ReceiveHasNext", "ReceiveSelect", "RemoveReceiveOnCancel", "TryPollDesc", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class AbstractChannel<E> extends AbstractSendChannel<E> implements Channel<E> {
    /* renamed from: a */
    protected abstract boolean mo3119a();

    /* renamed from: b */
    protected abstract boolean mo3116b();

    /* renamed from: p */
    protected void m3632p() {
    }

    /* renamed from: q */
    protected void m3631q() {
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.a$h */
    /* loaded from: classes2.dex */
    public static final class C5989h extends LockFreeLinkedListNode.AbstractC6346c {

        /* renamed from: a */
        final /* synthetic */ LockFreeLinkedListNode f32013a;

        /* renamed from: b */
        final /* synthetic */ AbstractChannel f32014b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5989h(LockFreeLinkedListNode lVar, LockFreeLinkedListNode lVar2, AbstractChannel aVar) {
            super(lVar2);
            this.f32013a = lVar;
            this.f32014b = aVar;
        }

        @Nullable
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Object mo2030a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.f32014b.mo3116b()) {
                return null;
            }
            return LockFreeLinkedList.m2351e();
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Annotations(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: o */
    public /* synthetic */ void mo2991o() {
        mo3620a((CancellationException) null);
    }

    @Nullable
    /* renamed from: c */
    protected Object mo3530c() {
        Send w;
        Object a;
        do {
            w = m3554w();
            if (w == null) {
                return C6002b.f32030f;
            }
            a = w.mo3154a((Object) null);
        } while (a == null);
        w.mo3151a_(a);
        return w.ae_();
    }

    @Nullable
    /* renamed from: a */
    protected Object mo3531a(@NotNull SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        C5988g<E> j = m3633j();
        Object a = select.mo2077a((AtomicDesc) j);
        if (a != null) {
            return a;
        }
        Send d = j.m2303d();
        Object obj = j.f32011a;
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        d.mo3151a_(obj);
        return j.f32012b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final boolean m3636d() {
        return m3557r().m2323i() instanceof ReceiveOrClosed;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: e */
    public final boolean mo3504e() {
        return m3555v() != null && mo3116b();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final boolean ah_() {
        return !(m3557r().m2323i() instanceof Send) && mo3116b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    /* renamed from: a */
    public final Object mo3512a(@NotNull Continuation<? super E> continuation) {
        Object c = mo3530c();
        return c != C6002b.f32030f ? m3635g(c) : m3648a(0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    private final E m3635g(Object obj) {
        if (!(obj instanceof Closed)) {
            return obj;
        }
        throw StackTraceRecovery.m2453a(((Closed) obj).m3148c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean m3644a(Receive<? super E> acVar) {
        boolean z = false;
        if (mo3119a()) {
            LockFreeLinkedListHead r = m3557r();
            while (true) {
                Object j = r.m2322j();
                if (j != null) {
                    LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) j;
                    if (!(lVar instanceof Send)) {
                        if (lVar.m2341a(acVar, r)) {
                            z = true;
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                }
            }
        } else {
            LockFreeLinkedListHead r2 = m3557r();
            Receive<? super E> acVar2 = acVar;
            C5989h hVar = new C5989h(acVar2, acVar2, this);
            while (true) {
                Object j2 = r2.m2322j();
                if (j2 != null) {
                    LockFreeLinkedListNode lVar2 = (LockFreeLinkedListNode) j2;
                    if (!(lVar2 instanceof Send)) {
                        switch (lVar2.m2340a((LockFreeLinkedListNode) acVar2, (LockFreeLinkedListNode) r2, (LockFreeLinkedListNode.AbstractC6346c) hVar)) {
                            case 1:
                                z = true;
                                break;
                        }
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                }
            }
        }
        if (z) {
            m3632p();
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    /* renamed from: b_ */
    public final Object mo3506b_(@NotNull Continuation<? super E> continuation) {
        Object c = mo3530c();
        return c != C6002b.f32030f ? m3634h(c) : m3648a(1, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    private final E m3634h(Object obj) {
        if (!(obj instanceof Closed)) {
            return obj;
        }
        Closed tVar = (Closed) obj;
        if (tVar.f32094a == null) {
            return null;
        }
        throw StackTraceRecovery.m2453a(tVar.f32094a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    /* renamed from: a_ */
    public final Object mo3509a_(@NotNull Continuation<? super ValueOrClosed<? extends E>> continuation) {
        Object obj;
        Object c = mo3530c();
        if (c == C6002b.f32030f) {
            return m3648a(2, continuation);
        }
        if (c instanceof Closed) {
            ValueOrClosed.C6001b bVar = ValueOrClosed.f32022a;
            obj = ValueOrClosed.m3593f(new ValueOrClosed.C6000a(((Closed) c).f32094a));
        } else {
            ValueOrClosed.C6001b bVar2 = ValueOrClosed.f32022a;
            obj = ValueOrClosed.m3593f(c);
        }
        return ValueOrClosed.m3592g(obj);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    public final E ak_() {
        Object c = mo3530c();
        if (c == C6002b.f32030f) {
            return null;
        }
        return m3634h(c);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: a */
    public final void mo3620a(@Nullable CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException(DebugStrings.m3831b(this) + " was cancelled");
        }
        mo3619b((Throwable) cancellationException);
    }

    /* renamed from: a */
    public boolean mo3619b(@Nullable Throwable th) {
        boolean b_ = mo3122b_(th);
        mo3529h();
        return b_;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void mo3529h() {
        Closed<?> u = m3556u();
        if (u != null) {
            while (true) {
                Send w = m3554w();
                if (w == null) {
                    throw new IllegalStateException("Cannot happen".toString());
                } else if (!(w instanceof Closed)) {
                    w.mo3152a(u);
                } else if (Debug.m3839a()) {
                    if (!(w == u)) {
                        throw new AssertionError();
                    }
                    return;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalStateException("Cannot happen".toString());
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public final ChannelIterator<E> aj_() {
        return new C5983b(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: j */
    public final C5988g<E> m3633j() {
        return new C5988g<>(m3557r());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003H\u0014R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$TryPollDesc;", ExifInterface.f4742eg, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "Lkotlinx/coroutines/channels/Send;", "Lkotlinx/coroutines/internal/RemoveFirstDesc;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;)V", "pollResult", "Ljava/lang/Object;", "resumeToken", "", "failure", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "validatePrepared", "", "node", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.a$g */
    /* loaded from: classes2.dex */
    public static final class C5988g<E> extends LockFreeLinkedListNode.C6347d<Send> {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: a */
        public Object f32011a;
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: b */
        public E f32012b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5988g(@NotNull LockFreeLinkedListHead queue) {
            super(queue);
            Intrinsics.checkParameterIsNotNull(queue, "queue");
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.C6347d, kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @Nullable
        /* renamed from: a */
        protected Object mo2311a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (affected instanceof Closed) {
                return affected;
            }
            if (!(affected instanceof Send)) {
                return C6002b.f32030f;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public boolean mo2312a(@NotNull Send node) {
            Intrinsics.checkParameterIsNotNull(node, "node");
            Object a = node.mo3154a(this);
            if (a == null) {
                return false;
            }
            this.f32011a = a;
            this.f32012b = (E) node.ae_();
            return true;
        }
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001JH\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0001\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00062\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m3936d2 = {"kotlinx/coroutines/channels/AbstractChannel$onReceive$1", "Lkotlinx/coroutines/selects/SelectClause1;", "registerSelectClause1", "", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.a$i */
    /* loaded from: classes2.dex */
    public static final class C5990i implements SelectClause1<E> {
        C5990i() {
        }

        @Override // kotlinx.coroutines.selects.SelectClause1
        /* renamed from: a */
        public <R> void mo1953a(@NotNull SelectInstance<? super R> select, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            AbstractChannel.this.m3642a(select, block);
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* renamed from: k */
    public final SelectClause1<E> mo3503k() {
        return new C5990i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final <R> void m3642a(SelectInstance<? super R> fVar, Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        while (!fVar.mo2076f()) {
            if (!ah_()) {
                Object a = mo3531a((SelectInstance<?>) fVar);
                if (a != Select.m2073b()) {
                    if (a != C6002b.f32030f) {
                        if (!(a instanceof Closed)) {
                            Undispatched.m3903a(function2, a, fVar.mo2081a());
                            return;
                        }
                        throw StackTraceRecovery.m2453a(((Closed) a).m3148c());
                    }
                } else {
                    return;
                }
            } else if (function2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type suspend (kotlin.Any?) -> R");
            } else if (m3641a(fVar, function2, 0)) {
                return;
            }
        }
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001JJ\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0001\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00062$\u0010\u0007\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m3936d2 = {"kotlinx/coroutines/channels/AbstractChannel$onReceiveOrNull$1", "Lkotlinx/coroutines/selects/SelectClause1;", "registerSelectClause1", "", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.a$k */
    /* loaded from: classes2.dex */
    public static final class C5992k implements SelectClause1<E> {
        C5992k() {
        }

        @Override // kotlinx.coroutines.selects.SelectClause1
        /* renamed from: a */
        public <R> void mo1953a(@NotNull SelectInstance<? super R> select, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            AbstractChannel.this.m3639b(select, block);
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* renamed from: l */
    public final SelectClause1<E> mo3502l() {
        return new C5992k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final <R> void m3639b(SelectInstance<? super R> fVar, Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        while (!fVar.mo2076f()) {
            if (!ah_()) {
                Object a = mo3531a((SelectInstance<?>) fVar);
                if (a != Select.m2073b()) {
                    if (a != C6002b.f32030f) {
                        if (a instanceof Closed) {
                            Closed tVar = (Closed) a;
                            if (tVar.f32094a != null) {
                                throw StackTraceRecovery.m2453a(tVar.f32094a);
                            } else if (fVar.mo2080a((Object) null)) {
                                Undispatched.m3903a(function2, (Object) null, fVar.mo2081a());
                                return;
                            } else {
                                return;
                            }
                        } else {
                            Undispatched.m3903a(function2, a, fVar.mo2081a());
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else if (function2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type suspend (kotlin.Any?) -> R");
            } else if (m3641a(fVar, function2, 1)) {
                return;
            }
        }
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001JQ\u0010\u0003\u001a\u00020\u0004\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0016ø\u0001\u0000ø\u0001\u0000¢\u0006\u0002\u0010\fø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m3936d2 = {"kotlinx/coroutines/channels/AbstractChannel$onReceiveOrClosed$1", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlinx/coroutines/channels/ValueOrClosed;", "registerSelectClause1", "", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.a$j */
    /* loaded from: classes2.dex */
    public static final class C5991j implements SelectClause1<ValueOrClosed<? extends E>> {
        C5991j() {
        }

        @Override // kotlinx.coroutines.selects.SelectClause1
        /* renamed from: a */
        public <R> void mo1953a(@NotNull SelectInstance<? super R> select, @NotNull Function2<? super ValueOrClosed<? extends E>, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            AbstractChannel.this.m3637c(select, block);
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public SelectClause1<ValueOrClosed<E>> ai_() {
        return new C5991j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final <R> void m3637c(SelectInstance<? super R> fVar, Function2<? super ValueOrClosed<? extends E>, ? super Continuation<? super R>, ? extends Object> function2) {
        while (!fVar.mo2076f()) {
            if (!ah_()) {
                Object a = mo3531a((SelectInstance<?>) fVar);
                if (a != Select.m2073b()) {
                    if (a == C6002b.f32030f) {
                        continue;
                    } else if (a instanceof Closed) {
                        ValueOrClosed.C6001b bVar = ValueOrClosed.f32022a;
                        Undispatched.m3903a(function2, ValueOrClosed.m3592g(ValueOrClosed.m3593f(new ValueOrClosed.C6000a(((Closed) a).f32094a))), fVar.mo2081a());
                    } else {
                        ValueOrClosed.C6001b bVar2 = ValueOrClosed.f32022a;
                        Undispatched.m3903a(function2, ValueOrClosed.m3592g(ValueOrClosed.m3593f(a)), fVar.mo2081a());
                        return;
                    }
                } else {
                    return;
                }
            } else if (function2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type suspend (kotlin.Any?) -> R");
            } else if (m3641a(fVar, function2, 2)) {
                return;
            }
        }
    }

    /* renamed from: a */
    private final <R> boolean m3641a(SelectInstance<? super R> fVar, Function2<Object, ? super Continuation<? super R>, ? extends Object> function2, int i) {
        C5986e eVar = new C5986e(this, fVar, function2, i);
        boolean a = m3644a((Receive) eVar);
        if (a) {
            fVar.mo2078a((DisposableHandle) eVar);
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @Nullable
    /* renamed from: n */
    public ReceiveOrClosed<E> mo3558n() {
        ReceiveOrClosed<E> n = super.mo3558n();
        if (n != null && !(n instanceof Closed)) {
            m3631q();
        }
        return n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m3643a(CancellableContinuation<?> nVar, Receive<?> acVar) {
        nVar.mo2230a((Function1<? super Throwable, Unit>) new C5987f(this, acVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$RemoveReceiveOnCancel;", "Lkotlinx/coroutines/CancelHandler;", "receive", "Lkotlinx/coroutines/channels/Receive;", "(Lkotlinx/coroutines/channels/AbstractChannel;Lkotlinx/coroutines/channels/Receive;)V", "invoke", "", "cause", "", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.a$f */
    /* loaded from: classes2.dex */
    public final class C5987f extends CancelHandler {

        /* renamed from: a */
        final /* synthetic */ AbstractChannel f32009a;

        /* renamed from: b */
        private final Receive<?> f32010b;

        public C5987f(AbstractChannel aVar, @NotNull Receive<?> receive) {
            Intrinsics.checkParameterIsNotNull(receive, "receive");
            this.f32009a = aVar;
            this.f32010b = receive;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Throwable th) {
            mo2050a(th);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.CancelHandlerBase
        /* renamed from: a */
        public void mo2050a(@Nullable Throwable th) {
            if (this.f32010b.ap_()) {
                this.f32009a.m3631q();
            }
        }

        @NotNull
        public String toString() {
            return "RemoveReceiveOnCancel[" + this.f32010b + ']';
        }
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0011\u0010\u000e\u001a\u00020\u000fH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0011\u0010\u0012\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0013\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u000bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$Itr;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/ChannelIterator;", "channel", "Lkotlinx/coroutines/channels/AbstractChannel;", "(Lkotlinx/coroutines/channels/AbstractChannel;)V", "getChannel", "()Lkotlinx/coroutines/channels/AbstractChannel;", C1496j.f10018c, "", "getResult", "()Ljava/lang/Object;", "setResult", "(Ljava/lang/Object;)V", "hasNext", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasNextResult", "hasNextSuspend", "next", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.a$b */
    /* loaded from: classes2.dex */
    private static final class C5983b<E> implements ChannelIterator<E> {
        @Nullable

        /* renamed from: a */
        private Object f31999a = C6002b.f32030f;
        @NotNull

        /* renamed from: b */
        private final AbstractChannel<E> f32000b;

        public C5983b(@NotNull AbstractChannel<E> channel) {
            Intrinsics.checkParameterIsNotNull(channel, "channel");
            this.f32000b = channel;
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        @Annotations(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        @JvmName(name = "next")
        @Nullable
        /* renamed from: c */
        public /* synthetic */ Object mo3499c(@NotNull Continuation<? super E> continuation) {
            return ChannelIterator.C6017a.m3498a(this, continuation);
        }

        @NotNull
        /* renamed from: c */
        public final AbstractChannel<E> m3626c() {
            return this.f32000b;
        }

        @Nullable
        /* renamed from: a */
        public final Object m3630a() {
            return this.f31999a;
        }

        /* renamed from: a */
        public final void m3629a(@Nullable Object obj) {
            this.f31999a = obj;
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        @Nullable
        /* renamed from: a */
        public Object mo3501a(@NotNull Continuation<? super Boolean> continuation) {
            if (this.f31999a != C6002b.f32030f) {
                return boxing.boxBoolean(m3628b(this.f31999a));
            }
            this.f31999a = this.f32000b.mo3530c();
            return this.f31999a != C6002b.f32030f ? boxing.boxBoolean(m3628b(this.f31999a)) : m3627b(continuation);
        }

        /* renamed from: b */
        private final boolean m3628b(Object obj) {
            if (!(obj instanceof Closed)) {
                return true;
            }
            Closed tVar = (Closed) obj;
            if (tVar.f32094a == null) {
                return false;
            }
            throw StackTraceRecovery.m2453a(tVar.m3148c());
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        /* renamed from: b */
        public E mo3500b() {
            E e = (E) this.f31999a;
            if (e instanceof Closed) {
                throw StackTraceRecovery.m2453a(((Closed) e).m3148c());
            } else if (e != C6002b.f32030f) {
                this.f31999a = C6002b.f32030f;
                return e;
            } else {
                throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
            }
        }

        @Nullable
        /* renamed from: b */
        final /* synthetic */ Object m3627b(@NotNull Continuation<? super Boolean> continuation) {
            CancellableContinuationImpl oVar = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 0);
            CancellableContinuationImpl oVar2 = oVar;
            C5985d dVar = new C5985d(this, oVar2);
            while (true) {
                C5985d dVar2 = dVar;
                if (!m3626c().m3644a((Receive) dVar2)) {
                    Object c = m3626c().mo3530c();
                    m3629a(c);
                    if (!(c instanceof Closed)) {
                        if (c != C6002b.f32030f) {
                            Boolean boxBoolean = boxing.boxBoolean(true);
                            Result.Companion companion = Result.Companion;
                            oVar2.resumeWith(Result.m39008constructorimpl(boxBoolean));
                            break;
                        }
                    } else {
                        Closed tVar = (Closed) c;
                        if (tVar.f32094a == null) {
                            Boolean boxBoolean2 = boxing.boxBoolean(false);
                            Result.Companion companion2 = Result.Companion;
                            oVar2.resumeWith(Result.m39008constructorimpl(boxBoolean2));
                        } else {
                            Throwable c2 = tVar.m3148c();
                            Result.Companion companion3 = Result.Companion;
                            oVar2.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(c2)));
                        }
                    }
                } else {
                    m3626c().m3643a(oVar2, dVar2);
                    break;
                }
            }
            Object g = oVar.m2216g();
            if (g == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbes.probeCoroutineSuspended(continuation);
            }
            return g;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u0014\u0010\f\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016J\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00028\u0001¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016J!\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00028\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010\u0016R\u0018\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$ReceiveElement;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/Receive;", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "receiveMode", "", "(Lkotlinx/coroutines/CancellableContinuation;I)V", "completeResumeReceive", "", "token", "resumeReceiveClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "resumeValue", "value", "(Ljava/lang/Object;)Ljava/lang/Object;", "toString", "", "tryResumeReceive", "idempotent", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.a$c */
    /* loaded from: classes2.dex */
    public static final class C5984c<E> extends Receive<E> {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final CancellableContinuation<Object> f32001a;
        @JvmPlatformAnnotations

        /* renamed from: b */
        public final int f32002b;

        public C5984c(@NotNull CancellableContinuation<Object> cont, int i) {
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.f32001a = cont;
            this.f32002b = i;
        }

        @Nullable
        /* renamed from: a */
        public final Object m3625a(E e) {
            if (this.f32002b != 2) {
                return e;
            }
            ValueOrClosed.C6001b bVar = ValueOrClosed.f32022a;
            return ValueOrClosed.m3592g(ValueOrClosed.m3593f(e));
        }

        @Override // kotlinx.coroutines.channels.ReceiveOrClosed
        @Nullable
        /* renamed from: a */
        public Object mo3153a(E e, @Nullable Object obj) {
            return this.f32001a.mo2236a((CancellableContinuation<Object>) m3625a((C5984c<E>) e), obj);
        }

        @Override // kotlinx.coroutines.channels.ReceiveOrClosed
        /* renamed from: b */
        public void mo3149b(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            this.f32001a.mo2238a(token);
        }

        @Override // kotlinx.coroutines.channels.Receive
        /* renamed from: a */
        public void mo3621a(@NotNull Closed<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            if (this.f32002b == 1 && closed.f32094a == null) {
                Result.Companion companion = Result.Companion;
                this.f32001a.resumeWith(Result.m39008constructorimpl(null));
            } else if (this.f32002b == 2) {
                ValueOrClosed.C6001b bVar = ValueOrClosed.f32022a;
                ValueOrClosed g = ValueOrClosed.m3592g(ValueOrClosed.m3593f(new ValueOrClosed.C6000a(closed.f32094a)));
                Result.Companion companion2 = Result.Companion;
                this.f32001a.resumeWith(Result.m39008constructorimpl(g));
            } else {
                Throwable c = closed.m3148c();
                Result.Companion companion3 = Result.Companion;
                this.f32001a.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(c)));
            }
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "ReceiveElement[receiveMode=" + this.f32002b + ']';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0014\u0010\r\u001a\u00020\n2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J!\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00028\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\u0015R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$ReceiveHasNext;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/Receive;", "iterator", "Lkotlinx/coroutines/channels/AbstractChannel$Itr;", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/channels/AbstractChannel$Itr;Lkotlinx/coroutines/CancellableContinuation;)V", "completeResumeReceive", "", "token", "", "resumeReceiveClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeReceive", "value", "idempotent", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.a$d */
    /* loaded from: classes2.dex */
    public static final class C5985d<E> extends Receive<E> {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final C5983b<E> f32003a;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: b */
        public final CancellableContinuation<Boolean> f32004b;

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "ReceiveHasNext";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C5985d(@NotNull C5983b<E> iterator, @NotNull CancellableContinuation<? super Boolean> cont) {
            Intrinsics.checkParameterIsNotNull(iterator, "iterator");
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.f32003a = iterator;
            this.f32004b = cont;
        }

        @Override // kotlinx.coroutines.channels.ReceiveOrClosed
        @Nullable
        /* renamed from: a */
        public Object mo3153a(E e, @Nullable Object obj) {
            Object a = this.f32004b.mo2236a((CancellableContinuation<Boolean>) true, obj);
            if (a != null) {
                if (obj != null) {
                    return new C5982a(a, e);
                }
                this.f32003a.m3629a(e);
            }
            return a;
        }

        @Override // kotlinx.coroutines.channels.ReceiveOrClosed
        /* renamed from: b */
        public void mo3149b(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (token instanceof C5982a) {
                C5982a aVar = (C5982a) token;
                this.f32003a.m3629a(aVar.f31998b);
                this.f32004b.mo2238a(aVar.f31997a);
                return;
            }
            this.f32004b.mo2238a(token);
        }

        @Override // kotlinx.coroutines.channels.Receive
        /* renamed from: a */
        public void mo3621a(@NotNull Closed<?> closed) {
            Object obj;
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            if (closed.f32094a == null) {
                obj = CancellableContinuation.C6352a.m2242a(this.f32004b, false, null, 2, null);
            } else {
                obj = this.f32004b.mo2233a(StackTraceRecovery.m2451a(closed.m3148c(), this.f32004b));
            }
            if (obj != null) {
                this.f32003a.m3629a(closed);
                this.f32004b.mo2238a(obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u00032\u00020\u0004BR\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012$\u0010\t\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0006\u0010\r\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\u0014\u0010\u0015\u001a\u00020\u00122\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J!\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00028\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\u001dR3\u0010\t\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0010R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$ReceiveSelect;", "R", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/Receive;", "Lkotlinx/coroutines/DisposableHandle;", "channel", "Lkotlinx/coroutines/channels/AbstractChannel;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "receiveMode", "", "(Lkotlinx/coroutines/channels/AbstractChannel;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;I)V", "Lkotlin/jvm/functions/Function2;", "completeResumeReceive", "", "token", "dispose", "resumeReceiveClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeReceive", "value", "idempotent", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.a$e */
    /* loaded from: classes2.dex */
    public static final class C5986e<R, E> extends Receive<E> implements DisposableHandle {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final AbstractChannel<E> f32005a;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: b */
        public final SelectInstance<R> f32006b;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: c */
        public final Function2<Object, Continuation<? super R>, Object> f32007c;
        @JvmPlatformAnnotations

        /* renamed from: d */
        public final int f32008d;

        /* JADX WARN: Multi-variable type inference failed */
        public C5986e(@NotNull AbstractChannel<E> channel, @NotNull SelectInstance<? super R> select, @NotNull Function2<Object, ? super Continuation<? super R>, ? extends Object> block, int i) {
            Intrinsics.checkParameterIsNotNull(channel, "channel");
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.f32005a = channel;
            this.f32006b = select;
            this.f32007c = block;
            this.f32008d = i;
        }

        @Override // kotlinx.coroutines.channels.ReceiveOrClosed
        @Nullable
        /* renamed from: a */
        public Object mo3153a(E e, @Nullable Object obj) {
            if (this.f32006b.mo2080a(obj)) {
                return e != null ? e : C6002b.f32033i;
            }
            return null;
        }

        @Override // kotlinx.coroutines.channels.ReceiveOrClosed
        /* renamed from: b */
        public void mo3149b(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (token == C6002b.f32033i) {
                token = null;
            }
            Function2<Object, Continuation<? super R>, Object> function2 = this.f32007c;
            if (this.f32008d == 2) {
                ValueOrClosed.C6001b bVar = ValueOrClosed.f32022a;
                token = ValueOrClosed.m3592g(ValueOrClosed.m3593f(token));
            }
            ContinuationKt.startCoroutine(function2, token, this.f32006b.mo2081a());
        }

        @Override // kotlinx.coroutines.channels.Receive
        /* renamed from: a */
        public void mo3621a(@NotNull Closed<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            if (this.f32006b.mo2080a((Object) null)) {
                switch (this.f32008d) {
                    case 0:
                        this.f32006b.mo2079a(closed.m3148c());
                        return;
                    case 1:
                        if (closed.f32094a == null) {
                            ContinuationKt.startCoroutine(this.f32007c, null, this.f32006b.mo2081a());
                            return;
                        } else {
                            this.f32006b.mo2079a(closed.m3148c());
                            return;
                        }
                    case 2:
                        Function2<Object, Continuation<? super R>, Object> function2 = this.f32007c;
                        ValueOrClosed.C6001b bVar = ValueOrClosed.f32022a;
                        ContinuationKt.startCoroutine(function2, ValueOrClosed.m3592g(ValueOrClosed.m3593f(new ValueOrClosed.C6000a(closed.f32094a))), this.f32006b.mo2081a());
                        return;
                    default:
                        return;
                }
            }
        }

        @Override // kotlinx.coroutines.DisposableHandle
        /* renamed from: a */
        public void mo2037a() {
            if (ap_()) {
                this.f32005a.m3631q();
            }
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "ReceiveSelect[" + this.f32006b + ",receiveMode=" + this.f32008d + ']';
        }
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0002\u0010\u0005R\u0010\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$IdempotentTokenValue;", ExifInterface.f4742eg, "", "token", "value", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.a$a */
    /* loaded from: classes2.dex */
    private static final class C5982a<E> {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final Object f31997a;
        @JvmPlatformAnnotations

        /* renamed from: b */
        public final E f31998b;

        public C5982a(@NotNull Object token, E e) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            this.f31997a = token;
            this.f31998b = e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: a */
    final /* synthetic */ <R> Object m3648a(int i, @NotNull Continuation<? super R> continuation) {
        CancellableContinuationImpl oVar = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 0);
        CancellableContinuationImpl oVar2 = oVar;
        C5984c cVar = new C5984c(oVar2, i);
        while (true) {
            C5984c cVar2 = cVar;
            if (!m3644a((Receive) cVar2)) {
                Object c = mo3530c();
                if (!(c instanceof Closed)) {
                    if (c != C6002b.f32030f) {
                        Object a = cVar.m3625a((C5984c) c);
                        Result.Companion companion = Result.Companion;
                        oVar2.resumeWith(Result.m39008constructorimpl(a));
                        break;
                    }
                } else {
                    cVar.mo3621a((Closed<?>) c);
                    break;
                }
            } else {
                m3643a(oVar2, cVar2);
                break;
            }
        }
        Object g = oVar.m2216g();
        if (g == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return g;
    }
}
