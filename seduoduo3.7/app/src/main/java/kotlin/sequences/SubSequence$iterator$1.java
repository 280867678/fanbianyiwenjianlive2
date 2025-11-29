package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class SubSequence$iterator$1 implements Iterator<T>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final Iterator<T> f40829a;

    /* renamed from: b */
    public int f40830b;
    public final /* synthetic */ SubSequence this$0;

    public SubSequence$iterator$1(SubSequence subSequence) {
        Sequence sequence;
        this.this$0 = subSequence;
        sequence = subSequence.f40826a;
        this.f40829a = sequence.iterator();
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0008 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m3751a() {
        /*
            r2 = this;
        L0:
            int r0 = r2.f40830b
            kotlin.sequences.SubSequence r1 = r2.this$0
            int r1 = kotlin.sequences.SubSequence.m3752c(r1)
            if (r0 >= r1) goto L1e
            java.util.Iterator<T> r0 = r2.f40829a
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L1e
            java.util.Iterator<T> r0 = r2.f40829a
            r0.next()
            int r0 = r2.f40830b
            int r0 = r0 + 1
            r2.f40830b = r0
            goto L0
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SubSequence$iterator$1.m3751a():void");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i;
        m3751a();
        int i2 = this.f40830b;
        i = this.this$0.f40828c;
        return i2 < i && this.f40829a.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    @Override // java.util.Iterator
    public T next() {
        int i;
        m3751a();
        int i2 = this.f40830b;
        i = this.this$0.f40828c;
        if (i2 < i) {
            this.f40830b++;
            return this.f40829a.next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
