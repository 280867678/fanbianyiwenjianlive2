package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Incorrect field signature: TK; */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gl */
/* loaded from: classes.dex */
public final class C3618gl implements Comparable<C3618gl>, Map.Entry<K, V> {

    /* renamed from: a */
    private final Comparable f22246a;

    /* renamed from: b */
    private V f22247b;

    /* renamed from: c */
    private final /* synthetic */ C3613gg f22248c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3618gl(C3613gg ggVar, Map.Entry<K, V> entry) {
        this(ggVar, (Comparable) entry.getKey(), entry.getValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public C3618gl(C3613gg ggVar, K k, V v) {
        this.f22248c = ggVar;
        this.f22246a = k;
        this.f22247b = v;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.f22247b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        this.f22248c.m20288f();
        V v2 = this.f22247b;
        this.f22247b = v;
        return v2;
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
        return m20283a(this.f22246a, entry.getKey()) && m20283a(this.f22247b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f22246a;
        int i = 0;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        V v = this.f22247b;
        if (v != 0) {
            i = v.hashCode();
        }
        return hashCode ^ i;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f22246a);
        String valueOf2 = String.valueOf(this.f22247b);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(valueOf2).length());
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        return sb.toString();
    }

    /* renamed from: a */
    private static boolean m20283a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f22246a;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(C3618gl glVar) {
        return ((Comparable) getKey()).compareTo((Comparable) glVar.getKey());
    }
}
