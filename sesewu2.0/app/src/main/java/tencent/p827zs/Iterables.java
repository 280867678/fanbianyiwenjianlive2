package tencent.p827zs;

import java.util.Iterator;

/* renamed from: tencent.zs.b */
/* loaded from: classes.dex */
public final class Iterables implements Iterable<T> {
    public final /* synthetic */ Sequence $this_asIterable$inlined;

    public Iterables(Sequence aVar) {
        this.$this_asIterable$inlined = aVar;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this.$this_asIterable$inlined.iterator();
    }
}
