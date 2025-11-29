package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.jetbrains.annotations.NotNull;

/* compiled from: Dispatchers.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m3936d2 = {"Lkotlinx/coroutines/Dispatchers;", "", "()V", "Default", "Lkotlinx/coroutines/CoroutineDispatcher;", "Default$annotations", "getDefault", "()Lkotlinx/coroutines/CoroutineDispatcher;", "IO", "IO$annotations", "getIO", "Main", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "Main$annotations", "getMain", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "Unconfined", "Unconfined$annotations", "getUnconfined", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.bf  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class Dispatchers {

    /* renamed from: a */
    public static final Dispatchers f31948a = new Dispatchers();
    @NotNull

    /* renamed from: b */
    private static final CoroutineDispatcher f31949b = CoroutineContext.m3880b();
    @NotNull

    /* renamed from: c */
    private static final CoroutineDispatcher f31950c = Unconfined.f32163a;
    @NotNull

    /* renamed from: d */
    private static final CoroutineDispatcher f31951d = DefaultScheduler.f32667a.m2126b();

    @JvmStatic
    /* renamed from: a */
    public static /* synthetic */ void m3753a() {
    }

    @JvmStatic
    /* renamed from: c */
    public static /* synthetic */ void m3751c() {
    }

    @JvmStatic
    /* renamed from: e */
    public static /* synthetic */ void m3749e() {
    }

    @JvmStatic
    /* renamed from: g */
    public static /* synthetic */ void m3747g() {
    }

    private Dispatchers() {
    }

    @NotNull
    /* renamed from: b */
    public static final CoroutineDispatcher m3752b() {
        return f31949b;
    }

    @NotNull
    /* renamed from: d */
    public static final MainCoroutineDispatcher m3750d() {
        return MainDispatcherLoader.f32600a;
    }

    @NotNull
    /* renamed from: f */
    public static final CoroutineDispatcher m3748f() {
        return f31950c;
    }

    @NotNull
    /* renamed from: h */
    public static final CoroutineDispatcher m3746h() {
        return f31951d;
    }
}
