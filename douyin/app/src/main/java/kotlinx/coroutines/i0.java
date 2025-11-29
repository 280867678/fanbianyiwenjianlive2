package kotlinx.coroutines;

import java.lang.Throwable;
import kotlinx.coroutines.i0;
import org.jetbrains.annotations.Nullable;

/* compiled from: Debug.kt */
@ExperimentalCoroutinesApi
/* loaded from: classes2.dex */
public interface i0<T extends Throwable & i0<T>> {
    @Nullable
    T createCopy();
}
