package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class FilteringSequence$iterator$1 implements Iterator<T>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final Iterator<T> f40727a;

    /* renamed from: b */
    public int f40728b = -1;
    @Nullable

    /* renamed from: c */
    public T f40729c;
    public final /* synthetic */ FilteringSequence this$0;

    public FilteringSequence$iterator$1(FilteringSequence filteringSequence) {
        Sequence sequence;
        this.this$0 = filteringSequence;
        sequence = filteringSequence.f40724a;
        this.f40727a = sequence.iterator();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    /* renamed from: a */
    public final void m3796a() {
        Function1 function1;
        boolean z;
        while (this.f40727a.hasNext()) {
            ?? next = this.f40727a.next();
            function1 = this.this$0.f40726c;
            boolean booleanValue = ((Boolean) function1.mo238a(next)).booleanValue();
            z = this.this$0.f40725b;
            if (booleanValue == z) {
                this.f40729c = next;
                this.f40728b = 1;
                return;
            }
        }
        this.f40728b = 0;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f40728b == -1) {
            m3796a();
        }
        return this.f40728b == 1;
    }

    @Override // java.util.Iterator
    public T next() {
        if (this.f40728b == -1) {
            m3796a();
        }
        if (this.f40728b != 0) {
            T t = this.f40729c;
            this.f40729c = null;
            this.f40728b = -1;
            return t;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
