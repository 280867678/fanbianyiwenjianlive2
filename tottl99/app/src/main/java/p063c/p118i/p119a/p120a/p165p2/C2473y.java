package p063c.p118i.p119a.p120a.p165p2;

import android.util.SparseBooleanArray;

/* renamed from: c.i.a.a.p2.y */
/* loaded from: classes.dex */
public class C2473y {

    /* renamed from: a */
    private final SparseBooleanArray f10509a = new SparseBooleanArray();

    /* renamed from: a */
    public void mo8991a(int i) {
        this.f10509a.append(i, true);
    }

    /* renamed from: b */
    public boolean mo7128b(int i) {
        return this.f10509a.get(i);
    }

    /* renamed from: c */
    public boolean mo8262c(int... iArr) {
        for (int i : iArr) {
            if (mo7128b(i)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public int mo7129d(int i) {
        C2427f.m11762a(i >= 0 && i < mo8992e());
        return this.f10509a.keyAt(i);
    }

    /* renamed from: e */
    public int mo8992e() {
        return this.f10509a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2473y) {
            return this.f10509a.equals(((C2473y) obj).f10509a);
        }
        return false;
    }

    public int hashCode() {
        return this.f10509a.hashCode();
    }
}
