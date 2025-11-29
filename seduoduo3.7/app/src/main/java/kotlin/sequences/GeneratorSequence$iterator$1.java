package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class GeneratorSequence$iterator$1 implements Iterator<T>, KMarkers {
    @Nullable

    /* renamed from: a */
    public T f40737a;

    /* renamed from: b */
    public int f40738b = -2;
    public final /* synthetic */ GeneratorSequence this$0;

    public GeneratorSequence$iterator$1(GeneratorSequence generatorSequence) {
        this.this$0 = generatorSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m3789a() {
        T t;
        Function1 function1;
        Functions function0;
        if (this.f40738b == -2) {
            function0 = this.this$0.f40735a;
            t = function0.mo3658c();
        } else {
            function1 = this.this$0.f40736b;
            T t2 = this.f40737a;
            Intrinsics.m3934a(t2);
            t = function1.mo238a(t2);
        }
        this.f40737a = t;
        this.f40738b = this.f40737a == 0 ? 0 : 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f40738b < 0) {
            m3789a();
        }
        return this.f40738b == 1;
    }

    @Override // java.util.Iterator
    @NotNull
    public T next() {
        if (this.f40738b < 0) {
            m3789a();
        }
        if (this.f40738b != 0) {
            T t = this.f40737a;
            if (t != 0) {
                this.f40738b = -1;
                return t;
            }
            throw new NullPointerException("null cannot be cast to non-null type T");
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
