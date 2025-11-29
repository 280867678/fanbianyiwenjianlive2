package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p063c.p118i.p182b.p183a.AbstractC2635k;
import p063c.p118i.p182b.p183a.C2627g;

/* renamed from: c.i.b.b.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC2667d0<K0, V0> {

    /* renamed from: c.i.b.b.d0$a */
    /* loaded from: classes.dex */
    public static class C2668a extends AbstractC2671d<K0> {

        /* renamed from: a */
        final /* synthetic */ Comparator f12037a;

        C2668a(Comparator comparator) {
            this.f12037a = comparator;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2667d0.AbstractC2671d
        /* renamed from: c */
        <K extends K0, V> Map<K, Collection<V>> mo9608c() {
            return new TreeMap(this.f12037a);
        }
    }

    /* renamed from: c.i.b.b.d0$b */
    /* loaded from: classes.dex */
    private static final class C2669b<V> implements AbstractC2635k<List<V>>, Serializable {

        /* renamed from: a */
        private final int f12038a;

        C2669b(int i) {
            this.f12038a = C2681h.m13190b(i, "expectedValuesPerKey");
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2635k
        /* renamed from: a */
        public List<V> get() {
            return new ArrayList(this.f12038a);
        }
    }

    /* renamed from: c.i.b.b.d0$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2670c<K0, V0> extends AbstractC2667d0<K0, V0> {
        AbstractC2670c() {
            super(null);
        }

        /* renamed from: c */
        public abstract <K extends K0, V extends V0> AbstractC2738x<K, V> mo9610c();
    }

    /* renamed from: c.i.b.b.d0$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2671d<K0> {

        /* renamed from: c.i.b.b.d0$d$a */
        /* loaded from: classes.dex */
        public class C2672a extends AbstractC2670c<K0, Object> {

            /* renamed from: a */
            final /* synthetic */ int f12039a;

            C2672a(int i) {
                AbstractC2671d.this = r1;
                this.f12039a = i;
            }

            @Override // p063c.p118i.p182b.p184b.AbstractC2667d0.AbstractC2670c
            /* renamed from: c */
            public <K extends K0, V> AbstractC2738x<K, V> mo9610c() {
                return C2675e0.m13181b(AbstractC2671d.this.mo9608c(), new C2669b(this.f12039a));
            }
        }

        AbstractC2671d() {
        }

        /* renamed from: a */
        public AbstractC2670c<K0, Object> mo9611a() {
            return mo9612b(2);
        }

        /* renamed from: b */
        public AbstractC2670c<K0, Object> mo9612b(int i) {
            C2681h.m13190b(i, "expectedValuesPerKey");
            return new C2672a(i);
        }

        /* renamed from: c */
        abstract <K extends K0, V> Map<K, Collection<V>> mo9608c();
    }

    private AbstractC2667d0() {
    }

    /* synthetic */ AbstractC2667d0(C2665c0 c2665c0) {
        this();
    }

    /* renamed from: a */
    public static AbstractC2671d<Comparable> m13164a() {
        return m13165b(AbstractC2684i0.m13199c());
    }

    /* renamed from: b */
    public static <K0> AbstractC2671d<K0> m13165b(Comparator<K0> comparator) {
        C2627g.m13062i(comparator);
        return new C2668a(comparator);
    }
}
