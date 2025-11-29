package com.google.android.gms.internal.measurement;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzep extends AbstractSet<Map.Entry<K, V>> {

    /* renamed from: a */
    public final /* synthetic */ zzel f20443a;

    public zzep(zzel zzelVar) {
        this.f20443a = zzelVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f20443a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int a;
        Map c = this.f20443a.m23869c();
        if (c != null) {
            return c.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            a = this.f20443a.m23876a(entry.getKey());
            if (a != -1 && zzdu.m23899a(this.f20443a.f20431e[a], entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return this.f20443a.m23863g();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int l;
        Object obj2;
        Map c = this.f20443a.m23869c();
        if (c != null) {
            return c.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (this.f20443a.m23875b()) {
            return false;
        }
        l = this.f20443a.m23860l();
        Object key = entry.getKey();
        Object value = entry.getValue();
        obj2 = this.f20443a.f20428b;
        zzel zzelVar = this.f20443a;
        int a = zzes.m23852a(key, value, l, obj2, zzelVar.f20429c, zzelVar.f20430d, zzelVar.f20431e);
        if (a == -1) {
            return false;
        }
        this.f20443a.m23880a(a, l);
        zzel.m23866d(this.f20443a);
        this.f20443a.m23867d();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20443a.size();
    }
}
