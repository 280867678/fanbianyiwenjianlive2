package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class GeneratorSequence<T> implements Sequence<T> {

    /* renamed from: a */
    public final Functions<T> f40735a;

    /* renamed from: b */
    public final Function1<T, T> f40736b;

    /* JADX WARN: Multi-variable type inference failed */
    public GeneratorSequence(@NotNull Functions<? extends T> getInitialValue, @NotNull Function1<? super T, ? extends T> getNextValue) {
        Intrinsics.m3923c(getInitialValue, "getInitialValue");
        Intrinsics.m3923c(getNextValue, "getNextValue");
        this.f40735a = getInitialValue;
        this.f40736b = getNextValue;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        return new GeneratorSequence$iterator$1(this);
    }
}
