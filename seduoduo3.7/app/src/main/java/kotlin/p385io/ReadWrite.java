package kotlin.p385io;

import java.io.BufferedReader;
import java.util.Iterator;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.io.LinesSequence */
/* loaded from: classes.dex */
public final class ReadWrite implements Sequence<String> {

    /* renamed from: a */
    public final BufferedReader f40510a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<String> iterator() {
        return new LinesSequence$iterator$1(this);
    }
}
