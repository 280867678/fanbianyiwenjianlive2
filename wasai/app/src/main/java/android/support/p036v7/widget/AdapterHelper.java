package android.support.p036v7.widget;

import android.support.p025v4.p033f.C0357k;
import android.support.p036v7.widget.OpReorderer;
import android.support.p036v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.widget.e */
/* loaded from: classes.dex */
public class AdapterHelper implements OpReorderer.AbstractC0755a {

    /* renamed from: a */
    final ArrayList<C0790b> f4245a;

    /* renamed from: b */
    final ArrayList<C0790b> f4246b;

    /* renamed from: c */
    final AbstractC0789a f4247c;

    /* renamed from: d */
    Runnable f4248d;

    /* renamed from: e */
    final boolean f4249e;

    /* renamed from: f */
    final OpReorderer f4250f;

    /* renamed from: g */
    private C0357k.AbstractC0358a<C0790b> f4251g;

    /* renamed from: h */
    private int f4252h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdapterHelper.java */
    /* renamed from: android.support.v7.widget.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC0789a {
        /* renamed from: a */
        RecyclerView.AbstractC0681x mo21808a(int i);

        /* renamed from: a */
        void mo21807a(int i, int i2);

        /* renamed from: a */
        void mo21806a(int i, int i2, Object obj);

        /* renamed from: a */
        void mo21805a(C0790b bVar);

        /* renamed from: b */
        void mo21804b(int i, int i2);

        /* renamed from: b */
        void mo21803b(C0790b bVar);

        /* renamed from: c */
        void mo21802c(int i, int i2);

        /* renamed from: d */
        void mo21801d(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AdapterHelper(AbstractC0789a aVar) {
        this(aVar, false);
    }

    AdapterHelper(AbstractC0789a aVar, boolean z) {
        this.f4251g = new C0357k.C0359b(30);
        this.f4245a = new ArrayList<>();
        this.f4246b = new ArrayList<>();
        this.f4252h = 0;
        this.f4247c = aVar;
        this.f4249e = z;
        this.f4250f = new OpReorderer(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21834a() {
        m21826a(this.f4245a);
        m21826a(this.f4246b);
        this.f4252h = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m21825b() {
        this.f4250f.m22160a(this.f4245a);
        int size = this.f4245a.size();
        for (int i = 0; i < size; i++) {
            C0790b bVar = this.f4245a.get(i);
            int i2 = bVar.f4253a;
            if (i2 == 4) {
                m21814d(bVar);
            } else if (i2 != 8) {
                switch (i2) {
                    case 1:
                        m21810f(bVar);
                        break;
                    case 2:
                        m21818c(bVar);
                        break;
                }
            } else {
                m21822b(bVar);
            }
            Runnable runnable = this.f4248d;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f4245a.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m21821c() {
        int size = this.f4246b.size();
        for (int i = 0; i < size; i++) {
            this.f4247c.mo21803b(this.f4246b.get(i));
        }
        m21826a(this.f4246b);
        this.f4252h = 0;
    }

    /* renamed from: b */
    private void m21822b(C0790b bVar) {
        m21809g(bVar);
    }

    /* renamed from: c */
    private void m21818c(C0790b bVar) {
        boolean z;
        int i = bVar.f4254b;
        int i2 = bVar.f4254b + bVar.f4256d;
        int i3 = bVar.f4254b;
        int i4 = 0;
        char c = 65535;
        while (i3 < i2) {
            if (this.f4247c.mo21808a(i3) != null || m21816d(i3)) {
                if (c == 0) {
                    m21812e(mo21830a(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 1;
            } else {
                if (c == 1) {
                    m21809g(mo21830a(2, i, i4, null));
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
        if (i4 != bVar.f4256d) {
            mo21828a(bVar);
            bVar = mo21830a(2, i, i4, null);
        }
        if (c == 0) {
            m21812e(bVar);
        } else {
            m21809g(bVar);
        }
    }

    /* renamed from: d */
    private void m21814d(C0790b bVar) {
        int i = bVar.f4254b;
        int i2 = bVar.f4254b + bVar.f4256d;
        int i3 = i;
        int i4 = 0;
        char c = 65535;
        for (int i5 = bVar.f4254b; i5 < i2; i5++) {
            if (this.f4247c.mo21808a(i5) != null || m21816d(i5)) {
                if (c == 0) {
                    m21812e(mo21830a(4, i3, i4, bVar.f4255c));
                    i3 = i5;
                    i4 = 0;
                }
                c = 1;
            } else {
                if (c == 1) {
                    m21809g(mo21830a(4, i3, i4, bVar.f4255c));
                    i3 = i5;
                    i4 = 0;
                }
                c = 0;
            }
            i4++;
        }
        if (i4 != bVar.f4256d) {
            Object obj = bVar.f4255c;
            mo21828a(bVar);
            bVar = mo21830a(4, i3, i4, obj);
        }
        if (c == 0) {
            m21812e(bVar);
        } else {
            m21809g(bVar);
        }
    }

    /* renamed from: e */
    private void m21812e(C0790b bVar) {
        int i;
        if (bVar.f4253a == 1 || bVar.f4253a == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int d = m21815d(bVar.f4254b, bVar.f4253a);
        int i2 = bVar.f4254b;
        int i3 = bVar.f4253a;
        if (i3 == 2) {
            i = 0;
        } else if (i3 == 4) {
            i = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + bVar);
        }
        int i4 = i2;
        int i5 = 1;
        for (int i6 = 1; i6 < bVar.f4256d; i6++) {
            int d2 = m21815d(bVar.f4254b + (i * i6), bVar.f4253a);
            int i7 = bVar.f4253a;
            if (i7 != 2 ? i7 != 4 ? false : d2 == d + 1 : d2 == d) {
                i5++;
            } else {
                C0790b a = mo21830a(bVar.f4253a, d, i5, bVar.f4255c);
                m21827a(a, i4);
                mo21828a(a);
                if (bVar.f4253a == 4) {
                    i4 += i5;
                }
                d = d2;
                i5 = 1;
            }
        }
        Object obj = bVar.f4255c;
        mo21828a(bVar);
        if (i5 > 0) {
            C0790b a2 = mo21830a(bVar.f4253a, d, i5, obj);
            m21827a(a2, i4);
            mo21828a(a2);
        }
    }

    /* renamed from: a */
    void m21827a(C0790b bVar, int i) {
        this.f4247c.mo21805a(bVar);
        int i2 = bVar.f4253a;
        if (i2 == 2) {
            this.f4247c.mo21807a(i, bVar.f4256d);
        } else if (i2 == 4) {
            this.f4247c.mo21806a(i, bVar.f4256d, bVar.f4255c);
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    /* renamed from: d */
    private int m21815d(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.f4246b.size() - 1; size >= 0; size--) {
            C0790b bVar = this.f4246b.get(size);
            if (bVar.f4253a == 8) {
                if (bVar.f4254b < bVar.f4256d) {
                    i4 = bVar.f4254b;
                    i3 = bVar.f4256d;
                } else {
                    i4 = bVar.f4256d;
                    i3 = bVar.f4254b;
                }
                if (i < i4 || i > i3) {
                    if (i < bVar.f4254b) {
                        if (i2 == 1) {
                            bVar.f4254b++;
                            bVar.f4256d++;
                        } else if (i2 == 2) {
                            bVar.f4254b--;
                            bVar.f4256d--;
                        }
                    }
                } else if (i4 == bVar.f4254b) {
                    if (i2 == 1) {
                        bVar.f4256d++;
                    } else if (i2 == 2) {
                        bVar.f4256d--;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        bVar.f4254b++;
                    } else if (i2 == 2) {
                        bVar.f4254b--;
                    }
                    i--;
                }
            } else if (bVar.f4254b <= i) {
                if (bVar.f4253a == 1) {
                    i -= bVar.f4256d;
                } else if (bVar.f4253a == 2) {
                    i += bVar.f4256d;
                }
            } else if (i2 == 1) {
                bVar.f4254b++;
            } else if (i2 == 2) {
                bVar.f4254b--;
            }
        }
        for (int size2 = this.f4246b.size() - 1; size2 >= 0; size2--) {
            C0790b bVar2 = this.f4246b.get(size2);
            if (bVar2.f4253a == 8) {
                if (bVar2.f4256d == bVar2.f4254b || bVar2.f4256d < 0) {
                    this.f4246b.remove(size2);
                    mo21828a(bVar2);
                }
            } else if (bVar2.f4256d <= 0) {
                this.f4246b.remove(size2);
                mo21828a(bVar2);
            }
        }
        return i;
    }

    /* renamed from: d */
    private boolean m21816d(int i) {
        int size = this.f4246b.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0790b bVar = this.f4246b.get(i2);
            if (bVar.f4253a == 8) {
                if (m21832a(bVar.f4256d, i2 + 1) == i) {
                    return true;
                }
            } else if (bVar.f4253a == 1) {
                int i3 = bVar.f4254b + bVar.f4256d;
                for (int i4 = bVar.f4254b; i4 < i3; i4++) {
                    if (m21832a(i4, i2 + 1) == i) {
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
    private void m21810f(C0790b bVar) {
        m21809g(bVar);
    }

    /* renamed from: g */
    private void m21809g(C0790b bVar) {
        this.f4246b.add(bVar);
        int i = bVar.f4253a;
        if (i == 4) {
            this.f4247c.mo21806a(bVar.f4254b, bVar.f4256d, bVar.f4255c);
        } else if (i != 8) {
            switch (i) {
                case 1:
                    this.f4247c.mo21802c(bVar.f4254b, bVar.f4256d);
                    return;
                case 2:
                    this.f4247c.mo21804b(bVar.f4254b, bVar.f4256d);
                    return;
                default:
                    throw new IllegalArgumentException("Unknown update op type for " + bVar);
            }
        } else {
            this.f4247c.mo21801d(bVar.f4254b, bVar.f4256d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m21817d() {
        return this.f4245a.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m21833a(int i) {
        return (i & this.f4252h) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m21824b(int i) {
        return m21832a(i, 0);
    }

    /* renamed from: a */
    int m21832a(int i, int i2) {
        int size = this.f4246b.size();
        while (i2 < size) {
            C0790b bVar = this.f4246b.get(i2);
            if (bVar.f4253a == 8) {
                if (bVar.f4254b == i) {
                    i = bVar.f4256d;
                } else {
                    if (bVar.f4254b < i) {
                        i--;
                    }
                    if (bVar.f4256d <= i) {
                        i++;
                    }
                }
            } else if (bVar.f4254b > i) {
                continue;
            } else if (bVar.f4253a == 2) {
                if (i < bVar.f4254b + bVar.f4256d) {
                    return -1;
                }
                i -= bVar.f4256d;
            } else if (bVar.f4253a == 1) {
                i += bVar.f4256d;
            }
            i2++;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m21829a(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.f4245a.add(mo21830a(4, i, i2, obj));
        this.f4252h |= 4;
        return this.f4245a.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m21823b(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f4245a.add(mo21830a(1, i, i2, null));
        this.f4252h |= 1;
        return this.f4245a.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m21819c(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f4245a.add(mo21830a(2, i, i2, null));
        this.f4252h |= 2;
        return this.f4245a.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m21831a(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 == 1) {
            this.f4245a.add(mo21830a(8, i, i2, null));
            this.f4252h |= 8;
            return this.f4245a.size() == 1;
        }
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m21813e() {
        m21821c();
        int size = this.f4245a.size();
        for (int i = 0; i < size; i++) {
            C0790b bVar = this.f4245a.get(i);
            int i2 = bVar.f4253a;
            if (i2 == 4) {
                this.f4247c.mo21803b(bVar);
                this.f4247c.mo21806a(bVar.f4254b, bVar.f4256d, bVar.f4255c);
            } else if (i2 != 8) {
                switch (i2) {
                    case 1:
                        this.f4247c.mo21803b(bVar);
                        this.f4247c.mo21802c(bVar.f4254b, bVar.f4256d);
                        break;
                    case 2:
                        this.f4247c.mo21803b(bVar);
                        this.f4247c.mo21807a(bVar.f4254b, bVar.f4256d);
                        break;
                }
            } else {
                this.f4247c.mo21803b(bVar);
                this.f4247c.mo21801d(bVar.f4254b, bVar.f4256d);
            }
            Runnable runnable = this.f4248d;
            if (runnable != null) {
                runnable.run();
            }
        }
        m21826a(this.f4245a);
        this.f4252h = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0047, code lost:
        continue;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m21820c(int r6) {
        /*
            r5 = this;
            java.util.ArrayList<android.support.v7.widget.e$b> r0 = r5.f4245a
            int r0 = r0.size()
            r1 = 0
        L_0x0007:
            if (r1 >= r0) goto L_0x004a
            java.util.ArrayList<android.support.v7.widget.e$b> r2 = r5.f4245a
            java.lang.Object r2 = r2.get(r1)
            android.support.v7.widget.e$b r2 = (android.support.p036v7.widget.AdapterHelper.C0790b) r2
            int r3 = r2.f4253a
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
            int r3 = r2.f4254b
            if (r3 > r6) goto L_0x0047
            int r3 = r2.f4254b
            int r4 = r2.f4256d
            int r3 = r3 + r4
            if (r3 <= r6) goto L_0x0028
            r6 = -1
            return r6
        L_0x0028:
            int r2 = r2.f4256d
            int r6 = r6 - r2
            goto L_0x0047
        L_0x002c:
            int r3 = r2.f4254b
            if (r3 > r6) goto L_0x0047
            int r2 = r2.f4256d
            int r6 = r6 + r2
            goto L_0x0047
        L_0x0034:
            int r3 = r2.f4254b
            if (r3 != r6) goto L_0x003b
            int r6 = r2.f4256d
            goto L_0x0047
        L_0x003b:
            int r3 = r2.f4254b
            if (r3 >= r6) goto L_0x0041
            int r6 = r6 + (-1)
        L_0x0041:
            int r2 = r2.f4256d
            if (r2 > r6) goto L_0x0047
            int r6 = r6 + 1
        L_0x0047:
            int r1 = r1 + 1
            goto L_0x0007
        L_0x004a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.AdapterHelper.m21820c(int):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m21811f() {
        return !this.f4246b.isEmpty() && !this.f4245a.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdapterHelper.java */
    /* renamed from: android.support.v7.widget.e$b */
    /* loaded from: classes.dex */
    public static class C0790b {

        /* renamed from: a */
        int f4253a;

        /* renamed from: b */
        int f4254b;

        /* renamed from: c */
        Object f4255c;

        /* renamed from: d */
        int f4256d;

        C0790b(int i, int i2, int i3, Object obj) {
            this.f4253a = i;
            this.f4254b = i2;
            this.f4256d = i3;
            this.f4255c = obj;
        }

        /* renamed from: a */
        String m21800a() {
            int i = this.f4253a;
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
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m21800a() + ",s:" + this.f4254b + "c:" + this.f4256d + ",p:" + this.f4255c + "]";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0790b bVar = (C0790b) obj;
            int i = this.f4253a;
            if (i != bVar.f4253a) {
                return false;
            }
            if (i == 8 && Math.abs(this.f4256d - this.f4254b) == 1 && this.f4256d == bVar.f4254b && this.f4254b == bVar.f4256d) {
                return true;
            }
            if (this.f4256d != bVar.f4256d || this.f4254b != bVar.f4254b) {
                return false;
            }
            Object obj2 = this.f4255c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f4255c)) {
                    return false;
                }
            } else if (bVar.f4255c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f4253a * 31) + this.f4254b) * 31) + this.f4256d;
        }
    }

    @Override // android.support.p036v7.widget.OpReorderer.AbstractC0755a
    /* renamed from: a */
    public C0790b mo21830a(int i, int i2, int i3, Object obj) {
        C0790b a = this.f4251g.mo11247a();
        if (a == null) {
            return new C0790b(i, i2, i3, obj);
        }
        a.f4253a = i;
        a.f4254b = i2;
        a.f4256d = i3;
        a.f4255c = obj;
        return a;
    }

    @Override // android.support.p036v7.widget.OpReorderer.AbstractC0755a
    /* renamed from: a */
    public void mo21828a(C0790b bVar) {
        if (!this.f4249e) {
            bVar.f4255c = null;
            this.f4251g.mo11246a(bVar);
        }
    }

    /* renamed from: a */
    void m21826a(List<C0790b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mo21828a(list.get(i));
        }
        list.clear();
    }
}
