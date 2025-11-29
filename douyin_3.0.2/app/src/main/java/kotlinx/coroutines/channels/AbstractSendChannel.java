package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.lzy.okgo.model.HttpHeaders;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.C6354q;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Debug;
import kotlinx.coroutines.DebugStrings;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Yield;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.LockFreeLinkedList;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.StackTraceRecovery;
import kotlinx.coroutines.p318a.Undispatched;
import kotlinx.coroutines.selects.Select;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AbstractChannel.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0005_`abcB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u000e\u0012\u0002\b\u00030\u000ej\u0006\u0012\u0002\b\u0003`\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u000e\u0012\u0002\b\u00030\u000ej\u0006\u0012\u0002\b\u0003`\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\u001d2\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010#\u001a\u00020\u001d2\u0018\u0010\"\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u001d0 j\u0002`!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u001d2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00182\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\u00182\u0006\u0010\r\u001a\u00028\u00002\n\u0010,\u001a\u0006\u0012\u0002\b\u00030+H\u0014¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020/H\u0014¢\u0006\u0004\b0\u00101JX\u00106\u001a\u00020\u001d\"\u0004\b\u0001\u001022\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00010+2\u0006\u0010\r\u001a\u00028\u00002(\u00105\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000104\u0012\u0006\u0012\u0004\u0018\u00010\u001803H\u0002ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u001b\u0010\u0017\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u00108J\u001d\u0010:\u001a\b\u0012\u0002\b\u0003\u0018\u0001092\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b:\u0010;J\u001b\u0010=\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b<\u00108J\u001b\u0010>\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b>\u00108J\u0017\u0010?\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u000109H\u0014¢\u0006\u0004\b?\u0010@J\u0011\u0010A\u001a\u0004\u0018\u00010\u0016H\u0004¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020C8T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\bF\u0010ER\u001c\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u001c\u0010L\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\bK\u0010IR\u0016\u0010O\u001a\u00020\u00078B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020\u00078$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bP\u0010NR\u0016\u0010Q\u001a\u00020\u00078$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010NR\u0013\u0010R\u001a\u00020\u00078F@\u0006¢\u0006\u0006\u001a\u0004\bR\u0010NR\u0013\u0010S\u001a\u00020\u00078F@\u0006¢\u0006\u0006\u001a\u0004\bS\u0010NR%\u0010W\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020T8F@\u0006¢\u0006\u0006\u001a\u0004\bU\u0010VR\u001c\u0010Y\u001a\u00020X8\u0004@\u0004X\u0084\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020C8B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010E\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006d"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/SendChannel;", "<init>", "()V", "", "cause", "", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "(Ljava/lang/Throwable;)Z", "", "countQueueSize", "()I", "element", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/AddLastDesc;", "describeSendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "describeSendConflated", "Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "describeTryOffer", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "Lkotlinx/coroutines/channels/Send;", "send", "", "enqueueSend", "(Lkotlinx/coroutines/channels/Send;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/Closed;", "closed", "", "helpClose", "(Lkotlinx/coroutines/channels/Closed;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/channels/Handler;", "handler", "invokeOnClose", "(Lkotlin/jvm/functions/Function1;)V", "invokeOnCloseHandler", "(Ljava/lang/Throwable;)V", "offer", "(Ljava/lang/Object;)Z", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "onClosedIdempotent", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "registerSelectSend", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "sendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ReceiveOrClosed;", "sendFair$kotlinx_coroutines_core", "sendFair", "sendSuspend", "takeFirstReceiveOrPeekClosed", "()Lkotlinx/coroutines/channels/ReceiveOrClosed;", "takeFirstSendOrPeekClosed", "()Lkotlinx/coroutines/channels/Send;", "", "toString", "()Ljava/lang/String;", "getBufferDebugString", "bufferDebugString", "getClosedForReceive", "()Lkotlinx/coroutines/channels/Closed;", "closedForReceive", "getClosedForSend", "closedForSend", "getFull", "()Z", "full", "isBufferAlwaysFull", "isBufferFull", "isClosedForSend", "isFull", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSend", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueue", "()Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueueDebugStateString", "queueDebugStateString", "SendBuffered", "SendBufferedDesc", "SendConflatedDesc", "SendSelect", "TryOfferDesc", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class AbstractSendChannel<E> implements SendChannel<E> {

    /* renamed from: i */
    private static final AtomicReferenceFieldUpdater f32037i = AtomicReferenceFieldUpdater.newUpdater(AbstractSendChannel.class, Object.class, "onCloseHandler");
    @NotNull

    /* renamed from: h */
    private final LockFreeLinkedListHead f32038h = new LockFreeLinkedListHead();
    private volatile Object onCloseHandler = null;

    @NotNull
    /* renamed from: A */
    protected String mo3534A() {
        return "";
    }

    /* renamed from: a */
    protected void mo3125a(@NotNull LockFreeLinkedListNode closed) {
        Intrinsics.checkParameterIsNotNull(closed, "closed");
    }

    /* renamed from: s */
    protected abstract boolean mo3115s();

    /* renamed from: t */
    protected abstract boolean mo3114t();

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: r */
    public final LockFreeLinkedListHead m3557r() {
        return this.f32038h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: a */
    public Object mo3118a(E e) {
        ReceiveOrClosed<E> n;
        Object a;
        do {
            n = mo3558n();
            if (n == null) {
                return C6002b.f32029e;
            }
            a = n.mo3153a(e, null);
        } while (a == null);
        n.mo3149b(a);
        return n.mo3146e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: a */
    public Object mo3117a(E e, @NotNull SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        C6007e<E> f = m3559f(e);
        Object a = select.mo2077a((AtomicDesc) f);
        if (a != null) {
            return a;
        }
        ReceiveOrClosed<? super E> d = f.m2303d();
        Object obj = f.f32044a;
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        d.mo3149b(obj);
        return d.mo3146e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: u */
    public final Closed<?> m3556u() {
        LockFreeLinkedListNode k = this.f32038h.m2321k();
        if (!(k instanceof Closed)) {
            k = null;
        }
        Closed<?> tVar = (Closed) k;
        if (tVar == null) {
            return null;
        }
        m3568a(tVar);
        return tVar;
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$f */
    /* loaded from: classes2.dex */
    public static final class C6008f extends LockFreeLinkedListNode.AbstractC6346c {

        /* renamed from: a */
        final /* synthetic */ LockFreeLinkedListNode f32046a;

        /* renamed from: b */
        final /* synthetic */ AbstractSendChannel f32047b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6008f(LockFreeLinkedListNode lVar, LockFreeLinkedListNode lVar2, AbstractSendChannel cVar) {
            super(lVar2);
            this.f32046a = lVar;
            this.f32047b = cVar;
        }

        @Nullable
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Object mo2030a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.f32047b.mo3114t()) {
                return null;
            }
            return LockFreeLinkedList.m2351e();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: v */
    public final Closed<?> m3555v() {
        LockFreeLinkedListNode i = this.f32038h.m2323i();
        if (!(i instanceof Closed)) {
            i = null;
        }
        Closed<?> tVar = (Closed) i;
        if (tVar == null) {
            return null;
        }
        m3568a(tVar);
        return tVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
        r3 = r1;
     */
    @org.jetbrains.annotations.Nullable
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.channels.Send m3554w() {
        /*
            r4 = this;
            kotlinx.coroutines.internal.j r0 = r4.f32038h
        L_0x0002:
            java.lang.Object r1 = r0.m2324h()
            if (r1 == 0) goto L_0x002c
            kotlinx.coroutines.internal.l r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            r2 = r0
            kotlinx.coroutines.internal.l r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            r3 = 0
            if (r1 != r2) goto L_0x0011
            goto L_0x0025
        L_0x0011:
            boolean r2 = r1 instanceof kotlinx.coroutines.channels.Send
            if (r2 != 0) goto L_0x0016
            goto L_0x0025
        L_0x0016:
            r2 = r1
            kotlinx.coroutines.channels.ag r2 = (kotlinx.coroutines.channels.Send) r2
            boolean r2 = r2 instanceof kotlinx.coroutines.channels.Closed
            if (r2 == 0) goto L_0x001e
            goto L_0x0024
        L_0x001e:
            boolean r2 = r1.ap_()
            if (r2 == 0) goto L_0x0028
        L_0x0024:
            r3 = r1
        L_0x0025:
            kotlinx.coroutines.channels.ag r3 = (kotlinx.coroutines.channels.Send) r3
            return r3
        L_0x0028:
            r1.m2316p()
            goto L_0x0002
        L_0x002c:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
        */
        //  java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractSendChannel.m3554w():kotlinx.coroutines.channels.ag");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: b */
    public final ReceiveOrClosed<?> m3565b(E e) {
        LockFreeLinkedListNode lVar;
        LockFreeLinkedListHead jVar = this.f32038h;
        C6003a aVar = new C6003a(e);
        do {
            Object j = jVar.m2322j();
            if (j != null) {
                lVar = (LockFreeLinkedListNode) j;
                if (lVar instanceof ReceiveOrClosed) {
                    return (ReceiveOrClosed) lVar;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!lVar.m2341a(aVar, jVar));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: c */
    public final LockFreeLinkedListNode.C6345b<?> m3562c(E e) {
        return new C6004b(this.f32038h, e);
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u0000*\u0004\b\u0001\u0010\u00012\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003`\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014¨\u0006\r"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel$SendBufferedDesc;", ExifInterface.f4742eg, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;", "Lkotlinx/coroutines/internal/AddLastDesc;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "element", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;Ljava/lang/Object;)V", "failure", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$b */
    /* loaded from: classes2.dex */
    private static class C6004b<E> extends LockFreeLinkedListNode.C6345b<C6003a<? extends E>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6004b(@NotNull LockFreeLinkedListHead queue, E e) {
            super(queue, new C6003a(e));
            Intrinsics.checkParameterIsNotNull(queue, "queue");
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @Nullable
        /* renamed from: a */
        protected Object mo2311a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (affected instanceof Closed) {
                return affected;
            }
            if (affected instanceof ReceiveOrClosed) {
                return C6002b.f32029e;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: d */
    public final LockFreeLinkedListNode.C6345b<?> m3560d(E e) {
        return new C6005c(this.f32038h, e);
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0014¨\u0006\f"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel$SendConflatedDesc;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/AbstractSendChannel$SendBufferedDesc;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "element", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;Ljava/lang/Object;)V", "finishOnSuccess", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "next", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$c */
    /* loaded from: classes2.dex */
    private static final class C6005c<E> extends C6004b<E> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6005c(@NotNull LockFreeLinkedListHead queue, E e) {
            super(queue, e);
            Intrinsics.checkParameterIsNotNull(queue, "queue");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.C6345b, kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        /* renamed from: a */
        public void mo2309a(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            super.mo2309a(affected, next);
            if (!(affected instanceof C6003a)) {
                affected = null;
            }
            C6003a aVar = (C6003a) affected;
            if (aVar != null) {
                aVar.ap_();
            }
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean ag_() {
        return m3556u() != null;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: y */
    public final boolean mo3132y() {
        return m3575a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean m3575a() {
        return !(this.f32038h.m2323i() instanceof ReceiveOrClosed) && mo3114t();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @Nullable
    /* renamed from: a */
    public final Object mo3123a(E e, @NotNull Continuation<? super Unit> continuation) {
        return mo3121e(e) ? Unit.INSTANCE : m3561c(e, continuation);
    }

    @Nullable
    /* renamed from: b */
    public final Object m3564b(E e, @NotNull Continuation<? super Unit> continuation) {
        if (mo3121e(e)) {
            return Yield.m2910a(continuation);
        }
        return m3561c(e, continuation);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: e */
    public final boolean mo3121e(E e) {
        Throwable b;
        Throwable a;
        Object a2 = mo3118a((AbstractSendChannel<E>) e);
        if (a2 == C6002b.f32028d) {
            return true;
        }
        if (a2 == C6002b.f32029e) {
            Closed<?> u = m3556u();
            if (u == null || (b = u.m3150b()) == null || (a = StackTraceRecovery.m2453a(b)) == null) {
                return false;
            }
            throw a;
        } else if (a2 instanceof Closed) {
            throw StackTraceRecovery.m2453a(((Closed) a2).m3150b());
        } else {
            throw new IllegalStateException(("offerInternal returned " + a2).toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
        if (r5 != false) goto L_0x004f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
        return kotlinx.coroutines.channels.C6002b.f32031g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
        return null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m3573a(kotlinx.coroutines.channels.Send r5) {
        /*
            r4 = this;
            boolean r0 = r4.mo3115s()
            if (r0 == 0) goto L_0x0027
            kotlinx.coroutines.internal.j r0 = r4.f32038h
        L_0x0008:
            java.lang.Object r1 = r0.m2322j()
            if (r1 == 0) goto L_0x001f
            kotlinx.coroutines.internal.l r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            boolean r2 = r1 instanceof kotlinx.coroutines.channels.ReceiveOrClosed
            if (r2 == 0) goto L_0x0015
            return r1
        L_0x0015:
            r2 = r5
            kotlinx.coroutines.internal.l r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            boolean r1 = r1.m2341a(r2, r0)
            if (r1 == 0) goto L_0x0008
            goto L_0x004f
        L_0x001f:
            kotlin.TypeCastException r5 = new kotlin.TypeCastException
        */
        //  java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r5.<init>(r0)
            throw r5
        L_0x0027:
            kotlinx.coroutines.internal.j r0 = r4.f32038h
            kotlinx.coroutines.channels.c$f r1 = new kotlinx.coroutines.channels.c$f
            kotlinx.coroutines.internal.l r5 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r5
            r1.<init>(r5, r5, r4)
            kotlinx.coroutines.internal.l$c r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6346c) r1
        L_0x0032:
            java.lang.Object r2 = r0.m2322j()
            if (r2 == 0) goto L_0x0051
            kotlinx.coroutines.internal.l r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            boolean r3 = r2 instanceof kotlinx.coroutines.channels.ReceiveOrClosed
            if (r3 == 0) goto L_0x003f
            return r2
        L_0x003f:
            int r2 = r2.m2340a(r5, r0, r1)
            switch(r2) {
                case 1: goto L_0x0049;
                case 2: goto L_0x0047;
                default: goto L_0x0046;
            }
        L_0x0046:
            goto L_0x0032
        L_0x0047:
            r5 = 0
            goto L_0x004a
        L_0x0049:
            r5 = 1
        L_0x004a:
            if (r5 != 0) goto L_0x004f
            java.lang.Object r5 = kotlinx.coroutines.channels.C6002b.f32031g
            return r5
        L_0x004f:
            r5 = 0
            return r5
        L_0x0051:
            kotlin.TypeCastException r5 = new kotlin.TypeCastException
        */
        //  java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractSendChannel.m3573a(kotlinx.coroutines.channels.ag):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
        if (r1 != false) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
        r7 = r6.f32038h.m2321k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        if (r7 == null) goto L_0x0036;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
        m3568a((kotlinx.coroutines.channels.Closed) r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
        throw new kotlin.TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.Closed<*>");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
        m3568a(r0);
        m3574a(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
        return true;
     */
    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: b_ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo3122b_(@org.jetbrains.annotations.Nullable java.lang.Throwable r7) {
        /*
            r6 = this;
            kotlinx.coroutines.channels.t r0 = new kotlinx.coroutines.channels.t
            r0.<init>(r7)
            kotlinx.coroutines.internal.j r1 = r6.f32038h
        L_0x0007:
            java.lang.Object r2 = r1.m2322j()
            if (r2 == 0) goto L_0x0045
            kotlinx.coroutines.internal.l r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            boolean r3 = r2 instanceof kotlinx.coroutines.channels.Closed
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0017
            r3 = 1
            goto L_0x0018
        L_0x0017:
            r3 = 0
        L_0x0018:
            if (r3 != 0) goto L_0x001c
            r1 = 0
            goto L_0x0026
        L_0x001c:
            r3 = r0
            kotlinx.coroutines.internal.l r3 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r3
            boolean r2 = r2.m2341a(r3, r1)
            if (r2 == 0) goto L_0x0007
            r1 = 1
        L_0x0026:
            if (r1 != 0) goto L_0x003e
            kotlinx.coroutines.internal.j r7 = r6.f32038h
            kotlinx.coroutines.internal.l r7 = r7.m2321k()
            if (r7 == 0) goto L_0x0036
            kotlinx.coroutines.channels.t r7 = (kotlinx.coroutines.channels.Closed) r7
            r6.m3568a(r7)
            return r5
        L_0x0036:
            kotlin.TypeCastException r7 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.channels.Closed<*>"
            r7.<init>(r0)
            throw r7
        L_0x003e:
            r6.m3568a(r0)
            r6.m3574a(r7)
            return r4
        L_0x0045:
            kotlin.TypeCastException r7 = new kotlin.TypeCastException
        */
        //  java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractSendChannel.mo3122b_(java.lang.Throwable):boolean");
    }

    /* renamed from: a */
    private final void m3574a(Throwable th) {
        Object obj = this.onCloseHandler;
        if (obj != null && obj != C6002b.f32036l && f32037i.compareAndSet(this, obj, C6002b.f32036l)) {
            ((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 1)).invoke(th);
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: a */
    public void mo3142a(@NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        if (!f32037i.compareAndSet(this, null, handler)) {
            Object obj = this.onCloseHandler;
            if (obj == C6002b.f32036l) {
                throw new IllegalStateException("Another handler was already registered and successfully invoked");
            }
            throw new IllegalStateException("Another handler was already registered: " + obj);
        }
        Closed<?> u = m3556u();
        if (u != null && f32037i.compareAndSet(this, handler, C6002b.f32036l)) {
            handler.invoke(u.f32094a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m3568a(Closed<?> tVar) {
        while (true) {
            LockFreeLinkedListNode k = tVar.m2321k();
            if ((k instanceof LockFreeLinkedListHead) || !(k instanceof Receive)) {
                break;
            } else if (!k.ap_()) {
                k.m2320l();
            } else {
                ((Receive) k).mo3621a(tVar);
            }
        }
        mo3125a((LockFreeLinkedListNode) tVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
        r3 = r1;
     */
    @org.jetbrains.annotations.Nullable
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public kotlinx.coroutines.channels.ReceiveOrClosed<E> mo3558n() {
        /*
            r4 = this;
            kotlinx.coroutines.internal.j r0 = r4.f32038h
        L_0x0002:
            java.lang.Object r1 = r0.m2324h()
            if (r1 == 0) goto L_0x002c
            kotlinx.coroutines.internal.l r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            r2 = r0
            kotlinx.coroutines.internal.l r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            r3 = 0
            if (r1 != r2) goto L_0x0011
            goto L_0x0025
        L_0x0011:
            boolean r2 = r1 instanceof kotlinx.coroutines.channels.ReceiveOrClosed
            if (r2 != 0) goto L_0x0016
            goto L_0x0025
        L_0x0016:
            r2 = r1
            kotlinx.coroutines.channels.ae r2 = (kotlinx.coroutines.channels.ReceiveOrClosed) r2
            boolean r2 = r2 instanceof kotlinx.coroutines.channels.Closed
            if (r2 == 0) goto L_0x001e
            goto L_0x0024
        L_0x001e:
            boolean r2 = r1.ap_()
            if (r2 == 0) goto L_0x0028
        L_0x0024:
            r3 = r1
        L_0x0025:
            kotlinx.coroutines.channels.ae r3 = (kotlinx.coroutines.channels.ReceiveOrClosed) r3
            return r3
        L_0x0028:
            r1.m2316p()
            goto L_0x0002
        L_0x002c:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
        */
        //  java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractSendChannel.mo3558n():kotlinx.coroutines.channels.ae");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: f */
    public final C6007e<E> m3559f(E e) {
        return new C6007e<>(e, this.f32038h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003`\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0014R\u0012\u0010\u0005\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", ExifInterface.f4742eg, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "Lkotlinx/coroutines/internal/RemoveFirstDesc;", "element", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListHead;)V", "Ljava/lang/Object;", "resumeToken", "", "failure", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "validatePrepared", "", "node", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$e */
    /* loaded from: classes2.dex */
    public static final class C6007e<E> extends LockFreeLinkedListNode.C6347d<ReceiveOrClosed<? super E>> {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: a */
        public Object f32044a;
        @JvmPlatformAnnotations

        /* renamed from: b */
        public final E f32045b;

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.C6347d
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo2312a(Object obj) {
            return m3553a((ReceiveOrClosed) ((ReceiveOrClosed) obj));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6007e(E e, @NotNull LockFreeLinkedListHead queue) {
            super(queue);
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            this.f32045b = e;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.C6347d, kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @Nullable
        /* renamed from: a */
        protected Object mo2311a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (affected instanceof Closed) {
                return affected;
            }
            if (!(affected instanceof ReceiveOrClosed)) {
                return C6002b.f32029e;
            }
            return null;
        }

        /* renamed from: a */
        protected boolean m3553a(@NotNull ReceiveOrClosed<? super E> node) {
            Intrinsics.checkParameterIsNotNull(node, "node");
            Object a = node.mo3153a((E) this.f32045b, this);
            if (a == null) {
                return false;
            }
            this.f32044a = a;
            return true;
        }
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001JV\u0010\u0003\u001a\u00020\u0004\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0006\u0010\b\u001a\u00028\u00002(\u0010\t\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m3936d2 = {"kotlinx/coroutines/channels/AbstractSendChannel$onSend$1", "Lkotlinx/coroutines/selects/SelectClause2;", "Lkotlinx/coroutines/channels/SendChannel;", "registerSelectClause2", "", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "param", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$g */
    /* loaded from: classes2.dex */
    public static final class C6009g implements SelectClause2<E, SendChannel<? super E>> {
        C6009g() {
        }

        @Override // kotlinx.coroutines.selects.SelectClause2
        /* renamed from: a */
        public <R> void mo2043a(@NotNull SelectInstance<? super R> select, E e, @NotNull Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            AbstractSendChannel.this.m3567a(select, e, block);
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @NotNull
    /* renamed from: z */
    public final SelectClause2<E, SendChannel<E>> mo3120z() {
        return new C6009g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final <R> void m3567a(SelectInstance<? super R> fVar, E e, Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ? extends Object> function2) {
        while (!fVar.mo2076f()) {
            if (m3575a()) {
                C6006d dVar = new C6006d(e, this, fVar, function2);
                Object a = m3573a((Send) dVar);
                if (a == null) {
                    fVar.mo2078a((DisposableHandle) dVar);
                    return;
                } else if (a instanceof Closed) {
                    Closed<?> tVar = (Closed) a;
                    m3568a(tVar);
                    throw StackTraceRecovery.m2453a(tVar.m3150b());
                } else if (a != C6002b.f32031g && !(a instanceof Receive)) {
                    throw new IllegalStateException(("enqueueSend returned " + a + ' ').toString());
                }
            }
            Object a2 = mo3117a((AbstractSendChannel<E>) e, fVar);
            if (a2 != Select.m2073b()) {
                if (a2 != C6002b.f32029e) {
                    if (a2 == C6002b.f32028d) {
                        Undispatched.m3903a((Function2<? super AbstractSendChannel<E>, ? super Continuation<? super T>, ? extends Object>) function2, this, (Continuation) fVar.mo2081a());
                        return;
                    } else if (a2 instanceof Closed) {
                        Closed<?> tVar2 = (Closed) a2;
                        m3568a(tVar2);
                        throw StackTraceRecovery.m2453a(tVar2.m3150b());
                    } else {
                        throw new IllegalStateException(("offerSelectInternal returned " + a2).toString());
                    }
                }
            } else {
                return;
            }
        }
    }

    @NotNull
    public String toString() {
        return DebugStrings.m3831b(this) + '@' + DebugStrings.m3833a(this) + '{' + m3566b() + '}' + mo3534A();
    }

    /* renamed from: b */
    private final String m3566b() {
        String str;
        LockFreeLinkedListNode i = this.f32038h.m2323i();
        if (i == this.f32038h) {
            return "EmptyQueue";
        }
        if (i instanceof Closed) {
            str = i.toString();
        } else if (i instanceof Receive) {
            str = "ReceiveQueued";
        } else if (i instanceof Send) {
            str = "SendQueued";
        } else {
            str = "UNEXPECTED:" + i;
        }
        LockFreeLinkedListNode k = this.f32038h.m2321k();
        if (k == i) {
            return str;
        }
        String str2 = str + ",queueSize=" + m3563c();
        if (!(k instanceof Closed)) {
            return str2;
        }
        return str2 + ",closedForSend=" + k;
    }

    /* renamed from: c */
    private final int m3563c() {
        LockFreeLinkedListHead jVar = this.f32038h;
        Object h = jVar.m2324h();
        if (h != null) {
            int i = 0;
            for (LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h; !Intrinsics.areEqual(lVar, jVar); lVar = lVar.m2323i()) {
                if (lVar instanceof LockFreeLinkedListNode) {
                    i++;
                }
            }
            return i;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\u00020\u00032\u00020\u0004BX\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u0012(\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00060\fø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\u0014\u0010\u0016\u001a\u00020\u00132\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0016R7\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u000fR\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel$SendSelect;", ExifInterface.f4742eg, "R", "Lkotlinx/coroutines/channels/Send;", "Lkotlinx/coroutines/DisposableHandle;", "pollResult", "", "channel", "Lkotlinx/coroutines/channels/SendChannel;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/SendChannel;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "getPollResult", "()Ljava/lang/Object;", "completeResumeSend", "", "token", "dispose", "resumeSendClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeSend", "idempotent", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$d */
    /* loaded from: classes2.dex */
    public static final class C6006d<E, R> extends Send implements DisposableHandle {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final SendChannel<E> f32040a;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: b */
        public final SelectInstance<R> f32041b;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: c */
        public final Function2<SendChannel<? super E>, Continuation<? super R>, Object> f32042c;
        @Nullable

        /* renamed from: d */
        private final Object f32043d;

        @Override // kotlinx.coroutines.channels.Send
        @Nullable
        public Object ae_() {
            return this.f32043d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C6006d(@Nullable Object obj, @NotNull SendChannel<? super E> channel, @NotNull SelectInstance<? super R> select, @NotNull Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(channel, "channel");
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.f32043d = obj;
            this.f32040a = channel;
            this.f32041b = select;
            this.f32042c = block;
        }

        @Override // kotlinx.coroutines.channels.Send
        @Nullable
        /* renamed from: a */
        public Object mo3154a(@Nullable Object obj) {
            if (this.f32041b.mo2080a(obj)) {
                return C6002b.f32032h;
            }
            return null;
        }

        @Override // kotlinx.coroutines.channels.Send
        /* renamed from: a_ */
        public void mo3151a_(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (Debug.m3839a()) {
                if (!(token == C6002b.f32032h)) {
                    throw new AssertionError();
                }
            }
            ContinuationKt.startCoroutine(this.f32042c, this.f32040a, this.f32041b.mo2081a());
        }

        @Override // kotlinx.coroutines.DisposableHandle
        /* renamed from: a */
        public void mo2037a() {
            ap_();
        }

        @Override // kotlinx.coroutines.channels.Send
        /* renamed from: a */
        public void mo3152a(@NotNull Closed<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            if (this.f32041b.mo2080a((Object) null)) {
                this.f32041b.mo2079a(closed.m3150b());
            }
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "SendSelect(" + ae_() + ")[" + this.f32040a + ", " + this.f32041b + ']';
        }
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0014\u0010\r\u001a\u00020\u000b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0016R\u0012\u0010\u0003\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m3936d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/Send;", "element", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "pollResult", "", "getPollResult", "()Ljava/lang/Object;", "completeResumeSend", "", "token", "resumeSendClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "tryResumeSend", "idempotent", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$a */
    /* loaded from: classes2.dex */
    public static final class C6003a<E> extends Send {
        @JvmPlatformAnnotations

        /* renamed from: a */
        public final E f32039a;

        @Override // kotlinx.coroutines.channels.Send
        /* renamed from: a */
        public void mo3152a(@NotNull Closed<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
        }

        public C6003a(E e) {
            this.f32039a = e;
        }

        @Override // kotlinx.coroutines.channels.Send
        @Nullable
        public Object ae_() {
            return this.f32039a;
        }

        @Override // kotlinx.coroutines.channels.Send
        @Nullable
        /* renamed from: a */
        public Object mo3154a(@Nullable Object obj) {
            return C6002b.f32035k;
        }

        @Override // kotlinx.coroutines.channels.Send
        /* renamed from: a_ */
        public void mo3151a_(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (Debug.m3839a()) {
                if (!(token == C6002b.f32035k)) {
                    throw new AssertionError();
                }
            }
        }
    }

    @Nullable
    /* renamed from: c */
    final /* synthetic */ Object m3561c(E e, @NotNull Continuation<? super Unit> continuation) {
        CancellableContinuationImpl oVar = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 0);
        CancellableContinuationImpl oVar2 = oVar;
        while (true) {
            if (m3575a()) {
                SendElement aiVar = new SendElement(e, oVar2);
                Object a = m3573a((Send) aiVar);
                if (a == null) {
                    C6354q.m2207a(oVar2, aiVar);
                    break;
                } else if (a instanceof Closed) {
                    Closed tVar = (Closed) a;
                    m3568a((Closed<?>) tVar);
                    Throwable b = tVar.m3150b();
                    Result.Companion companion = Result.Companion;
                    oVar2.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(b)));
                    break;
                } else if (a != C6002b.f32031g && !(a instanceof Receive)) {
                    throw new IllegalStateException(("enqueueSend returned " + a).toString());
                }
            }
            Object a2 = mo3118a((AbstractSendChannel<E>) e);
            if (a2 == C6002b.f32028d) {
                Unit unit = Unit.INSTANCE;
                Result.Companion companion2 = Result.Companion;
                oVar2.resumeWith(Result.m39008constructorimpl(unit));
                break;
            } else if (a2 != C6002b.f32029e) {
                if (a2 instanceof Closed) {
                    Closed tVar2 = (Closed) a2;
                    m3568a((Closed<?>) tVar2);
                    Throwable b2 = tVar2.m3150b();
                    Result.Companion companion3 = Result.Companion;
                    oVar2.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(b2)));
                } else {
                    throw new IllegalStateException(("offerInternal returned " + a2).toString());
                }
            }
        }
        Object g = oVar.m2216g();
        if (g == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return g;
    }
}
