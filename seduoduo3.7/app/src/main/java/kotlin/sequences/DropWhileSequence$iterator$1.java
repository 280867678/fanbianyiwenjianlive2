package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class DropWhileSequence$iterator$1 implements Iterator<T>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final Iterator<T> f40720a;

    /* renamed from: b */
    public int f40721b = -1;
    @Nullable

    /* renamed from: c */
    public T f40722c;
    public final /* synthetic */ DropWhileSequence this$0;

    public DropWhileSequence$iterator$1(DropWhileSequence dropWhileSequence) {
        Sequence sequence;
        this.this$0 = dropWhileSequence;
        sequence = dropWhileSequence.f40718a;
        this.f40720a = sequence.iterator();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    /* renamed from: a */
    public final void m3800a() {
        Function1 function1;
        while (this.f40720a.hasNext()) {
            ?? next = this.f40720a.next();
            function1 = this.this$0.f40719b;
            if (!((Boolean) function1.mo238a(next)).booleanValue()) {
                this.f40722c = next;
                this.f40721b = 1;
                return;
            }
        }
        this.f40721b = 0;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f40721b == -1) {
            m3800a();
        }
        return this.f40721b == 1 || this.f40720a.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @Override // java.util.Iterator
    public T next() {
        if (this.f40721b == -1) {
            m3800a();
        }
        if (this.f40721b != 1) {
            return this.f40720a.next();
        }
        T t = this.f40722c;
        this.f40722c = null;
        this.f40721b = 0;
        return t;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
