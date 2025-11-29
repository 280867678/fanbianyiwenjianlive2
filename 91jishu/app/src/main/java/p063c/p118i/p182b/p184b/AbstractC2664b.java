package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.i.b.b.b */
/* loaded from: classes.dex */
abstract class AbstractC2664b<K, V> extends AbstractC2666c<K, V> implements AbstractC2756x<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2664b(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e, p063c.p118i.p182b.p184b.AbstractC2665b0
    /* renamed from: a */
    public Map<K, Collection<V>> mo16161a() {
        return super.mo16161a();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e
    public boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2666c, p063c.p118i.p182b.p184b.AbstractC2665b0
    @CanIgnoreReturnValue
    public boolean put(@NullableDecl K k, @NullableDecl V v) {
        return super.put(k, v);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2666c
    /* renamed from: u */
    <E> Collection<E> mo16338u(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2666c
    /* renamed from: v */
    Collection<V> mo16337v(K k, Collection<V> collection) {
        return m16336w(k, (List) collection, null);
    }
}
