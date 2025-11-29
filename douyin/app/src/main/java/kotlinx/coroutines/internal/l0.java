package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThreadContext.kt */
/* loaded from: classes2.dex */
public final class l0 {

    /* renamed from: a  reason: collision with root package name */
    private Object[] f10189a;

    /* renamed from: b  reason: collision with root package name */
    private int f10190b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final CoroutineContext f10191c;

    public l0(@NotNull CoroutineContext context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f10191c = context;
        this.f10189a = new Object[i];
    }

    @NotNull
    public final CoroutineContext a() {
        return this.f10191c;
    }

    public final void b() {
        this.f10190b = 0;
    }

    @Nullable
    public final Object c() {
        Object[] objArr = this.f10189a;
        int i = this.f10190b;
        this.f10190b = i + 1;
        return objArr[i];
    }

    public final void a(@Nullable Object obj) {
        Object[] objArr = this.f10189a;
        int i = this.f10190b;
        this.f10190b = i + 1;
        objArr[i] = obj;
    }
}
