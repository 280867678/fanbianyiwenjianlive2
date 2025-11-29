package cd;

import java.util.Map;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22823<K, V> implements Map.Entry<K, V> {
    @AbstractC22905

    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    final K f69213;

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    C22823<K, V> f69214;

    /* renamed from: ̗̗̗  reason: not valid java name and contains not printable characters */
    C22823<K, V> f69215;
    @AbstractC22905

    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
    final V f69216;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22823(@AbstractC22905 K k, @AbstractC22905 V v) {
        this.f69213 = k;
        this.f69216 = v;
    }

    @Override // java.util.Map.Entry
    @AbstractC22905
    public K getKey() {
        return this.f69213;
    }

    @Override // java.util.Map.Entry
    @AbstractC22905
    public V getValue() {
        return this.f69216;
    }

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        throw new UnsupportedOperationException(CryptoBox.decrypt("059095599088C6312C9D79F01305D898664A01B58CD2D20672B6F9AF449AB2EA35758142F11951CB"));
    }

    public String toString() {
        return this.f69213 + CryptoBox.decrypt("BB5F4C31F8CE015C") + this.f69216;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C22823)) {
            return false;
        }
        C22823 r5 = (C22823) obj;
        return this.f69213.equals(r5.f69213) && this.f69216.equals(r5.f69216);
    }
}
