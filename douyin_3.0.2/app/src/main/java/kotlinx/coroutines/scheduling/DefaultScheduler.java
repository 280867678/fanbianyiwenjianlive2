package kotlinx.coroutines.scheduling;

import com.lzy.okgo.model.HttpHeaders;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.C5968bg;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.C6332ad;
import kotlinx.coroutines.internal.C6333af;
import org.jetbrains.annotations.NotNull;

/* compiled from: Dispatcher.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, m3936d2 = {"Lkotlinx/coroutines/scheduling/DefaultScheduler;", "Lkotlinx/coroutines/scheduling/ExperimentalCoroutineDispatcher;", "()V", "IO", "Lkotlinx/coroutines/CoroutineDispatcher;", "getIO", "()Lkotlinx/coroutines/CoroutineDispatcher;", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "", "toDebugString", "", "toString", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.scheduling.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DefaultScheduler extends ExperimentalCoroutineDispatcher {

    /* renamed from: a */
    public static final DefaultScheduler f32667a;
    @NotNull

    /* renamed from: b */
    private static final CoroutineDispatcher f32668b;

    @Override // kotlinx.coroutines.scheduling.ExperimentalCoroutineDispatcher, kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        return C6358k.f32685a;
    }

    static {
        int a;
        DefaultScheduler bVar = new DefaultScheduler();
        f32667a = bVar;
        a = C6333af.m2425a(C5968bg.f31952a, RangesKt.coerceAtLeast(64, C6332ad.m2435a()), 0, 0, 12, (Object) null);
        f32668b = bVar.m2124a(a);
    }

    private DefaultScheduler() {
        super(0, 0, null, 7, null);
    }

    @NotNull
    /* renamed from: b */
    public final CoroutineDispatcher m2126b() {
        return f32668b;
    }

    @Override // kotlinx.coroutines.scheduling.ExperimentalCoroutineDispatcher, kotlinx.coroutines.ExecutorCoroutineDispatcher, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("DefaultDispatcher cannot be closed");
    }

    @InternalCoroutinesApi
    @NotNull
    /* renamed from: c */
    public final String m2125c() {
        return super.toString();
    }
}
