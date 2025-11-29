package org.slf4j.helpers;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.AbstractC21528b;
import org.slf4j.Marker;

/* renamed from: org.slf4j.helpers.b */
/* loaded from: classes.dex */
public class C21541b implements AbstractC21528b {

    /* renamed from: a */
    private final ConcurrentMap<String, Marker> f66727a = new ConcurrentHashMap();

    @Override // org.slf4j.AbstractC21528b
    /* renamed from: a */
    public Marker mo1068a(String str) {
        if (str != null) {
            Marker marker = this.f66727a.get(str);
            if (marker != null) {
                return marker;
            }
            BasicMarker basicMarker = new BasicMarker(str);
            Marker putIfAbsent = this.f66727a.putIfAbsent(str, basicMarker);
            return putIfAbsent != null ? putIfAbsent : basicMarker;
        }
        throw new IllegalArgumentException("Marker name cannot be null");
    }

    @Override // org.slf4j.AbstractC21528b
    /* renamed from: b */
    public boolean mo1067b(String str) {
        if (str == null) {
            return false;
        }
        return this.f66727a.containsKey(str);
    }

    @Override // org.slf4j.AbstractC21528b
    /* renamed from: c */
    public boolean mo1066c(String str) {
        return (str == null || this.f66727a.remove(str) == null) ? false : true;
    }

    @Override // org.slf4j.AbstractC21528b
    /* renamed from: d */
    public Marker mo1065d(String str) {
        return new BasicMarker(str);
    }
}
