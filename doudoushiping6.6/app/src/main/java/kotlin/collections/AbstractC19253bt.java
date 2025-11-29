package kotlin.collections;

import java.util.Iterator;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19187be;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00020\u0002H\u0086\u0002ø\u0001\u0000J\u0010\u0010\u0005\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0002\u0010\u0006ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m10020e = {"Lkotlin/collections/UShortIterator;", "", "Lkotlin/UShort;", "()V", "next", "nextUShort", "()S", "kotlin-stdlib"})
@AbstractC19432i
/* renamed from: kotlin.collections.bt */
/* loaded from: classes.dex */
public abstract class AbstractC19253bt implements Iterator<C19187be>, AbstractC19550a {
    /* renamed from: a */
    public abstract short mo13575a();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @AbstractC21186d
    /* renamed from: b */
    public final C19187be next() {
        return C19187be.m14149c(mo13575a());
    }
}
