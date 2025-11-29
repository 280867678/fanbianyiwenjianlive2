package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX WARN: Incorrect field signature: TK; */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkf implements Comparable<zzkf>, Map.Entry<K, V> {

    /* renamed from: a */
    public final Comparable f20768a;

    /* renamed from: b */
    public V f20769b;

    /* renamed from: c */
    public final /* synthetic */ zzka f20770c;

    public zzkf(zzka zzkaVar, Map.Entry<K, V> entry) {
        this(zzkaVar, (Comparable) entry.getKey(), entry.getValue());
    }

    /* renamed from: a */
    public static boolean m23269a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(zzkf zzkfVar) {
        return ((Comparable) getKey()).compareTo((Comparable) zzkfVar.getKey());
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return m23269a(this.f20768a, entry.getKey()) && m23269a(this.f20769b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f20768a;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.f20769b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f20768a;
        int i = 0;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        V v = this.f20769b;
        if (v != 0) {
            i = v.hashCode();
        }
        return hashCode ^ i;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        this.f20770c.m23274f();
        V v2 = this.f20769b;
        this.f20769b = v;
        return v2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f20768a);
        String valueOf2 = String.valueOf(this.f20769b);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(valueOf2).length());
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzkf(zzka zzkaVar, K k, V v) {
        this.f20770c = zzkaVar;
        this.f20768a = k;
        this.f20769b = v;
    }
}
