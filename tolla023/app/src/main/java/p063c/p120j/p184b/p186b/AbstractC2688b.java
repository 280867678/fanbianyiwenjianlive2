package p063c.p120j.p184b.p186b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.j.b.b.b */
/* loaded from: classes.dex */
abstract class AbstractC2688b<K, V> extends AbstractC2690c<K, V> implements AbstractC2780x<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2688b(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e, p063c.p120j.p184b.p186b.AbstractC2689b0
    /* renamed from: a */
    public Map<K, Collection<V>> mo17168a() {
        return super.mo17168a();
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e
    public boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2690c, p063c.p120j.p184b.p186b.AbstractC2689b0
    @CanIgnoreReturnValue
    public boolean put(@NullableDecl K k, @NullableDecl V v) {
        return super.put(k, v);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2690c
    /* renamed from: u */
    <E> Collection<E> mo17345u(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2690c
    /* renamed from: v */
    Collection<V> mo17344v(K k, Collection<V> collection) {
        return m17343w(k, (List) collection, null);
    }
}
