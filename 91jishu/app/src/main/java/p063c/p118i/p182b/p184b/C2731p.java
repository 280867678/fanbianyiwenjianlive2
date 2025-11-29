package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.i.b.b.p */
/* loaded from: classes.dex */
class C2731p<K, V> extends AbstractC2684d<K, V> implements Serializable {
    @NullableDecl

    /* renamed from: a */
    final K f12114a;
    @NullableDecl

    /* renamed from: b */
    final V f12115b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2731p(@NullableDecl K k, @NullableDecl V v) {
        this.f12114a = k;
        this.f12115b = v;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2684d, java.util.Map.Entry
    @NullableDecl
    public final K getKey() {
        return this.f12114a;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2684d, java.util.Map.Entry
    @NullableDecl
    public final V getValue() {
        return this.f12115b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
