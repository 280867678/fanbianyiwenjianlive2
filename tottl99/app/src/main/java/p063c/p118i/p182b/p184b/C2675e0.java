package p063c.p118i.p182b.p184b;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.AbstractC2635k;
import p063c.p118i.p182b.p183a.C2627g;

/* renamed from: c.i.b.b.e0 */
/* loaded from: classes.dex */
public final class C2675e0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.e0$a */
    /* loaded from: classes.dex */
    public static class C2676a<K, V> extends AbstractC2646b<K, V> {

        /* renamed from: f */
        transient AbstractC2635k<? extends List<V>> f12045f;

        C2676a(Map<K, Collection<V>> map, AbstractC2635k<? extends List<V>> abstractC2635k) {
            super(map);
            this.f12045f = (AbstractC2635k) C2627g.m13062i(abstractC2635k);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2673e
        /* renamed from: c */
        Map<K, Collection<V>> mo9614c() {
            return mo9472q();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2673e
        /* renamed from: d */
        Set<K> mo9615d() {
            return mo9473r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p118i.p182b.p184b.AbstractC2648c
        /* renamed from: x */
        public List<V> mo9470o() {
            return this.f12045f.get();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13180a(AbstractC2647b0<?, ?> abstractC2647b0, @NullableDecl Object obj) {
        if (obj == abstractC2647b0) {
            return true;
        }
        if (!(obj instanceof AbstractC2647b0)) {
            return false;
        }
        return abstractC2647b0.mo9460a().equals(((AbstractC2647b0) obj).mo9460a());
    }

    /* renamed from: b */
    public static <K, V> AbstractC2738x<K, V> m13181b(Map<K, Collection<V>> map, AbstractC2635k<? extends List<V>> abstractC2635k) {
        return new C2676a(map, abstractC2635k);
    }
}
