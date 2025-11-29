package kotlinx.coroutines;

import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public abstract class j2<J extends d2> extends f0 implements i1, y1 {
    @JvmField
    @NotNull
    public final J r0;

    public j2(@NotNull J job) {
        Intrinsics.checkParameterIsNotNull(job, "job");
        this.r0 = job;
    }

    @Override // kotlinx.coroutines.i1
    public void b() {
        J j = this.r0;
        if (j != null) {
            ((k2) j).a((j2<?>) this);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.JobSupport");
    }

    @Override // kotlinx.coroutines.y1
    @Nullable
    public p2 c() {
        return null;
    }

    @Override // kotlinx.coroutines.y1
    public boolean isActive() {
        return true;
    }
}
