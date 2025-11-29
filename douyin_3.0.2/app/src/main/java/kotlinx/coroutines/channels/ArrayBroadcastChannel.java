package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.model.HttpHeaders;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.internal.Concurrent;
import kotlinx.coroutines.selects.Select;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ArrayBroadcastChannel.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u00019B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0017J\u0018\u0010 \u001a\u00020#2\u000e\u0010!\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%H\u0016J\u0012\u0010&\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010'\u001a\u00020#H\u0002J\u0012\u0010(\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010)\u001a\u00020\u0015H\u0002J\u0015\u0010*\u001a\u00028\u00002\u0006\u0010+\u001a\u00020\u0015H\u0002¢\u0006\u0002\u0010,J\u0015\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010/J!\u00100\u001a\u00020\t2\u0006\u0010.\u001a\u00028\u00002\n\u00101\u001a\u0006\u0012\u0002\b\u000302H\u0014¢\u0006\u0002\u00103J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00028\u000005H\u0016J-\u00106\u001a\u00020#2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d2\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001dH\u0082\u0010R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00178TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u001b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001cj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d`\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, m3936d2 = {"Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/AbstractSendChannel;", "Lkotlinx/coroutines/channels/BroadcastChannel;", "capacity", "", "(I)V", "buffer", "", "", "[Ljava/lang/Object;", "bufferDebugString", "", "getBufferDebugString", "()Ljava/lang/String;", "bufferLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "getCapacity", "()I", "head", "", "isBufferAlwaysFull", "", "()Z", "isBufferFull", "size", "subscribers", "", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", "Lkotlinx/coroutines/internal/SubscribersList;", "tail", "cancel", "cause", "", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelInternal", "checkSubOffers", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "computeMinHead", "elementAt", FirebaseAnalytics.C4012b.f22911Y, "(J)Ljava/lang/Object;", "offerInternal", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "openSubscription", "Lkotlinx/coroutines/channels/ReceiveChannel;", "updateHead", "addSub", "removeSub", "Subscriber", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ArrayBroadcastChannel<E> extends AbstractSendChannel<E> implements BroadcastChannel<E> {

    /* renamed from: a */
    private final ReentrantLock f32049a;

    /* renamed from: b */
    private final Object[] f32050b;

    /* renamed from: c */
    private final List<C6011a<E>> f32051c;

    /* renamed from: d */
    private final int f32052d;
    private volatile long head;
    private volatile int size;
    private volatile long tail;

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    /* renamed from: s */
    protected boolean mo3115s() {
        return false;
    }

    /* renamed from: b */
    public final int m3542b() {
        return this.f32052d;
    }

    public ArrayBroadcastChannel(int i) {
        this.f32052d = i;
        if (this.f32052d < 1 ? false : true) {
            this.f32049a = new ReentrantLock();
            this.f32050b = new Object[this.f32052d];
            this.f32051c = Concurrent.m2378a();
            return;
        }
        throw new IllegalArgumentException(("ArrayBroadcastChannel capacity must be at least 1, but " + this.f32052d + " was specified").toString());
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    /* renamed from: t */
    protected boolean mo3114t() {
        return this.size >= this.f32052d;
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    @NotNull
    public ReceiveChannel<E> ao_() {
        C6011a aVar = new C6011a(this);
        m3543a(this, aVar, null, 2, null);
        return aVar;
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel, kotlinx.coroutines.channels.SendChannel
    /* renamed from: b_ */
    public boolean mo3122b_(@Nullable Throwable th) {
        if (!super.mo3122b_(th)) {
            return false;
        }
        m3540c();
        return true;
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    /* renamed from: a */
    public void mo3004a(@Nullable CancellationException cancellationException) {
        mo2998b((Throwable) cancellationException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean mo2998b(Throwable th) {
        boolean b_ = mo3122b_(th);
        for (C6011a<E> aVar : this.f32051c) {
            aVar.mo3127a(th);
        }
        return b_;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: a */
    public Object mo3118a(E e) {
        ReentrantLock reentrantLock = this.f32049a;
        reentrantLock.lock();
        try {
            Closed<?> u = m3556u();
            if (u != null) {
                return u;
            }
            int i = this.size;
            if (i >= this.f32052d) {
                return C6002b.f32029e;
            }
            long j = this.tail;
            this.f32050b[(int) (j % this.f32052d)] = e;
            this.size = i + 1;
            this.tail = j + 1;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            m3540c();
            return C6002b.f32028d;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: a */
    public Object mo3117a(E e, @NotNull SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        ReentrantLock reentrantLock = this.f32049a;
        reentrantLock.lock();
        try {
            Closed<?> u = m3556u();
            if (u != null) {
                return u;
            }
            int i = this.size;
            if (i >= this.f32052d) {
                return C6002b.f32029e;
            }
            if (!select.mo2080a((Object) null)) {
                return Select.m2073b();
            }
            long j = this.tail;
            this.f32050b[(int) (j % this.f32052d)] = e;
            this.size = i + 1;
            this.tail = j + 1;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            m3540c();
            return C6002b.f32028d;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: c */
    private final void m3540c() {
        boolean z = false;
        boolean z2 = false;
        for (C6011a<E> aVar : this.f32051c) {
            if (aVar.m3538B()) {
                z = true;
            }
            z2 = true;
        }
        if (z || !z2) {
            m3543a(this, null, null, 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    static /* synthetic */ void m3543a(ArrayBroadcastChannel gVar, C6011a aVar, C6011a aVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = null;
        }
        if ((i & 2) != 0) {
            aVar2 = null;
        }
        gVar.m3546a(aVar, aVar2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b6, code lost:
        throw new kotlin.TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.Send");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m3546a(kotlinx.coroutines.channels.ArrayBroadcastChannel.C6011a<E> r12, kotlinx.coroutines.channels.ArrayBroadcastChannel.C6011a<E> r13) {
        /*
            r11 = this;
            r0 = 0
        L_0x0001:
            r1 = r0
            kotlinx.coroutines.channels.ag r1 = (kotlinx.coroutines.channels.Send) r1
            java.util.concurrent.locks.ReentrantLock r1 = r11.f32049a
            java.util.concurrent.locks.Lock r1 = (java.util.concurrent.locks.Lock) r1
            r1.lock()
            if (r12 == 0) goto L_0x0025
            long r2 = r11.tail     // Catch: all -> 0x0022
            r12.subHead = r2     // Catch: all -> 0x0022
            java.util.List<kotlinx.coroutines.channels.g$a<E>> r2 = r11.f32051c     // Catch: all -> 0x0022
            boolean r2 = r2.isEmpty()     // Catch: all -> 0x0022
            java.util.List<kotlinx.coroutines.channels.g$a<E>> r3 = r11.f32051c     // Catch: all -> 0x0022
            r3.add(r12)     // Catch: all -> 0x0022
            if (r2 != 0) goto L_0x0025
            r1.unlock()
            return
        L_0x0022:
            r12 = move-exception
            goto L_0x00bb
        L_0x0025:
            if (r13 == 0) goto L_0x0038
            java.util.List<kotlinx.coroutines.channels.g$a<E>> r12 = r11.f32051c     // Catch: all -> 0x0022
            r12.remove(r13)     // Catch: all -> 0x0022
            long r2 = r11.head     // Catch: all -> 0x0022
            long r12 = r13.subHead     // Catch: all -> 0x0022
            int r4 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r4 == 0) goto L_0x0038
            r1.unlock()
            return
        L_0x0038:
            long r12 = r11.m3539d()     // Catch: all -> 0x0022
            long r2 = r11.tail     // Catch: all -> 0x0022
            long r4 = r11.head     // Catch: all -> 0x0022
            long r12 = kotlin.ranges.RangesKt.coerceAtMost(r12, r2)     // Catch: all -> 0x0022
            int r6 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x004c
            r1.unlock()
            return
        L_0x004c:
            int r6 = r11.size     // Catch: all -> 0x0022
        L_0x004e:
            int r7 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r7 >= 0) goto L_0x00b7
            java.lang.Object[] r7 = r11.f32050b     // Catch: all -> 0x0022
            int r8 = r11.f32052d     // Catch: all -> 0x0022
            long r8 = (long) r8     // Catch: all -> 0x0022
            long r8 = r4 % r8
            int r9 = (int) r8     // Catch: all -> 0x0022
            r7[r9] = r0     // Catch: all -> 0x0022
            int r7 = r11.f32052d     // Catch: all -> 0x0022
            if (r6 < r7) goto L_0x0062
            r7 = 1
            goto L_0x0063
        L_0x0062:
            r7 = 0
        L_0x0063:
            r8 = 1
            long r4 = r4 + r8
            r11.head = r4     // Catch: all -> 0x0022
            int r6 = r6 + (-1)
            r11.size = r6     // Catch: all -> 0x0022
            if (r7 == 0) goto L_0x004e
        L_0x006e:
            kotlinx.coroutines.channels.ag r7 = r11.m3554w()     // Catch: all -> 0x0022
            if (r7 == 0) goto L_0x004e
            boolean r10 = r7 instanceof kotlinx.coroutines.channels.Closed     // Catch: all -> 0x0022
            if (r10 == 0) goto L_0x0079
            goto L_0x004e
        L_0x0079:
            if (r7 != 0) goto L_0x007e
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: all -> 0x0022
        L_0x007e:
            java.lang.Object r10 = r7.mo3154a(r0)     // Catch: all -> 0x0022
            if (r10 == 0) goto L_0x006e
            java.lang.Object[] r12 = r11.f32050b     // Catch: all -> 0x0022
            int r13 = r11.f32052d     // Catch: all -> 0x0022
            long r4 = (long) r13     // Catch: all -> 0x0022
            long r4 = r2 % r4
            int r13 = (int) r4     // Catch: all -> 0x0022
            if (r7 == 0) goto L_0x00af
            java.lang.Object r4 = r7.ae_()     // Catch: all -> 0x0022
            r12[r13] = r4     // Catch: all -> 0x0022
            int r6 = r6 + 1
            r11.size = r6     // Catch: all -> 0x0022
            long r2 = r2 + r8
            r11.tail = r2     // Catch: all -> 0x0022
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0022
            r1.unlock()
            if (r7 != 0) goto L_0x00a5
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L_0x00a5:
            r7.mo3151a_(r10)
            r11.m3540c()
            r12 = r0
            r13 = r12
            goto L_0x0001
        L_0x00af:
            kotlin.TypeCastException r12 = new kotlin.TypeCastException     // Catch: all -> 0x0022
            java.lang.String r13 = "null cannot be cast to non-null type kotlinx.coroutines.channels.Send"
            r12.<init>(r13)     // Catch: all -> 0x0022
            throw r12     // Catch: all -> 0x0022
        L_0x00b7:
            r1.unlock()
            return
        L_0x00bb:
            r1.unlock()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ArrayBroadcastChannel.m3546a(kotlinx.coroutines.channels.g$a, kotlinx.coroutines.channels.g$a):void");
    }

    /* renamed from: d */
    private final long m3539d() {
        long j = Long.MAX_VALUE;
        for (C6011a<E> aVar : this.f32051c) {
            j = RangesKt.coerceAtMost(j, aVar.subHead);
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final E m3548a(long j) {
        return (E) this.f32050b[(int) (j % this.f32052d)];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ArrayBroadcastChannel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0010¢\u0006\u0002\b\u0015J\u0006\u0010\u0016\u001a\u00020\bJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\bH\u0002J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014J\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0014\u0010\n\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\tR\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, m3936d2 = {"Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/AbstractChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "broadcastChannel", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", "(Lkotlinx/coroutines/channels/ArrayBroadcastChannel;)V", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "subHead", "", "subLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "cancelInternal", "cause", "", "cancelInternal$kotlinx_coroutines_core", "checkOffer", "clearBuffer", "", "needsToCheckOfferWithoutLock", "peekUnderLock", "", "pollInternal", "pollSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.g$a */
    /* loaded from: classes2.dex */
    public static final class C6011a<E> extends AbstractChannel<E> implements ReceiveChannel<E> {

        /* renamed from: h */
        private final ReentrantLock f32053h = new ReentrantLock();

        /* renamed from: i */
        private final ArrayBroadcastChannel<E> f32054i;
        @JvmPlatformAnnotations
        public volatile long subHead;

        @Override // kotlinx.coroutines.channels.AbstractChannel
        /* renamed from: a */
        protected boolean mo3119a() {
            return false;
        }

        public C6011a(@NotNull ArrayBroadcastChannel<E> broadcastChannel) {
            Intrinsics.checkParameterIsNotNull(broadcastChannel, "broadcastChannel");
            this.f32054i = broadcastChannel;
        }

        @Override // kotlinx.coroutines.channels.AbstractChannel
        /* renamed from: b */
        protected boolean mo3116b() {
            return this.subHead >= ((ArrayBroadcastChannel) this.f32054i).tail;
        }

        @Override // kotlinx.coroutines.channels.AbstractSendChannel
        /* renamed from: s */
        protected boolean mo3115s() {
            throw new IllegalStateException("Should not be used".toString());
        }

        @Override // kotlinx.coroutines.channels.AbstractSendChannel
        /* renamed from: t */
        protected boolean mo3114t() {
            throw new IllegalStateException("Should not be used".toString());
        }

        @Override // kotlinx.coroutines.channels.AbstractChannel
        /* renamed from: a */
        public boolean mo3127a(@Nullable Throwable th) {
            boolean b_ = mo3122b_(th);
            if (b_) {
                ArrayBroadcastChannel.m3543a(this.f32054i, null, this, 1, null);
            }
            m3537C();
            return b_;
        }

        /* renamed from: C */
        private final void m3537C() {
            ReentrantLock reentrantLock = this.f32053h;
            reentrantLock.lock();
            try {
                this.subHead = ((ArrayBroadcastChannel) this.f32054i).tail;
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        /* renamed from: B */
        public final boolean m3538B() {
            Closed tVar = null;
            boolean z = false;
            while (m3536D() && this.f32053h.tryLock()) {
                try {
                    E e = (E) m3535E();
                    if (e != C6002b.f32030f) {
                        if (e instanceof Closed) {
                            tVar = (Closed) e;
                        } else {
                            ReceiveOrClosed<E> n = mo3558n();
                            if (n != null && !(n instanceof Closed)) {
                                Object a = n.mo3153a(e, null);
                                if (a != null) {
                                    this.subHead++;
                                    z = true;
                                    this.f32053h.unlock();
                                    if (n == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    n.mo3149b(a);
                                }
                            }
                        }
                        break;
                    }
                } finally {
                    this.f32053h.unlock();
                }
            }
            if (tVar != null) {
                mo3122b_(tVar.f32094a);
            }
            return z;
        }

        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
        @Override // kotlinx.coroutines.channels.AbstractChannel
        @org.jetbrains.annotations.Nullable
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        protected java.lang.Object mo3530c() {
            /*
                r8 = this;
                java.util.concurrent.locks.ReentrantLock r0 = r8.f32053h
                java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
                r0.lock()
                java.lang.Object r1 = r8.m3535E()     // Catch: all -> 0x0043
                boolean r2 = r1 instanceof kotlinx.coroutines.channels.Closed     // Catch: all -> 0x0043
                r3 = 1
                if (r2 == 0) goto L_0x0011
                goto L_0x0015
            L_0x0011:
                java.lang.Object r2 = kotlinx.coroutines.channels.C6002b.f32030f     // Catch: all -> 0x0043
                if (r1 != r2) goto L_0x0017
            L_0x0015:
                r2 = 0
                goto L_0x001f
            L_0x0017:
                long r4 = r8.subHead     // Catch: all -> 0x0043
                r6 = 1
                long r4 = r4 + r6
                r8.subHead = r4     // Catch: all -> 0x0043
                r2 = 1
            L_0x001f:
                r0.unlock()
                boolean r0 = r1 instanceof kotlinx.coroutines.channels.Closed
                r4 = 0
                if (r0 != 0) goto L_0x0029
                r0 = r4
                goto L_0x002a
            L_0x0029:
                r0 = r1
            L_0x002a:
                kotlinx.coroutines.channels.t r0 = (kotlinx.coroutines.channels.Closed) r0
                if (r0 == 0) goto L_0x0033
                java.lang.Throwable r0 = r0.f32094a
                r8.mo3122b_(r0)
            L_0x0033:
                boolean r0 = r8.m3538B()
                if (r0 == 0) goto L_0x003a
                r2 = 1
            L_0x003a:
                if (r2 == 0) goto L_0x0042
                kotlinx.coroutines.channels.g<E> r0 = r8.f32054i
                r2 = 3
                kotlinx.coroutines.channels.ArrayBroadcastChannel.m3543a(r0, r4, r4, r2, r4)
            L_0x0042:
                return r1
            L_0x0043:
                r1 = move-exception
                r0.unlock()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ArrayBroadcastChannel.C6011a.mo3530c():java.lang.Object");
        }

        /* JADX WARN: Finally extract failed */
        @Override // kotlinx.coroutines.channels.AbstractChannel
        @Nullable
        /* renamed from: a */
        protected Object mo3531a(@NotNull SelectInstance<?> select) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            ReentrantLock reentrantLock = this.f32053h;
            reentrantLock.lock();
            try {
                Object E = m3535E();
                boolean z = true;
                z = false;
                if (!(E instanceof Closed) && E != C6002b.f32030f) {
                    if (!select.mo2080a((Object) null)) {
                        E = Select.m2073b();
                    } else {
                        this.subHead++;
                        z = true;
                    }
                }
                reentrantLock.unlock();
                Closed tVar = (Closed) (!(E instanceof Closed) ? null : E);
                if (tVar != null) {
                    mo3122b_(tVar.f32094a);
                }
                if (!m3538B()) {
                }
                if (z) {
                    ArrayBroadcastChannel.m3543a(this.f32054i, null, null, 3, null);
                }
                return E;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        /* renamed from: D */
        private final boolean m3536D() {
            if (m3555v() != null) {
                return false;
            }
            return !mo3116b() || this.f32054i.m3555v() != null;
        }

        /* renamed from: E */
        private final Object m3535E() {
            long j = this.subHead;
            Closed<?> v = this.f32054i.m3555v();
            if (j >= ((ArrayBroadcastChannel) this.f32054i).tail) {
                if (v == null) {
                    v = m3555v();
                }
                return v != null ? v : C6002b.f32030f;
            }
            Object a = this.f32054i.m3548a(j);
            Closed<?> v2 = m3555v();
            return v2 != null ? v2 : a;
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: A */
    protected String mo3534A() {
        return "(buffer:capacity=" + this.f32050b.length + ",size=" + this.size + ')';
    }
}
