package kotlinx.coroutines.internal;

import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.Nullable;

/* compiled from: ThreadSafeHeap.kt */
@InternalCoroutinesApi
/* loaded from: classes2.dex */
public interface k0 {
    @Nullable
    j0<?> a();

    void a(int i);

    void a(@Nullable j0<?> j0Var);

    int getIndex();
}
