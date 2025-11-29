package tencent.p465o7;

import java.util.Map;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.o9 */
/* loaded from: classes.dex */
public final class C3886o9 implements Map.Entry, Comparable {

    /* renamed from: a */
    public final Comparable f15987a;

    /* renamed from: b */
    public Object f15988b;

    /* renamed from: c */
    public final /* synthetic */ C3931r9 f15989c;

    public C3886o9(C3931r9 r9Var, Comparable comparable, Object obj) {
        this.f15989c = r9Var;
        this.f15987a = comparable;
        this.f15988b = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f15987a.compareTo(((C3886o9) obj).f15987a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Comparable comparable = this.f15987a;
        Object key = entry.getKey();
        if (comparable == null) {
            z = key == null;
        } else {
            z = comparable.equals(key);
        }
        if (z) {
            Object obj2 = this.f15988b;
            Object value = entry.getValue();
            if (obj2 == null) {
                z2 = value == null;
            } else {
                z2 = obj2.equals(value);
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f15987a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f15988b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f15987a;
        int i = 0;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f15988b;
        if (obj != null) {
            i = obj.hashCode();
        }
        return hashCode ^ i;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C3931r9 r9Var = this.f15989c;
        int i = C3931r9.f16047g;
        r9Var.m5731h();
        Object obj2 = this.f15988b;
        this.f15988b = obj;
        return obj2;
    }

    public final String toString() {
        return outline.m3661E(String.valueOf(this.f15987a), "=", String.valueOf(this.f15988b));
    }
}
