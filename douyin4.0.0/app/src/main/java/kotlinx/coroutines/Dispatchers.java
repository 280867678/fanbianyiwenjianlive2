package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.jetbrains.annotations.NotNull;

/* compiled from: Dispatchers.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m3940d2 = {"Lkotlinx/coroutines/Dispatchers;", "", "()V", "Default", "Lkotlinx/coroutines/CoroutineDispatcher;", "Default$annotations", "getDefault", "()Lkotlinx/coroutines/CoroutineDispatcher;", "IO", "IO$annotations", "getIO", "Main", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "Main$annotations", "getMain", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "Unconfined", "Unconfined$annotations", "getUnconfined", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.bf  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class Dispatchers {

    /* renamed from: a */
    public static final Dispatchers f35466a = new Dispatchers();
    @NotNull

    /* renamed from: b */
    private static final CoroutineDispatcher f35467b = CoroutineContext.m3878b();
    @NotNull

    /* renamed from: c */
    private static final CoroutineDispatcher f35468c = Unconfined.f35681a;
    @NotNull

    /* renamed from: d */
    private static final CoroutineDispatcher f35469d = DefaultScheduler.f36185a.m2125b();

    @JvmStatic
    /* renamed from: a */
    public static /* synthetic */ void m3751a() {
    }

    @JvmStatic
    /* renamed from: c */
    public static /* synthetic */ void m3749c() {
    }

    @JvmStatic
    /* renamed from: e */
    public static /* synthetic */ void m3747e() {
    }

    @JvmStatic
    /* renamed from: g */
    public static /* synthetic */ void m3745g() {
    }

    private Dispatchers() {
    }

    @NotNull
    /* renamed from: b */
    public static final CoroutineDispatcher m3750b() {
        return f35467b;
    }

    @NotNull
    /* renamed from: d */
    public static final MainCoroutineDispatcher m3748d() {
        return MainDispatcherLoader.f36118a;
    }

    @NotNull
    /* renamed from: f */
    public static final CoroutineDispatcher m3746f() {
        return f35468c;
    }

    @NotNull
    /* renamed from: h */
    public static final CoroutineDispatcher m3744h() {
        return f35469d;
    }
}
