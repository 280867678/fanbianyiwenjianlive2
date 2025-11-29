package p063c.p118i.p182b.p184b;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.AbstractC2653k;
import p063c.p118i.p182b.p183a.C2645g;

/* renamed from: c.i.b.b.e0 */
/* loaded from: classes.dex */
public final class C2693e0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.e0$a */
    /* loaded from: classes.dex */
    public static class C2694a<K, V> extends AbstractC2664b<K, V> {

        /* renamed from: f */
        transient AbstractC2653k<? extends List<V>> f12051f;

        C2694a(Map<K, Collection<V>> map, AbstractC2653k<? extends List<V>> abstractC2653k) {
            super(map);
            this.f12051f = (AbstractC2653k) C2645g.m16386i(abstractC2653k);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2691e
        /* renamed from: c */
        Map<K, Collection<V>> mo16159c() {
            return m16342q();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2691e
        /* renamed from: d */
        Set<K> mo16158d() {
            return m16341r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p118i.p182b.p184b.AbstractC2666c
        /* renamed from: x */
        public List<V> mo16293o() {
            return this.f12051f.get();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m16295a(AbstractC2665b0<?, ?> abstractC2665b0, @NullableDecl Object obj) {
        if (obj == abstractC2665b0) {
            return true;
        }
        if (!(obj instanceof AbstractC2665b0)) {
            return false;
        }
        return abstractC2665b0.mo16161a().equals(((AbstractC2665b0) obj).mo16161a());
    }

    /* renamed from: b */
    public static <K, V> AbstractC2756x<K, V> m16294b(Map<K, Collection<V>> map, AbstractC2653k<? extends List<V>> abstractC2653k) {
        return new C2694a(map, abstractC2653k);
    }
}
