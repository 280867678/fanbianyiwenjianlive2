package cd;

import android.support.annotation.RestrictTo;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22743<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    private C22823<K, V> f68855;

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    private C22823<K, V> f68856;

    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    private WeakHashMap<AbstractC22943<K, V>, Boolean> f68854 = new WeakHashMap<>();
    private int mSize = 0;

    /* renamed from: ̗ */
    protected C22823<K, V> mo68671(K k) {
        C22823<K, V> r0 = this.f68856;
        while (r0 != null && !r0.f69213.equals(k)) {
            r0 = r0.f69215;
        }
        return r0;
    }

    public V putIfAbsent(@AbstractC22905 K k, @AbstractC22905 V v) {
        C22823<K, V> r0 = mo68671((C22743<K, V>) k);
        if (r0 != null) {
            return r0.f69216;
        }
        m69128(k, v);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̗ */
    public C22823<K, V> m69128(@AbstractC22905 K k, @AbstractC22905 V v) {
        C22823<K, V> r0 = new C22823<>(k, v);
        this.mSize++;
        C22823<K, V> r2 = this.f68855;
        if (r2 == null) {
            this.f68856 = r0;
            this.f68855 = this.f68856;
            return r0;
        }
        r2.f69215 = r0;
        r0.f69214 = r2;
        this.f68855 = r0;
        return r0;
    }

    public V remove(@AbstractC22905 K k) {
        C22823<K, V> r4 = mo68671((C22743<K, V>) k);
        if (r4 == null) {
            return null;
        }
        this.mSize--;
        if (!this.f68854.isEmpty()) {
            for (AbstractC22943<K, V> r2 : this.f68854.keySet()) {
                r2.mo68718(r4);
            }
        }
        if (r4.f69214 != null) {
            r4.f69214.f69215 = r4.f69215;
        } else {
            this.f68856 = r4.f69215;
        }
        if (r4.f69215 != null) {
            r4.f69215.f69214 = r4.f69214;
        } else {
            this.f68855 = r4.f69214;
        }
        r4.f69215 = null;
        r4.f69214 = null;
        return r4.f69216;
    }

    public int size() {
        return this.mSize;
    }

    @Override // java.lang.Iterable
    @AbstractC22905
    public Iterator<Map.Entry<K, V>> iterator() {
        C22663 r0 = new C22663(this.f68856, this.f68855);
        this.f68854.put(r0, false);
        return r0;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C22863 r0 = new C22863(this.f68855, this.f68856);
        this.f68854.put(r0, false);
        return r0;
    }

    /* renamed from: ̗̖ */
    public C22743<K, V>.C22783 m69127() {
        C22783 r0 = new C22783();
        this.f68854.put(r0, false);
        return r0;
    }

    /* renamed from: ̙̙ */
    public Map.Entry<K, V> m69125() {
        return this.f68856;
    }

    /* renamed from: ̙̗ */
    public Map.Entry<K, V> m69126() {
        return this.f68855;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C22743)) {
            return false;
        }
        C22743 r6 = (C22743) obj;
        if (size() != r6.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it2 = iterator();
        Iterator<Map.Entry<K, V>> it3 = r6.iterator();
        while (it2.hasNext() && it3.hasNext()) {
            Map.Entry<K, V> next = it2.next();
            Map.Entry<K, V> next2 = it3.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return !it2.hasNext() && !it3.hasNext();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(CryptoBox.decrypt("BDBAA606328A389B"));
        Iterator<Map.Entry<K, V>> it2 = iterator();
        while (it2.hasNext()) {
            sb.append(it2.next().toString());
            if (it2.hasNext()) {
                sb.append(CryptoBox.decrypt("F8D9E9D79C5E2784"));
            }
        }
        sb.append(CryptoBox.decrypt("AFC4242028B84ED7"));
        return sb.toString();
    }

    /* renamed from: cd.̗̗̖  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class C22783 implements AbstractC22943<K, V>, Iterator<Map.Entry<K, V>> {

        /* renamed from: ̖̖̙  reason: not valid java name and contains not printable characters */
        private boolean f68918;

        /* renamed from: ̙̙̙  reason: not valid java name and contains not printable characters */
        private C22823<K, V> f68920;

        private C22783() {
            this.f68918 = true;
        }

        @Override // cd.AbstractC22943
        /* renamed from: ̗̙ */
        public void mo68718(@AbstractC22905 C22823<K, V> r2) {
            C22823<K, V> r0 = this.f68920;
            if (r2 == r0) {
                this.f68920 = r0.f69214;
                this.f68918 = this.f68920 == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f68918) {
                return C22743.this.f68856 != null;
            }
            C22823<K, V> r0 = this.f68920;
            return (r0 == null || r0.f69215 == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (this.f68918) {
                this.f68918 = false;
                this.f68920 = C22743.this.f68856;
            } else {
                C22823<K, V> r0 = this.f68920;
                this.f68920 = r0 != null ? r0.f69215 : null;
            }
            return this.f68920;
        }
    }
}
