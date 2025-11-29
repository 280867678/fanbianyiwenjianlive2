package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p184b.AbstractC2724s;
import p063c.p118i.p182b.p184b.AbstractC2727t;

/* renamed from: c.i.b.b.r */
/* loaded from: classes.dex */
public class C2721r<K, V> extends AbstractC2727t<K, V> implements AbstractC2738x<K, V> {

    /* renamed from: c.i.b.b.r$a */
    /* loaded from: classes.dex */
    public static final class C2722a<K, V> extends AbstractC2727t.C2729b<K, V> {
        /* renamed from: e */
        public C2721r<K, V> mo9755e() {
            return (C2721r) super.mo9790a();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2727t.C2729b
        @CanIgnoreReturnValue
        /* renamed from: f */
        public C2722a<K, V> mo9754c(K k, Iterable<? extends V> iterable) {
            super.mo9754c(k, iterable);
            return this;
        }

        @CanIgnoreReturnValue
        /* renamed from: g */
        public C2722a<K, V> mo9757g(K k, V... vArr) {
            super.mo9792d(k, vArr);
            return this;
        }
    }

    public C2721r(AbstractC2724s<K, AbstractC2716q<V>> abstractC2724s, int i) {
        super(abstractC2724s, i);
    }

    /* renamed from: l */
    public static <K, V> C2722a<K, V> m13353l() {
        return new C2722a<>();
    }

    /* renamed from: m */
    public static <K, V> C2721r<K, V> m13354m(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, @NullableDecl Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return m13355o();
        }
        AbstractC2724s.C2725a c2725a = new AbstractC2724s.C2725a(collection.size());
        int i = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            AbstractC2716q m13327m = comparator == null ? AbstractC2716q.m13327m(value) : AbstractC2716q.m13332t(comparator, value);
            if (!m13327m.isEmpty()) {
                c2725a.mo9779c(key, m13327m);
                i += m13327m.size();
            }
        }
        return new C2721r<>(c2725a.mo9778a(), i);
    }

    /* renamed from: o */
    public static <K, V> C2721r<K, V> m13355o() {
        return C2705m.f12095f;
    }

    /* renamed from: n */
    public AbstractC2716q<V> mo9753n(@NullableDecl K k) {
        AbstractC2716q<V> abstractC2716q = (AbstractC2716q) this.f12126d.get(k);
        return abstractC2716q == null ? AbstractC2716q.m13328p() : abstractC2716q;
    }
}
