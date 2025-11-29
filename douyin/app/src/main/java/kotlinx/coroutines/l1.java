package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final class l1 implements y1 {
    private final boolean o0;

    public l1(boolean z) {
        this.o0 = z;
    }

    @Override // kotlinx.coroutines.y1
    @Nullable
    public p2 c() {
        return null;
    }

    @Override // kotlinx.coroutines.y1
    public boolean isActive() {
        return this.o0;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(isActive() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
