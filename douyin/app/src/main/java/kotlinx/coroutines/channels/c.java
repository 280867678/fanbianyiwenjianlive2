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
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.internal.j;
import kotlinx.coroutines.internal.k;
import kotlinx.coroutines.internal.z;
import kotlinx.coroutines.o;
import kotlinx.coroutines.q;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.t3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AbstractChannel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0005_`abcB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u000e\u0012\u0002\b\u00030\u000ej\u0006\u0012\u0002\b\u0003`\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u000e\u0012\u0002\b\u00030\u000ej\u0006\u0012\u0002\b\u0003`\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\u001d2\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010#\u001a\u00020\u001d2\u0018\u0010\"\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u001d0 j\u0002`!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u001d2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00182\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\u00182\u0006\u0010\r\u001a\u00028\u00002\n\u0010,\u001a\u0006\u0012\u0002\b\u00030+H\u0014¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020/H\u0014¢\u0006\u0004\b0\u00101JX\u00106\u001a\u00020\u001d\"\u0004\b\u0001\u001022\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00010+2\u0006\u0010\r\u001a\u00028\u00002(\u00105\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000104\u0012\u0006\u0012\u0004\u0018\u00010\u001803H\u0002ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u001b\u0010\u0017\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u00108J\u001d\u0010:\u001a\b\u0012\u0002\b\u0003\u0018\u0001092\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b:\u0010;J\u001b\u0010=\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b<\u00108J\u001b\u0010>\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b>\u00108J\u0017\u0010?\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u000109H\u0014¢\u0006\u0004\b?\u0010@J\u0011\u0010A\u001a\u0004\u0018\u00010\u0016H\u0004¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020C8T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\bF\u0010ER\u001c\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u001c\u0010L\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\bK\u0010IR\u0016\u0010O\u001a\u00020\u00078B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020\u00078$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bP\u0010NR\u0016\u0010Q\u001a\u00020\u00078$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010NR\u0013\u0010R\u001a\u00020\u00078F@\u0006¢\u0006\u0006\u001a\u0004\bR\u0010NR\u0013\u0010S\u001a\u00020\u00078F@\u0006¢\u0006\u0006\u001a\u0004\bS\u0010NR%\u0010W\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020T8F@\u0006¢\u0006\u0006\u001a\u0004\bU\u0010VR\u001c\u0010Y\u001a\u00020X8\u0004@\u0004X\u0084\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020C8B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010E\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006d"}, d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel;", ExifInterface.S4, "Lkotlinx/coroutines/channels/SendChannel;", "<init>", "()V", "", "cause", "", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "(Ljava/lang/Throwable;)Z", "", "countQueueSize", "()I", "element", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/AddLastDesc;", "describeSendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "describeSendConflated", "Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "describeTryOffer", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "Lkotlinx/coroutines/channels/Send;", "send", "", "enqueueSend", "(Lkotlinx/coroutines/channels/Send;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/Closed;", "closed", "", "helpClose", "(Lkotlinx/coroutines/channels/Closed;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/channels/Handler;", "handler", "invokeOnClose", "(Lkotlin/jvm/functions/Function1;)V", "invokeOnCloseHandler", "(Ljava/lang/Throwable;)V", "offer", "(Ljava/lang/Object;)Z", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "onClosedIdempotent", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "registerSelectSend", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "sendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ReceiveOrClosed;", "sendFair$kotlinx_coroutines_core", "sendFair", "sendSuspend", "takeFirstReceiveOrPeekClosed", "()Lkotlinx/coroutines/channels/ReceiveOrClosed;", "takeFirstSendOrPeekClosed", "()Lkotlinx/coroutines/channels/Send;", "", "toString", "()Ljava/lang/String;", "getBufferDebugString", "bufferDebugString", "getClosedForReceive", "()Lkotlinx/coroutines/channels/Closed;", "closedForReceive", "getClosedForSend", "closedForSend", "getFull", "()Z", "full", "isBufferAlwaysFull", "isBufferFull", "isClosedForSend", "isFull", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSend", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueue", "()Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueueDebugStateString", "queueDebugStateString", "SendBuffered", "SendBufferedDesc", "SendConflatedDesc", "SendSelect", "TryOfferDesc", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public abstract class c<E> implements g0<E> {
    private static final AtomicReferenceFieldUpdater p0 = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "onCloseHandler");
    @NotNull
    private final i o0 = new i();
    private volatile Object onCloseHandler = null;

    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public static final class a<E> extends f0 {
        @JvmField
        public final E r0;

        public a(E e) {
            this.r0 = e;
        }

        @Override // kotlinx.coroutines.channels.f0
        public void a(@NotNull s<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
        }

        @Override // kotlinx.coroutines.channels.f0
        public void d(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (s0.a()) {
                if (!(token == kotlinx.coroutines.channels.b.k)) {
                    throw new AssertionError();
                }
            }
        }

        @Override // kotlinx.coroutines.channels.f0
        @Nullable
        public Object e(@Nullable Object obj) {
            return kotlinx.coroutines.channels.b.k;
        }

        @Override // kotlinx.coroutines.channels.f0
        @Nullable
        public Object r() {
            return this.r0;
        }
    }

    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    private static class b<E> extends k.b<a<? extends E>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull i queue, E e) {
            super(queue, new a(e));
            Intrinsics.checkParameterIsNotNull(queue, "queue");
        }

        @Override // kotlinx.coroutines.internal.k.a
        @Nullable
        protected Object a(@NotNull k affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (affected instanceof s) {
                return affected;
            }
            if (affected instanceof d0) {
                return kotlinx.coroutines.channels.b.e;
            }
            return null;
        }
    }

    /* compiled from: AbstractChannel.kt */
    /* renamed from: kotlinx.coroutines.channels.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static final class C0369c<E> extends b<E> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0369c(@NotNull i queue, E e) {
            super(queue, e);
            Intrinsics.checkParameterIsNotNull(queue, "queue");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlinx.coroutines.internal.k.b, kotlinx.coroutines.internal.k.a
        public void a(@NotNull k affected, @NotNull k next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            super.a(affected, next);
            if (!(affected instanceof a)) {
                affected = null;
            }
            a aVar = (a) affected;
            if (aVar != null) {
                aVar.o();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public static final class d<E, R> extends f0 implements i1 {
        @Nullable
        private final Object r0;
        @JvmField
        @NotNull
        public final g0<E> s0;
        @JvmField
        @NotNull
        public final kotlinx.coroutines.selects.f<R> t0;
        @JvmField
        @NotNull
        public final Function2<g0<? super E>, Continuation<? super R>, Object> u0;

        /* JADX WARN: Multi-variable type inference failed */
        public d(@Nullable Object obj, @NotNull g0<? super E> channel, @NotNull kotlinx.coroutines.selects.f<? super R> select, @NotNull Function2<? super g0<? super E>, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(channel, "channel");
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.r0 = obj;
            this.s0 = channel;
            this.t0 = select;
            this.u0 = block;
        }

        @Override // kotlinx.coroutines.channels.f0
        public void a(@NotNull s<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            if (this.t0.b(null)) {
                this.t0.d(closed.t());
            }
        }

        @Override // kotlinx.coroutines.i1
        public void b() {
            o();
        }

        @Override // kotlinx.coroutines.channels.f0
        public void d(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (s0.a()) {
                if (!(token == kotlinx.coroutines.channels.b.h)) {
                    throw new AssertionError();
                }
            }
            ContinuationKt.startCoroutine(this.u0, this.s0, this.t0.f());
        }

        @Override // kotlinx.coroutines.channels.f0
        @Nullable
        public Object e(@Nullable Object obj) {
            if (this.t0.b(obj)) {
                return kotlinx.coroutines.channels.b.h;
            }
            return null;
        }

        @Override // kotlinx.coroutines.channels.f0
        @Nullable
        public Object r() {
            return this.r0;
        }

        @Override // kotlinx.coroutines.internal.k
        @NotNull
        public String toString() {
            return "SendSelect(" + r() + ")[" + this.s0 + ", " + this.t0 + ']';
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public static final class e<E> extends k.d<d0<? super E>> {
        @JvmField
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public Object f9851d;
        @JvmField
        public final E e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(E e, @NotNull i queue) {
            super(queue);
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            this.e = e;
        }

        @Override // kotlinx.coroutines.internal.k.d
        public /* bridge */ /* synthetic */ boolean a(Object obj) {
            return a((d0) ((d0) obj));
        }

        @Override // kotlinx.coroutines.internal.k.d, kotlinx.coroutines.internal.k.a
        @Nullable
        protected Object a(@NotNull k affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (affected instanceof s) {
                return affected;
            }
            if (!(affected instanceof d0)) {
                return kotlinx.coroutines.channels.b.e;
            }
            return null;
        }

        protected boolean a(@NotNull d0<? super E> node) {
            Intrinsics.checkParameterIsNotNull(node, "node");
            Object b2 = node.b((E) this.e, this);
            if (b2 == null) {
                return false;
            }
            this.f9851d = b2;
            return true;
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes2.dex */
    public static final class f extends k.c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ k f9852d;
        final /* synthetic */ c e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(k kVar, k kVar2, c cVar) {
            super(kVar2);
            this.f9852d = kVar;
            this.e = cVar;
        }

        @Nullable
        /* renamed from: a */
        public Object b(@NotNull k affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.e.o()) {
                return null;
            }
            return j.i();
        }
    }

    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public static final class g implements kotlinx.coroutines.selects.e<E, g0<? super E>> {
        g() {
        }

        @Override // kotlinx.coroutines.selects.e
        public <R> void a(@NotNull kotlinx.coroutines.selects.f<? super R> select, E e, @NotNull Function2<? super g0<? super E>, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            c.this.a(select, e, block);
        }
    }

    private final int r() {
        i iVar = this.o0;
        Object h = iVar.h();
        if (h != null) {
            int i = 0;
            for (k kVar = (k) h; !Intrinsics.areEqual(kVar, iVar); kVar = kVar.i()) {
                if (kVar instanceof k) {
                    i++;
                }
            }
            return i;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s() {
        return !(this.o0.i() instanceof d0) && o();
    }

    private final String t() {
        String str;
        k i = this.o0.i();
        if (i == this.o0) {
            return "EmptyQueue";
        }
        if (i instanceof s) {
            str = i.toString();
        } else if (i instanceof b0) {
            str = "ReceiveQueued";
        } else if (i instanceof f0) {
            str = "SendQueued";
        } else {
            str = "UNEXPECTED:" + i;
        }
        k k = this.o0.k();
        if (k == i) {
            return str;
        }
        String str2 = str + ",queueSize=" + r();
        if (!(k instanceof s)) {
            return str2;
        }
        return str2 + ",closedForSend=" + k;
    }

    @NotNull
    protected String a() {
        return "";
    }

    protected void a(@NotNull k closed) {
        Intrinsics.checkParameterIsNotNull(closed, "closed");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public final k.b<?> b(E e2) {
        return new C0369c(this.o0, e2);
    }

    @Override // kotlinx.coroutines.channels.g0
    public final boolean c() {
        return s();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public Object d(E e2) {
        d0<E> p;
        Object b2;
        do {
            p = p();
            if (p == null) {
                return kotlinx.coroutines.channels.b.e;
            }
            b2 = p.b(e2, null);
        } while (b2 == null);
        p.c(b2);
        return p.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public final d0<?> e(E e2) {
        k kVar;
        i iVar = this.o0;
        a aVar = new a(e2);
        do {
            Object j = iVar.j();
            if (j != null) {
                kVar = (k) j;
                if (kVar instanceof d0) {
                    return (d0) kVar;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!kVar.a(aVar, iVar));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public final s<?> f() {
        k i = this.o0.i();
        if (!(i instanceof s)) {
            i = null;
        }
        s<?> sVar = (s) i;
        if (sVar == null) {
            return null;
        }
        a(sVar);
        return sVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public final s<?> l() {
        k k = this.o0.k();
        if (!(k instanceof s)) {
            k = null;
        }
        s<?> sVar = (s) k;
        if (sVar == null) {
            return null;
        }
        a(sVar);
        return sVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public final i m() {
        return this.o0;
    }

    protected abstract boolean n();

    protected abstract boolean o();

    @Override // kotlinx.coroutines.channels.g0
    public final boolean offer(E e2) {
        Throwable t;
        Throwable b2;
        Object d2 = d((c<E>) e2);
        if (d2 == kotlinx.coroutines.channels.b.f9850d) {
            return true;
        }
        if (d2 == kotlinx.coroutines.channels.b.e) {
            s<?> l = l();
            if (l == null || (t = l.t()) == null || (b2 = z.b(t)) == null) {
                return false;
            }
            throw b2;
        } else if (d2 instanceof s) {
            throw z.b(((s) d2).t());
        } else {
            throw new IllegalStateException(("offerInternal returned " + d2).toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public d0<E> p() {
        k kVar;
        d0<E> d0Var;
        i iVar = this.o0;
        while (true) {
            Object h = iVar.h();
            if (h != null) {
                kVar = (k) h;
                d0Var = null;
                if (kVar == iVar || !(kVar instanceof d0)) {
                    break;
                } else if (!(((d0) kVar) instanceof s) && !kVar.o()) {
                    kVar.l();
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
        d0Var = kVar;
        return d0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public final f0 q() {
        k kVar;
        f0 f0Var;
        i iVar = this.o0;
        while (true) {
            Object h = iVar.h();
            if (h != null) {
                kVar = (k) h;
                f0Var = null;
                if (kVar == iVar || !(kVar instanceof f0)) {
                    break;
                } else if (!(((f0) kVar) instanceof s) && !kVar.o()) {
                    kVar.l();
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
        f0Var = kVar;
        return f0Var;
    }

    @NotNull
    public String toString() {
        return t0.a(this) + '@' + t0.b(this) + '{' + t() + '}' + a();
    }

    @Nullable
    public final Object b(E e2, @NotNull Continuation<? super Unit> continuation) {
        if (offer(e2)) {
            return t3.a(continuation);
        }
        return c(e2, continuation);
    }

    @Override // kotlinx.coroutines.channels.g0
    public void c(@NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        if (!p0.compareAndSet(this, null, handler)) {
            Object obj = this.onCloseHandler;
            if (obj == kotlinx.coroutines.channels.b.l) {
                throw new IllegalStateException("Another handler was already registered and successfully invoked");
            }
            throw new IllegalStateException("Another handler was already registered: " + obj);
        }
        s<?> l = l();
        if (l != null && p0.compareAndSet(this, handler, kotlinx.coroutines.channels.b.l)) {
            handler.invoke(l.r0);
        }
    }

    private final void b(Throwable th) {
        Object obj;
        Object obj2 = this.onCloseHandler;
        if (obj2 != null && obj2 != (obj = kotlinx.coroutines.channels.b.l) && p0.compareAndSet(this, obj2, obj)) {
            ((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj2, 1)).invoke(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public Object a(E e2, @NotNull kotlinx.coroutines.selects.f<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        e<E> c2 = c((c<E>) e2);
        Object a2 = select.a(c2);
        if (a2 != null) {
            return a2;
        }
        d0<? super E> c3 = c2.c();
        Object obj = c2.f9851d;
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        c3.c(obj);
        return c3.d();
    }

    @Override // kotlinx.coroutines.channels.g0
    public boolean d(@Nullable Throwable th) {
        boolean z;
        s<?> sVar = new s<>(th);
        i iVar = this.o0;
        while (true) {
            Object j = iVar.j();
            if (j != null) {
                k kVar = (k) j;
                if (!(kVar instanceof s)) {
                    if (kVar.a(sVar, iVar)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
        if (!z) {
            k k = this.o0.k();
            if (k != null) {
                a((s) k);
                return false;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.Closed<*>");
        }
        a(sVar);
        b(th);
        return true;
    }

    @Override // kotlinx.coroutines.channels.g0
    public final boolean e() {
        return l() != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public final k.b<?> a(E e2) {
        return new b(this.o0, e2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public final e<E> c(E e2) {
        return new e<>(e2, this.o0);
    }

    @Override // kotlinx.coroutines.channels.g0
    @Nullable
    public final Object a(E e2, @NotNull Continuation<? super Unit> continuation) {
        return offer(e2) ? Unit.INSTANCE : c(e2, continuation);
    }

    @Nullable
    final /* synthetic */ Object c(E e2, @NotNull Continuation<? super Unit> continuation) {
        Continuation intercepted;
        Object coroutine_suspended;
        intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation);
        o oVar = new o(intercepted, 0);
        while (true) {
            if (s()) {
                h0 h0Var = new h0(e2, oVar);
                Object a2 = a((f0) h0Var);
                if (a2 == null) {
                    q.a(oVar, h0Var);
                    break;
                } else if (a2 instanceof s) {
                    s sVar = (s) a2;
                    a((s<?>) sVar);
                    Throwable t = sVar.t();
                    Result.Companion companion = Result.Companion;
                    oVar.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(t)));
                    break;
                } else if (a2 != kotlinx.coroutines.channels.b.g && !(a2 instanceof b0)) {
                    throw new IllegalStateException(("enqueueSend returned " + a2).toString());
                }
            }
            Object d2 = d((c<E>) e2);
            if (d2 == kotlinx.coroutines.channels.b.f9850d) {
                Unit unit = Unit.INSTANCE;
                Result.Companion companion2 = Result.Companion;
                oVar.resumeWith(Result.m22constructorimpl(unit));
                break;
            } else if (d2 != kotlinx.coroutines.channels.b.e) {
                if (d2 instanceof s) {
                    s sVar2 = (s) d2;
                    a((s<?>) sVar2);
                    Throwable t2 = sVar2.t();
                    Result.Companion companion3 = Result.Companion;
                    oVar.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(t2)));
                } else {
                    throw new IllegalStateException(("offerInternal returned " + d2).toString());
                }
            }
        }
        Object e3 = oVar.e();
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (e3 == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return e3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0044, code lost:
        if (r4 != false) goto L_0x0049;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
        return kotlinx.coroutines.channels.b.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlinx.coroutines.channels.f0 r6) {
        /*
            r5 = this;
            boolean r0 = r5.n()
        */
        //  java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            if (r0 == 0) goto L_0x0024
            kotlinx.coroutines.internal.i r0 = r5.o0
        L_0x000a:
            java.lang.Object r2 = r0.j()
            if (r2 == 0) goto L_0x001e
            kotlinx.coroutines.internal.k r2 = (kotlinx.coroutines.internal.k) r2
            boolean r3 = r2 instanceof kotlinx.coroutines.channels.d0
            if (r3 == 0) goto L_0x0017
            return r2
        L_0x0017:
            boolean r2 = r2.a(r6, r0)
            if (r2 == 0) goto L_0x000a
            goto L_0x0049
        L_0x001e:
            kotlin.TypeCastException r6 = new kotlin.TypeCastException
            r6.<init>(r1)
            throw r6
        L_0x0024:
            kotlinx.coroutines.internal.i r0 = r5.o0
            kotlinx.coroutines.channels.c$f r2 = new kotlinx.coroutines.channels.c$f
            r2.<init>(r6, r6, r5)
        L_0x002b:
            java.lang.Object r3 = r0.j()
            if (r3 == 0) goto L_0x004b
            kotlinx.coroutines.internal.k r3 = (kotlinx.coroutines.internal.k) r3
            boolean r4 = r3 instanceof kotlinx.coroutines.channels.d0
            if (r4 == 0) goto L_0x0038
            return r3
        L_0x0038:
            int r3 = r3.a(r6, r0, r2)
            r4 = 1
            if (r3 == r4) goto L_0x0044
            r4 = 2
            if (r3 == r4) goto L_0x0043
            goto L_0x002b
        L_0x0043:
            r4 = 0
        L_0x0044:
            if (r4 != 0) goto L_0x0049
            java.lang.Object r6 = kotlinx.coroutines.channels.b.g
            return r6
        L_0x0049:
            r6 = 0
            return r6
        L_0x004b:
            kotlin.TypeCastException r6 = new kotlin.TypeCastException
            r6.<init>(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.c.a(kotlinx.coroutines.channels.f0):java.lang.Object");
    }

    @Override // kotlinx.coroutines.channels.g0
    @NotNull
    public final kotlinx.coroutines.selects.e<E, g0<E>> d() {
        return new g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(s<?> sVar) {
        while (true) {
            k k = sVar.k();
            if ((k instanceof i) || !(k instanceof b0)) {
                break;
            } else if (!k.o()) {
                k.m();
            } else {
                ((b0) k).a(sVar);
            }
        }
        a((k) sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <R> void a(kotlinx.coroutines.selects.f<? super R> fVar, E e2, Function2<? super g0<? super E>, ? super Continuation<? super R>, ? extends Object> function2) {
        while (!fVar.e()) {
            if (s()) {
                d dVar = new d(e2, this, fVar, function2);
                Object a2 = a((f0) dVar);
                if (a2 == null) {
                    fVar.a(dVar);
                    return;
                } else if (a2 instanceof s) {
                    s<?> sVar = (s) a2;
                    a(sVar);
                    throw z.b(sVar.t());
                } else if (a2 != kotlinx.coroutines.channels.b.g && !(a2 instanceof b0)) {
                    throw new IllegalStateException(("enqueueSend returned " + a2 + ' ').toString());
                }
            }
            Object a3 = a((c<E>) e2, fVar);
            if (a3 != kotlinx.coroutines.selects.g.f()) {
                if (a3 != kotlinx.coroutines.channels.b.e) {
                    if (a3 == kotlinx.coroutines.channels.b.f9850d) {
                        kotlinx.coroutines.u3.b.b((Function2<? super c<E>, ? super Continuation<? super T>, ? extends Object>) function2, this, (Continuation) fVar.f());
                        return;
                    } else if (a3 instanceof s) {
                        s<?> sVar2 = (s) a3;
                        a(sVar2);
                        throw z.b(sVar2.t());
                    } else {
                        throw new IllegalStateException(("offerSelectInternal returned " + a3).toString());
                    }
                }
            } else {
                return;
            }
        }
    }
}
