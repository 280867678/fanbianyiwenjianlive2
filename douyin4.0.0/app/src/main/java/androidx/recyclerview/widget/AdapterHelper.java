package androidx.recyclerview.widget;

import androidx.core.p032h.C0534h;
import androidx.recyclerview.widget.OpReorderer;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.a */
/* loaded from: classes.dex */
public final class AdapterHelper implements OpReorderer.AbstractC1052a {

    /* renamed from: a */
    static final int f7615a = 0;

    /* renamed from: b */
    static final int f7616b = 1;

    /* renamed from: i */
    private static final boolean f7617i = false;

    /* renamed from: j */
    private static final String f7618j = "AHT";

    /* renamed from: c */
    final ArrayList<C0968b> f7619c;

    /* renamed from: d */
    final ArrayList<C0968b> f7620d;

    /* renamed from: e */
    final AbstractC0967a f7621e;

    /* renamed from: f */
    Runnable f7622f;

    /* renamed from: g */
    final boolean f7623g;

    /* renamed from: h */
    final OpReorderer f7624h;

    /* renamed from: k */
    private C0534h.AbstractC0535a<C0968b> f7625k;

    /* renamed from: l */
    private int f7626l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdapterHelper.java */
    /* renamed from: androidx.recyclerview.widget.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0967a {
        /* renamed from: a */
        RecyclerView.AbstractC0959t mo36457a(int i);

        /* renamed from: a */
        void mo36456a(int i, int i2);

        /* renamed from: a */
        void mo36455a(int i, int i2, Object obj);

        /* renamed from: a */
        void mo36454a(C0968b bVar);

        /* renamed from: b */
        void mo36453b(int i, int i2);

        /* renamed from: b */
        void mo36452b(C0968b bVar);

        /* renamed from: c */
        void mo36451c(int i, int i2);

        /* renamed from: d */
        void mo36450d(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AdapterHelper(AbstractC0967a aVar) {
        this(aVar, false);
    }

    AdapterHelper(AbstractC0967a aVar, boolean z) {
        this.f7625k = new C0534h.C0536b(30);
        this.f7619c = new ArrayList<>();
        this.f7620d = new ArrayList<>();
        this.f7626l = 0;
        this.f7621e = aVar;
        this.f7623g = z;
        this.f7624h = new OpReorderer(this);
    }

    /* renamed from: a */
    AdapterHelper m36475a(C0968b... bVarArr) {
        Collections.addAll(this.f7619c, bVarArr);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36482a() {
        m36476a(this.f7619c);
        m36476a(this.f7620d);
        this.f7626l = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m36474b() {
        this.f7624h.m36028a(this.f7619c);
        int size = this.f7619c.size();
        for (int i = 0; i < size; i++) {
            C0968b bVar = this.f7619c.get(i);
            int i2 = bVar.f7632f;
            if (i2 == 4) {
                m36463d(bVar);
            } else if (i2 != 8) {
                switch (i2) {
                    case 1:
                        m36459f(bVar);
                        break;
                    case 2:
                        m36467c(bVar);
                        break;
                }
            } else {
                m36471b(bVar);
            }
            Runnable runnable = this.f7622f;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f7619c.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m36470c() {
        int size = this.f7620d.size();
        for (int i = 0; i < size; i++) {
            this.f7621e.mo36452b(this.f7620d.get(i));
        }
        m36476a(this.f7620d);
        this.f7626l = 0;
    }

    /* renamed from: b */
    private void m36471b(C0968b bVar) {
        m36458g(bVar);
    }

    /* renamed from: c */
    private void m36467c(C0968b bVar) {
        boolean z;
        int i = bVar.f7633g;
        int i2 = bVar.f7633g + bVar.f7635i;
        int i3 = bVar.f7633g;
        int i4 = 0;
        char c = 65535;
        while (i3 < i2) {
            if (this.f7621e.mo36457a(i3) != null || m36465d(i3)) {
                if (c == 0) {
                    m36461e(mo36022a(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 1;
            } else {
                if (c == 1) {
                    m36458g(mo36022a(2, i, i4, null));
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
        if (i4 != bVar.f7635i) {
            mo36021a(bVar);
            bVar = mo36022a(2, i, i4, null);
        }
        if (c == 0) {
            m36461e(bVar);
        } else {
            m36458g(bVar);
        }
    }

    /* renamed from: d */
    private void m36463d(C0968b bVar) {
        int i = bVar.f7633g;
        int i2 = bVar.f7633g + bVar.f7635i;
        int i3 = i;
        int i4 = 0;
        char c = 65535;
        for (int i5 = bVar.f7633g; i5 < i2; i5++) {
            if (this.f7621e.mo36457a(i5) != null || m36465d(i5)) {
                if (c == 0) {
                    m36461e(mo36022a(4, i3, i4, bVar.f7634h));
                    i3 = i5;
                    i4 = 0;
                }
                c = 1;
            } else {
                if (c == 1) {
                    m36458g(mo36022a(4, i3, i4, bVar.f7634h));
                    i3 = i5;
                    i4 = 0;
                }
                c = 0;
            }
            i4++;
        }
        if (i4 != bVar.f7635i) {
            Object obj = bVar.f7634h;
            mo36021a(bVar);
            bVar = mo36022a(4, i3, i4, obj);
        }
        if (c == 0) {
            m36461e(bVar);
        } else {
            m36458g(bVar);
        }
    }

    /* renamed from: e */
    private void m36461e(C0968b bVar) {
        int i;
        if (bVar.f7632f == 1 || bVar.f7632f == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int d = m36464d(bVar.f7633g, bVar.f7632f);
        int i2 = bVar.f7633g;
        int i3 = bVar.f7632f;
        if (i3 == 2) {
            i = 0;
        } else if (i3 == 4) {
            i = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + bVar);
        }
        int i4 = i2;
        int i5 = 1;
        for (int i6 = 1; i6 < bVar.f7635i; i6++) {
            int d2 = m36464d(bVar.f7633g + (i * i6), bVar.f7632f);
            int i7 = bVar.f7632f;
            if (i7 != 2 ? i7 != 4 ? false : d2 == d + 1 : d2 == d) {
                i5++;
            } else {
                C0968b a = mo36022a(bVar.f7632f, d, i5, bVar.f7634h);
                m36477a(a, i4);
                mo36021a(a);
                if (bVar.f7632f == 4) {
                    i4 += i5;
                }
                d = d2;
                i5 = 1;
            }
        }
        Object obj = bVar.f7634h;
        mo36021a(bVar);
        if (i5 > 0) {
            C0968b a2 = mo36022a(bVar.f7632f, d, i5, obj);
            m36477a(a2, i4);
            mo36021a(a2);
        }
    }

    /* renamed from: a */
    void m36477a(C0968b bVar, int i) {
        this.f7621e.mo36454a(bVar);
        int i2 = bVar.f7632f;
        if (i2 == 2) {
            this.f7621e.mo36456a(i, bVar.f7635i);
        } else if (i2 == 4) {
            this.f7621e.mo36455a(i, bVar.f7635i, bVar.f7634h);
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    /* renamed from: d */
    private int m36464d(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.f7620d.size() - 1; size >= 0; size--) {
            C0968b bVar = this.f7620d.get(size);
            if (bVar.f7632f == 8) {
                if (bVar.f7633g < bVar.f7635i) {
                    i4 = bVar.f7633g;
                    i3 = bVar.f7635i;
                } else {
                    i4 = bVar.f7635i;
                    i3 = bVar.f7633g;
                }
                if (i < i4 || i > i3) {
                    if (i < bVar.f7633g) {
                        if (i2 == 1) {
                            bVar.f7633g++;
                            bVar.f7635i++;
                        } else if (i2 == 2) {
                            bVar.f7633g--;
                            bVar.f7635i--;
                        }
                    }
                } else if (i4 == bVar.f7633g) {
                    if (i2 == 1) {
                        bVar.f7635i++;
                    } else if (i2 == 2) {
                        bVar.f7635i--;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        bVar.f7633g++;
                    } else if (i2 == 2) {
                        bVar.f7633g--;
                    }
                    i--;
                }
            } else if (bVar.f7633g <= i) {
                if (bVar.f7632f == 1) {
                    i -= bVar.f7635i;
                } else if (bVar.f7632f == 2) {
                    i += bVar.f7635i;
                }
            } else if (i2 == 1) {
                bVar.f7633g++;
            } else if (i2 == 2) {
                bVar.f7633g--;
            }
        }
        for (int size2 = this.f7620d.size() - 1; size2 >= 0; size2--) {
            C0968b bVar2 = this.f7620d.get(size2);
            if (bVar2.f7632f == 8) {
                if (bVar2.f7635i == bVar2.f7633g || bVar2.f7635i < 0) {
                    this.f7620d.remove(size2);
                    mo36021a(bVar2);
                }
            } else if (bVar2.f7635i <= 0) {
                this.f7620d.remove(size2);
                mo36021a(bVar2);
            }
        }
        return i;
    }

    /* renamed from: d */
    private boolean m36465d(int i) {
        int size = this.f7620d.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0968b bVar = this.f7620d.get(i2);
            if (bVar.f7632f == 8) {
                if (m36480a(bVar.f7635i, i2 + 1) == i) {
                    return true;
                }
            } else if (bVar.f7632f == 1) {
                int i3 = bVar.f7633g + bVar.f7635i;
                for (int i4 = bVar.f7633g; i4 < i3; i4++) {
                    if (m36480a(i4, i2 + 1) == i) {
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
    private void m36459f(C0968b bVar) {
        m36458g(bVar);
    }

    /* renamed from: g */
    private void m36458g(C0968b bVar) {
        this.f7620d.add(bVar);
        int i = bVar.f7632f;
        if (i == 4) {
            this.f7621e.mo36455a(bVar.f7633g, bVar.f7635i, bVar.f7634h);
        } else if (i != 8) {
            switch (i) {
                case 1:
                    this.f7621e.mo36451c(bVar.f7633g, bVar.f7635i);
                    return;
                case 2:
                    this.f7621e.mo36453b(bVar.f7633g, bVar.f7635i);
                    return;
                default:
                    throw new IllegalArgumentException("Unknown update op type for " + bVar);
            }
        } else {
            this.f7621e.mo36450d(bVar.f7633g, bVar.f7635i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m36466d() {
        return this.f7619c.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m36481a(int i) {
        return (i & this.f7626l) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m36473b(int i) {
        return m36480a(i, 0);
    }

    /* renamed from: a */
    int m36480a(int i, int i2) {
        int size = this.f7620d.size();
        while (i2 < size) {
            C0968b bVar = this.f7620d.get(i2);
            if (bVar.f7632f == 8) {
                if (bVar.f7633g == i) {
                    i = bVar.f7635i;
                } else {
                    if (bVar.f7633g < i) {
                        i--;
                    }
                    if (bVar.f7635i <= i) {
                        i++;
                    }
                }
            } else if (bVar.f7633g > i) {
                continue;
            } else if (bVar.f7632f == 2) {
                if (i < bVar.f7633g + bVar.f7635i) {
                    return -1;
                }
                i -= bVar.f7635i;
            } else if (bVar.f7632f == 1) {
                i += bVar.f7635i;
            }
            i2++;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m36478a(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.f7619c.add(mo36022a(4, i, i2, obj));
        this.f7626l |= 4;
        return this.f7619c.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m36472b(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f7619c.add(mo36022a(1, i, i2, null));
        this.f7626l |= 1;
        return this.f7619c.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m36468c(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f7619c.add(mo36022a(2, i, i2, null));
        this.f7626l |= 2;
        return this.f7619c.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m36479a(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 == 1) {
            this.f7619c.add(mo36022a(8, i, i2, null));
            this.f7626l |= 8;
            return this.f7619c.size() == 1;
        }
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m36462e() {
        m36470c();
        int size = this.f7619c.size();
        for (int i = 0; i < size; i++) {
            C0968b bVar = this.f7619c.get(i);
            int i2 = bVar.f7632f;
            if (i2 == 4) {
                this.f7621e.mo36452b(bVar);
                this.f7621e.mo36455a(bVar.f7633g, bVar.f7635i, bVar.f7634h);
            } else if (i2 != 8) {
                switch (i2) {
                    case 1:
                        this.f7621e.mo36452b(bVar);
                        this.f7621e.mo36451c(bVar.f7633g, bVar.f7635i);
                        break;
                    case 2:
                        this.f7621e.mo36452b(bVar);
                        this.f7621e.mo36456a(bVar.f7633g, bVar.f7635i);
                        break;
                }
            } else {
                this.f7621e.mo36452b(bVar);
                this.f7621e.mo36450d(bVar.f7633g, bVar.f7635i);
            }
            Runnable runnable = this.f7622f;
            if (runnable != null) {
                runnable.run();
            }
        }
        m36476a(this.f7619c);
        this.f7626l = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0047, code lost:
        continue;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m36469c(int r6) {
        /*
            r5 = this;
            java.util.ArrayList<androidx.recyclerview.widget.a$b> r0 = r5.f7619c
            int r0 = r0.size()
            r1 = 0
        L_0x0007:
            if (r1 >= r0) goto L_0x004a
            java.util.ArrayList<androidx.recyclerview.widget.a$b> r2 = r5.f7619c
            java.lang.Object r2 = r2.get(r1)
            androidx.recyclerview.widget.a$b r2 = (androidx.recyclerview.widget.AdapterHelper.C0968b) r2
            int r3 = r2.f7632f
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
            int r3 = r2.f7633g
            if (r3 > r6) goto L_0x0047
            int r3 = r2.f7633g
            int r4 = r2.f7635i
            int r3 = r3 + r4
            if (r3 <= r6) goto L_0x0028
            r6 = -1
            return r6
        L_0x0028:
            int r2 = r2.f7635i
            int r6 = r6 - r2
            goto L_0x0047
        L_0x002c:
            int r3 = r2.f7633g
            if (r3 > r6) goto L_0x0047
            int r2 = r2.f7635i
            int r6 = r6 + r2
            goto L_0x0047
        L_0x0034:
            int r3 = r2.f7633g
            if (r3 != r6) goto L_0x003b
            int r6 = r2.f7635i
            goto L_0x0047
        L_0x003b:
            int r3 = r2.f7633g
            if (r3 >= r6) goto L_0x0041
            int r6 = r6 + (-1)
        L_0x0041:
            int r2 = r2.f7635i
            if (r2 > r6) goto L_0x0047
            int r6 = r6 + 1
        L_0x0047:
            int r1 = r1 + 1
            goto L_0x0007
        L_0x004a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.m36469c(int):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m36460f() {
        return !this.f7620d.isEmpty() && !this.f7619c.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdapterHelper.java */
    /* renamed from: androidx.recyclerview.widget.a$b */
    /* loaded from: classes.dex */
    public static final class C0968b {

        /* renamed from: a */
        static final int f7627a = 1;

        /* renamed from: b */
        static final int f7628b = 2;

        /* renamed from: c */
        static final int f7629c = 4;

        /* renamed from: d */
        static final int f7630d = 8;

        /* renamed from: e */
        static final int f7631e = 30;

        /* renamed from: f */
        int f7632f;

        /* renamed from: g */
        int f7633g;

        /* renamed from: h */
        Object f7634h;

        /* renamed from: i */
        int f7635i;

        C0968b(int i, int i2, int i3, Object obj) {
            this.f7632f = i;
            this.f7633g = i2;
            this.f7635i = i3;
            this.f7634h = obj;
        }

        /* renamed from: a */
        String m36449a() {
            int i = this.f7632f;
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
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m36449a() + ",s:" + this.f7633g + "c:" + this.f7635i + ",p:" + this.f7634h + "]";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0968b)) {
                return false;
            }
            C0968b bVar = (C0968b) obj;
            int i = this.f7632f;
            if (i != bVar.f7632f) {
                return false;
            }
            if (i == 8 && Math.abs(this.f7635i - this.f7633g) == 1 && this.f7635i == bVar.f7633g && this.f7633g == bVar.f7635i) {
                return true;
            }
            if (this.f7635i != bVar.f7635i || this.f7633g != bVar.f7633g) {
                return false;
            }
            Object obj2 = this.f7634h;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f7634h)) {
                    return false;
                }
            } else if (bVar.f7634h != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f7632f * 31) + this.f7633g) * 31) + this.f7635i;
        }
    }

    @Override // androidx.recyclerview.widget.OpReorderer.AbstractC1052a
    /* renamed from: a */
    public C0968b mo36022a(int i, int i2, int i3, Object obj) {
        C0968b a = this.f7625k.mo27369a();
        if (a == null) {
            return new C0968b(i, i2, i3, obj);
        }
        a.f7632f = i;
        a.f7633g = i2;
        a.f7635i = i3;
        a.f7634h = obj;
        return a;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.AbstractC1052a
    /* renamed from: a */
    public void mo36021a(C0968b bVar) {
        if (!this.f7623g) {
            bVar.f7634h = null;
            this.f7625k.mo27368a(bVar);
        }
    }

    /* renamed from: a */
    void m36476a(List<C0968b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mo36021a(list.get(i));
        }
        list.clear();
    }
}
