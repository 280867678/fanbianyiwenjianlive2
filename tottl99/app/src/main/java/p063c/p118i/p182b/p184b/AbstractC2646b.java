package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.i.b.b.b */
/* loaded from: classes.dex */
abstract class AbstractC2646b<K, V> extends AbstractC2648c<K, V> implements AbstractC2738x<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2646b(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e, p063c.p118i.p182b.p184b.AbstractC2647b0
    /* renamed from: a */
    public Map<K, Collection<V>> mo9460a() {
        return super.mo9460a();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e
    public boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2648c, p063c.p118i.p182b.p184b.AbstractC2647b0
    @CanIgnoreReturnValue
    public boolean put(@NullableDecl K k, @NullableDecl V v) {
        return super.put(k, v);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2648c
    /* renamed from: u */
    <E> Collection<E> mo9463u(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2648c
    /* renamed from: v */
    Collection<V> mo9464v(K k, Collection<V> collection) {
        return mo9474w(k, (List) collection, null);
    }
}
