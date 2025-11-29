package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Incorrect field signature: TK; */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gl */
/* loaded from: classes.dex */
public final class C3255gl implements Comparable<C3255gl>, Map.Entry<K, V> {

    /* renamed from: a */
    private final Comparable f20220a;

    /* renamed from: b */
    private V f20221b;

    /* renamed from: c */
    private final /* synthetic */ C3250gg f20222c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3255gl(C3250gg ggVar, Map.Entry<K, V> entry) {
        this(ggVar, (Comparable) entry.getKey(), entry.getValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public C3255gl(C3250gg ggVar, K k, V v) {
        this.f20222c = ggVar;
        this.f20220a = k;
        this.f20221b = v;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.f20221b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        this.f20222c.m17703f();
        V v2 = this.f20221b;
        this.f20221b = v;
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
        return m17698a(this.f20220a, entry.getKey()) && m17698a(this.f20221b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f20220a;
        int i = 0;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        V v = this.f20221b;
        if (v != 0) {
            i = v.hashCode();
        }
        return hashCode ^ i;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f20220a);
        String valueOf2 = String.valueOf(this.f20221b);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(valueOf2).length());
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        return sb.toString();
    }

    /* renamed from: a */
    private static boolean m17698a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f20220a;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(C3255gl glVar) {
        return ((Comparable) getKey()).compareTo((Comparable) glVar.getKey());
    }
}
