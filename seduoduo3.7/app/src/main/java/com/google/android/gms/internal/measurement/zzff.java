package com.google.android.gms.internal.measurement;

import com.lody.virtual.remote.InstalledAppInfo;
import java.util.Iterator;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzff<E> extends zzex<E> implements Set<E> {

    /* renamed from: b */
    public transient zzew<E> f20467b;

    /* renamed from: a */
    public static int m23840a(int i) {
        int max = Math.max(i, 2);
        boolean z = true;
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1) << 1;
            while (highestOneBit * 0.7d < max) {
                highestOneBit <<= 1;
            }
            return highestOneBit;
        }
        if (max >= 1073741824) {
            z = false;
        }
        zzdw.m23893a(z, "collection too large");
        return InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
    }

    /* renamed from: b */
    public boolean mo23822b() {
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzff) || !mo23822b() || !((zzff) obj).mo23822b() || hashCode() == obj.hashCode()) {
            return zzfq.m23827a(this, obj);
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzfq.m23828a(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzex, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public /* synthetic */ Iterator iterator() {
        return iterator();
    }

    /* renamed from: m */
    public zzew<E> mo23829m() {
        zzew<E> zzewVar = this.f20467b;
        if (zzewVar != null) {
            return zzewVar;
        }
        zzew<E> n = mo23819n();
        this.f20467b = n;
        return n;
    }

    /* renamed from: n */
    public zzew<E> mo23819n() {
        return zzew.m23848a(toArray());
    }
}
