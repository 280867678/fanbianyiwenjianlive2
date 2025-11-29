package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p063c.p118i.p182b.p183a.AbstractC2653k;
import p063c.p118i.p182b.p183a.C2645g;

/* renamed from: c.i.b.b.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC2685d0<K0, V0> {

    /* renamed from: c.i.b.b.d0$a */
    /* loaded from: classes.dex */
    public static class C2686a extends AbstractC2689d<K0> {

        /* renamed from: a */
        final /* synthetic */ Comparator f12043a;

        C2686a(Comparator comparator) {
            this.f12043a = comparator;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2685d0.AbstractC2689d
        /* renamed from: c */
        <K extends K0, V> Map<K, Collection<V>> mo16298c() {
            return new TreeMap(this.f12043a);
        }
    }

    /* renamed from: c.i.b.b.d0$b */
    /* loaded from: classes.dex */
    private static final class C2687b<V> implements AbstractC2653k<List<V>>, Serializable {

        /* renamed from: a */
        private final int f12044a;

        C2687b(int i) {
            this.f12044a = C2699h.m16288b(i, "expectedValuesPerKey");
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2653k
        /* renamed from: a */
        public List<V> get() {
            return new ArrayList(this.f12044a);
        }
    }

    /* renamed from: c.i.b.b.d0$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2688c<K0, V0> extends AbstractC2685d0<K0, V0> {
        AbstractC2688c() {
            super(null);
        }

        /* renamed from: c */
        public abstract <K extends K0, V extends V0> AbstractC2756x<K, V> mo16297c();
    }

    /* renamed from: c.i.b.b.d0$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2689d<K0> {

        /* renamed from: c.i.b.b.d0$d$a */
        /* loaded from: classes.dex */
        public class C2690a extends AbstractC2688c<K0, Object> {

            /* renamed from: a */
            final /* synthetic */ int f12045a;

            C2690a(int i) {
                AbstractC2689d.this = r1;
                this.f12045a = i;
            }

            @Override // p063c.p118i.p182b.p184b.AbstractC2685d0.AbstractC2688c
            /* renamed from: c */
            public <K extends K0, V> AbstractC2756x<K, V> mo16297c() {
                return C2693e0.m16294b(AbstractC2689d.this.mo16298c(), new C2687b(this.f12045a));
            }
        }

        AbstractC2689d() {
        }

        /* renamed from: a */
        public AbstractC2688c<K0, Object> m16300a() {
            return m16299b(2);
        }

        /* renamed from: b */
        public AbstractC2688c<K0, Object> m16299b(int i) {
            C2699h.m16288b(i, "expectedValuesPerKey");
            return new C2690a(i);
        }

        /* renamed from: c */
        abstract <K extends K0, V> Map<K, Collection<V>> mo16298c();
    }

    private AbstractC2685d0() {
    }

    /* synthetic */ AbstractC2685d0(C2683c0 c2683c0) {
        this();
    }

    /* renamed from: a */
    public static AbstractC2689d<Comparable> m16303a() {
        return m16302b(AbstractC2702i0.m16278c());
    }

    /* renamed from: b */
    public static <K0> AbstractC2689d<K0> m16302b(Comparator<K0> comparator) {
        C2645g.m16386i(comparator);
        return new C2686a(comparator);
    }
}
