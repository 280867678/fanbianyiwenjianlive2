package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SegmentQueue.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b \u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ#\u0010\u0012\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00028\u00008D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00028\u00008D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, m3940d2 = {"Lkotlinx/coroutines/internal/SegmentQueue;", "Lkotlinx/coroutines/internal/Segment;", ExifInterface.f6152el, "", "<init>", "()V", "startFrom", "", "id", "getSegment", "(Lkotlinx/coroutines/internal/Segment;J)Lkotlinx/coroutines/internal/Segment;", "getSegmentAndMoveHead", "new", "", "moveHeadForward", "(Lkotlinx/coroutines/internal/Segment;)V", "moveTailForward", "prev", "newSegment", "(JLkotlinx/coroutines/internal/Segment;)Lkotlinx/coroutines/internal/Segment;", "getHead", "()Lkotlinx/coroutines/internal/Segment;", "head", "getTail", "tail", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.z  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class SegmentQueue<S extends Segment<S>> {

    /* renamed from: a */
    private static final AtomicReferenceFieldUpdater f36130a = AtomicReferenceFieldUpdater.newUpdater(SegmentQueue.class, Object.class, "_head");

    /* renamed from: b */
    private static final AtomicReferenceFieldUpdater f36131b = AtomicReferenceFieldUpdater.newUpdater(SegmentQueue.class, Object.class, "_tail");
    private volatile Object _head;
    private volatile Object _tail;

    @NotNull
    /* renamed from: a */
    public abstract S mo2006a(long j, @Nullable S s);

    public SegmentQueue() {
        Segment a = m2245a(this, 0L, null, 2, null);
        this._head = a;
        this._tail = a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public final S at_() {
        return (S) ((Segment) this._head);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: b */
    public final S m2244b() {
        return (S) ((Segment) this._tail);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ Segment m2245a(SegmentQueue zVar, long j, Segment yVar, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                yVar = null;
            }
            return zVar.mo2006a(j, (long) yVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newSegment");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public final S m2246a(@NotNull S startFrom, long j) {
        Intrinsics.checkParameterIsNotNull(startFrom, "startFrom");
        while (startFrom.m2248d() < j) {
            Object a = startFrom.m2253a();
            if (a == null) {
                startFrom = mo2006a(startFrom.m2248d() + 1, (long) startFrom);
                if (startFrom.m2251a(null, startFrom)) {
                    if (startFrom.mo1984b()) {
                        startFrom.m2249c();
                    }
                    m2243b(startFrom);
                } else {
                    startFrom = (S) startFrom.m2253a();
                    if (startFrom == null) {
                        Intrinsics.throwNpe();
                    }
                }
            } else {
                startFrom = (S) a;
            }
        }
        if (startFrom.m2248d() != j) {
            return null;
        }
        return startFrom;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: b */
    public final S m2242b(@NotNull S startFrom, long j) {
        Intrinsics.checkParameterIsNotNull(startFrom, "startFrom");
        if (startFrom.m2248d() == j) {
            return startFrom;
        }
        S a = m2246a((SegmentQueue<S>) startFrom, j);
        if (a == null) {
            return null;
        }
        m2247a(a);
        return a;
    }

    /* renamed from: a */
    private final void m2247a(S s) {
        Segment yVar;
        do {
            yVar = (Segment) this._head;
            if (yVar.m2248d() > s.m2248d()) {
                return;
            }
        } while (!f36130a.compareAndSet(this, yVar, s));
        s.prev = null;
    }

    /* renamed from: b */
    private final void m2243b(S s) {
        Segment yVar;
        do {
            yVar = (Segment) this._tail;
            if (yVar.m2248d() > s.m2248d()) {
                return;
            }
        } while (!f36131b.compareAndSet(this, yVar, s));
    }
}
