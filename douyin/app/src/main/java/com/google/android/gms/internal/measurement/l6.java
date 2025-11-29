package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Incorrect field signature: TK; */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class l6 implements Comparable<l6>, Map.Entry<K, V> {
    private final Comparable o0;
    private V p0;
    private final /* synthetic */ g6 q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l6(g6 g6Var, Map.Entry<K, V> entry) {
        this(g6Var, (Comparable) entry.getKey(), entry.getValue());
    }

    private static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(l6 l6Var) {
        return ((Comparable) getKey()).compareTo((Comparable) l6Var.getKey());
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
        return a(this.o0, entry.getKey()) && a(this.p0, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.o0;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.p0;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.o0;
        int i = 0;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        V v = this.p0;
        if (v != 0) {
            i = v.hashCode();
        }
        return hashCode ^ i;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        this.q0.f();
        V v2 = this.p0;
        this.p0 = v;
        return v2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.o0);
        String valueOf2 = String.valueOf(this.p0);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(valueOf2).length());
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public l6(g6 g6Var, K k, V v) {
        this.q0 = g6Var;
        this.o0 = k;
        this.p0 = v;
    }
}
