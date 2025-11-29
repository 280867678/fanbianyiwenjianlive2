package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.k0;
import kotlinx.coroutines.channels.o;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.internal.k;
import kotlinx.coroutines.internal.z;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AbstractChannel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0007IJKLMNOB\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u0016\u0010\u0016\u001a\u00020\u00192\u000e\u0010\u0017\u001a\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0010¢\u0006\u0002\b\u001dJ\b\u0010\u001e\u001a\u00020\u0019H\u0014J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0004J\u0016\u0010!\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0002JR\u0010$\u001a\u00020\u0006\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2$\u0010(\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)2\u0006\u0010,\u001a\u00020-H\u0002ø\u0001\u0000¢\u0006\u0002\u0010.J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0086\u0002J\b\u00101\u001a\u00020\u0019H\u0014J\b\u00102\u001a\u00020\u0019H\u0014J\r\u00103\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u00104J\n\u00105\u001a\u0004\u0018\u00010*H\u0014J\u0016\u00106\u001a\u0004\u0018\u00010*2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030'H\u0014J\u0011\u0010\"\u001a\u00028\u0000H\u0086@ø\u0001\u0000¢\u0006\u0002\u00107J\u001a\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0086@ø\u0001\u0000ø\u0001\u0000¢\u0006\u0002\u00107J\u0013\u00109\u001a\u0004\u0018\u00018\u0000H\u0086@ø\u0001\u0000¢\u0006\u0002\u00107J\u0019\u0010:\u001a\u0004\u0018\u00018\u00002\b\u0010;\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0002\u0010<J\u0017\u0010=\u001a\u00028\u00002\b\u0010;\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0002\u0010<J\u001f\u0010>\u001a\u0002H%\"\u0004\b\u0001\u0010%2\u0006\u0010,\u001a\u00020-H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010?JH\u0010@\u001a\u00020\u0019\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2\"\u0010(\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002ø\u0001\u0000¢\u0006\u0002\u0010AJQ\u0010B\u001a\u00020\u0019\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2(\u0010(\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0002\u0010AJJ\u0010C\u001a\u00020\u0019\"\u0004\b\u0001\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'2$\u0010(\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002ø\u0001\u0000¢\u0006\u0002\u0010AJ \u0010D\u001a\u00020\u00192\n\u0010E\u001a\u0006\u0012\u0002\b\u00030F2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#H\u0002J\u0010\u0010G\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010HH\u0014R\u0014\u0010\u0005\u001a\u00020\u00068DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0006X¤\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u0012\u0010\n\u001a\u00020\u0006X¤\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR\u0011\u0010\f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u000e8VX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000e8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P"}, d2 = {"Lkotlinx/coroutines/channels/AbstractChannel;", ExifInterface.S4, "Lkotlinx/coroutines/channels/AbstractSendChannel;", "Lkotlinx/coroutines/channels/Channel;", "()V", "hasReceiveOrClosed", "", "getHasReceiveOrClosed", "()Z", "isBufferAlwaysEmpty", "isBufferEmpty", "isClosedForReceive", "isEmpty", "onReceive", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveOrClosed", "Lkotlinx/coroutines/channels/ValueOrClosed;", "getOnReceiveOrClosed", "onReceiveOrNull", "getOnReceiveOrNull", "cancel", "cause", "", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelInternal", "cancelInternal$kotlinx_coroutines_core", "cleanupSendQueueOnCancel", "describeTryPoll", "Lkotlinx/coroutines/channels/AbstractChannel$TryPollDesc;", "enqueueReceive", "receive", "Lkotlinx/coroutines/channels/Receive;", "enqueueReceiveSelect", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "receiveMode", "", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;I)Z", "iterator", "Lkotlinx/coroutines/channels/ChannelIterator;", "onReceiveDequeued", "onReceiveEnqueued", "poll", "()Ljava/lang/Object;", "pollInternal", "pollSelectInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveOrClosed", "receiveOrNull", "receiveOrNullResult", com.alipay.sdk.util.j.f3202c, "(Ljava/lang/Object;)Ljava/lang/Object;", "receiveResult", "receiveSuspend", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerSelectReceive", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "registerSelectReceiveOrClosed", "registerSelectReceiveOrNull", "removeReceiveOnCancel", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "takeFirstReceiveOrPeekClosed", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "IdempotentTokenValue", "Itr", "ReceiveElement", "ReceiveHasNext", "ReceiveSelect", "RemoveReceiveOnCancel", "TryPollDesc", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public abstract class a<E> extends kotlinx.coroutines.channels.c<E> implements m<E> {

    /* compiled from: AbstractChannel.kt */
    /* renamed from: kotlinx.coroutines.channels.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static final class C0368a<E> {
        @JvmField
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final Object f9841a;
        @JvmField

        /* renamed from: b  reason: collision with root package name */
        public final E f9842b;

        public C0368a(@NotNull Object token, E e) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            this.f9841a = token;
            this.f9842b = e;
        }
    }

    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    private static final class b<E> implements o<E> {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Object f9843a = kotlinx.coroutines.channels.b.f;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final a<E> f9844b;

        public b(@NotNull a<E> channel) {
            Intrinsics.checkParameterIsNotNull(channel, "channel");
            this.f9844b = channel;
        }

        @NotNull
        public final a<E> a() {
            return this.f9844b;
        }

        @Override // kotlinx.coroutines.channels.o
        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        @JvmName(name = "next")
        @Nullable
        public /* synthetic */ Object b(@NotNull Continuation<? super E> continuation) {
            return o.a.a(this, continuation);
        }

        @Nullable
        final /* synthetic */ Object c(@NotNull Continuation<? super Boolean> continuation) {
            Continuation intercepted;
            Object coroutine_suspended;
            intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation);
            kotlinx.coroutines.o oVar = new kotlinx.coroutines.o(intercepted, 0);
            d dVar = new d(this, oVar);
            while (true) {
                if (!a().a((b0) dVar)) {
                    Object y = a().y();
                    a(y);
                    if (!(y instanceof s)) {
                        if (y != kotlinx.coroutines.channels.b.f) {
                            Boolean boxBoolean = Boxing.boxBoolean(true);
                            Result.Companion companion = Result.Companion;
                            oVar.resumeWith(Result.m22constructorimpl(boxBoolean));
                            break;
                        }
                    } else {
                        s sVar = (s) y;
                        if (sVar.r0 == null) {
                            Boolean boxBoolean2 = Boxing.boxBoolean(false);
                            Result.Companion companion2 = Result.Companion;
                            oVar.resumeWith(Result.m22constructorimpl(boxBoolean2));
                        } else {
                            Throwable s = sVar.s();
                            Result.Companion companion3 = Result.Companion;
                            oVar.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(s)));
                        }
                    }
                } else {
                    a().a(oVar, dVar);
                    break;
                }
            }
            Object e = oVar.e();
            coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (e == coroutine_suspended) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return e;
        }

        @Override // kotlinx.coroutines.channels.o
        public E next() {
            E e = (E) this.f9843a;
            if (!(e instanceof s)) {
                Object obj = kotlinx.coroutines.channels.b.f;
                if (e != obj) {
                    this.f9843a = obj;
                    return e;
                }
                throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
            }
            throw z.b(((s) e).s());
        }

        public final void a(@Nullable Object obj) {
            this.f9843a = obj;
        }

        @Nullable
        public final Object b() {
            return this.f9843a;
        }

        private final boolean b(Object obj) {
            if (!(obj instanceof s)) {
                return true;
            }
            s sVar = (s) obj;
            if (sVar.r0 == null) {
                return false;
            }
            throw z.b(sVar.s());
        }

        @Override // kotlinx.coroutines.channels.o
        @Nullable
        public Object a(@NotNull Continuation<? super Boolean> continuation) {
            Object obj = this.f9843a;
            if (obj != kotlinx.coroutines.channels.b.f) {
                return Boxing.boxBoolean(b(obj));
            }
            this.f9843a = this.f9844b.y();
            Object obj2 = this.f9843a;
            return obj2 != kotlinx.coroutines.channels.b.f ? Boxing.boxBoolean(b(obj2)) : c(continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public static final class c<E> extends b0<E> {
        @JvmField
        @NotNull
        public final n<Object> r0;
        @JvmField
        public final int s0;

        public c(@NotNull n<Object> cont, int i) {
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.r0 = cont;
            this.s0 = i;
        }

        @Override // kotlinx.coroutines.channels.b0
        public void a(@NotNull s<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            if (this.s0 == 1 && closed.r0 == null) {
                n<Object> nVar = this.r0;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.m22constructorimpl(null));
            } else if (this.s0 == 2) {
                n<Object> nVar2 = this.r0;
                k0.b bVar = k0.f9854b;
                k0 a2 = k0.a(k0.b(new k0.a(closed.r0)));
                Result.Companion companion2 = Result.Companion;
                nVar2.resumeWith(Result.m22constructorimpl(a2));
            } else {
                n<Object> nVar3 = this.r0;
                Throwable s = closed.s();
                Result.Companion companion3 = Result.Companion;
                nVar3.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(s)));
            }
        }

        @Override // kotlinx.coroutines.channels.d0
        @Nullable
        public Object b(E e, @Nullable Object obj) {
            return this.r0.a((n<Object>) d((c<E>) e), obj);
        }

        @Override // kotlinx.coroutines.channels.d0
        public void c(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            this.r0.a(token);
        }

        @Nullable
        public final Object d(E e) {
            if (this.s0 != 2) {
                return e;
            }
            k0.b bVar = k0.f9854b;
            return k0.a(k0.b(e));
        }

        @Override // kotlinx.coroutines.internal.k
        @NotNull
        public String toString() {
            return "ReceiveElement[receiveMode=" + this.s0 + ']';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public static final class d<E> extends b0<E> {
        @JvmField
        @NotNull
        public final b<E> r0;
        @JvmField
        @NotNull
        public final n<Boolean> s0;

        /* JADX WARN: Multi-variable type inference failed */
        public d(@NotNull b<E> iterator, @NotNull n<? super Boolean> cont) {
            Intrinsics.checkParameterIsNotNull(iterator, "iterator");
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.r0 = iterator;
            this.s0 = cont;
        }

        @Override // kotlinx.coroutines.channels.b0
        public void a(@NotNull s<?> closed) {
            Object obj;
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            if (closed.r0 == null) {
                obj = n.a.a(this.s0, false, null, 2, null);
            } else {
                obj = this.s0.b(z.c(closed.s(), this.s0));
            }
            if (obj != null) {
                this.r0.a(closed);
                this.s0.a(obj);
            }
        }

        @Override // kotlinx.coroutines.channels.d0
        @Nullable
        public Object b(E e, @Nullable Object obj) {
            Object a2 = this.s0.a((n<Boolean>) true, obj);
            if (a2 != null) {
                if (obj != null) {
                    return new C0368a(a2, e);
                }
                this.r0.a(e);
            }
            return a2;
        }

        @Override // kotlinx.coroutines.channels.d0
        public void c(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (token instanceof C0368a) {
                C0368a aVar = (C0368a) token;
                this.r0.a(aVar.f9842b);
                this.s0.a(aVar.f9841a);
                return;
            }
            this.s0.a(token);
        }

        @Override // kotlinx.coroutines.internal.k
        @NotNull
        public String toString() {
            return "ReceiveHasNext";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public static final class e<R, E> extends b0<E> implements i1 {
        @JvmField
        @NotNull
        public final a<E> r0;
        @JvmField
        @NotNull
        public final kotlinx.coroutines.selects.f<R> s0;
        @JvmField
        @NotNull
        public final Function2<Object, Continuation<? super R>, Object> t0;
        @JvmField
        public final int u0;

        /* JADX WARN: Multi-variable type inference failed */
        public e(@NotNull a<E> channel, @NotNull kotlinx.coroutines.selects.f<? super R> select, @NotNull Function2<Object, ? super Continuation<? super R>, ? extends Object> block, int i) {
            Intrinsics.checkParameterIsNotNull(channel, "channel");
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.r0 = channel;
            this.s0 = select;
            this.t0 = block;
            this.u0 = i;
        }

        @Override // kotlinx.coroutines.channels.b0
        public void a(@NotNull s<?> closed) {
            Intrinsics.checkParameterIsNotNull(closed, "closed");
            if (this.s0.b(null)) {
                int i = this.u0;
                if (i == 0) {
                    this.s0.d(closed.s());
                } else if (i != 1) {
                    if (i == 2) {
                        Function2<Object, Continuation<? super R>, Object> function2 = this.t0;
                        k0.b bVar = k0.f9854b;
                        ContinuationKt.startCoroutine(function2, k0.a(k0.b(new k0.a(closed.r0))), this.s0.f());
                    }
                } else if (closed.r0 == null) {
                    ContinuationKt.startCoroutine(this.t0, null, this.s0.f());
                } else {
                    this.s0.d(closed.s());
                }
            }
        }

        @Override // kotlinx.coroutines.channels.d0
        @Nullable
        public Object b(E e, @Nullable Object obj) {
            if (this.s0.b(obj)) {
                return e != null ? e : kotlinx.coroutines.channels.b.i;
            }
            return null;
        }

        @Override // kotlinx.coroutines.channels.d0
        public void c(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (token == kotlinx.coroutines.channels.b.i) {
                token = null;
            }
            Function2<Object, Continuation<? super R>, Object> function2 = this.t0;
            if (this.u0 == 2) {
                k0.b bVar = k0.f9854b;
                token = k0.a(k0.b(token));
            }
            ContinuationKt.startCoroutine(function2, token, this.s0.f());
        }

        @Override // kotlinx.coroutines.internal.k
        @NotNull
        public String toString() {
            return "ReceiveSelect[" + this.s0 + ",receiveMode=" + this.u0 + ']';
        }

        @Override // kotlinx.coroutines.i1
        public void b() {
            if (o()) {
                this.r0.w();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public final class f extends l {
        private final b0<?> o0;
        final /* synthetic */ a p0;

        public f(@NotNull a aVar, b0<?> receive) {
            Intrinsics.checkParameterIsNotNull(receive, "receive");
            this.p0 = aVar;
            this.o0 = receive;
        }

        @Override // kotlinx.coroutines.m
        public void a(@Nullable Throwable th) {
            if (this.o0.o()) {
                this.p0.w();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }

        @NotNull
        public String toString() {
            return "RemoveReceiveOnCancel[" + this.o0 + ']';
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public static final class g<E> extends k.d<f0> {
        @JvmField
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public Object f9845d;
        @JvmField
        @Nullable
        public E e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull kotlinx.coroutines.internal.i queue) {
            super(queue);
            Intrinsics.checkParameterIsNotNull(queue, "queue");
        }

        @Override // kotlinx.coroutines.internal.k.d, kotlinx.coroutines.internal.k.a
        @Nullable
        protected Object a(@NotNull kotlinx.coroutines.internal.k affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (affected instanceof s) {
                return affected;
            }
            if (!(affected instanceof f0)) {
                return kotlinx.coroutines.channels.b.f;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public boolean a(@NotNull f0 node) {
            Intrinsics.checkParameterIsNotNull(node, "node");
            Object e = node.e(this);
            if (e == null) {
                return false;
            }
            this.f9845d = e;
            this.e = (E) node.r();
            return true;
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes2.dex */
    public static final class h extends k.c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.internal.k f9846d;
        final /* synthetic */ a e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(kotlinx.coroutines.internal.k kVar, kotlinx.coroutines.internal.k kVar2, a aVar) {
            super(kVar2);
            this.f9846d = kVar;
            this.e = aVar;
        }

        @Nullable
        /* renamed from: a */
        public Object b(@NotNull kotlinx.coroutines.internal.k affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.e.v()) {
                return null;
            }
            return kotlinx.coroutines.internal.j.i();
        }
    }

    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public static final class i implements kotlinx.coroutines.selects.d<E> {
        i() {
        }

        @Override // kotlinx.coroutines.selects.d
        public <R> void a(@NotNull kotlinx.coroutines.selects.f<? super R> select, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            a.this.a(select, block);
        }
    }

    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public static final class j implements kotlinx.coroutines.selects.d<k0<? extends E>> {
        j() {
        }

        @Override // kotlinx.coroutines.selects.d
        public <R> void a(@NotNull kotlinx.coroutines.selects.f<? super R> select, @NotNull Function2<? super k0<? extends E>, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            a.this.b(select, block);
        }
    }

    /* compiled from: AbstractChannel.kt */
    /* loaded from: classes2.dex */
    public static final class k implements kotlinx.coroutines.selects.d<E> {
        k() {
        }

        @Override // kotlinx.coroutines.selects.d
        public <R> void a(@NotNull kotlinx.coroutines.selects.f<? super R> select, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            a.this.c(select, block);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final E f(Object obj) {
        if (!(obj instanceof s)) {
            return obj;
        }
        Throwable th = ((s) obj).r0;
        if (th == null) {
            return null;
        }
        throw z.b(th);
    }

    @Override // kotlinx.coroutines.channels.c0
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        a((CancellationException) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.c0
    @Nullable
    public final Object d(@NotNull Continuation<? super k0<? extends E>> continuation) {
        Object obj;
        Object y = y();
        if (y == kotlinx.coroutines.channels.b.f) {
            return a(2, continuation);
        }
        if (y instanceof s) {
            k0.b bVar = k0.f9854b;
            obj = k0.b(new k0.a(((s) y).r0));
        } else {
            k0.b bVar2 = k0.f9854b;
            obj = k0.b(y);
        }
        return k0.a(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.c0
    @Nullable
    public final Object e(@NotNull Continuation<? super E> continuation) {
        Object y = y();
        return y != kotlinx.coroutines.channels.b.f ? g(y) : a(0, continuation);
    }

    @Override // kotlinx.coroutines.channels.c0
    public final boolean g() {
        return f() != null && v();
    }

    @Override // kotlinx.coroutines.channels.c0
    @NotNull
    public final kotlinx.coroutines.selects.d<E> h() {
        return new i();
    }

    @Override // kotlinx.coroutines.channels.c0
    @NotNull
    public final kotlinx.coroutines.selects.d<E> i() {
        return new k();
    }

    @Override // kotlinx.coroutines.channels.c0
    public final boolean isEmpty() {
        return !(m().i() instanceof f0) && v();
    }

    @Override // kotlinx.coroutines.channels.c0
    @NotNull
    public final o<E> iterator() {
        return new b(this);
    }

    @Override // kotlinx.coroutines.channels.c0
    @NotNull
    public kotlinx.coroutines.selects.d<k0<E>> k() {
        return new j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.c
    @Nullable
    public d0<E> p() {
        d0<E> p = super.p();
        if (p != null && !(p instanceof s)) {
            w();
        }
        return p;
    }

    @Override // kotlinx.coroutines.channels.c0
    @Nullable
    public final E poll() {
        Object y = y();
        if (y == kotlinx.coroutines.channels.b.f) {
            return null;
        }
        return f(y);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r() {
        s<?> l = l();
        if (l != null) {
            while (true) {
                f0 q = q();
                if (q == null) {
                    throw new IllegalStateException("Cannot happen".toString());
                } else if (!(q instanceof s)) {
                    q.a(l);
                } else if (s0.a()) {
                    if (!(q == l)) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public final g<E> s() {
        return new g<>(m());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean t() {
        return m().i() instanceof d0;
    }

    protected abstract boolean u();

    protected abstract boolean v();

    protected void w() {
    }

    protected void x() {
    }

    @Nullable
    protected Object y() {
        f0 q;
        Object e2;
        do {
            q = q();
            if (q == null) {
                return kotlinx.coroutines.channels.b.f;
            }
            e2 = q.e((Object) null);
        } while (e2 == null);
        q.d(e2);
        return q.r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final E g(Object obj) {
        if (!(obj instanceof s)) {
            return obj;
        }
        throw z.b(((s) obj).s());
    }

    /* renamed from: b */
    public boolean a(@Nullable Throwable th) {
        boolean d2 = d(th);
        r();
        return d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.c0
    @Nullable
    public final Object c(@NotNull Continuation<? super E> continuation) {
        Object y = y();
        return y != kotlinx.coroutines.channels.b.f ? f(y) : a(1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <R> void b(kotlinx.coroutines.selects.f<? super R> fVar, Function2<? super k0<? extends E>, ? super Continuation<? super R>, ? extends Object> function2) {
        while (!fVar.e()) {
            if (!isEmpty()) {
                Object a2 = a((kotlinx.coroutines.selects.f<?>) fVar);
                if (a2 != kotlinx.coroutines.selects.g.f()) {
                    if (a2 == kotlinx.coroutines.channels.b.f) {
                        continue;
                    } else if (a2 instanceof s) {
                        k0.b bVar = k0.f9854b;
                        kotlinx.coroutines.u3.b.b(function2, k0.a(k0.b(new k0.a(((s) a2).r0))), fVar.f());
                    } else {
                        k0.b bVar2 = k0.f9854b;
                        kotlinx.coroutines.u3.b.b(function2, k0.a(k0.b(a2)), fVar.f());
                        return;
                    }
                } else {
                    return;
                }
            } else if (function2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type suspend (kotlin.Any?) -> R");
            } else if (a(fVar, function2, 2)) {
                return;
            }
        }
    }

    @Nullable
    protected Object a(@NotNull kotlinx.coroutines.selects.f<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        g<E> s = s();
        Object a2 = select.a(s);
        if (a2 != null) {
            return a2;
        }
        f0 c2 = s.c();
        Object obj = s.f9845d;
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        c2.d(obj);
        return s.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <R> void c(kotlinx.coroutines.selects.f<? super R> fVar, Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        while (!fVar.e()) {
            if (!isEmpty()) {
                Object a2 = a((kotlinx.coroutines.selects.f<?>) fVar);
                if (a2 != kotlinx.coroutines.selects.g.f()) {
                    if (a2 != kotlinx.coroutines.channels.b.f) {
                        if (a2 instanceof s) {
                            Throwable th = ((s) a2).r0;
                            if (th != null) {
                                throw z.b(th);
                            } else if (fVar.b(null)) {
                                kotlinx.coroutines.u3.b.b(function2, (Object) null, fVar.f());
                                return;
                            } else {
                                return;
                            }
                        } else {
                            kotlinx.coroutines.u3.b.b(function2, a2, fVar.f());
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else if (function2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type suspend (kotlin.Any?) -> R");
            } else if (a(fVar, function2, 1)) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(kotlinx.coroutines.channels.b0<? super E> r8) {
        /*
            r7 = this;
            boolean r0 = r7.u()
        */
        //  java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x0029
            kotlinx.coroutines.internal.i r0 = r7.m()
        L_0x000e:
            java.lang.Object r4 = r0.j()
            if (r4 == 0) goto L_0x0023
            kotlinx.coroutines.internal.k r4 = (kotlinx.coroutines.internal.k) r4
            boolean r5 = r4 instanceof kotlinx.coroutines.channels.f0
            r5 = r5 ^ r3
            if (r5 != 0) goto L_0x001c
            goto L_0x004b
        L_0x001c:
            boolean r4 = r4.a(r8, r0)
            if (r4 == 0) goto L_0x000e
            goto L_0x004a
        L_0x0023:
            kotlin.TypeCastException r8 = new kotlin.TypeCastException
            r8.<init>(r1)
            throw r8
        L_0x0029:
            kotlinx.coroutines.internal.i r0 = r7.m()
            kotlinx.coroutines.channels.a$h r4 = new kotlinx.coroutines.channels.a$h
            r4.<init>(r8, r8, r7)
        L_0x0032:
            java.lang.Object r5 = r0.j()
            if (r5 == 0) goto L_0x0051
            kotlinx.coroutines.internal.k r5 = (kotlinx.coroutines.internal.k) r5
            boolean r6 = r5 instanceof kotlinx.coroutines.channels.f0
            r6 = r6 ^ r3
            if (r6 != 0) goto L_0x0040
            goto L_0x004b
        L_0x0040:
            int r5 = r5.a(r8, r0, r4)
            if (r5 == r3) goto L_0x004a
            r6 = 2
            if (r5 == r6) goto L_0x004b
            goto L_0x0032
        L_0x004a:
            r2 = 1
        L_0x004b:
            if (r2 == 0) goto L_0x0050
            r7.x()
        L_0x0050:
            return r2
        L_0x0051:
            kotlin.TypeCastException r8 = new kotlin.TypeCastException
            r8.<init>(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.a.a(kotlinx.coroutines.channels.b0):boolean");
    }

    @Override // kotlinx.coroutines.channels.c0
    public final void a(@Nullable CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException(t0.a(this) + " was cancelled");
        }
        a((Throwable) cancellationException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <R> void a(kotlinx.coroutines.selects.f<? super R> fVar, Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        while (!fVar.e()) {
            if (!isEmpty()) {
                Object a2 = a((kotlinx.coroutines.selects.f<?>) fVar);
                if (a2 != kotlinx.coroutines.selects.g.f()) {
                    if (a2 != kotlinx.coroutines.channels.b.f) {
                        if (!(a2 instanceof s)) {
                            kotlinx.coroutines.u3.b.b(function2, a2, fVar.f());
                            return;
                        }
                        throw z.b(((s) a2).s());
                    }
                } else {
                    return;
                }
            } else if (function2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type suspend (kotlin.Any?) -> R");
            } else if (a(fVar, function2, 0)) {
                return;
            }
        }
    }

    private final <R> boolean a(kotlinx.coroutines.selects.f<? super R> fVar, Function2<Object, ? super Continuation<? super R>, ? extends Object> function2, int i2) {
        e eVar = new e(this, fVar, function2, i2);
        boolean a2 = a((b0) eVar);
        if (a2) {
            fVar.a(eVar);
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(n<?> nVar, b0<?> b0Var) {
        nVar.a((Function1<? super Throwable, Unit>) new f(this, b0Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    final /* synthetic */ <R> Object a(int i2, @NotNull Continuation<? super R> continuation) {
        Continuation intercepted;
        Object coroutine_suspended;
        intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation);
        kotlinx.coroutines.o oVar = new kotlinx.coroutines.o(intercepted, 0);
        c cVar = new c(oVar, i2);
        while (true) {
            if (!a((b0) cVar)) {
                Object y = y();
                if (!(y instanceof s)) {
                    if (y != kotlinx.coroutines.channels.b.f) {
                        Object d2 = cVar.d((c) y);
                        Result.Companion companion = Result.Companion;
                        oVar.resumeWith(Result.m22constructorimpl(d2));
                        break;
                    }
                } else {
                    cVar.a((s<?>) y);
                    break;
                }
            } else {
                a(oVar, cVar);
                break;
            }
        }
        Object e2 = oVar.e();
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (e2 == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return e2;
    }
}
