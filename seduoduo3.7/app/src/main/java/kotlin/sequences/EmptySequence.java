package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.EmptyIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class EmptySequence implements Sequence, DropTakeSequence {
    @NotNull

    /* renamed from: a */
    public static final EmptySequence f40723a = new EmptySequence();

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator iterator() {
        return EmptyIterator.f40309a;
    }
}
