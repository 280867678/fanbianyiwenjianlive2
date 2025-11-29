package kotlinx.coroutines.v3;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.j0;
import kotlinx.coroutines.internal.k0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TestCoroutineContext.kt */
/* loaded from: classes2.dex */
public final class c implements Comparable<c>, Runnable, k0 {
    @Nullable
    private j0<?> o0;
    private int p0;
    private final Runnable q0;
    private final long r0;
    @JvmField
    public final long s0;

    public c(@NotNull Runnable run, long j, long j2) {
        Intrinsics.checkParameterIsNotNull(run, "run");
        this.q0 = run;
        this.r0 = j;
        this.s0 = j2;
    }

    @Override // kotlinx.coroutines.internal.k0
    @Nullable
    public j0<?> a() {
        return this.o0;
    }

    @Override // kotlinx.coroutines.internal.k0
    public int getIndex() {
        return this.p0;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.q0.run();
    }

    @NotNull
    public String toString() {
        return "TimedRunnable(time=" + this.s0 + ", run=" + this.q0 + ')';
    }

    public /* synthetic */ c(Runnable runnable, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(runnable, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? 0L : j2);
    }

    @Override // kotlinx.coroutines.internal.k0
    public void a(@Nullable j0<?> j0Var) {
        this.o0 = j0Var;
    }

    @Override // kotlinx.coroutines.internal.k0
    public void a(int i) {
        this.p0 = i;
    }

    /* renamed from: a */
    public int compareTo(@NotNull c other) {
        Intrinsics.checkParameterIsNotNull(other, "other");
        long j = this.s0;
        long j2 = other.s0;
        if (j == j2) {
            j = this.r0;
            j2 = other.r0;
        }
        return (j > j2 ? 1 : (j == j2 ? 0 : -1));
    }
}
