package com.google.android.gms.internal.measurement;

import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzeq extends zzeh<K, V> {

    /* renamed from: a */
    public final K f20444a;

    /* renamed from: b */
    public int f20445b;

    /* renamed from: c */
    public final /* synthetic */ zzel f20446c;

    /* JADX WARN: Multi-variable type inference failed */
    public zzeq(zzel zzelVar, int i) {
        this.f20446c = zzelVar;
        this.f20444a = zzelVar.f20430d[i];
        this.f20445b = i;
    }

    /* renamed from: a */
    public final void m23857a() {
        int a;
        int i = this.f20445b;
        if (i == -1 || i >= this.f20446c.size() || !zzdu.m23899a(this.f20444a, this.f20446c.f20430d[this.f20445b])) {
            a = this.f20446c.m23876a(this.f20444a);
            this.f20445b = a;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzeh, java.util.Map.Entry
    public final K getKey() {
        return this.f20444a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [V, java.lang.Object] */
    @Override // com.google.android.gms.internal.measurement.zzeh, java.util.Map.Entry
    public final V getValue() {
        Map c = this.f20446c.m23869c();
        if (c != null) {
            return c.get(this.f20444a);
        }
        m23857a();
        int i = this.f20445b;
        if (i == -1) {
            return null;
        }
        return this.f20446c.f20431e[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [V, java.lang.Object] */
    @Override // com.google.android.gms.internal.measurement.zzeh, java.util.Map.Entry
    public final V setValue(V v) {
        Map c = this.f20446c.m23869c();
        if (c != null) {
            return c.put(this.f20444a, v);
        }
        m23857a();
        int i = this.f20445b;
        if (i == -1) {
            this.f20446c.put(this.f20444a, v);
            return null;
        }
        Object[] objArr = this.f20446c.f20431e;
        V v2 = objArr[i];
        objArr[i] = v;
        return v2;
    }
}
