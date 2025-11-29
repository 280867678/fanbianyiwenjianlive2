package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.model.HttpHeaders;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.internal.e;
import kotlinx.coroutines.selects.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ArrayBroadcastChannel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u00019B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0017J\u0018\u0010 \u001a\u00020#2\u000e\u0010!\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%H\u0016J\u0012\u0010&\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010'\u001a\u00020#H\u0002J\u0012\u0010(\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010)\u001a\u00020\u0015H\u0002J\u0015\u0010*\u001a\u00028\u00002\u0006\u0010+\u001a\u00020\u0015H\u0002¢\u0006\u0002\u0010,J\u0015\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010/J!\u00100\u001a\u00020\t2\u0006\u0010.\u001a\u00028\u00002\n\u00101\u001a\u0006\u0012\u0002\b\u000302H\u0014¢\u0006\u0002\u00103J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00028\u000005H\u0016J-\u00106\u001a\u00020#2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d2\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001dH\u0082\u0010R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00178TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u001b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001cj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d`\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", ExifInterface.S4, "Lkotlinx/coroutines/channels/AbstractSendChannel;", "Lkotlinx/coroutines/channels/BroadcastChannel;", "capacity", "", "(I)V", "buffer", "", "", "[Ljava/lang/Object;", "bufferDebugString", "", "getBufferDebugString", "()Ljava/lang/String;", "bufferLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "getCapacity", "()I", "head", "", "isBufferAlwaysFull", "", "()Z", "isBufferFull", "size", "subscribers", "", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", "Lkotlinx/coroutines/internal/SubscribersList;", "tail", "cancel", "cause", "", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelInternal", "checkSubOffers", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "computeMinHead", "elementAt", FirebaseAnalytics.b.Y, "(J)Ljava/lang/Object;", "offerInternal", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "openSubscription", "Lkotlinx/coroutines/channels/ReceiveChannel;", "updateHead", "addSub", "removeSub", "Subscriber", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class g<E> extends c<E> implements i<E> {
    private volatile long head;
    private final ReentrantLock q0;
    private final Object[] r0;
    private final List<a<E>> s0;
    private volatile int size;
    private final int t0;
    private volatile long tail;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ArrayBroadcastChannel.kt */
    /* loaded from: classes2.dex */
    public static final class a<E> extends kotlinx.coroutines.channels.a<E> implements c0<E> {
        private final ReentrantLock q0 = new ReentrantLock();
        private final g<E> r0;
        @JvmField
        public volatile long subHead;

        public a(@NotNull g<E> broadcastChannel) {
            Intrinsics.checkParameterIsNotNull(broadcastChannel, "broadcastChannel");
            this.r0 = broadcastChannel;
        }

        private final void A() {
            ReentrantLock reentrantLock = this.q0;
            reentrantLock.lock();
            try {
                this.subHead = ((g) this.r0).tail;
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        private final boolean B() {
            if (f() != null) {
                return false;
            }
            return !v() || this.r0.f() != null;
        }

        private final Object C() {
            long j = this.subHead;
            s<?> f = this.r0.f();
            if (j >= ((g) this.r0).tail) {
                if (f == null) {
                    f = f();
                }
                return f != null ? f : b.f;
            }
            Object a2 = this.r0.a(j);
            s<?> f2 = f();
            return f2 != null ? f2 : a2;
        }

        /* JADX WARN: Finally extract failed */
        @Override // kotlinx.coroutines.channels.a
        @Nullable
        protected Object a(@NotNull f<?> select) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            ReentrantLock reentrantLock = this.q0;
            reentrantLock.lock();
            try {
                Object C = C();
                boolean z = true;
                z = false;
                if (!(C instanceof s) && C != b.f) {
                    if (!select.b(null)) {
                        C = kotlinx.coroutines.selects.g.f();
                    } else {
                        this.subHead++;
                        z = true;
                    }
                }
                reentrantLock.unlock();
                s sVar = (s) (!(C instanceof s) ? null : C);
                if (sVar != null) {
                    d(sVar.r0);
                }
                if (!z()) {
                }
                if (z) {
                    g.a(this.r0, null, null, 3, null);
                }
                return C;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        @Override // kotlinx.coroutines.channels.a
        public boolean b(@Nullable Throwable th) {
            boolean d2 = d(th);
            if (d2) {
                g.a(this.r0, null, this, 1, null);
            }
            A();
            return d2;
        }

        @Override // kotlinx.coroutines.channels.c
        protected boolean n() {
            throw new IllegalStateException("Should not be used".toString());
        }

        @Override // kotlinx.coroutines.channels.c
        protected boolean o() {
            throw new IllegalStateException("Should not be used".toString());
        }

        @Override // kotlinx.coroutines.channels.a
        protected boolean u() {
            return false;
        }

        @Override // kotlinx.coroutines.channels.a
        protected boolean v() {
            return this.subHead >= ((g) this.r0).tail;
        }

        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
        @Override // kotlinx.coroutines.channels.a
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        protected java.lang.Object y() {
            /*
                r8 = this;
                java.util.concurrent.locks.ReentrantLock r0 = r8.q0
                r0.lock()
                java.lang.Object r1 = r8.C()     // Catch: all -> 0x0041
                boolean r2 = r1 instanceof kotlinx.coroutines.channels.s     // Catch: all -> 0x0041
                r3 = 1
                if (r2 == 0) goto L_0x000f
                goto L_0x0013
            L_0x000f:
                java.lang.Object r2 = kotlinx.coroutines.channels.b.f     // Catch: all -> 0x0041
                if (r1 != r2) goto L_0x0015
            L_0x0013:
                r2 = 0
                goto L_0x001d
            L_0x0015:
                long r4 = r8.subHead     // Catch: all -> 0x0041
                r6 = 1
                long r4 = r4 + r6
                r8.subHead = r4     // Catch: all -> 0x0041
                r2 = 1
            L_0x001d:
                r0.unlock()
                boolean r0 = r1 instanceof kotlinx.coroutines.channels.s
                r4 = 0
                if (r0 != 0) goto L_0x0027
                r0 = r4
                goto L_0x0028
            L_0x0027:
                r0 = r1
            L_0x0028:
                kotlinx.coroutines.channels.s r0 = (kotlinx.coroutines.channels.s) r0
                if (r0 == 0) goto L_0x0031
                java.lang.Throwable r0 = r0.r0
                r8.d(r0)
            L_0x0031:
                boolean r0 = r8.z()
                if (r0 == 0) goto L_0x0038
                r2 = 1
            L_0x0038:
                if (r2 == 0) goto L_0x0040
                kotlinx.coroutines.channels.g<E> r0 = r8.r0
                r2 = 3
                kotlinx.coroutines.channels.g.a(r0, r4, r4, r2, r4)
            L_0x0040:
                return r1
            L_0x0041:
                r1 = move-exception
                r0.unlock()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.g.a.y():java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
            r2 = (kotlinx.coroutines.channels.s) r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean z() {
            /*
                r8 = this;
                r0 = 0
            L_0x0001:
                boolean r1 = r8.B()
                r2 = 0
                if (r1 == 0) goto L_0x005b
                java.util.concurrent.locks.ReentrantLock r1 = r8.q0
                boolean r1 = r1.tryLock()
                if (r1 != 0) goto L_0x0011
                goto L_0x005b
            L_0x0011:
                java.lang.Object r1 = r8.C()     // Catch: all -> 0x0054
                java.lang.Object r3 = kotlinx.coroutines.channels.b.f     // Catch: all -> 0x0054
                if (r1 != r3) goto L_0x001f
            L_0x0019:
                java.util.concurrent.locks.ReentrantLock r1 = r8.q0
                r1.unlock()
                goto L_0x0001
            L_0x001f:
                boolean r3 = r1 instanceof kotlinx.coroutines.channels.s     // Catch: all -> 0x0054
                if (r3 == 0) goto L_0x002c
                r2 = r1
                kotlinx.coroutines.channels.s r2 = (kotlinx.coroutines.channels.s) r2     // Catch: all -> 0x0054
            L_0x0026:
                java.util.concurrent.locks.ReentrantLock r1 = r8.q0
                r1.unlock()
                goto L_0x005b
            L_0x002c:
                kotlinx.coroutines.channels.d0 r3 = r8.p()     // Catch: all -> 0x0054
                if (r3 == 0) goto L_0x0026
                boolean r4 = r3 instanceof kotlinx.coroutines.channels.s     // Catch: all -> 0x0054
                if (r4 == 0) goto L_0x0037
                goto L_0x0026
            L_0x0037:
                java.lang.Object r1 = r3.b(r1, r2)     // Catch: all -> 0x0054
                if (r1 != 0) goto L_0x003e
                goto L_0x0019
            L_0x003e:
                long r4 = r8.subHead     // Catch: all -> 0x0054
                r6 = 1
                long r4 = r4 + r6
                r8.subHead = r4     // Catch: all -> 0x0054
                r0 = 1
                java.util.concurrent.locks.ReentrantLock r2 = r8.q0
                r2.unlock()
                if (r3 != 0) goto L_0x0050
                kotlin.jvm.internal.Intrinsics.throwNpe()
            L_0x0050:
                r3.c(r1)
                goto L_0x0001
            L_0x0054:
                r0 = move-exception
                java.util.concurrent.locks.ReentrantLock r1 = r8.q0
                r1.unlock()
                throw r0
            L_0x005b:
                if (r2 == 0) goto L_0x0062
                java.lang.Throwable r1 = r2.r0
                r8.d(r1)
            L_0x0062:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.g.a.z():boolean");
        }
    }

    public g(int i) {
        this.t0 = i;
        if (this.t0 < 1 ? false : true) {
            this.q0 = new ReentrantLock();
            this.r0 = new Object[this.t0];
            this.s0 = e.b();
            return;
        }
        throw new IllegalArgumentException(("ArrayBroadcastChannel capacity must be at least 1, but " + this.t0 + " was specified").toString());
    }

    private final void s() {
        boolean z = false;
        boolean z2 = false;
        for (a<E> aVar : this.s0) {
            if (aVar.z()) {
                z = true;
            }
            z2 = true;
        }
        if (z || !z2) {
            a(this, null, null, 3, null);
        }
    }

    private final long t() {
        long j = Long.MAX_VALUE;
        for (a<E> aVar : this.s0) {
            j = RangesKt___RangesKt.coerceAtMost(j, aVar.subHead);
        }
        return j;
    }

    @Override // kotlinx.coroutines.channels.c, kotlinx.coroutines.channels.g0
    public boolean d(@Nullable Throwable th) {
        if (!super.d(th)) {
            return false;
        }
        s();
        return true;
    }

    @Override // kotlinx.coroutines.channels.i
    @NotNull
    public c0<E> j() {
        a aVar = new a(this);
        a(this, aVar, null, 2, null);
        return aVar;
    }

    @Override // kotlinx.coroutines.channels.c
    protected boolean n() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.c
    protected boolean o() {
        return this.size >= this.t0;
    }

    public final int r() {
        return this.t0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final boolean a(Throwable th) {
        boolean d2 = d(th);
        for (a<E> aVar : this.s0) {
            aVar.b(th);
        }
        return d2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.c
    @NotNull
    public Object d(E e) {
        ReentrantLock reentrantLock = this.q0;
        reentrantLock.lock();
        try {
            s<?> l = l();
            if (l != null) {
                return l;
            }
            int i = this.size;
            if (i >= this.t0) {
                return b.e;
            }
            long j = this.tail;
            this.r0[(int) (j % this.t0)] = e;
            this.size = i + 1;
            this.tail = j + 1;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            s();
            return b.f9850d;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.i
    public void a(@Nullable CancellationException cancellationException) {
        a((Throwable) cancellationException);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.c
    @NotNull
    public Object a(E e, @NotNull f<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        ReentrantLock reentrantLock = this.q0;
        reentrantLock.lock();
        try {
            s<?> l = l();
            if (l != null) {
                return l;
            }
            int i = this.size;
            if (i >= this.t0) {
                return b.e;
            }
            if (!select.b(null)) {
                return kotlinx.coroutines.selects.g.f();
            }
            long j = this.tail;
            this.r0[(int) (j % this.t0)] = e;
            this.size = i + 1;
            this.tail = j + 1;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            s();
            return b.f9850d;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void a(g gVar, a aVar, a aVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = null;
        }
        if ((i & 2) != 0) {
            aVar2 = null;
        }
        gVar.a(aVar, aVar2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b1, code lost:
        throw new kotlin.TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.Send");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void a(kotlinx.coroutines.channels.g.a<E> r12, kotlinx.coroutines.channels.g.a<E> r13) {
        /*
            r11 = this;
            r0 = 0
        L_0x0001:
            java.util.concurrent.locks.ReentrantLock r1 = r11.q0
            r1.lock()
            if (r12 == 0) goto L_0x0020
            long r2 = r11.tail     // Catch: all -> 0x001d
            r12.subHead = r2     // Catch: all -> 0x001d
            java.util.List<kotlinx.coroutines.channels.g$a<E>> r2 = r11.s0     // Catch: all -> 0x001d
            boolean r2 = r2.isEmpty()     // Catch: all -> 0x001d
            java.util.List<kotlinx.coroutines.channels.g$a<E>> r3 = r11.s0     // Catch: all -> 0x001d
            r3.add(r12)     // Catch: all -> 0x001d
            if (r2 != 0) goto L_0x0020
            r1.unlock()
            return
        L_0x001d:
            r12 = move-exception
            goto L_0x00b6
        L_0x0020:
            if (r13 == 0) goto L_0x0033
            java.util.List<kotlinx.coroutines.channels.g$a<E>> r12 = r11.s0     // Catch: all -> 0x001d
            r12.remove(r13)     // Catch: all -> 0x001d
            long r2 = r11.head     // Catch: all -> 0x001d
            long r12 = r13.subHead     // Catch: all -> 0x001d
            int r4 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r4 == 0) goto L_0x0033
            r1.unlock()
            return
        L_0x0033:
            long r12 = r11.t()     // Catch: all -> 0x001d
            long r2 = r11.tail     // Catch: all -> 0x001d
            long r4 = r11.head     // Catch: all -> 0x001d
            long r12 = kotlin.ranges.RangesKt.coerceAtMost(r12, r2)     // Catch: all -> 0x001d
            int r6 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x0047
            r1.unlock()
            return
        L_0x0047:
            int r6 = r11.size     // Catch: all -> 0x001d
        L_0x0049:
            int r7 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r7 >= 0) goto L_0x00b2
            java.lang.Object[] r7 = r11.r0     // Catch: all -> 0x001d
            int r8 = r11.t0     // Catch: all -> 0x001d
            long r8 = (long) r8     // Catch: all -> 0x001d
            long r8 = r4 % r8
            int r9 = (int) r8     // Catch: all -> 0x001d
            r7[r9] = r0     // Catch: all -> 0x001d
            int r7 = r11.t0     // Catch: all -> 0x001d
            if (r6 < r7) goto L_0x005d
            r7 = 1
            goto L_0x005e
        L_0x005d:
            r7 = 0
        L_0x005e:
            r8 = 1
            long r4 = r4 + r8
            r11.head = r4     // Catch: all -> 0x001d
            int r6 = r6 + (-1)
            r11.size = r6     // Catch: all -> 0x001d
            if (r7 == 0) goto L_0x0049
        L_0x0069:
            kotlinx.coroutines.channels.f0 r7 = r11.q()     // Catch: all -> 0x001d
            if (r7 == 0) goto L_0x0049
            boolean r10 = r7 instanceof kotlinx.coroutines.channels.s     // Catch: all -> 0x001d
            if (r10 == 0) goto L_0x0074
            goto L_0x0049
        L_0x0074:
            if (r7 != 0) goto L_0x0079
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: all -> 0x001d
        L_0x0079:
            java.lang.Object r10 = r7.e(r0)     // Catch: all -> 0x001d
            if (r10 == 0) goto L_0x0069
            java.lang.Object[] r12 = r11.r0     // Catch: all -> 0x001d
            int r13 = r11.t0     // Catch: all -> 0x001d
            long r4 = (long) r13     // Catch: all -> 0x001d
            long r4 = r2 % r4
            int r13 = (int) r4     // Catch: all -> 0x001d
            if (r7 == 0) goto L_0x00aa
            java.lang.Object r4 = r7.r()     // Catch: all -> 0x001d
            r12[r13] = r4     // Catch: all -> 0x001d
            int r6 = r6 + 1
            r11.size = r6     // Catch: all -> 0x001d
            long r2 = r2 + r8
            r11.tail = r2     // Catch: all -> 0x001d
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: all -> 0x001d
            r1.unlock()
            if (r7 != 0) goto L_0x00a0
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L_0x00a0:
            r7.d(r10)
            r11.s()
            r12 = r0
            r13 = r12
            goto L_0x0001
        L_0x00aa:
            kotlin.TypeCastException r12 = new kotlin.TypeCastException     // Catch: all -> 0x001d
            java.lang.String r13 = "null cannot be cast to non-null type kotlinx.coroutines.channels.Send"
            r12.<init>(r13)     // Catch: all -> 0x001d
            throw r12     // Catch: all -> 0x001d
        L_0x00b2:
            r1.unlock()
            return
        L_0x00b6:
            r1.unlock()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.g.a(kotlinx.coroutines.channels.g$a, kotlinx.coroutines.channels.g$a):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final E a(long j) {
        return (E) this.r0[(int) (j % this.t0)];
    }

    @Override // kotlinx.coroutines.channels.c
    @NotNull
    protected String a() {
        return "(buffer:capacity=" + this.r0.length + ",size=" + this.size + ')';
    }
}
