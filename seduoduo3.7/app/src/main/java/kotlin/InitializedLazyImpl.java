package kotlin;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* compiled from: Lazy.kt */
/* loaded from: classes.dex */
public final class InitializedLazyImpl<T> implements Lazy<T>, Serializable {

    /* renamed from: a */
    public final T f40171a;

    @Override // kotlin.Lazy
    public T getValue() {
        return this.f40171a;
    }

    @NotNull
    public String toString() {
        return String.valueOf(getValue());
    }
}
