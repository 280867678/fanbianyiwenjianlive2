package tencent.p486os;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import tencent.p703vs.C5964j;

/* compiled from: Maps.kt */
/* renamed from: tencent.os.e */
/* loaded from: classes.dex */
public final class C4214e implements Map, Serializable {

    /* renamed from: a */
    public static final C4214e f16602a = new C4214e();
    private static final long serialVersionUID = 8246714829545688274L;

    private final Object readResolve() {
        return f16602a;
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
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof Void)) {
            return false;
        }
        C5964j.m2153e((Void) obj, "value");
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry> entrySet() {
        return C4215f.f16603a;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && ((Map) obj).isEmpty();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return null;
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
        return C4215f.f16603a;
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        Void r2 = (Void) obj2;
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
        return 0;
    }

    public String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return C4213d.f16601a;
    }
}
