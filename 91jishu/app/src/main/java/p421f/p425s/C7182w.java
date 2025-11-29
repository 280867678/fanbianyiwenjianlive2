package p421f.p425s;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.p438v.AbstractC7272a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.w */
/* loaded from: classes2.dex */
public final class C7182w implements Map, Serializable, AbstractC7272a {

    /* renamed from: a */
    public static final C7182w f29157a = new C7182w();

    private C7182w() {
    }

    /* renamed from: a */
    public boolean m1940a(Void r2) {
        C7261l.m1863e(r2, "value");
        return false;
    }

    /* renamed from: b */
    public Void m1939b(Object obj) {
        return null;
    }

    /* renamed from: c */
    public Set<Map.Entry> m1938c() {
        return C7183x.f29158a;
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
            return m1940a((Void) obj);
        }
        return false;
    }

    /* renamed from: d */
    public Set<Object> m1937d() {
        return C7183x.f29158a;
    }

    /* renamed from: e */
    public int m1936e() {
        return 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry> entrySet() {
        return m1938c();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && ((Map) obj).isEmpty();
    }

    /* renamed from: f */
    public Collection m1935f() {
        return C7181v.f29156a;
    }

    @Override // java.util.Map
    public final /* bridge */ Object get(Object obj) {
        return m1939b(obj);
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
        return m1937d();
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
        return m1936e();
    }

    public String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return m1935f();
    }
}
