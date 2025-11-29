package kotlinx.coroutines.internal;

import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LockFreeLinkedList.kt */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public static final int f10171a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f10172b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f10173c = 2;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Object f10174d = new a0("CONDITION_FALSE");
    @NotNull
    private static final Object e = new a0("ALREADY_REMOVED");
    @NotNull
    private static final Object f = new a0("LIST_EMPTY");
    private static final Object g = new a0("REMOVE_PREPARED");

    @PublishedApi
    @NotNull
    public static final k a(@NotNull Object unwrap) {
        k kVar;
        Intrinsics.checkParameterIsNotNull(unwrap, "$this$unwrap");
        u uVar = (u) (!(unwrap instanceof u) ? null : unwrap);
        return (uVar == null || (kVar = uVar.f10202a) == null) ? (k) unwrap : kVar;
    }

    @PublishedApi
    public static /* synthetic */ void a() {
    }

    @PublishedApi
    public static /* synthetic */ void b() {
    }

    @PublishedApi
    public static /* synthetic */ void c() {
    }

    @PublishedApi
    public static /* synthetic */ void d() {
    }

    @PublishedApi
    public static /* synthetic */ void e() {
    }

    @PublishedApi
    public static /* synthetic */ void f() {
    }

    public static final /* synthetic */ Object g() {
        return g;
    }

    @NotNull
    public static final Object h() {
        return e;
    }

    @NotNull
    public static final Object i() {
        return f10174d;
    }

    @NotNull
    public static final Object j() {
        return f;
    }
}
