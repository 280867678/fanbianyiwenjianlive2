package kotlinx.coroutines.sync;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Mutex.kt */
/* loaded from: classes2.dex */
public final class b {
    @JvmField
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Object f10264a;

    public b(@NotNull Object locked) {
        Intrinsics.checkParameterIsNotNull(locked, "locked");
        this.f10264a = locked;
    }

    @NotNull
    public String toString() {
        return "Empty[" + this.f10264a + ']';
    }
}
