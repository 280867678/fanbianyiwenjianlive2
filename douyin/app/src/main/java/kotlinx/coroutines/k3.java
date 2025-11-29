package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: EventLoop.common.kt */
/* loaded from: classes2.dex */
public final class k3 {

    /* renamed from: b  reason: collision with root package name */
    public static final k3 f10217b = new k3();

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<m1> f10216a = new ThreadLocal<>();

    private k3() {
    }

    @Nullable
    public final m1 a() {
        return f10216a.get();
    }

    @NotNull
    public final m1 b() {
        m1 m1Var = f10216a.get();
        if (m1Var != null) {
            return m1Var;
        }
        m1 a2 = p1.a();
        f10216a.set(a2);
        return a2;
    }

    public final void c() {
        f10216a.set(null);
    }

    public final void a(@NotNull m1 eventLoop) {
        Intrinsics.checkParameterIsNotNull(eventLoop, "eventLoop");
        f10216a.set(eventLoop);
    }
}
