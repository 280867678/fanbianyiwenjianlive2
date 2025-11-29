package p063c.p120j.p121a.p122a.p167p2;

import android.util.SparseBooleanArray;

/* renamed from: c.j.a.a.p2.y */
/* loaded from: classes.dex */
public class C2515y {

    /* renamed from: a */
    private final SparseBooleanArray f10543a = new SparseBooleanArray();

    /* renamed from: a */
    public void m18274a(int i) {
        this.f10543a.append(i, true);
    }

    /* renamed from: b */
    public boolean mo18273b(int i) {
        return this.f10543a.get(i);
    }

    /* renamed from: c */
    public boolean mo18272c(int... iArr) {
        for (int i : iArr) {
            if (mo18273b(i)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public int mo18271d(int i) {
        C2469f.m18571a(i >= 0 && i < m18270e());
        return this.f10543a.keyAt(i);
    }

    /* renamed from: e */
    public int m18270e() {
        return this.f10543a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2515y) {
            return this.f10543a.equals(((C2515y) obj).f10543a);
        }
        return false;
    }

    public int hashCode() {
        return this.f10543a.hashCode();
    }
}
