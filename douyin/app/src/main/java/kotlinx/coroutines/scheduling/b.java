package kotlinx.coroutines.scheduling;

import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.k0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Dispatcher.kt */
/* loaded from: classes2.dex */
public final class b extends c {
    @NotNull
    private static final k0 t0;
    public static final b u0;

    static {
        int coerceAtLeast;
        int a2;
        b bVar = new b();
        u0 = bVar;
        coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(64, c0.a());
        a2 = e0.a(g1.f10149a, coerceAtLeast, 0, 0, 12, (Object) null);
        t0 = bVar.h(a2);
    }

    private b() {
        super(0, 0, null, 7, null);
    }

    @Override // kotlinx.coroutines.scheduling.c, kotlinx.coroutines.s1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("DefaultDispatcher cannot be closed");
    }

    @NotNull
    public final k0 e0() {
        return t0;
    }

    @InternalCoroutinesApi
    @NotNull
    public final String f0() {
        return super.toString();
    }

    @Override // kotlinx.coroutines.scheduling.c, kotlinx.coroutines.k0
    @NotNull
    public String toString() {
        return k.f10245a;
    }
}
