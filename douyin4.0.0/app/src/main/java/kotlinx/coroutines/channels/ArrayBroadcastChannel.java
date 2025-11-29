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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u00019B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0017J\u0018\u0010 \u001a\u00020#2\u000e\u0010!\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%H\u0016J\u0012\u0010&\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010'\u001a\u00020#H\u0002J\u0012\u0010(\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010)\u001a\u00020\u0015H\u0002J\u0015\u0010*\u001a\u00028\u00002\u0006\u0010+\u001a\u00020\u0015H\u0002¢\u0006\u0002\u0010,J\u0015\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010/J!\u00100\u001a\u00020\t2\u0006\u0010.\u001a\u00028\u00002\n\u00101\u001a\u0006\u0012\u0002\b\u000302H\u0014¢\u0006\u0002\u00103J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00028\u000005H\u0016J-\u00106\u001a\u00020#2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d2\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001dH\u0082\u0010R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00178TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u001b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001cj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d`\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, m3940d2 = {"Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", ExifInterface.f6153em, "Lkotlinx/coroutines/channels/AbstractSendChannel;", "Lkotlinx/coroutines/channels/BroadcastChannel;", "capacity", "", "(I)V", "buffer", "", "", "[Ljava/lang/Object;", "bufferDebugString", "", "getBufferDebugString", "()Ljava/lang/String;", "bufferLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "getCapacity", "()I", "head", "", "isBufferAlwaysFull", "", "()Z", "isBufferFull", "size", "subscribers", "", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", "Lkotlinx/coroutines/internal/SubscribersList;", "tail", "cancel", "cause", "", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelInternal", "checkSubOffers", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "computeMinHead", "elementAt", FirebaseAnalytics.C4375b.f24937Y, "(J)Ljava/lang/Object;", "offerInternal", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "openSubscription", "Lkotlinx/coroutines/channels/ReceiveChannel;", "updateHead", "addSub", "removeSub", "Subscriber", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ArrayBroadcastChannel<E> extends AbstractSendChannel<E> implements BroadcastChannel<E> {

    /* renamed from: a */
    private final ReentrantLock f35567a;

    /* renamed from: b */
    private final Object[] f35568b;

    /* renamed from: c */
    private final List<C7079a<E>> f35569c;

    /* renamed from: d */
    private final int f35570d;
    private volatile long head;
    private volatile int size;
    private volatile long tail;

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    /* renamed from: s */
    protected boolean mo3114s() {
        return false;
    }

    /* renamed from: b */
    public final int m3541b() {
        return this.f35570d;
    }

    public ArrayBroadcastChannel(int i) {
        this.f35570d = i;
        if (this.f35570d < 1 ? false : true) {
            this.f35567a = new ReentrantLock();
            this.f35568b = new Object[this.f35570d];
            this.f35569c = Concurrent.m2377a();
            return;
        }
        throw new IllegalArgumentException(("ArrayBroadcastChannel capacity must be at least 1, but " + this.f35570d + " was specified").toString());
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    /* renamed from: t */
    protected boolean mo3113t() {
        return this.size >= this.f35570d;
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    @NotNull
    public ReceiveChannel<E> aq_() {
        C7079a aVar = new C7079a(this);
        m3542a(this, aVar, null, 2, null);
        return aVar;
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel, kotlinx.coroutines.channels.SendChannel
    /* renamed from: b_ */
    public boolean mo3121b_(@Nullable Throwable th) {
        if (!super.mo3121b_(th)) {
            return false;
        }
        m3539c();
        return true;
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    /* renamed from: a */
    public void mo3003a(@Nullable CancellationException cancellationException) {
        mo2997b((Throwable) cancellationException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean mo2997b(Throwable th) {
        boolean b_ = mo3121b_(th);
        for (C7079a<E> aVar : this.f35569c) {
            aVar.mo3126a(th);
        }
        return b_;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: a */
    public Object mo3117a(E e) {
        ReentrantLock reentrantLock = this.f35567a;
        reentrantLock.lock();
        try {
            Closed<?> u = m3555u();
            if (u != null) {
                return u;
            }
            int i = this.size;
            if (i >= this.f35570d) {
                return C7070b.f35547e;
            }
            long j = this.tail;
            this.f35568b[(int) (j % this.f35570d)] = e;
            this.size = i + 1;
            this.tail = j + 1;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            m3539c();
            return C7070b.f35546d;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: a */
    public Object mo3116a(E e, @NotNull SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        ReentrantLock reentrantLock = this.f35567a;
        reentrantLock.lock();
        try {
            Closed<?> u = m3555u();
            if (u != null) {
                return u;
            }
            int i = this.size;
            if (i >= this.f35570d) {
                return C7070b.f35547e;
            }
            if (!select.mo2079a((Object) null)) {
                return Select.m2072b();
            }
            long j = this.tail;
            this.f35568b[(int) (j % this.f35570d)] = e;
            this.size = i + 1;
            this.tail = j + 1;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            m3539c();
            return C7070b.f35546d;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: c */
    private final void m3539c() {
        boolean z = false;
        boolean z2 = false;
        for (C7079a<E> aVar : this.f35569c) {
            if (aVar.m3537B()) {
                z = true;
            }
            z2 = true;
        }
        if (z || !z2) {
            m3542a(this, null, null, 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    static /* synthetic */ void m3542a(ArrayBroadcastChannel gVar, C7079a aVar, C7079a aVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = null;
        }
        if ((i & 2) != 0) {
            aVar2 = null;
        }
        gVar.m3545a(aVar, aVar2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b6, code lost:
        throw new kotlin.TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.Send");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m3545a(kotlinx.coroutines.channels.ArrayBroadcastChannel.C7079a<E> r12, kotlinx.coroutines.channels.ArrayBroadcastChannel.C7079a<E> r13) {
        /*
            r11 = this;
            r0 = 0
        L_0x0001:
            r1 = r0
            kotlinx.coroutines.channels.ag r1 = (kotlinx.coroutines.channels.Send) r1
            java.util.concurrent.locks.ReentrantLock r1 = r11.f35567a
            java.util.concurrent.locks.Lock r1 = (java.util.concurrent.locks.Lock) r1
            r1.lock()
            if (r12 == 0) goto L_0x0025
            long r2 = r11.tail     // Catch: all -> 0x0022
            r12.subHead = r2     // Catch: all -> 0x0022
            java.util.List<kotlinx.coroutines.channels.g$a<E>> r2 = r11.f35569c     // Catch: all -> 0x0022
            boolean r2 = r2.isEmpty()     // Catch: all -> 0x0022
            java.util.List<kotlinx.coroutines.channels.g$a<E>> r3 = r11.f35569c     // Catch: all -> 0x0022
            r3.add(r12)     // Catch: all -> 0x0022
            if (r2 != 0) goto L_0x0025
            r1.unlock()
            return
        L_0x0022:
            r12 = move-exception
            goto L_0x00bb
        L_0x0025:
            if (r13 == 0) goto L_0x0038
            java.util.List<kotlinx.coroutines.channels.g$a<E>> r12 = r11.f35569c     // Catch: all -> 0x0022
            r12.remove(r13)     // Catch: all -> 0x0022
            long r2 = r11.head     // Catch: all -> 0x0022
            long r12 = r13.subHead     // Catch: all -> 0x0022
            int r4 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r4 == 0) goto L_0x0038
            r1.unlock()
            return
        L_0x0038:
            long r12 = r11.m3538d()     // Catch: all -> 0x0022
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
            java.lang.Object[] r7 = r11.f35568b     // Catch: all -> 0x0022
            int r8 = r11.f35570d     // Catch: all -> 0x0022
            long r8 = (long) r8     // Catch: all -> 0x0022
            long r8 = r4 % r8
            int r9 = (int) r8     // Catch: all -> 0x0022
            r7[r9] = r0     // Catch: all -> 0x0022
            int r7 = r11.f35570d     // Catch: all -> 0x0022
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
            kotlinx.coroutines.channels.ag r7 = r11.m3553w()     // Catch: all -> 0x0022
            if (r7 == 0) goto L_0x004e
            boolean r10 = r7 instanceof kotlinx.coroutines.channels.Closed     // Catch: all -> 0x0022
            if (r10 == 0) goto L_0x0079
            goto L_0x004e
        L_0x0079:
            if (r7 != 0) goto L_0x007e
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: all -> 0x0022
        L_0x007e:
            java.lang.Object r10 = r7.mo3153a(r0)     // Catch: all -> 0x0022
            if (r10 == 0) goto L_0x006e
            java.lang.Object[] r12 = r11.f35568b     // Catch: all -> 0x0022
            int r13 = r11.f35570d     // Catch: all -> 0x0022
            long r4 = (long) r13     // Catch: all -> 0x0022
            long r4 = r2 % r4
            int r13 = (int) r4     // Catch: all -> 0x0022
            if (r7 == 0) goto L_0x00af
            java.lang.Object r4 = r7.ag_()     // Catch: all -> 0x0022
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
            r7.mo3150a_(r10)
            r11.m3539c()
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
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ArrayBroadcastChannel.m3545a(kotlinx.coroutines.channels.g$a, kotlinx.coroutines.channels.g$a):void");
    }

    /* renamed from: d */
    private final long m3538d() {
        long j = Long.MAX_VALUE;
        for (C7079a<E> aVar : this.f35569c) {
            j = RangesKt.coerceAtMost(j, aVar.subHead);
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final E m3547a(long j) {
        return (E) this.f35568b[(int) (j % this.f35570d)];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ArrayBroadcastChannel.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0010¢\u0006\u0002\b\u0015J\u0006\u0010\u0016\u001a\u00020\bJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\bH\u0002J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014J\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0014\u0010\n\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\tR\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, m3940d2 = {"Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", ExifInterface.f6153em, "Lkotlinx/coroutines/channels/AbstractChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "broadcastChannel", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", "(Lkotlinx/coroutines/channels/ArrayBroadcastChannel;)V", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "subHead", "", "subLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "cancelInternal", "cause", "", "cancelInternal$kotlinx_coroutines_core", "checkOffer", "clearBuffer", "", "needsToCheckOfferWithoutLock", "peekUnderLock", "", "pollInternal", "pollSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.g$a */
    /* loaded from: classes2.dex */
    public static final class C7079a<E> extends AbstractChannel<E> implements ReceiveChannel<E> {

        /* renamed from: h */
        private final ReentrantLock f35571h = new ReentrantLock();

        /* renamed from: i */
        private final ArrayBroadcastChannel<E> f35572i;
        @JvmPlatformAnnotations
        public volatile long subHead;

        @Override // kotlinx.coroutines.channels.AbstractChannel
        /* renamed from: a */
        protected boolean mo3118a() {
            return false;
        }

        public C7079a(@NotNull ArrayBroadcastChannel<E> broadcastChannel) {
            Intrinsics.checkParameterIsNotNull(broadcastChannel, "broadcastChannel");
            this.f35572i = broadcastChannel;
        }

        @Override // kotlinx.coroutines.channels.AbstractChannel
        /* renamed from: b */
        protected boolean mo3115b() {
            return this.subHead >= ((ArrayBroadcastChannel) this.f35572i).tail;
        }

        @Override // kotlinx.coroutines.channels.AbstractSendChannel
        /* renamed from: s */
        protected boolean mo3114s() {
            throw new IllegalStateException("Should not be used".toString());
        }

        @Override // kotlinx.coroutines.channels.AbstractSendChannel
        /* renamed from: t */
        protected boolean mo3113t() {
            throw new IllegalStateException("Should not be used".toString());
        }

        @Override // kotlinx.coroutines.channels.AbstractChannel
        /* renamed from: a */
        public boolean mo3126a(@Nullable Throwable th) {
            boolean b_ = mo3121b_(th);
            if (b_) {
                ArrayBroadcastChannel.m3542a(this.f35572i, null, this, 1, null);
            }
            m3536C();
            return b_;
        }

        /* renamed from: C */
        private final void m3536C() {
            ReentrantLock reentrantLock = this.f35571h;
            reentrantLock.lock();
            try {
                this.subHead = ((ArrayBroadcastChannel) this.f35572i).tail;
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        /* renamed from: B */
        public final boolean m3537B() {
            Closed tVar = null;
            boolean z = false;
            while (m3535D() && this.f35571h.tryLock()) {
                try {
                    E e = (E) m3534E();
                    if (e != C7070b.f35548f) {
                        if (e instanceof Closed) {
                            tVar = (Closed) e;
                        } else {
                            ReceiveOrClosed<E> n = mo3557n();
                            if (n != null && !(n instanceof Closed)) {
                                Object a = n.mo3152a(e, null);
                                if (a != null) {
                                    this.subHead++;
                                    z = true;
                                    this.f35571h.unlock();
                                    if (n == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    n.mo3148b(a);
                                }
                            }
                        }
                        break;
                    }
                } finally {
                    this.f35571h.unlock();
                }
            }
            if (tVar != null) {
                mo3121b_(tVar.f35612a);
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
        protected java.lang.Object mo3529c() {
            /*
                r8 = this;
                java.util.concurrent.locks.ReentrantLock r0 = r8.f35571h
                java.util.concurrent.locks.Lock r0 = (java.util.concurrent.locks.Lock) r0
                r0.lock()
                java.lang.Object r1 = r8.m3534E()     // Catch: all -> 0x0043
                boolean r2 = r1 instanceof kotlinx.coroutines.channels.Closed     // Catch: all -> 0x0043
                r3 = 1
                if (r2 == 0) goto L_0x0011
                goto L_0x0015
            L_0x0011:
                java.lang.Object r2 = kotlinx.coroutines.channels.C7070b.f35548f     // Catch: all -> 0x0043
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
                java.lang.Throwable r0 = r0.f35612a
                r8.mo3121b_(r0)
            L_0x0033:
                boolean r0 = r8.m3537B()
                if (r0 == 0) goto L_0x003a
                r2 = 1
            L_0x003a:
                if (r2 == 0) goto L_0x0042
                kotlinx.coroutines.channels.g<E> r0 = r8.f35572i
                r2 = 3
                kotlinx.coroutines.channels.ArrayBroadcastChannel.m3542a(r0, r4, r4, r2, r4)
            L_0x0042:
                return r1
            L_0x0043:
                r1 = move-exception
                r0.unlock()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ArrayBroadcastChannel.C7079a.mo3529c():java.lang.Object");
        }

        /* JADX WARN: Finally extract failed */
        @Override // kotlinx.coroutines.channels.AbstractChannel
        @Nullable
        /* renamed from: a */
        protected Object mo3530a(@NotNull SelectInstance<?> select) {
            Intrinsics.checkParameterIsNotNull(select, "select");
            ReentrantLock reentrantLock = this.f35571h;
            reentrantLock.lock();
            try {
                Object E = m3534E();
                boolean z = true;
                z = false;
                if (!(E instanceof Closed) && E != C7070b.f35548f) {
                    if (!select.mo2079a((Object) null)) {
                        E = Select.m2072b();
                    } else {
                        this.subHead++;
                        z = true;
                    }
                }
                reentrantLock.unlock();
                Closed tVar = (Closed) (!(E instanceof Closed) ? null : E);
                if (tVar != null) {
                    mo3121b_(tVar.f35612a);
                }
                if (!m3537B()) {
                }
                if (z) {
                    ArrayBroadcastChannel.m3542a(this.f35572i, null, null, 3, null);
                }
                return E;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        /* renamed from: D */
        private final boolean m3535D() {
            if (m3554v() != null) {
                return false;
            }
            return !mo3115b() || this.f35572i.m3554v() != null;
        }

        /* renamed from: E */
        private final Object m3534E() {
            long j = this.subHead;
            Closed<?> v = this.f35572i.m3554v();
            if (j >= ((ArrayBroadcastChannel) this.f35572i).tail) {
                if (v == null) {
                    v = m3554v();
                }
                return v != null ? v : C7070b.f35548f;
            }
            Object a = this.f35572i.m3547a(j);
            Closed<?> v2 = m3554v();
            return v2 != null ? v2 : a;
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: A */
    protected String mo3533A() {
        return "(buffer:capacity=" + this.f35568b.length + ",size=" + this.size + ')';
    }
}
