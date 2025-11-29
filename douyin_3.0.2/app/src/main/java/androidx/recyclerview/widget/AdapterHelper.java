package androidx.recyclerview.widget;

import androidx.core.p029h.C0414h;
import androidx.recyclerview.widget.OpReorderer;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.a */
/* loaded from: classes.dex */
public class AdapterHelper implements OpReorderer.AbstractC0905a {

    /* renamed from: a */
    static final int f6349a = 0;

    /* renamed from: b */
    static final int f6350b = 1;

    /* renamed from: i */
    private static final boolean f6351i = false;

    /* renamed from: j */
    private static final String f6352j = "AHT";

    /* renamed from: c */
    final ArrayList<C0841b> f6353c;

    /* renamed from: d */
    final ArrayList<C0841b> f6354d;

    /* renamed from: e */
    final AbstractC0840a f6355e;

    /* renamed from: f */
    Runnable f6356f;

    /* renamed from: g */
    final boolean f6357g;

    /* renamed from: h */
    final OpReorderer f6358h;

    /* renamed from: k */
    private C0414h.AbstractC0415a<C0841b> f6359k;

    /* renamed from: l */
    private int f6360l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdapterHelper.java */
    /* renamed from: androidx.recyclerview.widget.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0840a {
        /* renamed from: a */
        RecyclerView.AbstractC0832u mo32380a(int i);

        /* renamed from: a */
        void mo32379a(int i, int i2);

        /* renamed from: a */
        void mo32378a(int i, int i2, Object obj);

        /* renamed from: a */
        void mo32377a(C0841b bVar);

        /* renamed from: b */
        void mo32376b(int i, int i2);

        /* renamed from: b */
        void mo32375b(C0841b bVar);

        /* renamed from: c */
        void mo32374c(int i, int i2);

        /* renamed from: d */
        void mo32373d(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AdapterHelper(AbstractC0840a aVar) {
        this(aVar, false);
    }

    AdapterHelper(AbstractC0840a aVar, boolean z) {
        this.f6359k = new C0414h.C0416b(30);
        this.f6353c = new ArrayList<>();
        this.f6354d = new ArrayList<>();
        this.f6360l = 0;
        this.f6355e = aVar;
        this.f6357g = z;
        this.f6358h = new OpReorderer(this);
    }

    /* renamed from: a */
    AdapterHelper m32398a(C0841b... bVarArr) {
        Collections.addAll(this.f6353c, bVarArr);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32405a() {
        m32399a(this.f6353c);
        m32399a(this.f6354d);
        this.f6360l = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m32397b() {
        this.f6358h.m31992a(this.f6353c);
        int size = this.f6353c.size();
        for (int i = 0; i < size; i++) {
            C0841b bVar = this.f6353c.get(i);
            int i2 = bVar.f6366f;
            if (i2 == 4) {
                m32386d(bVar);
            } else if (i2 != 8) {
                switch (i2) {
                    case 1:
                        m32382f(bVar);
                        break;
                    case 2:
                        m32390c(bVar);
                        break;
                }
            } else {
                m32394b(bVar);
            }
            Runnable runnable = this.f6356f;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f6353c.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m32393c() {
        int size = this.f6354d.size();
        for (int i = 0; i < size; i++) {
            this.f6355e.mo32375b(this.f6354d.get(i));
        }
        m32399a(this.f6354d);
        this.f6360l = 0;
    }

    /* renamed from: b */
    private void m32394b(C0841b bVar) {
        m32381g(bVar);
    }

    /* renamed from: c */
    private void m32390c(C0841b bVar) {
        boolean z;
        int i = bVar.f6367g;
        int i2 = bVar.f6367g + bVar.f6369i;
        int i3 = bVar.f6367g;
        int i4 = 0;
        char c = 65535;
        while (i3 < i2) {
            if (this.f6355e.mo32380a(i3) != null || m32388d(i3)) {
                if (c == 0) {
                    m32384e(mo31986a(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 1;
            } else {
                if (c == 1) {
                    m32381g(mo31986a(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
        }
        if (i4 != bVar.f6369i) {
            mo31985a(bVar);
            bVar = mo31986a(2, i, i4, null);
        }
        if (c == 0) {
            m32384e(bVar);
        } else {
            m32381g(bVar);
        }
    }

    /* renamed from: d */
    private void m32386d(C0841b bVar) {
        int i = bVar.f6367g;
        int i2 = bVar.f6367g + bVar.f6369i;
        int i3 = i;
        int i4 = 0;
        char c = 65535;
        for (int i5 = bVar.f6367g; i5 < i2; i5++) {
            if (this.f6355e.mo32380a(i5) != null || m32388d(i5)) {
                if (c == 0) {
                    m32384e(mo31986a(4, i3, i4, bVar.f6368h));
                    i3 = i5;
                    i4 = 0;
                }
                c = 1;
            } else {
                if (c == 1) {
                    m32381g(mo31986a(4, i3, i4, bVar.f6368h));
                    i3 = i5;
                    i4 = 0;
                }
                c = 0;
            }
            i4++;
        }
        if (i4 != bVar.f6369i) {
            Object obj = bVar.f6368h;
            mo31985a(bVar);
            bVar = mo31986a(4, i3, i4, obj);
        }
        if (c == 0) {
            m32384e(bVar);
        } else {
            m32381g(bVar);
        }
    }

    /* renamed from: e */
    private void m32384e(C0841b bVar) {
        int i;
        if (bVar.f6366f == 1 || bVar.f6366f == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int d = m32387d(bVar.f6367g, bVar.f6366f);
        int i2 = bVar.f6367g;
        int i3 = bVar.f6366f;
        if (i3 == 2) {
            i = 0;
        } else if (i3 == 4) {
            i = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + bVar);
        }
        int i4 = i2;
        int i5 = 1;
        for (int i6 = 1; i6 < bVar.f6369i; i6++) {
            int d2 = m32387d(bVar.f6367g + (i * i6), bVar.f6366f);
            int i7 = bVar.f6366f;
            if (i7 != 2 ? i7 != 4 ? false : d2 == d + 1 : d2 == d) {
                i5++;
            } else {
                C0841b a = mo31986a(bVar.f6366f, d, i5, bVar.f6368h);
                m32400a(a, i4);
                mo31985a(a);
                if (bVar.f6366f == 4) {
                    i4 += i5;
                }
                d = d2;
                i5 = 1;
            }
        }
        Object obj = bVar.f6368h;
        mo31985a(bVar);
        if (i5 > 0) {
            C0841b a2 = mo31986a(bVar.f6366f, d, i5, obj);
            m32400a(a2, i4);
            mo31985a(a2);
        }
    }

    /* renamed from: a */
    void m32400a(C0841b bVar, int i) {
        this.f6355e.mo32377a(bVar);
        int i2 = bVar.f6366f;
        if (i2 == 2) {
            this.f6355e.mo32379a(i, bVar.f6369i);
        } else if (i2 == 4) {
            this.f6355e.mo32378a(i, bVar.f6369i, bVar.f6368h);
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    /* renamed from: d */
    private int m32387d(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.f6354d.size() - 1; size >= 0; size--) {
            C0841b bVar = this.f6354d.get(size);
            if (bVar.f6366f == 8) {
                if (bVar.f6367g < bVar.f6369i) {
                    i4 = bVar.f6367g;
                    i3 = bVar.f6369i;
                } else {
                    i4 = bVar.f6369i;
                    i3 = bVar.f6367g;
                }
                if (i < i4 || i > i3) {
                    if (i < bVar.f6367g) {
                        if (i2 == 1) {
                            bVar.f6367g++;
                            bVar.f6369i++;
                        } else if (i2 == 2) {
                            bVar.f6367g--;
                            bVar.f6369i--;
                        }
                    }
                } else if (i4 == bVar.f6367g) {
                    if (i2 == 1) {
                        bVar.f6369i++;
                    } else if (i2 == 2) {
                        bVar.f6369i--;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        bVar.f6367g++;
                    } else if (i2 == 2) {
                        bVar.f6367g--;
                    }
                    i--;
                }
            } else if (bVar.f6367g <= i) {
                if (bVar.f6366f == 1) {
                    i -= bVar.f6369i;
                } else if (bVar.f6366f == 2) {
                    i += bVar.f6369i;
                }
            } else if (i2 == 1) {
                bVar.f6367g++;
            } else if (i2 == 2) {
                bVar.f6367g--;
            }
        }
        for (int size2 = this.f6354d.size() - 1; size2 >= 0; size2--) {
            C0841b bVar2 = this.f6354d.get(size2);
            if (bVar2.f6366f == 8) {
                if (bVar2.f6369i == bVar2.f6367g || bVar2.f6369i < 0) {
                    this.f6354d.remove(size2);
                    mo31985a(bVar2);
                }
            } else if (bVar2.f6369i <= 0) {
                this.f6354d.remove(size2);
                mo31985a(bVar2);
            }
        }
        return i;
    }

    /* renamed from: d */
    private boolean m32388d(int i) {
        int size = this.f6354d.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0841b bVar = this.f6354d.get(i2);
            if (bVar.f6366f == 8) {
                if (m32403a(bVar.f6369i, i2 + 1) == i) {
                    return true;
                }
            } else if (bVar.f6366f == 1) {
                int i3 = bVar.f6367g + bVar.f6369i;
                for (int i4 = bVar.f6367g; i4 < i3; i4++) {
                    if (m32403a(i4, i2 + 1) == i) {
                        return true;
                    }
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: f */
    private void m32382f(C0841b bVar) {
        m32381g(bVar);
    }

    /* renamed from: g */
    private void m32381g(C0841b bVar) {
        this.f6354d.add(bVar);
        int i = bVar.f6366f;
        if (i == 4) {
            this.f6355e.mo32378a(bVar.f6367g, bVar.f6369i, bVar.f6368h);
        } else if (i != 8) {
            switch (i) {
                case 1:
                    this.f6355e.mo32374c(bVar.f6367g, bVar.f6369i);
                    return;
                case 2:
                    this.f6355e.mo32376b(bVar.f6367g, bVar.f6369i);
                    return;
                default:
                    throw new IllegalArgumentException("Unknown update op type for " + bVar);
            }
        } else {
            this.f6355e.mo32373d(bVar.f6367g, bVar.f6369i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m32389d() {
        return this.f6353c.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m32404a(int i) {
        return (i & this.f6360l) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m32396b(int i) {
        return m32403a(i, 0);
    }

    /* renamed from: a */
    int m32403a(int i, int i2) {
        int size = this.f6354d.size();
        while (i2 < size) {
            C0841b bVar = this.f6354d.get(i2);
            if (bVar.f6366f == 8) {
                if (bVar.f6367g == i) {
                    i = bVar.f6369i;
                } else {
                    if (bVar.f6367g < i) {
                        i--;
                    }
                    if (bVar.f6369i <= i) {
                        i++;
                    }
                }
            } else if (bVar.f6367g > i) {
                continue;
            } else if (bVar.f6366f == 2) {
                if (i < bVar.f6367g + bVar.f6369i) {
                    return -1;
                }
                i -= bVar.f6369i;
            } else if (bVar.f6366f == 1) {
                i += bVar.f6369i;
            }
            i2++;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m32401a(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.f6353c.add(mo31986a(4, i, i2, obj));
        this.f6360l |= 4;
        return this.f6353c.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m32395b(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f6353c.add(mo31986a(1, i, i2, null));
        this.f6360l |= 1;
        return this.f6353c.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m32391c(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f6353c.add(mo31986a(2, i, i2, null));
        this.f6360l |= 2;
        return this.f6353c.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m32402a(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 == 1) {
            this.f6353c.add(mo31986a(8, i, i2, null));
            this.f6360l |= 8;
            return this.f6353c.size() == 1;
        }
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m32385e() {
        m32393c();
        int size = this.f6353c.size();
        for (int i = 0; i < size; i++) {
            C0841b bVar = this.f6353c.get(i);
            int i2 = bVar.f6366f;
            if (i2 == 4) {
                this.f6355e.mo32375b(bVar);
                this.f6355e.mo32378a(bVar.f6367g, bVar.f6369i, bVar.f6368h);
            } else if (i2 != 8) {
                switch (i2) {
                    case 1:
                        this.f6355e.mo32375b(bVar);
                        this.f6355e.mo32374c(bVar.f6367g, bVar.f6369i);
                        break;
                    case 2:
                        this.f6355e.mo32375b(bVar);
                        this.f6355e.mo32379a(bVar.f6367g, bVar.f6369i);
                        break;
                }
            } else {
                this.f6355e.mo32375b(bVar);
                this.f6355e.mo32373d(bVar.f6367g, bVar.f6369i);
            }
            Runnable runnable = this.f6356f;
            if (runnable != null) {
                runnable.run();
            }
        }
        m32399a(this.f6353c);
        this.f6360l = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0047, code lost:
        continue;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m32392c(int r6) {
        /*
            r5 = this;
            java.util.ArrayList<androidx.recyclerview.widget.a$b> r0 = r5.f6353c
            int r0 = r0.size()
            r1 = 0
        L_0x0007:
            if (r1 >= r0) goto L_0x004a
            java.util.ArrayList<androidx.recyclerview.widget.a$b> r2 = r5.f6353c
            java.lang.Object r2 = r2.get(r1)
            androidx.recyclerview.widget.a$b r2 = (androidx.recyclerview.widget.AdapterHelper.C0841b) r2
            int r3 = r2.f6366f
            r4 = 8
            if (r3 == r4) goto L_0x0034
            switch(r3) {
                case 1: goto L_0x002c;
                case 2: goto L_0x001b;
                default: goto L_0x001a;
            }
        L_0x001a:
            goto L_0x0047
        L_0x001b:
            int r3 = r2.f6367g
            if (r3 > r6) goto L_0x0047
            int r3 = r2.f6367g
            int r4 = r2.f6369i
            int r3 = r3 + r4
            if (r3 <= r6) goto L_0x0028
            r6 = -1
            return r6
        L_0x0028:
            int r2 = r2.f6369i
            int r6 = r6 - r2
            goto L_0x0047
        L_0x002c:
            int r3 = r2.f6367g
            if (r3 > r6) goto L_0x0047
            int r2 = r2.f6369i
            int r6 = r6 + r2
            goto L_0x0047
        L_0x0034:
            int r3 = r2.f6367g
            if (r3 != r6) goto L_0x003b
            int r6 = r2.f6369i
            goto L_0x0047
        L_0x003b:
            int r3 = r2.f6367g
            if (r3 >= r6) goto L_0x0041
            int r6 = r6 + (-1)
        L_0x0041:
            int r2 = r2.f6369i
            if (r2 > r6) goto L_0x0047
            int r6 = r6 + 1
        L_0x0047:
            int r1 = r1 + 1
            goto L_0x0007
        L_0x004a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.m32392c(int):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m32383f() {
        return !this.f6354d.isEmpty() && !this.f6353c.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdapterHelper.java */
    /* renamed from: androidx.recyclerview.widget.a$b */
    /* loaded from: classes.dex */
    public static class C0841b {

        /* renamed from: a */
        static final int f6361a = 1;

        /* renamed from: b */
        static final int f6362b = 2;

        /* renamed from: c */
        static final int f6363c = 4;

        /* renamed from: d */
        static final int f6364d = 8;

        /* renamed from: e */
        static final int f6365e = 30;

        /* renamed from: f */
        int f6366f;

        /* renamed from: g */
        int f6367g;

        /* renamed from: h */
        Object f6368h;

        /* renamed from: i */
        int f6369i;

        C0841b(int i, int i2, int i3, Object obj) {
            this.f6366f = i;
            this.f6367g = i2;
            this.f6369i = i3;
            this.f6368h = obj;
        }

        /* renamed from: a */
        String m32372a() {
            int i = this.f6366f;
            if (i == 4) {
                return "up";
            }
            if (i == 8) {
                return "mv";
            }
            switch (i) {
                case 1:
                    return "add";
                case 2:
                    return "rm";
                default:
                    return "??";
            }
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m32372a() + ",s:" + this.f6367g + "c:" + this.f6369i + ",p:" + this.f6368h + "]";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0841b bVar = (C0841b) obj;
            int i = this.f6366f;
            if (i != bVar.f6366f) {
                return false;
            }
            if (i == 8 && Math.abs(this.f6369i - this.f6367g) == 1 && this.f6369i == bVar.f6367g && this.f6367g == bVar.f6369i) {
                return true;
            }
            if (this.f6369i != bVar.f6369i || this.f6367g != bVar.f6367g) {
                return false;
            }
            Object obj2 = this.f6368h;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f6368h)) {
                    return false;
                }
            } else if (bVar.f6368h != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f6366f * 31) + this.f6367g) * 31) + this.f6369i;
        }
    }

    @Override // androidx.recyclerview.widget.OpReorderer.AbstractC0905a
    /* renamed from: a */
    public C0841b mo31986a(int i, int i2, int i3, Object obj) {
        C0841b a = this.f6359k.mo24236a();
        if (a == null) {
            return new C0841b(i, i2, i3, obj);
        }
        a.f6366f = i;
        a.f6367g = i2;
        a.f6369i = i3;
        a.f6368h = obj;
        return a;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.AbstractC0905a
    /* renamed from: a */
    public void mo31985a(C0841b bVar) {
        if (!this.f6357g) {
            bVar.f6368h = null;
            this.f6359k.mo24235a(bVar);
        }
    }

    /* renamed from: a */
    void m32399a(List<C0841b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mo31985a(list.get(i));
        }
        list.clear();
    }
}
