package kotlinx.coroutines.internal;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LockFreeLinkedList.kt */
/* loaded from: classes2.dex */
public final class u {
    @JvmField
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final k f10202a;

    public u(@NotNull k ref) {
        Intrinsics.checkParameterIsNotNull(ref, "ref");
        this.f10202a = ref;
    }

    @NotNull
    public String toString() {
        return "Removed[" + this.f10202a + ']';
    }
}
