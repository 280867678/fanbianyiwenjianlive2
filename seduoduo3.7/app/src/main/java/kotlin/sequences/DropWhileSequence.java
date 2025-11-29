package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class DropWhileSequence<T> implements Sequence<T> {

    /* renamed from: a */
    public final Sequence<T> f40718a;

    /* renamed from: b */
    public final Function1<T, Boolean> f40719b;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        return new DropWhileSequence$iterator$1(this);
    }
}
