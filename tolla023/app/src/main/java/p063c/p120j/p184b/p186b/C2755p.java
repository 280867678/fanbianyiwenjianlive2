package p063c.p120j.p184b.p186b;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.j.b.b.p */
/* loaded from: classes.dex */
class C2755p<K, V> extends AbstractC2708d<K, V> implements Serializable {
    @NullableDecl

    /* renamed from: a */
    final K f12142a;
    @NullableDecl

    /* renamed from: b */
    final V f12143b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2755p(@NullableDecl K k, @NullableDecl V v) {
        this.f12142a = k;
        this.f12143b = v;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2708d, java.util.Map.Entry
    @NullableDecl
    public final K getKey() {
        return this.f12142a;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2708d, java.util.Map.Entry
    @NullableDecl
    public final V getValue() {
        return this.f12143b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
