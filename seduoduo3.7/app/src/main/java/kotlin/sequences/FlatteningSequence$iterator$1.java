package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class FlatteningSequence$iterator$1 implements Iterator<E>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final Iterator<T> f40733a;
    @Nullable

    /* renamed from: b */
    public Iterator<? extends E> f40734b;
    public final /* synthetic */ FlatteningSequence this$0;

    public FlatteningSequence$iterator$1(FlatteningSequence flatteningSequence) {
        Sequence sequence;
        this.this$0 = flatteningSequence;
        sequence = flatteningSequence.f40730a;
        this.f40733a = sequence.iterator();
    }

    /* renamed from: a */
    public final boolean m3792a() {
        Function1 function1;
        Function1 function12;
        Iterator<? extends E> it = this.f40734b;
        if (it != 0 && !it.hasNext()) {
            this.f40734b = null;
        }
        while (true) {
            if (this.f40734b == null) {
                if (this.f40733a.hasNext()) {
                    Object next = this.f40733a.next();
                    function1 = this.this$0.f40732c;
                    function12 = this.this$0.f40731b;
                    Iterator<? extends E> it2 = (Iterator) function1.mo238a(function12.mo238a(next));
                    if (it2.hasNext()) {
                        this.f40734b = it2;
                        break;
                    }
                } else {
                    return false;
                }
            } else {
                break;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return m3792a();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [E, java.lang.Object] */
    @Override // java.util.Iterator
    public E next() {
        if (m3792a()) {
            Iterator<? extends E> it = this.f40734b;
            Intrinsics.m3934a(it);
            return it.next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
