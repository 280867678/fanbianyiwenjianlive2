package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class TakeWhileSequence$iterator$1 implements Iterator<T>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final Iterator<T> f40837a;

    /* renamed from: b */
    public int f40838b = -1;
    @Nullable

    /* renamed from: c */
    public T f40839c;
    public final /* synthetic */ TakeWhileSequence this$0;

    public TakeWhileSequence$iterator$1(TakeWhileSequence takeWhileSequence) {
        Sequence sequence;
        this.this$0 = takeWhileSequence;
        sequence = takeWhileSequence.f40835a;
        this.f40837a = sequence.iterator();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    /* renamed from: a */
    public final void m3746a() {
        Function1 function1;
        if (this.f40837a.hasNext()) {
            ?? next = this.f40837a.next();
            function1 = this.this$0.f40836b;
            if (((Boolean) function1.mo238a(next)).booleanValue()) {
                this.f40838b = 1;
                this.f40839c = next;
                return;
            }
        }
        this.f40838b = 0;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f40838b == -1) {
            m3746a();
        }
        return this.f40838b == 1;
    }

    @Override // java.util.Iterator
    public T next() {
        if (this.f40838b == -1) {
            m3746a();
        }
        if (this.f40838b != 0) {
            T t = this.f40839c;
            this.f40839c = null;
            this.f40838b = -1;
            return t;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
