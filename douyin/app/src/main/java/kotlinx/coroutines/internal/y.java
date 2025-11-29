package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SegmentQueue.kt */
/* loaded from: classes2.dex */
public abstract class y<S extends x<S>> {

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f10206a = AtomicReferenceFieldUpdater.newUpdater(y.class, Object.class, "_head");

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f10207b = AtomicReferenceFieldUpdater.newUpdater(y.class, Object.class, "_tail");
    private volatile Object _head;
    private volatile Object _tail;

    public y() {
        x a2 = a(this, 0L, null, 2, null);
        this._head = a2;
        this._tail = a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ x a(y yVar, long j, x xVar, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                xVar = null;
            }
            return yVar.a(j, (long) xVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newSegment");
    }

    @NotNull
    public abstract S a(long j, @Nullable S s);

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public final S b(@NotNull S startFrom, long j) {
        Intrinsics.checkParameterIsNotNull(startFrom, "startFrom");
        if (startFrom.a() == j) {
            return startFrom;
        }
        S a2 = a((y<S>) startFrom, j);
        if (a2 == null) {
            return null;
        }
        a(a2);
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public final S c() {
        return (S) ((x) this._head);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public final S d() {
        return (S) ((x) this._tail);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final S a(@NotNull S startFrom, long j) {
        Intrinsics.checkParameterIsNotNull(startFrom, "startFrom");
        Object obj = startFrom;
        while (((x) obj).a() < j) {
            Object b2 = ((x) obj).b();
            if (b2 == null) {
                b2 = (S) a(((x) obj).a() + 1, (long) ((x) obj));
                if (((x) obj).a(null, b2)) {
                    if (((x) obj).c()) {
                        ((x) obj).d();
                    }
                    b(b2);
                } else {
                    b2 = (S) ((x) obj).b();
                    if (b2 == null) {
                        Intrinsics.throwNpe();
                    }
                }
            }
            obj = b2;
        }
        if (((x) obj).a() != j) {
            return null;
        }
        return (S) obj;
    }

    private final void b(S s) {
        x xVar;
        do {
            xVar = (x) this._tail;
            if (xVar.a() > s.a()) {
                return;
            }
        } while (!f10207b.compareAndSet(this, xVar, s));
    }

    private final void a(S s) {
        x xVar;
        do {
            xVar = (x) this._head;
            if (xVar.a() > s.a()) {
                return;
            }
        } while (!f10206a.compareAndSet(this, xVar, s));
        s.prev = null;
    }
}
