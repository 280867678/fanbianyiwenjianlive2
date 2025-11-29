package p063c.p120j.p184b.p186b;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p063c.p120j.p184b.p185a.AbstractC2677k;
import p063c.p120j.p184b.p185a.C2669g;

/* renamed from: c.j.b.b.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC2709d0<K0, V0> {

    /* renamed from: c.j.b.b.d0$a */
    /* loaded from: classes.dex */
    public static class C2710a extends AbstractC2713d<K0> {

        /* renamed from: a */
        final /* synthetic */ Comparator f12071a;

        C2710a(Comparator comparator) {
            this.f12071a = comparator;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2709d0.AbstractC2713d
        /* renamed from: c */
        <K extends K0, V> Map<K, Collection<V>> mo17305c() {
            return new TreeMap(this.f12071a);
        }
    }

    /* renamed from: c.j.b.b.d0$b */
    /* loaded from: classes.dex */
    private static final class C2711b<V> implements AbstractC2677k<List<V>>, Serializable {

        /* renamed from: a */
        private final int f12072a;

        C2711b(int i) {
            this.f12072a = C2723h.m17295b(i, "expectedValuesPerKey");
        }

        @Override // p063c.p120j.p184b.p185a.AbstractC2677k
        /* renamed from: a */
        public List<V> get() {
            return new ArrayList(this.f12072a);
        }
    }

    /* renamed from: c.j.b.b.d0$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2712c<K0, V0> extends AbstractC2709d0<K0, V0> {
        AbstractC2712c() {
            super(null);
        }

        /* renamed from: c */
        public abstract <K extends K0, V extends V0> AbstractC2780x<K, V> mo17304c();
    }

    /* renamed from: c.j.b.b.d0$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2713d<K0> {

        /* renamed from: c.j.b.b.d0$d$a */
        /* loaded from: classes.dex */
        public class C2714a extends AbstractC2712c<K0, Object> {

            /* renamed from: a */
            final /* synthetic */ int f12073a;

            C2714a(int i) {
                AbstractC2713d.this = r1;
                this.f12073a = i;
            }

            @Override // p063c.p120j.p184b.p186b.AbstractC2709d0.AbstractC2712c
            /* renamed from: c */
            public <K extends K0, V> AbstractC2780x<K, V> mo17304c() {
                return C2717e0.m17301b(AbstractC2713d.this.mo17305c(), new C2711b(this.f12073a));
            }
        }

        AbstractC2713d() {
        }

        /* renamed from: a */
        public AbstractC2712c<K0, Object> m17307a() {
            return m17306b(2);
        }

        /* renamed from: b */
        public AbstractC2712c<K0, Object> m17306b(int i) {
            C2723h.m17295b(i, "expectedValuesPerKey");
            return new C2714a(i);
        }

        /* renamed from: c */
        abstract <K extends K0, V> Map<K, Collection<V>> mo17305c();
    }

    private AbstractC2709d0() {
    }

    /* synthetic */ AbstractC2709d0(C2707c0 c2707c0) {
        this();
    }

    /* renamed from: a */
    public static AbstractC2713d<Comparable> m17310a() {
        return m17309b(AbstractC2726i0.m17285c());
    }

    /* renamed from: b */
    public static <K0> AbstractC2713d<K0> m17309b(Comparator<K0> comparator) {
        C2669g.m17393i(comparator);
        return new C2710a(comparator);
    }
}
