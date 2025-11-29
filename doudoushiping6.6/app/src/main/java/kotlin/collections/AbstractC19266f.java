package kotlin.collections;

import java.util.AbstractCollection;
import java.util.Collection;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.p510a.AbstractC19551b;

@AbstractC19148ah(m14484a = "1.1")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0007\b\u0004¢\u0006\u0002\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\b¨\u0006\t"}, m10020e = {"Lkotlin/collections/AbstractMutableCollection;", "E", "", "Ljava/util/AbstractCollection;", "()V", "add", "", "element", "(Ljava/lang/Object;)Z", "kotlin-stdlib"})
/* renamed from: kotlin.collections.f */
/* loaded from: classes.dex */
public abstract class AbstractC19266f<E> extends AbstractCollection<E> implements Collection<E>, AbstractC19551b {
    /* renamed from: a */
    public abstract int m13553a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean add(E e);

    protected AbstractC19266f() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return m13553a();
    }
}
