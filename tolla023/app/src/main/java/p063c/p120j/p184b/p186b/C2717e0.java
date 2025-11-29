package p063c.p120j.p184b.p186b;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.AbstractC2677k;
import p063c.p120j.p184b.p185a.C2669g;

/* renamed from: c.j.b.b.e0 */
/* loaded from: classes.dex */
public final class C2717e0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.b.b.e0$a */
    /* loaded from: classes.dex */
    public static class C2718a<K, V> extends AbstractC2688b<K, V> {

        /* renamed from: f */
        transient AbstractC2677k<? extends List<V>> f12079f;

        C2718a(Map<K, Collection<V>> map, AbstractC2677k<? extends List<V>> abstractC2677k) {
            super(map);
            this.f12079f = (AbstractC2677k) C2669g.m17393i(abstractC2677k);
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2715e
        /* renamed from: c */
        Map<K, Collection<V>> mo17166c() {
            return m17349q();
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2715e
        /* renamed from: d */
        Set<K> mo17165d() {
            return m17348r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p120j.p184b.p186b.AbstractC2690c
        /* renamed from: x */
        public List<V> mo17300o() {
            return this.f12079f.get();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m17302a(AbstractC2689b0<?, ?> abstractC2689b0, @NullableDecl Object obj) {
        if (obj == abstractC2689b0) {
            return true;
        }
        if (!(obj instanceof AbstractC2689b0)) {
            return false;
        }
        return abstractC2689b0.mo17168a().equals(((AbstractC2689b0) obj).mo17168a());
    }

    /* renamed from: b */
    public static <K, V> AbstractC2780x<K, V> m17301b(Map<K, Collection<V>> map, AbstractC2677k<? extends List<V>> abstractC2677k) {
        return new C2718a(map, abstractC2677k);
    }
}
