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
import kotlinx.coroutines.C7025as;
import kotlinx.coroutines.C7422q;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DebugStrings;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Yield;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.LockFreeLinkedList;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.StackTraceRecovery;
import kotlinx.coroutines.p345a.Undispatched;
import kotlinx.coroutines.selects.Select;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AbstractChannel.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0005_`abcB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u000e\u0012\u0002\b\u00030\u000ej\u0006\u0012\u0002\b\u0003`\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u000e\u0012\u0002\b\u00030\u000ej\u0006\u0012\u0002\b\u0003`\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\u001d2\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010#\u001a\u00020\u001d2\u0018\u0010\"\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u001d0 j\u0002`!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u001d2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00182\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\u00182\u0006\u0010\r\u001a\u00028\u00002\n\u0010,\u001a\u0006\u0012\u0002\b\u00030+H\u0014¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020/H\u0014¢\u0006\u0004\b0\u00101JX\u00106\u001a\u00020\u001d\"\u0004\b\u0001\u001022\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00010+2\u0006\u0010\r\u001a\u00028\u00002(\u00105\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000104\u0012\u0006\u0012\u0004\u0018\u00010\u001803H\u0002ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u001b\u0010\u0017\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u00108J\u001d\u0010:\u001a\b\u0012\u0002\b\u0003\u0018\u0001092\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b:\u0010;J\u001b\u0010=\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b<\u00108J\u001b\u0010>\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b>\u00108J\u0017\u0010?\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u000109H\u0014¢\u0006\u0004\b?\u0010@J\u0011\u0010A\u001a\u0004\u0018\u00010\u0016H\u0004¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020C8T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\bF\u0010ER\u001c\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u001c\u0010L\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\bK\u0010IR\u0016\u0010O\u001a\u00020\u00078B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020\u00078$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bP\u0010NR\u0016\u0010Q\u001a\u00020\u00078$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010NR\u0013\u0010R\u001a\u00020\u00078F@\u0006¢\u0006\u0006\u001a\u0004\bR\u0010NR\u0013\u0010S\u001a\u00020\u00078F@\u0006¢\u0006\u0006\u001a\u0004\bS\u0010NR%\u0010W\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020T8F@\u0006¢\u0006\u0006\u001a\u0004\bU\u0010VR\u001c\u0010Y\u001a\u00020X8\u0004@\u0004X\u0084\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020C8B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010E\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006d"}, m3940d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel;", ExifInterface.f6153em, "Lkotlinx/coroutines/channels/SendChannel;", "<init>", "()V", "", "cause", "", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "(Ljava/lang/Throwable;)Z", "", "countQueueSize", "()I", "element", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/AddLastDesc;", "describeSendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "describeSendConflated", "Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "describeTryOffer", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "Lkotlinx/coroutines/channels/Send;", "send", "", "enqueueSend", "(Lkotlinx/coroutines/channels/Send;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/Closed;", "closed", "", "helpClose", "(Lkotlinx/coroutines/channels/Closed;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/channels/Handler;", "handler", "invokeOnClose", "(Lkotlin/jvm/functions/Function1;)V", "invokeOnCloseHandler", "(Ljava/lang/Throwable;)V", "offer", "(Ljava/lang/Object;)Z", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "onClosedIdempotent", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "registerSelectSend", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "sendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ReceiveOrClosed;", "sendFair$kotlinx_coroutines_core", "sendFair", "sendSuspend", "takeFirstReceiveOrPeekClosed", "()Lkotlinx/coroutines/channels/ReceiveOrClosed;", "takeFirstSendOrPeekClosed", "()Lkotlinx/coroutines/channels/Send;", "", "toString", "()Ljava/lang/String;", "getBufferDebugString", "bufferDebugString", "getClosedForReceive", "()Lkotlinx/coroutines/channels/Closed;", "closedForReceive", "getClosedForSend", "closedForSend", "getFull", "()Z", "full", "isBufferAlwaysFull", "isBufferFull", "isClosedForSend", "isFull", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSend", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueue", "()Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueueDebugStateString", "queueDebugStateString", "SendBuffered", "SendBufferedDesc", "SendConflatedDesc", "SendSelect", "TryOfferDesc", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class AbstractSendChannel<E> implements SendChannel<E> {

    /* renamed from: i */
    private static final AtomicReferenceFieldUpdater f35555i = AtomicReferenceFieldUpdater.newUpdater(AbstractSendChannel.class, Object.class, "onCloseHandler");
    @NotNull

    /* renamed from: h */
    private final LockFreeLinkedListHead f35556h = new LockFreeLinkedListHead();
    private volatile Object onCloseHandler = null;

    @NotNull
    /* renamed from: A */
    protected String mo3533A() {
        return "";
    }

    /* renamed from: a */
    protected void mo3124a(@NotNull LockFreeLinkedListNode closed) {
        Intrinsics.checkParameterIsNotNull(closed, "closed");
    }

    /* renamed from: s */
    protected abstract boolean mo3114s();

    /* renamed from: t */
    protected abstract boolean mo3113t();

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: r */
    public final LockFreeLinkedListHead m3556r() {
        return this.f35556h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: a */
    public Object mo3117a(E e) {
        ReceiveOrClosed<E> n;
        Object a;
        do {
            n = mo3557n();
            if (n == null) {
                return C7070b.f35547e;
            }
            a = n.mo3152a(e, null);
        } while (a == null);
        n.mo3148b(a);
        return n.mo3145e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: a */
    public Object mo3116a(E e, @NotNull SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        C7075e<E> f = m3558f(e);
        Object a = select.mo2076a((AtomicDesc) f);
        if (a != null) {
            return a;
        }
        ReceiveOrClosed<? super E> d = f.m2302d();
        Object obj = f.f35562a;
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        d.mo3148b(obj);
        return d.mo3145e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: u */
    public final Closed<?> m3555u() {
        LockFreeLinkedListNode k = this.f35556h.m2320k();
        if (!(k instanceof Closed)) {
            k = null;
        }
        Closed<?> tVar = (Closed) k;
        if (tVar == null) {
            return null;
        }
        m3567a(tVar);
        return tVar;
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$f */
    /* loaded from: classes2.dex */
    public static final class C7076f extends LockFreeLinkedListNode.AbstractC7414c {

        /* renamed from: a */
        final /* synthetic */ LockFreeLinkedListNode f35564a;

        /* renamed from: b */
        final /* synthetic */ AbstractSendChannel f35565b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7076f(LockFreeLinkedListNode lVar, LockFreeLinkedListNode lVar2, AbstractSendChannel cVar) {
            super(lVar2);
            this.f35564a = lVar;
            this.f35565b = cVar;
        }

        @Nullable
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Object mo2029a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.f35565b.mo3113t()) {
                return null;
            }
            return LockFreeLinkedList.m2350e();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: v */
    public final Closed<?> m3554v() {
        LockFreeLinkedListNode i = this.f35556h.m2322i();
        if (!(i instanceof Closed)) {
            i = null;
        }
        Closed<?> tVar = (Closed) i;
        if (tVar == null) {
            return null;
        }
        m3567a(tVar);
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
    public final kotlinx.coroutines.channels.Send m3553w() {
        /*
            r4 = this;
            kotlinx.coroutines.internal.j r0 = r4.f35556h
        L_0x0002:
            java.lang.Object r1 = r0.m2323h()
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
            boolean r2 = r1.ar_()
            if (r2 == 0) goto L_0x0028
        L_0x0024:
            r3 = r1
        L_0x0025:
            kotlinx.coroutines.channels.ag r3 = (kotlinx.coroutines.channels.Send) r3
            return r3
        L_0x0028:
            r1.m2315p()
            goto L_0x0002
        L_0x002c:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
        */
        //  java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractSendChannel.m3553w():kotlinx.coroutines.channels.ag");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: b */
    public final ReceiveOrClosed<?> m3564b(E e) {
        LockFreeLinkedListNode lVar;
        LockFreeLinkedListHead jVar = this.f35556h;
        C7071a aVar = new C7071a(e);
        do {
            Object j = jVar.m2321j();
            if (j != null) {
                lVar = (LockFreeLinkedListNode) j;
                if (lVar instanceof ReceiveOrClosed) {
                    return (ReceiveOrClosed) lVar;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!lVar.m2340a(aVar, jVar));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: c */
    public final LockFreeLinkedListNode.C7413b<?> m3561c(E e) {
        return new C7072b(this.f35556h, e);
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u0000*\u0004\b\u0001\u0010\u00012\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003`\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014¨\u0006\r"}, m3940d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel$SendBufferedDesc;", ExifInterface.f6153em, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;", "Lkotlinx/coroutines/internal/AddLastDesc;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "element", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;Ljava/lang/Object;)V", "failure", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$b */
    /* loaded from: classes2.dex */
    private static class C7072b<E> extends LockFreeLinkedListNode.C7413b<C7071a<? extends E>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7072b(@NotNull LockFreeLinkedListHead queue, E e) {
            super(queue, new C7071a(e));
            Intrinsics.checkParameterIsNotNull(queue, "queue");
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @Nullable
        /* renamed from: a */
        protected Object mo2310a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (affected instanceof Closed) {
                return affected;
            }
            if (affected instanceof ReceiveOrClosed) {
                return C7070b.f35547e;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: d */
    public final LockFreeLinkedListNode.C7413b<?> m3559d(E e) {
        return new C7073c(this.f35556h, e);
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0014¨\u0006\f"}, m3940d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel$SendConflatedDesc;", ExifInterface.f6153em, "Lkotlinx/coroutines/channels/AbstractSendChannel$SendBufferedDesc;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "element", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;Ljava/lang/Object;)V", "finishOnSuccess", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "next", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$c */
    /* loaded from: classes2.dex */
    private static final class C7073c<E> extends C7072b<E> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7073c(@NotNull LockFreeLinkedListHead queue, E e) {
            super(queue, e);
            Intrinsics.checkParameterIsNotNull(queue, "queue");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.C7413b, kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        /* renamed from: a */
        public void mo2308a(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            super.mo2308a(affected, next);
            if (!(affected instanceof C7071a)) {
                affected = null;
            }
            C7071a aVar = (C7071a) affected;
            if (aVar != null) {
                aVar.ar_();
            }
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean ai_() {
        return m3555u() != null;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: y */
    public final boolean mo3131y() {
        return m3574a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean m3574a() {
        return !(this.f35556h.m2322i() instanceof ReceiveOrClosed) && mo3113t();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @Nullable
    /* renamed from: a */
    public final Object mo3122a(E e, @NotNull Continuation<? super Unit> continuation) {
        return mo3120e(e) ? Unit.INSTANCE : m3560c(e, continuation);
    }

    @Nullable
    /* renamed from: b */
    public final Object m3563b(E e, @NotNull Continuation<? super Unit> continuation) {
        if (mo3120e(e)) {
            return Yield.m2909a(continuation);
        }
        return m3560c(e, continuation);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: e */
    public final boolean mo3120e(E e) {
        Throwable b;
        Throwable a;
        Object a2 = mo3117a((AbstractSendChannel<E>) e);
        if (a2 == C7070b.f35546d) {
            return true;
        }
        if (a2 == C7070b.f35547e) {
            Closed<?> u = m3555u();
            if (u == null || (b = u.m3149b()) == null || (a = StackTraceRecovery.m2452a(b)) == null) {
                return false;
            }
            throw a;
        } else if (a2 instanceof Closed) {
            throw StackTraceRecovery.m2452a(((Closed) a2).m3149b());
        } else {
            throw new IllegalStateException(("offerInternal returned " + a2).toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
        if (r5 != false) goto L_0x004f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
        return kotlinx.coroutines.channels.C7070b.f35549g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
        return null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m3572a(kotlinx.coroutines.channels.Send r5) {
        /*
            r4 = this;
            boolean r0 = r4.mo3114s()
            if (r0 == 0) goto L_0x0027
            kotlinx.coroutines.internal.j r0 = r4.f35556h
        L_0x0008:
            java.lang.Object r1 = r0.m2321j()
            if (r1 == 0) goto L_0x001f
            kotlinx.coroutines.internal.l r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            boolean r2 = r1 instanceof kotlinx.coroutines.channels.ReceiveOrClosed
            if (r2 == 0) goto L_0x0015
            return r1
        L_0x0015:
            r2 = r5
            kotlinx.coroutines.internal.l r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            boolean r1 = r1.m2340a(r2, r0)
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
            kotlinx.coroutines.internal.j r0 = r4.f35556h
            kotlinx.coroutines.channels.c$f r1 = new kotlinx.coroutines.channels.c$f
            kotlinx.coroutines.internal.l r5 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r5
            r1.<init>(r5, r5, r4)
            kotlinx.coroutines.internal.l$c r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7414c) r1
        L_0x0032:
            java.lang.Object r2 = r0.m2321j()
            if (r2 == 0) goto L_0x0051
            kotlinx.coroutines.internal.l r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            boolean r3 = r2 instanceof kotlinx.coroutines.channels.ReceiveOrClosed
            if (r3 == 0) goto L_0x003f
            return r2
        L_0x003f:
            int r2 = r2.m2339a(r5, r0, r1)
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
            java.lang.Object r5 = kotlinx.coroutines.channels.C7070b.f35549g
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
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractSendChannel.m3572a(kotlinx.coroutines.channels.ag):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
        if (r1 != false) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
        r7 = r6.f35556h.m2320k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        if (r7 == null) goto L_0x0036;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
        m3567a((kotlinx.coroutines.channels.Closed) r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
        throw new kotlin.TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.Closed<*>");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
        m3567a(r0);
        m3573a(r7);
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
    public boolean mo3121b_(@org.jetbrains.annotations.Nullable java.lang.Throwable r7) {
        /*
            r6 = this;
            kotlinx.coroutines.channels.t r0 = new kotlinx.coroutines.channels.t
            r0.<init>(r7)
            kotlinx.coroutines.internal.j r1 = r6.f35556h
        L_0x0007:
            java.lang.Object r2 = r1.m2321j()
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
            boolean r2 = r2.m2340a(r3, r1)
            if (r2 == 0) goto L_0x0007
            r1 = 1
        L_0x0026:
            if (r1 != 0) goto L_0x003e
            kotlinx.coroutines.internal.j r7 = r6.f35556h
            kotlinx.coroutines.internal.l r7 = r7.m2320k()
            if (r7 == 0) goto L_0x0036
            kotlinx.coroutines.channels.t r7 = (kotlinx.coroutines.channels.Closed) r7
            r6.m3567a(r7)
            return r5
        L_0x0036:
            kotlin.TypeCastException r7 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.channels.Closed<*>"
            r7.<init>(r0)
            throw r7
        L_0x003e:
            r6.m3567a(r0)
            r6.m3573a(r7)
            return r4
        L_0x0045:
            kotlin.TypeCastException r7 = new kotlin.TypeCastException
        */
        //  java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractSendChannel.mo3121b_(java.lang.Throwable):boolean");
    }

    /* renamed from: a */
    private final void m3573a(Throwable th) {
        Object obj = this.onCloseHandler;
        if (obj != null && obj != C7070b.f35554l && f35555i.compareAndSet(this, obj, C7070b.f35554l)) {
            ((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 1)).invoke(th);
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: a */
    public void mo3141a(@NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        if (!f35555i.compareAndSet(this, null, handler)) {
            Object obj = this.onCloseHandler;
            if (obj == C7070b.f35554l) {
                throw new IllegalStateException("Another handler was already registered and successfully invoked");
            }
            throw new IllegalStateException("Another handler was already registered: " + obj);
        }
        Closed<?> u = m3555u();
        if (u != null && f35555i.compareAndSet(this, handler, C7070b.f35554l)) {
            handler.invoke(u.f35612a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m3567a(Closed<?> tVar) {
        while (true) {
            LockFreeLinkedListNode k = tVar.m2320k();
            if ((k instanceof LockFreeLinkedListHead) || !(k instanceof Receive)) {
                break;
            } else if (!k.ar_()) {
                k.m2319l();
            } else {
                ((Receive) k).mo3620a(tVar);
            }
        }
        mo3124a((LockFreeLinkedListNode) tVar);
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
    public kotlinx.coroutines.channels.ReceiveOrClosed<E> mo3557n() {
        /*
            r4 = this;
            kotlinx.coroutines.internal.j r0 = r4.f35556h
        L_0x0002:
            java.lang.Object r1 = r0.m2323h()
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
            boolean r2 = r1.ar_()
            if (r2 == 0) goto L_0x0028
        L_0x0024:
            r3 = r1
        L_0x0025:
            kotlinx.coroutines.channels.ae r3 = (kotlinx.coroutines.channels.ReceiveOrClosed) r3
            return r3
        L_0x0028:
            r1.m2315p()
            goto L_0x0002
        L_0x002c:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
        */
        //  java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractSendChannel.mo3557n():kotlinx.coroutines.channels.ae");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: f */
    public final C7075e<E> m3558f(E e) {
        return new C7075e<>(e, this.f35556h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AbstractChannel.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003`\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0014R\u0012\u0010\u0005\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m3940d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", ExifInterface.f6153em, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "Lkotlinx/coroutines/internal/RemoveFirstDesc;", "element", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListHead;)V", "Ljava/lang/Object;", "resumeToken", "", "failure", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "validatePrepared", "", "node", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$e */
    /* loaded from: classes2.dex */
    public static final class C7075e<E> extends LockFreeLinkedListNode.C7415d<ReceiveOrClosed<? super E>> {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: a */
        public Object f35562a;
        @JvmPlatformAnnotations

        /* renamed from: b */
        public final E f35563b;

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.C7415d
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo2311a(Object obj) {
            return m3552a((ReceiveOrClosed) ((ReceiveOrClosed) obj));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7075e(E e, @NotNull LockFreeLinkedListHead queue) {
            super(queue);
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            this.f35563b = e;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.C7415d, kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @Nullable
        /* renamed from: a */
        protected Object mo2310a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (affected instanceof Closed) {
                return affected;
            }
            if (!(affected instanceof ReceiveOrClosed)) {
                return C7070b.f35547e;
            }
            return null;
        }

        /* renamed from: a */
        protected boolean m3552a(@NotNull ReceiveOrClosed<? super E> node) {
            Intrinsics.checkParameterIsNotNull(node, "node");
            Object a = node.mo3152a((E) this.f35563b, this);
            if (a == null) {
                return false;
            }
            this.f35562a = a;
            return true;
        }
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001JV\u0010\u0003\u001a\u00020\u0004\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0006\u0010\b\u001a\u00028\u00002(\u0010\t\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m3940d2 = {"kotlinx/coroutines/channels/AbstractSendChannel$onSend$1", "Lkotlinx/coroutines/selects/SelectClause2;", "Lkotlinx/coroutines/channels/SendChannel;", "registerSelectClause2", "", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "param", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$g */
    /* loaded from: classes2.dex */
    public static final class C7077g implements SelectClause2<E, SendChannel<? super E>> {
        C7077g() {
        }

        @Override // kotlinx.coroutines.selects.SelectClause2
        /* renamed from: a */
        public <R> void mo2042a(@NotNull SelectInstance<? super R> select, E e, @NotNull Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            AbstractSendChannel.this.m3566a(select, e, block);
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @NotNull
    /* renamed from: z */
    public final SelectClause2<E, SendChannel<E>> mo3119z() {
        return new C7077g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final <R> void m3566a(SelectInstance<? super R> fVar, E e, Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ? extends Object> function2) {
        while (!fVar.mo2075f()) {
            if (m3574a()) {
                C7074d dVar = new C7074d(e, this, fVar, function2);
                Object a = m3572a((Send) dVar);
                if (a == null) {
                    fVar.mo2077a((DisposableHandle) dVar);
                    return;
                } else if (a instanceof Closed) {
                    Closed<?> tVar = (Closed) a;
                    m3567a(tVar);
                    throw StackTraceRecovery.m2452a(tVar.m3149b());
                } else if (a != C7070b.f35549g && !(a instanceof Receive)) {
                    throw new IllegalStateException(("enqueueSend returned " + a + ' ').toString());
                }
            }
            Object a2 = mo3116a((AbstractSendChannel<E>) e, fVar);
            if (a2 != Select.m2072b()) {
                if (a2 != C7070b.f35547e) {
                    if (a2 == C7070b.f35546d) {
                        Undispatched.m3901a((Function2<? super AbstractSendChannel<E>, ? super Continuation<? super T>, ? extends Object>) function2, this, (Continuation) fVar.mo2080a());
                        return;
                    } else if (a2 instanceof Closed) {
                        Closed<?> tVar2 = (Closed) a2;
                        m3567a(tVar2);
                        throw StackTraceRecovery.m2452a(tVar2.m3149b());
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
        return DebugStrings.m3829b(this) + '@' + DebugStrings.m3831a(this) + '{' + m3565b() + '}' + mo3533A();
    }

    /* renamed from: b */
    private final String m3565b() {
        String str;
        LockFreeLinkedListNode i = this.f35556h.m2322i();
        if (i == this.f35556h) {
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
        LockFreeLinkedListNode k = this.f35556h.m2320k();
        if (k == i) {
            return str;
        }
        String str2 = str + ",queueSize=" + m3562c();
        if (!(k instanceof Closed)) {
            return str2;
        }
        return str2 + ",closedForSend=" + k;
    }

    /* renamed from: c */
    private final int m3562c() {
        LockFreeLinkedListHead jVar = this.f35556h;
        Object h = jVar.m2323h();
        if (h != null) {
            int i = 0;
            for (LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h; !Intrinsics.areEqual(lVar, jVar); lVar = lVar.m2322i()) {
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
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\u00020\u00032\u00020\u0004BX\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u0012(\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00060\fø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\u0014\u0010\u0016\u001a\u00020\u00132\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0016R7\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u000fR\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m3940d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel$SendSelect;", ExifInterface.f6153em, "R", "Lkotlinx/coroutines/channels/Send;", "Lkotlinx/coroutines/DisposableHandle;", "pollResult", "", "channel", "Lkotlinx/coroutines/channels/SendChannel;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/SendChannel;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "getPollResult", "()Ljava/lang/Object;", "completeResumeSend", "", "token", "dispose", "resumeSendClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeSend", "idempotent", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$d */
    /* loaded from: classes2.dex */
    public static final class C7074d<E, R> extends Send implements DisposableHandle {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final SendChannel<E> f35558a;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: b */
        public final SelectInstance<R> f35559b;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: c */
        public final Function2<SendChannel<? super E>, Continuation<? super R>, Object> f35560c;
        @Nullable

        /* renamed from: d */
        private final Object f35561d;

        @Override // kotlinx.coroutines.channels.Send
        @Nullable
        public Object ag_() {
            return this.f35561d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C7074d(@Nullable Object obj, @NotNull SendChannel<? super E> channel, @NotNull SelectInstance<? super R> select, @NotNull Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(channel, "channel");
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.f35561d = obj;
            this.f35558a = channel;
            this.f35559b = select;
            this.f35560c = block;
        }

        @Override // kotlinx.coroutines.channels.Send
        @Nullable
        /* renamed from: a */
        public Object mo3153a(@Nullable Object obj) {
            if (this.f35559b.mo2079a(obj)) {
                return C7070b.f35550h;
            }
            return null;
        }

        @Override // kotlinx.coroutines.channels.Send
        /* renamed from: a_ */
        public void mo3150a_(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (C7025as.m3837a()) {
                if (!(token == C7070b.f35550h)) {
                    throw new AssertionError();
                }
            }
            ContinuationKt.startCoroutine(this.f35560c, this.f35558a, this.f35559b.mo2080a());
        }

        @Override // kotlinx.coroutines.DisposableHandle
        /* renamed from: a */
        public void mo2036a() {
            ar_();
        }

        @Override // kotlinx.coroutines.channels.Send
        /* renamed from: a */
        public void mo3151a(@NotNull Closed<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            if (this.f35559b.mo2079a((Object) null)) {
                this.f35559b.mo2078a(closed.m3149b());
            }
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "SendSelect(" + ag_() + ")[" + this.f35558a + ", " + this.f35559b + ']';
        }
    }

    /* compiled from: AbstractChannel.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0014\u0010\r\u001a\u00020\u000b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0016R\u0012\u0010\u0003\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m3940d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;", ExifInterface.f6153em, "Lkotlinx/coroutines/channels/Send;", "element", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "pollResult", "", "getPollResult", "()Ljava/lang/Object;", "completeResumeSend", "", "token", "resumeSendClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "tryResumeSend", "idempotent", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.c$a */
    /* loaded from: classes2.dex */
    public static final class C7071a<E> extends Send {
        @JvmPlatformAnnotations

        /* renamed from: a */
        public final E f35557a;

        @Override // kotlinx.coroutines.channels.Send
        /* renamed from: a */
        public void mo3151a(@NotNull Closed<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
        }

        public C7071a(E e) {
            this.f35557a = e;
        }

        @Override // kotlinx.coroutines.channels.Send
        @Nullable
        public Object ag_() {
            return this.f35557a;
        }

        @Override // kotlinx.coroutines.channels.Send
        @Nullable
        /* renamed from: a */
        public Object mo3153a(@Nullable Object obj) {
            return C7070b.f35553k;
        }

        @Override // kotlinx.coroutines.channels.Send
        /* renamed from: a_ */
        public void mo3150a_(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (C7025as.m3837a()) {
                if (!(token == C7070b.f35553k)) {
                    throw new AssertionError();
                }
            }
        }
    }

    @Nullable
    /* renamed from: c */
    final /* synthetic */ Object m3560c(E e, @NotNull Continuation<? super Unit> continuation) {
        CancellableContinuationImpl oVar = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 0);
        CancellableContinuationImpl oVar2 = oVar;
        while (true) {
            if (m3574a()) {
                SendElement aiVar = new SendElement(e, oVar2);
                Object a = m3572a((Send) aiVar);
                if (a == null) {
                    C7422q.m2206a(oVar2, aiVar);
                    break;
                } else if (a instanceof Closed) {
                    Closed tVar = (Closed) a;
                    m3567a((Closed<?>) tVar);
                    Throwable b = tVar.m3149b();
                    Result.Companion companion = Result.Companion;
                    oVar2.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(b)));
                    break;
                } else if (a != C7070b.f35549g && !(a instanceof Receive)) {
                    throw new IllegalStateException(("enqueueSend returned " + a).toString());
                }
            }
            Object a2 = mo3117a((AbstractSendChannel<E>) e);
            if (a2 == C7070b.f35546d) {
                Unit unit = Unit.INSTANCE;
                Result.Companion companion2 = Result.Companion;
                oVar2.resumeWith(Result.m43944constructorimpl(unit));
                break;
            } else if (a2 != C7070b.f35547e) {
                if (a2 instanceof Closed) {
                    Closed tVar2 = (Closed) a2;
                    m3567a((Closed<?>) tVar2);
                    Throwable b2 = tVar2.m3149b();
                    Result.Companion companion3 = Result.Companion;
                    oVar2.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(b2)));
                } else {
                    throw new IllegalStateException(("offerInternal returned " + a2).toString());
                }
            }
        }
        Object g = oVar.m2215g();
        if (g == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return g;
    }
}
