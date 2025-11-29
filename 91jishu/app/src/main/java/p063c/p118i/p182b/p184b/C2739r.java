package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p184b.AbstractC2742s;
import p063c.p118i.p182b.p184b.AbstractC2745t;

/* renamed from: c.i.b.b.r */
/* loaded from: classes.dex */
public class C2739r<K, V> extends AbstractC2745t<K, V> implements AbstractC2756x<K, V> {

    /* renamed from: c.i.b.b.r$a */
    /* loaded from: classes.dex */
    public static final class C2740a<K, V> extends AbstractC2745t.C2747b<K, V> {
        /* renamed from: e */
        public C2739r<K, V> m16182e() {
            return (C2739r) super.m16151a();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2745t.C2747b
        @CanIgnoreReturnValue
        /* renamed from: f */
        public C2740a<K, V> mo16149c(K k, Iterable<? extends V> iterable) {
            super.mo16149c(k, iterable);
            return this;
        }

        @CanIgnoreReturnValue
        /* renamed from: g */
        public C2740a<K, V> m16180g(K k, V... vArr) {
            super.m16148d(k, vArr);
            return this;
        }
    }

    public C2739r(AbstractC2742s<K, AbstractC2734q<V>> abstractC2742s, int i) {
        super(abstractC2742s, i);
    }

    /* renamed from: l */
    public static <K, V> C2740a<K, V> m16186l() {
        return new C2740a<>();
    }

    /* renamed from: m */
    public static <K, V> C2739r<K, V> m16185m(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, @NullableDecl Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return m16183o();
        }
        AbstractC2742s.C2743a c2743a = new AbstractC2742s.C2743a(collection.size());
        int i = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            AbstractC2734q m16202m = comparator == null ? AbstractC2734q.m16202m(value) : AbstractC2734q.m16195t(comparator, value);
            if (!m16202m.isEmpty()) {
                c2743a.m16165c(key, m16202m);
                i += m16202m.size();
            }
        }
        return new C2739r<>(c2743a.m16167a(), i);
    }

    /* renamed from: o */
    public static <K, V> C2739r<K, V> m16183o() {
        return C2723m.f12101f;
    }

    /* renamed from: n */
    public AbstractC2734q<V> m16184n(@NullableDecl K k) {
        AbstractC2734q<V> abstractC2734q = (AbstractC2734q) this.f12132d.get(k);
        return abstractC2734q == null ? AbstractC2734q.m16199p() : abstractC2734q;
    }
}
