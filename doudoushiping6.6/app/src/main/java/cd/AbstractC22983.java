package cd;

import java.util.Iterator;
import java.util.Map;

/* renamed from: cd.̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
abstract class AbstractC22983<K, V> implements AbstractC22943<K, V>, Iterator<Map.Entry<K, V>> {

    /* renamed from: ̗̗̗  reason: not valid java name and contains not printable characters */
    C22823<K, V> f69706;

    /* renamed from: ̙̖̙  reason: not valid java name and contains not printable characters */
    C22823<K, V> f69707;

    /* renamed from: ̖ */
    abstract C22823<K, V> mo68721(C22823<K, V> r1);

    /* renamed from: ̗ */
    abstract C22823<K, V> mo68719(C22823<K, V> r1);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC22983(C22823<K, V> r1, C22823<K, V> r2) {
        this.f69707 = r2;
        this.f69706 = r1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f69706 != null;
    }

    @Override // cd.AbstractC22943
    /* renamed from: ̗̙ */
    public void mo68718(@AbstractC22905 C22823<K, V> r2) {
        if (this.f69707 == r2 && r2 == this.f69706) {
            this.f69706 = null;
            this.f69707 = null;
        }
        C22823<K, V> r0 = this.f69707;
        if (r0 == r2) {
            this.f69707 = mo68721(r0);
        }
        if (this.f69706 == r2) {
            this.f69706 = m68720();
        }
    }

    /* renamed from: ̖̙ */
    private C22823<K, V> m68720() {
        C22823<K, V> r0 = this.f69706;
        C22823<K, V> r1 = this.f69707;
        if (r0 == r1 || r1 == null) {
            return null;
        }
        return mo68719(r0);
    }

    @Override // java.util.Iterator
    public Map.Entry<K, V> next() {
        C22823<K, V> r0 = this.f69706;
        this.f69706 = m68720();
        return r0;
    }
}
