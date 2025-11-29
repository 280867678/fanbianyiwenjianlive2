package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.i.b.b.b0 */
/* loaded from: classes.dex */
public interface AbstractC2665b0<K, V> {
    /* renamed from: a */
    Map<K, Collection<V>> mo16161a();

    void clear();

    @CanIgnoreReturnValue
    boolean put(@NullableDecl K k, @NullableDecl V v);

    int size();

    Collection<V> values();
}
