package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class TakeSequence$iterator$1 implements Iterator<T>, KMarkers {

    /* renamed from: a */
    public int f40833a;
    @NotNull

    /* renamed from: b */
    public final Iterator<T> f40834b;
    public final /* synthetic */ TakeSequence this$0;

    public TakeSequence$iterator$1(TakeSequence takeSequence) {
        int i;
        Sequence sequence;
        this.this$0 = takeSequence;
        i = takeSequence.f40832b;
        this.f40833a = i;
        sequence = takeSequence.f40831a;
        this.f40834b = sequence.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40833a > 0 && this.f40834b.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @Override // java.util.Iterator
    public T next() {
        int i = this.f40833a;
        if (i != 0) {
            this.f40833a = i - 1;
            return this.f40834b.next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
