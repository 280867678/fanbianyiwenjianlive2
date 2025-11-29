package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class DropSequence$iterator$1 implements Iterator<T>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final Iterator<T> f40716a;

    /* renamed from: b */
    public int f40717b;
    public final /* synthetic */ DropSequence this$0;

    public DropSequence$iterator$1(DropSequence dropSequence) {
        Sequence sequence;
        int i;
        this.this$0 = dropSequence;
        sequence = dropSequence.f40714a;
        this.f40716a = sequence.iterator();
        i = dropSequence.f40715b;
        this.f40717b = i;
    }

    /* renamed from: a */
    public final void m3803a() {
        while (this.f40717b > 0 && this.f40716a.hasNext()) {
            this.f40716a.next();
            this.f40717b--;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        m3803a();
        return this.f40716a.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    @Override // java.util.Iterator
    public T next() {
        m3803a();
        return this.f40716a.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
