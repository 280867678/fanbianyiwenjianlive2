package p426f.p430s;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.p443w.AbstractC7615a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.w */
/* loaded from: classes2.dex */
public final class C7524w implements Map, Serializable, AbstractC7615a {

    /* renamed from: a */
    public static final C7524w f29915a = new C7524w();

    private C7524w() {
    }

    /* renamed from: a */
    public boolean m2057a(Void r2) {
        C7603l.m1980e(r2, "value");
        return false;
    }

    /* renamed from: b */
    public Void m2056b(Object obj) {
        return null;
    }

    /* renamed from: c */
    public Set<Map.Entry> m2055c() {
        return C7525x.f29916a;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof Void) {
            return m2057a((Void) obj);
        }
        return false;
    }

    /* renamed from: d */
    public Set<Object> m2054d() {
        return C7525x.f29916a;
    }

    /* renamed from: e */
    public int m2053e() {
        return 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry> entrySet() {
        return m2055c();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && ((Map) obj).isEmpty();
    }

    /* renamed from: f */
    public Collection m2052f() {
        return C7523v.f29914a;
    }

    @Override // java.util.Map
    public final /* bridge */ Object get(Object obj) {
        return m2056b(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return 0;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return m2054d();
    }

    @Override // java.util.Map
    public /* synthetic */ Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m2053e();
    }

    public String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return m2052f();
    }
}
