package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Mutex.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u0010\u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m3936d2 = {"Lkotlinx/coroutines/sync/Empty;", "", "locked", "(Ljava/lang/Object;)V", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.sync.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class Empty {
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: a */
    public final Object f32717a;

    public Empty(@NotNull Object locked) {
        Intrinsics.checkParameterIsNotNull(locked, "locked");
        this.f32717a = locked;
    }

    @NotNull
    public String toString() {
        return "Empty[" + this.f32717a + ']';
    }
}
