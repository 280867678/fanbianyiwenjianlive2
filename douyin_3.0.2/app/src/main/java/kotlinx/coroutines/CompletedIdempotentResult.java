package kotlinx.coroutines;

import com.alipay.sdk.util.C1496j;
import kotlin.Metadata;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CancellableContinuationImpl.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m3936d2 = {"Lkotlinx/coroutines/CompletedIdempotentResult;", "", "idempotentResume", C1496j.f10018c, "token", "Lkotlinx/coroutines/NotCompleted;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlinx/coroutines/NotCompleted;)V", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.ad  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
final class CompletedIdempotentResult {
    @JvmPlatformAnnotations
    @Nullable

    /* renamed from: a */
    public final Object f31874a;
    @JvmPlatformAnnotations
    @Nullable

    /* renamed from: b */
    public final Object f31875b;
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: c */
    public final NotCompleted f31876c;

    public CompletedIdempotentResult(@Nullable Object obj, @Nullable Object obj2, @NotNull NotCompleted token) {
        Intrinsics.checkParameterIsNotNull(token, "token");
        this.f31874a = obj;
        this.f31875b = obj2;
        this.f31876c = token;
    }

    @NotNull
    public String toString() {
        return "CompletedIdempotentResult[" + this.f31875b + ']';
    }
}
