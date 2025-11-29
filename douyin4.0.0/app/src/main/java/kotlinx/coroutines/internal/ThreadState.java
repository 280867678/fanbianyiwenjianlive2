package kotlinx.coroutines.internal;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThreadContext.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001J\u0006\u0010\u0010\u001a\u00020\u000eJ\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m3940d2 = {"Lkotlinx/coroutines/internal/ThreadState;", "", "context", "Lkotlin/coroutines/CoroutineContext;", "n", "", "(Lkotlin/coroutines/CoroutineContext;I)V", "a", "", "[Ljava/lang/Object;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "i", "append", "", "value", TtmlNode.f19458L, "take", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.am  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ThreadState {

    /* renamed from: a */
    private Object[] f36056a;

    /* renamed from: b */
    private int f36057b;
    @NotNull

    /* renamed from: c */
    private final CoroutineContext f36058c;

    public ThreadState(@NotNull CoroutineContext context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f36058c = context;
        this.f36056a = new Object[i];
    }

    @NotNull
    /* renamed from: c */
    public final CoroutineContext m2383c() {
        return this.f36058c;
    }

    /* renamed from: a */
    public final void m2385a(@Nullable Object obj) {
        Object[] objArr = this.f36056a;
        int i = this.f36057b;
        this.f36057b = i + 1;
        objArr[i] = obj;
    }

    @Nullable
    /* renamed from: a */
    public final Object m2386a() {
        Object[] objArr = this.f36056a;
        int i = this.f36057b;
        this.f36057b = i + 1;
        return objArr[i];
    }

    /* renamed from: b */
    public final void m2384b() {
        this.f36057b = 0;
    }
}
