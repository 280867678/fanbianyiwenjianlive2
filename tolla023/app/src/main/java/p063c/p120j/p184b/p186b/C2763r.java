package p063c.p120j.p184b.p186b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p186b.AbstractC2766s;
import p063c.p120j.p184b.p186b.AbstractC2769t;

/* renamed from: c.j.b.b.r */
/* loaded from: classes.dex */
public class C2763r<K, V> extends AbstractC2769t<K, V> implements AbstractC2780x<K, V> {

    /* renamed from: c.j.b.b.r$a */
    /* loaded from: classes.dex */
    public static final class C2764a<K, V> extends AbstractC2769t.C2771b<K, V> {
        /* renamed from: e */
        public C2763r<K, V> m17189e() {
            return (C2763r) super.m17158a();
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2769t.C2771b
        @CanIgnoreReturnValue
        /* renamed from: f */
        public C2764a<K, V> mo17156c(K k, Iterable<? extends V> iterable) {
            super.mo17156c(k, iterable);
            return this;
        }

        @CanIgnoreReturnValue
        /* renamed from: g */
        public C2764a<K, V> m17187g(K k, V... vArr) {
            super.m17155d(k, vArr);
            return this;
        }
    }

    public C2763r(AbstractC2766s<K, AbstractC2758q<V>> abstractC2766s, int i) {
        super(abstractC2766s, i);
    }

    /* renamed from: l */
    public static <K, V> C2764a<K, V> m17193l() {
        return new C2764a<>();
    }

    /* renamed from: m */
    public static <K, V> C2763r<K, V> m17192m(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, @NullableDecl Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return m17190o();
        }
        AbstractC2766s.C2767a c2767a = new AbstractC2766s.C2767a(collection.size());
        int i = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            AbstractC2758q m17209m = comparator == null ? AbstractC2758q.m17209m(value) : AbstractC2758q.m17202t(comparator, value);
            if (!m17209m.isEmpty()) {
                c2767a.m17172c(key, m17209m);
                i += m17209m.size();
            }
        }
        return new C2763r<>(c2767a.m17174a(), i);
    }

    /* renamed from: o */
    public static <K, V> C2763r<K, V> m17190o() {
        return C2747m.f12129f;
    }

    /* renamed from: n */
    public AbstractC2758q<V> m17191n(@NullableDecl K k) {
        AbstractC2758q<V> abstractC2758q = (AbstractC2758q) this.f12160d.get(k);
        return abstractC2758q == null ? AbstractC2758q.m17206p() : abstractC2758q;
    }
}
