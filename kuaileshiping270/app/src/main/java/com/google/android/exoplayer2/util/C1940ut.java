package com.google.android.exoplayer2.util;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.ut */
/* loaded from: classes5.dex */
public final class C1940ut implements Map, Serializable {
    public static final C1940ut OooO0Oo = new C1940ut();

    public boolean OooO00o(Void r2) {
        C1907tw.OooO0o0(r2, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        return false;
    }

    public Void OooO0O0(Object obj) {
        return null;
    }

    public Set<Map.Entry> OooO0OO() {
        return C1977vt.OooO0Oo;
    }

    public Set<Object> OooO0Oo() {
        return C1977vt.OooO0Oo;
    }

    public Collection OooO0o() {
        return C1904tt.OooO0Oo;
    }

    public int OooO0o0() {
        return 0;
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
            return OooO00o((Void) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry> entrySet() {
        return OooO0OO();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && ((Map) obj).isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Object get(Object obj) {
        return OooO0O0(obj);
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
        return OooO0Oo();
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
        return OooO0o0();
    }

    public String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return OooO0o();
    }
}
