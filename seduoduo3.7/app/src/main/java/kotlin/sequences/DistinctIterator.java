package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.AbstractIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class DistinctIterator<T, K> extends AbstractIterator<T> {

    /* renamed from: c */
    public final HashSet<K> f40709c = new HashSet<>();

    /* renamed from: d */
    public final Iterator<T> f40710d;

    /* renamed from: e */
    public final Function1<T, K> f40711e;

    /* JADX WARN: Multi-variable type inference failed */
    public DistinctIterator(@NotNull Iterator<? extends T> source, @NotNull Function1<? super T, ? extends K> keySelector) {
        Intrinsics.m3923c(source, "source");
        Intrinsics.m3923c(keySelector, "keySelector");
        this.f40710d = source;
        this.f40711e = keySelector;
    }

    @Override // kotlin.collections.AbstractIterator
    /* renamed from: a */
    public void mo3806a() {
        while (this.f40710d.hasNext()) {
            T next = this.f40710d.next();
            if (this.f40709c.add(this.f40711e.mo238a(next))) {
                m4317a(next);
                return;
            }
        }
        m4316c();
    }
}
