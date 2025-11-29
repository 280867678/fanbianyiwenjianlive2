package androidx.recyclerview.widget;

import androidx.recyclerview.widget.C0769n;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p037k.AbstractC1086e;
import p006b.p028g.p037k.C1087f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.a */
/* loaded from: classes.dex */
public final class C0715a implements C0769n.AbstractC0770a {

    /* renamed from: a */
    private AbstractC1086e<C0717b> f3670a;

    /* renamed from: b */
    final ArrayList<C0717b> f3671b;

    /* renamed from: c */
    final ArrayList<C0717b> f3672c;

    /* renamed from: d */
    final AbstractC0716a f3673d;

    /* renamed from: e */
    Runnable f3674e;

    /* renamed from: f */
    final boolean f3675f;

    /* renamed from: g */
    final C0769n f3676g;

    /* renamed from: h */
    private int f3677h;

    /* renamed from: androidx.recyclerview.widget.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0716a {
        /* renamed from: a */
        void mo24340a(int i, int i2);

        /* renamed from: b */
        void mo24339b(C0717b c0717b);

        /* renamed from: c */
        void mo24338c(int i, int i2, Object obj);

        /* renamed from: d */
        void mo24337d(C0717b c0717b);

        /* renamed from: e */
        RecyclerView.AbstractC0675d0 mo24336e(int i);

        /* renamed from: f */
        void mo24335f(int i, int i2);

        /* renamed from: g */
        void mo24334g(int i, int i2);

        /* renamed from: h */
        void mo24333h(int i, int i2);
    }

    /* renamed from: androidx.recyclerview.widget.a$b */
    /* loaded from: classes.dex */
    public static final class C0717b {

        /* renamed from: a */
        int f3678a;

        /* renamed from: b */
        int f3679b;

        /* renamed from: c */
        Object f3680c;

        /* renamed from: d */
        int f3681d;

        C0717b(int i, int i2, int i3, Object obj) {
            this.f3678a = i;
            this.f3679b = i2;
            this.f3681d = i3;
            this.f3680c = obj;
        }

        /* renamed from: a */
        String m24332a() {
            int i = this.f3678a;
            return i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0717b)) {
                return false;
            }
            C0717b c0717b = (C0717b) obj;
            int i = this.f3678a;
            if (i != c0717b.f3678a) {
                return false;
            }
            if (i == 8 && Math.abs(this.f3681d - this.f3679b) == 1 && this.f3681d == c0717b.f3679b && this.f3679b == c0717b.f3681d) {
                return true;
            }
            if (this.f3681d != c0717b.f3681d || this.f3679b != c0717b.f3679b) {
                return false;
            }
            Object obj2 = this.f3680c;
            Object obj3 = c0717b.f3680c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f3678a * 31) + this.f3679b) * 31) + this.f3681d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m24332a() + ",s:" + this.f3679b + "c:" + this.f3681d + ",p:" + this.f3680c + "]";
        }
    }

    public C0715a(AbstractC0716a abstractC0716a) {
        this(abstractC0716a, false);
    }

    C0715a(AbstractC0716a abstractC0716a, boolean z) {
        this.f3670a = new C1087f(30);
        this.f3671b = new ArrayList<>();
        this.f3672c = new ArrayList<>();
        this.f3677h = 0;
        this.f3673d = abstractC0716a;
        this.f3675f = z;
        this.f3676g = new C0769n(this);
    }

    /* renamed from: c */
    private void m24364c(C0717b c0717b) {
        m24345v(c0717b);
    }

    /* renamed from: d */
    private void m24363d(C0717b c0717b) {
        m24345v(c0717b);
    }

    /* renamed from: f */
    private void m24361f(C0717b c0717b) {
        boolean z;
        char c;
        int i = c0717b.f3679b;
        int i2 = c0717b.f3681d + i;
        char c2 = 65535;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.f3673d.mo24336e(i3) != null || m24359h(i3)) {
                if (c2 == 0) {
                    m24356k(mo24156b(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 1;
            } else {
                if (c2 == 1) {
                    m24345v(mo24156b(2, i, i4, null));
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
            c2 = c;
        }
        if (i4 != c0717b.f3681d) {
            mo24157a(c0717b);
            c0717b = mo24156b(2, i, i4, null);
        }
        if (c2 == 0) {
            m24356k(c0717b);
        } else {
            m24345v(c0717b);
        }
    }

    /* renamed from: g */
    private void m24360g(C0717b c0717b) {
        int i = c0717b.f3679b;
        int i2 = c0717b.f3681d + i;
        int i3 = i;
        char c = 65535;
        int i4 = 0;
        while (i < i2) {
            if (this.f3673d.mo24336e(i) != null || m24359h(i)) {
                if (c == 0) {
                    m24356k(mo24156b(4, i3, i4, c0717b.f3680c));
                    i3 = i;
                    i4 = 0;
                }
                c = 1;
            } else {
                if (c == 1) {
                    m24345v(mo24156b(4, i3, i4, c0717b.f3680c));
                    i3 = i;
                    i4 = 0;
                }
                c = 0;
            }
            i4++;
            i++;
        }
        if (i4 != c0717b.f3681d) {
            Object obj = c0717b.f3680c;
            mo24157a(c0717b);
            c0717b = mo24156b(4, i3, i4, obj);
        }
        if (c == 0) {
            m24356k(c0717b);
        } else {
            m24345v(c0717b);
        }
    }

    /* renamed from: h */
    private boolean m24359h(int i) {
        int size = this.f3672c.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0717b c0717b = this.f3672c.get(i2);
            int i3 = c0717b.f3678a;
            if (i3 == 8) {
                if (m24353n(c0717b.f3681d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = c0717b.f3679b;
                int i5 = c0717b.f3681d + i4;
                while (i4 < i5) {
                    if (m24353n(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: k */
    private void m24356k(C0717b c0717b) {
        int i;
        int i2 = c0717b.f3678a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m24341z = m24341z(c0717b.f3679b, i2);
        int i3 = c0717b.f3679b;
        int i4 = c0717b.f3678a;
        if (i4 == 2) {
            i = 0;
        } else if (i4 != 4) {
            throw new IllegalArgumentException("op should be remove or update." + c0717b);
        } else {
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < c0717b.f3681d; i6++) {
            int m24341z2 = m24341z(c0717b.f3679b + (i * i6), c0717b.f3678a);
            int i7 = c0717b.f3678a;
            if (i7 == 2 ? m24341z2 == m24341z : i7 == 4 && m24341z2 == m24341z + 1) {
                i5++;
            } else {
                C0717b mo24156b = mo24156b(i7, m24341z, i5, c0717b.f3680c);
                m24355l(mo24156b, i3);
                mo24157a(mo24156b);
                if (c0717b.f3678a == 4) {
                    i3 += i5;
                }
                m24341z = m24341z2;
                i5 = 1;
            }
        }
        Object obj = c0717b.f3680c;
        mo24157a(c0717b);
        if (i5 <= 0) {
            return;
        }
        C0717b mo24156b2 = mo24156b(c0717b.f3678a, m24341z, i5, obj);
        m24355l(mo24156b2, i3);
        mo24157a(mo24156b2);
    }

    /* renamed from: v */
    private void m24345v(C0717b c0717b) {
        this.f3672c.add(c0717b);
        int i = c0717b.f3678a;
        if (i == 1) {
            this.f3673d.mo24334g(c0717b.f3679b, c0717b.f3681d);
        } else if (i == 2) {
            this.f3673d.mo24335f(c0717b.f3679b, c0717b.f3681d);
        } else if (i == 4) {
            this.f3673d.mo24338c(c0717b.f3679b, c0717b.f3681d, c0717b.f3680c);
        } else if (i == 8) {
            this.f3673d.mo24340a(c0717b.f3679b, c0717b.f3681d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + c0717b);
        }
    }

    /* renamed from: z */
    private int m24341z(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        for (int size = this.f3672c.size() - 1; size >= 0; size--) {
            C0717b c0717b = this.f3672c.get(size);
            int i9 = c0717b.f3678a;
            if (i9 == 8) {
                int i10 = c0717b.f3679b;
                int i11 = c0717b.f3681d;
                if (i10 < i11) {
                    i5 = i10;
                    i4 = i11;
                } else {
                    i4 = i10;
                    i5 = i11;
                }
                if (i < i5 || i > i4) {
                    if (i < i10) {
                        if (i2 == 1) {
                            c0717b.f3679b = i10 + 1;
                            i6 = i11 + 1;
                        } else if (i2 == 2) {
                            c0717b.f3679b = i10 - 1;
                            i6 = i11 - 1;
                        }
                        c0717b.f3681d = i6;
                    }
                } else if (i5 == i10) {
                    if (i2 == 1) {
                        i8 = i11 + 1;
                    } else {
                        if (i2 == 2) {
                            i8 = i11 - 1;
                        }
                        i++;
                    }
                    c0717b.f3681d = i8;
                    i++;
                } else {
                    if (i2 == 1) {
                        i7 = i10 + 1;
                    } else {
                        if (i2 == 2) {
                            i7 = i10 - 1;
                        }
                        i--;
                    }
                    c0717b.f3679b = i7;
                    i--;
                }
            } else {
                int i12 = c0717b.f3679b;
                if (i12 > i) {
                    if (i2 == 1) {
                        i3 = i12 + 1;
                    } else if (i2 == 2) {
                        i3 = i12 - 1;
                    }
                    c0717b.f3679b = i3;
                } else if (i9 == 1) {
                    i -= c0717b.f3681d;
                } else if (i9 == 2) {
                    i += c0717b.f3681d;
                }
            }
        }
        for (int size2 = this.f3672c.size() - 1; size2 >= 0; size2--) {
            C0717b c0717b2 = this.f3672c.get(size2);
            if (c0717b2.f3678a == 8) {
                int i13 = c0717b2.f3681d;
                if (i13 != c0717b2.f3679b && i13 >= 0) {
                }
                this.f3672c.remove(size2);
                mo24157a(c0717b2);
            } else {
                if (c0717b2.f3681d > 0) {
                }
                this.f3672c.remove(size2);
                mo24157a(c0717b2);
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.C0769n.AbstractC0770a
    /* renamed from: a */
    public void mo24157a(C0717b c0717b) {
        if (!this.f3675f) {
            c0717b.f3680c = null;
            this.f3670a.mo13839a(c0717b);
        }
    }

    @Override // androidx.recyclerview.widget.C0769n.AbstractC0770a
    /* renamed from: b */
    public C0717b mo24156b(int i, int i2, int i3, Object obj) {
        C0717b mo13838b = this.f3670a.mo13838b();
        if (mo13838b == null) {
            return new C0717b(i, i2, i3, obj);
        }
        mo13838b.f3678a = i;
        mo13838b.f3679b = i2;
        mo13838b.f3681d = i3;
        mo13838b.f3680c = obj;
        return mo13838b;
    }

    /* renamed from: e */
    public int m24362e(int i) {
        int size = this.f3671b.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0717b c0717b = this.f3671b.get(i2);
            int i3 = c0717b.f3678a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = c0717b.f3679b;
                    if (i4 <= i) {
                        int i5 = c0717b.f3681d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = c0717b.f3679b;
                    if (i6 == i) {
                        i = c0717b.f3681d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (c0717b.f3681d <= i) {
                            i++;
                        }
                    }
                }
            } else if (c0717b.f3679b <= i) {
                i += c0717b.f3681d;
            }
        }
        return i;
    }

    /* renamed from: i */
    public void m24358i() {
        int size = this.f3672c.size();
        for (int i = 0; i < size; i++) {
            this.f3673d.mo24337d(this.f3672c.get(i));
        }
        m24343x(this.f3672c);
        this.f3677h = 0;
    }

    /* renamed from: j */
    public void m24357j() {
        m24358i();
        int size = this.f3671b.size();
        for (int i = 0; i < size; i++) {
            C0717b c0717b = this.f3671b.get(i);
            int i2 = c0717b.f3678a;
            if (i2 == 1) {
                this.f3673d.mo24337d(c0717b);
                this.f3673d.mo24334g(c0717b.f3679b, c0717b.f3681d);
            } else if (i2 == 2) {
                this.f3673d.mo24337d(c0717b);
                this.f3673d.mo24333h(c0717b.f3679b, c0717b.f3681d);
            } else if (i2 == 4) {
                this.f3673d.mo24337d(c0717b);
                this.f3673d.mo24338c(c0717b.f3679b, c0717b.f3681d, c0717b.f3680c);
            } else if (i2 == 8) {
                this.f3673d.mo24337d(c0717b);
                this.f3673d.mo24340a(c0717b.f3679b, c0717b.f3681d);
            }
            Runnable runnable = this.f3674e;
            if (runnable != null) {
                runnable.run();
            }
        }
        m24343x(this.f3671b);
        this.f3677h = 0;
    }

    /* renamed from: l */
    void m24355l(C0717b c0717b, int i) {
        this.f3673d.mo24339b(c0717b);
        int i2 = c0717b.f3678a;
        if (i2 == 2) {
            this.f3673d.mo24333h(i, c0717b.f3681d);
        } else if (i2 != 4) {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        } else {
            this.f3673d.mo24338c(i, c0717b.f3681d, c0717b.f3680c);
        }
    }

    /* renamed from: m */
    public int m24354m(int i) {
        return m24353n(i, 0);
    }

    /* renamed from: n */
    int m24353n(int i, int i2) {
        int size = this.f3672c.size();
        while (i2 < size) {
            C0717b c0717b = this.f3672c.get(i2);
            int i3 = c0717b.f3678a;
            if (i3 == 8) {
                int i4 = c0717b.f3679b;
                if (i4 == i) {
                    i = c0717b.f3681d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (c0717b.f3681d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = c0717b.f3679b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = c0717b.f3681d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += c0717b.f3681d;
                }
            }
            i2++;
        }
        return i;
    }

    /* renamed from: o */
    public boolean m24352o(int i) {
        return (i & this.f3677h) != 0;
    }

    /* renamed from: p */
    public boolean m24351p() {
        return this.f3671b.size() > 0;
    }

    /* renamed from: q */
    public boolean m24350q() {
        return !this.f3672c.isEmpty() && !this.f3671b.isEmpty();
    }

    /* renamed from: r */
    public boolean m24349r(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.f3671b.add(mo24156b(4, i, i2, obj));
        this.f3677h |= 4;
        return this.f3671b.size() == 1;
    }

    /* renamed from: s */
    public boolean m24348s(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f3671b.add(mo24156b(1, i, i2, null));
        this.f3677h |= 1;
        return this.f3671b.size() == 1;
    }

    /* renamed from: t */
    public boolean m24347t(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f3671b.add(mo24156b(8, i, i2, null));
        this.f3677h |= 8;
        return this.f3671b.size() == 1;
    }

    /* renamed from: u */
    public boolean m24346u(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f3671b.add(mo24156b(2, i, i2, null));
        this.f3677h |= 2;
        return this.f3671b.size() == 1;
    }

    /* renamed from: w */
    public void m24344w() {
        this.f3676g.m24162b(this.f3671b);
        int size = this.f3671b.size();
        for (int i = 0; i < size; i++) {
            C0717b c0717b = this.f3671b.get(i);
            int i2 = c0717b.f3678a;
            if (i2 == 1) {
                m24364c(c0717b);
            } else if (i2 == 2) {
                m24361f(c0717b);
            } else if (i2 == 4) {
                m24360g(c0717b);
            } else if (i2 == 8) {
                m24363d(c0717b);
            }
            Runnable runnable = this.f3674e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f3671b.clear();
    }

    /* renamed from: x */
    void m24343x(List<C0717b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mo24157a(list.get(i));
        }
        list.clear();
    }

    /* renamed from: y */
    public void m24342y() {
        m24343x(this.f3671b);
        m24343x(this.f3672c);
        this.f3677h = 0;
    }
}
