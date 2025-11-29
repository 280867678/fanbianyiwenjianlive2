package p063c.p120j.p184b.p186b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.j.b.b.b0 */
/* loaded from: classes.dex */
public interface AbstractC2689b0<K, V> {
    /* renamed from: a */
    Map<K, Collection<V>> mo17168a();

    void clear();

    @CanIgnoreReturnValue
    boolean put(@NullableDecl K k, @NullableDecl V v);

    int size();

    Collection<V> values();
}
