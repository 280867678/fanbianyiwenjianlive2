package p423f.p427s;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.w */
/* loaded from: classes2.dex */
public final class C7155w implements Map, Serializable, AbstractC7245a {

    /* renamed from: a */
    public static final C7155w f26308a = new C7155w();

    private C7155w() {
    }

    /* renamed from: a */
    public boolean mo24940a(Void r2) {
        C7234l.m30617e(r2, "value");
        return false;
    }

    /* renamed from: b */
    public Void mo24941b(Object obj) {
        return null;
    }

    /* renamed from: c */
    public Set<Map.Entry> mo24942c() {
        return C7156x.f26309a;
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
            return mo24940a((Void) obj);
        }
        return false;
    }

    /* renamed from: d */
    public Set<Object> mo24946d() {
        return C7156x.f26309a;
    }

    /* renamed from: e */
    public int mo24947e() {
        return 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry> entrySet() {
        return mo24942c();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && ((Map) obj).isEmpty();
    }

    /* renamed from: f */
    public Collection mo24950f() {
        return C7154v.f26307a;
    }

    @Override // java.util.Map
    public final /* bridge */ Object get(Object obj) {
        return mo24941b(obj);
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
        return mo24946d();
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
        return mo24947e();
    }

    public String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return mo24950f();
    }
}
