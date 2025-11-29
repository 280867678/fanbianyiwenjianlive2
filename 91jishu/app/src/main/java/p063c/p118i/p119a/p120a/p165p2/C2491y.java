package p063c.p118i.p119a.p120a.p165p2;

import android.util.SparseBooleanArray;

/* renamed from: c.i.a.a.p2.y */
/* loaded from: classes.dex */
public class C2491y {

    /* renamed from: a */
    private final SparseBooleanArray f10515a = new SparseBooleanArray();

    /* renamed from: a */
    public void m17267a(int i) {
        this.f10515a.append(i, true);
    }

    /* renamed from: b */
    public boolean mo17266b(int i) {
        return this.f10515a.get(i);
    }

    /* renamed from: c */
    public boolean mo17265c(int... iArr) {
        for (int i : iArr) {
            if (mo17266b(i)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public int mo17264d(int i) {
        C2445f.m17564a(i >= 0 && i < m17263e());
        return this.f10515a.keyAt(i);
    }

    /* renamed from: e */
    public int m17263e() {
        return this.f10515a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2491y) {
            return this.f10515a.equals(((C2491y) obj).f10515a);
        }
        return false;
    }

    public int hashCode() {
        return this.f10515a.hashCode();
    }
}
