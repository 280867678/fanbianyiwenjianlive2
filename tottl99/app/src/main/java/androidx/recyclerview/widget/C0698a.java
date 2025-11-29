package androidx.recyclerview.widget;

import androidx.recyclerview.widget.C0745n;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p037k.AbstractC1060e;
import p006b.p028g.p037k.C1061f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.a */
/* loaded from: classes.dex */
public final class C0698a implements C0745n.AbstractC0746a {

    /* renamed from: a */
    private AbstractC1060e<C0700b> f3667a;

    /* renamed from: b */
    final ArrayList<C0700b> f3668b;

    /* renamed from: c */
    final ArrayList<C0700b> f3669c;

    /* renamed from: d */
    final AbstractC0699a f3670d;

    /* renamed from: e */
    Runnable f3671e;

    /* renamed from: f */
    final boolean f3672f;

    /* renamed from: g */
    final C0745n f3673g;

    /* renamed from: h */
    private int f3674h;

    /* renamed from: androidx.recyclerview.widget.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0699a {
        /* renamed from: a */
        void mo4099a(int i, int i2);

        /* renamed from: b */
        void mo4100b(C0700b c0700b);

        /* renamed from: c */
        void mo4101c(int i, int i2, Object obj);

        /* renamed from: d */
        void mo4102d(C0700b c0700b);

        /* renamed from: e */
        RecyclerView.AbstractC0658d0 mo4103e(int i);

        /* renamed from: f */
        void mo4104f(int i, int i2);

        /* renamed from: g */
        void mo4105g(int i, int i2);

        /* renamed from: h */
        void mo4106h(int i, int i2);
    }

    /* renamed from: androidx.recyclerview.widget.a$b */
    /* loaded from: classes.dex */
    public static final class C0700b {

        /* renamed from: a */
        int f3675a;

        /* renamed from: b */
        int f3676b;

        /* renamed from: c */
        Object f3677c;

        /* renamed from: d */
        int f3678d;

        C0700b(int i, int i2, int i3, Object obj) {
            this.f3675a = i;
            this.f3676b = i2;
            this.f3678d = i3;
            this.f3677c = obj;
        }

        /* renamed from: a */
        String mo4377a() {
            int i = this.f3675a;
            return i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0700b)) {
                return false;
            }
            C0700b c0700b = (C0700b) obj;
            int i = this.f3675a;
            if (i != c0700b.f3675a) {
                return false;
            }
            if (i == 8 && Math.abs(this.f3678d - this.f3676b) == 1 && this.f3678d == c0700b.f3676b && this.f3676b == c0700b.f3678d) {
                return true;
            }
            if (this.f3678d != c0700b.f3678d || this.f3676b != c0700b.f3676b) {
                return false;
            }
            Object obj2 = this.f3677c;
            Object obj3 = c0700b.f3677c;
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
            return (((this.f3675a * 31) + this.f3676b) * 31) + this.f3678d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + mo4377a() + ",s:" + this.f3676b + "c:" + this.f3678d + ",p:" + this.f3677c + "]";
        }
    }

    public C0698a(AbstractC0699a abstractC0699a) {
        this(abstractC0699a, false);
    }

    C0698a(AbstractC0699a abstractC0699a, boolean z) {
        this.f3667a = new C1061f(30);
        this.f3668b = new ArrayList<>();
        this.f3669c = new ArrayList<>();
        this.f3674h = 0;
        this.f3670d = abstractC0699a;
        this.f3672f = z;
        this.f3673g = new C0745n(this);
    }

    /* renamed from: c */
    private void m4119c(C0700b c0700b) {
        m4125v(c0700b);
    }

    /* renamed from: d */
    private void m4120d(C0700b c0700b) {
        m4125v(c0700b);
    }

    /* renamed from: f */
    private void m4121f(C0700b c0700b) {
        boolean z;
        char c;
        int i = c0700b.f3676b;
        int i2 = c0700b.f3678d + i;
        char c2 = 65535;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.f3670d.mo4103e(i3) != null || m4123h(i3)) {
                if (c2 == 0) {
                    m4124k(mo4360b(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 1;
            } else {
                if (c2 == 1) {
                    m4125v(mo4360b(2, i, i4, null));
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
        if (i4 != c0700b.f3678d) {
            mo4359a(c0700b);
            c0700b = mo4360b(2, i, i4, null);
        }
        if (c2 == 0) {
            m4124k(c0700b);
        } else {
            m4125v(c0700b);
        }
    }

    /* renamed from: g */
    private void m4122g(C0700b c0700b) {
        int i = c0700b.f3676b;
        int i2 = c0700b.f3678d + i;
        int i3 = i;
        char c = 65535;
        int i4 = 0;
        while (i < i2) {
            if (this.f3670d.mo4103e(i) != null || m4123h(i)) {
                if (c == 0) {
                    m4124k(mo4360b(4, i3, i4, c0700b.f3677c));
                    i3 = i;
                    i4 = 0;
                }
                c = 1;
            } else {
                if (c == 1) {
                    m4125v(mo4360b(4, i3, i4, c0700b.f3677c));
                    i3 = i;
                    i4 = 0;
                }
                c = 0;
            }
            i4++;
            i++;
        }
        if (i4 != c0700b.f3678d) {
            Object obj = c0700b.f3677c;
            mo4359a(c0700b);
            c0700b = mo4360b(4, i3, i4, obj);
        }
        if (c == 0) {
            m4124k(c0700b);
        } else {
            m4125v(c0700b);
        }
    }

    /* renamed from: h */
    private boolean m4123h(int i) {
        int size = this.f3669c.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0700b c0700b = this.f3669c.get(i2);
            int i3 = c0700b.f3675a;
            if (i3 == 8) {
                if (mo4366n(c0700b.f3678d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = c0700b.f3676b;
                int i5 = c0700b.f3678d + i4;
                while (i4 < i5) {
                    if (mo4366n(i4, i2 + 1) == i) {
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
    private void m4124k(C0700b c0700b) {
        int i;
        int i2 = c0700b.f3675a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m4126z = m4126z(c0700b.f3676b, i2);
        int i3 = c0700b.f3676b;
        int i4 = c0700b.f3675a;
        if (i4 == 2) {
            i = 0;
        } else if (i4 != 4) {
            throw new IllegalArgumentException("op should be remove or update." + c0700b);
        } else {
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < c0700b.f3678d; i6++) {
            int m4126z2 = m4126z(c0700b.f3676b + (i * i6), c0700b.f3675a);
            int i7 = c0700b.f3675a;
            if (i7 == 2 ? m4126z2 == m4126z : i7 == 4 && m4126z2 == m4126z + 1) {
                i5++;
            } else {
                C0700b mo4360b = mo4360b(i7, m4126z, i5, c0700b.f3677c);
                mo4364l(mo4360b, i3);
                mo4359a(mo4360b);
                if (c0700b.f3675a == 4) {
                    i3 += i5;
                }
                m4126z = m4126z2;
                i5 = 1;
            }
        }
        Object obj = c0700b.f3677c;
        mo4359a(c0700b);
        if (i5 <= 0) {
            return;
        }
        C0700b mo4360b2 = mo4360b(c0700b.f3675a, m4126z, i5, obj);
        mo4364l(mo4360b2, i3);
        mo4359a(mo4360b2);
    }

    /* renamed from: v */
    private void m4125v(C0700b c0700b) {
        this.f3669c.add(c0700b);
        int i = c0700b.f3675a;
        if (i == 1) {
            this.f3670d.mo4105g(c0700b.f3676b, c0700b.f3678d);
        } else if (i == 2) {
            this.f3670d.mo4104f(c0700b.f3676b, c0700b.f3678d);
        } else if (i == 4) {
            this.f3670d.mo4101c(c0700b.f3676b, c0700b.f3678d, c0700b.f3677c);
        } else if (i == 8) {
            this.f3670d.mo4099a(c0700b.f3676b, c0700b.f3678d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + c0700b);
        }
    }

    /* renamed from: z */
    private int m4126z(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        for (int size = this.f3669c.size() - 1; size >= 0; size--) {
            C0700b c0700b = this.f3669c.get(size);
            int i9 = c0700b.f3675a;
            if (i9 == 8) {
                int i10 = c0700b.f3676b;
                int i11 = c0700b.f3678d;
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
                            c0700b.f3676b = i10 + 1;
                            i6 = i11 + 1;
                        } else if (i2 == 2) {
                            c0700b.f3676b = i10 - 1;
                            i6 = i11 - 1;
                        }
                        c0700b.f3678d = i6;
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
                    c0700b.f3678d = i8;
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
                    c0700b.f3676b = i7;
                    i--;
                }
            } else {
                int i12 = c0700b.f3676b;
                if (i12 > i) {
                    if (i2 == 1) {
                        i3 = i12 + 1;
                    } else if (i2 == 2) {
                        i3 = i12 - 1;
                    }
                    c0700b.f3676b = i3;
                } else if (i9 == 1) {
                    i -= c0700b.f3678d;
                } else if (i9 == 2) {
                    i += c0700b.f3678d;
                }
            }
        }
        for (int size2 = this.f3669c.size() - 1; size2 >= 0; size2--) {
            C0700b c0700b2 = this.f3669c.get(size2);
            if (c0700b2.f3675a == 8) {
                int i13 = c0700b2.f3678d;
                if (i13 != c0700b2.f3676b && i13 >= 0) {
                }
                this.f3669c.remove(size2);
                mo4359a(c0700b2);
            } else {
                if (c0700b2.f3678d > 0) {
                }
                this.f3669c.remove(size2);
                mo4359a(c0700b2);
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.C0745n.AbstractC0746a
    /* renamed from: a */
    public void mo4359a(C0700b c0700b) {
        if (!this.f3672f) {
            c0700b.f3677c = null;
            this.f3667a.mo5914a(c0700b);
        }
    }

    @Override // androidx.recyclerview.widget.C0745n.AbstractC0746a
    /* renamed from: b */
    public C0700b mo4360b(int i, int i2, int i3, Object obj) {
        C0700b mo5915b = this.f3667a.mo5915b();
        if (mo5915b == null) {
            return new C0700b(i, i2, i3, obj);
        }
        mo5915b.f3675a = i;
        mo5915b.f3676b = i2;
        mo5915b.f3678d = i3;
        mo5915b.f3677c = obj;
        return mo5915b;
    }

    /* renamed from: e */
    public int mo4361e(int i) {
        int size = this.f3668b.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0700b c0700b = this.f3668b.get(i2);
            int i3 = c0700b.f3675a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = c0700b.f3676b;
                    if (i4 <= i) {
                        int i5 = c0700b.f3678d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = c0700b.f3676b;
                    if (i6 == i) {
                        i = c0700b.f3678d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (c0700b.f3678d <= i) {
                            i++;
                        }
                    }
                }
            } else if (c0700b.f3676b <= i) {
                i += c0700b.f3678d;
            }
        }
        return i;
    }

    /* renamed from: i */
    public void mo4362i() {
        int size = this.f3669c.size();
        for (int i = 0; i < size; i++) {
            this.f3670d.mo4102d(this.f3669c.get(i));
        }
        mo4375x(this.f3669c);
        this.f3674h = 0;
    }

    /* renamed from: j */
    public void mo4363j() {
        mo4362i();
        int size = this.f3668b.size();
        for (int i = 0; i < size; i++) {
            C0700b c0700b = this.f3668b.get(i);
            int i2 = c0700b.f3675a;
            if (i2 == 1) {
                this.f3670d.mo4102d(c0700b);
                this.f3670d.mo4105g(c0700b.f3676b, c0700b.f3678d);
            } else if (i2 == 2) {
                this.f3670d.mo4102d(c0700b);
                this.f3670d.mo4106h(c0700b.f3676b, c0700b.f3678d);
            } else if (i2 == 4) {
                this.f3670d.mo4102d(c0700b);
                this.f3670d.mo4101c(c0700b.f3676b, c0700b.f3678d, c0700b.f3677c);
            } else if (i2 == 8) {
                this.f3670d.mo4102d(c0700b);
                this.f3670d.mo4099a(c0700b.f3676b, c0700b.f3678d);
            }
            Runnable runnable = this.f3671e;
            if (runnable != null) {
                runnable.run();
            }
        }
        mo4375x(this.f3668b);
        this.f3674h = 0;
    }

    /* renamed from: l */
    void mo4364l(C0700b c0700b, int i) {
        this.f3670d.mo4100b(c0700b);
        int i2 = c0700b.f3675a;
        if (i2 == 2) {
            this.f3670d.mo4106h(i, c0700b.f3678d);
        } else if (i2 != 4) {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        } else {
            this.f3670d.mo4101c(i, c0700b.f3678d, c0700b.f3677c);
        }
    }

    /* renamed from: m */
    public int mo4365m(int i) {
        return mo4366n(i, 0);
    }

    /* renamed from: n */
    int mo4366n(int i, int i2) {
        int size = this.f3669c.size();
        while (i2 < size) {
            C0700b c0700b = this.f3669c.get(i2);
            int i3 = c0700b.f3675a;
            if (i3 == 8) {
                int i4 = c0700b.f3676b;
                if (i4 == i) {
                    i = c0700b.f3678d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (c0700b.f3678d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = c0700b.f3676b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = c0700b.f3678d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += c0700b.f3678d;
                }
            }
            i2++;
        }
        return i;
    }

    /* renamed from: o */
    public boolean mo4367o(int i) {
        return (i & this.f3674h) != 0;
    }

    /* renamed from: p */
    public boolean mo4368p() {
        return this.f3668b.size() > 0;
    }

    /* renamed from: q */
    public boolean mo4369q() {
        return !this.f3669c.isEmpty() && !this.f3668b.isEmpty();
    }

    /* renamed from: r */
    public boolean mo4370r(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.f3668b.add(mo4360b(4, i, i2, obj));
        this.f3674h |= 4;
        return this.f3668b.size() == 1;
    }

    /* renamed from: s */
    public boolean mo4371s(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f3668b.add(mo4360b(1, i, i2, null));
        this.f3674h |= 1;
        return this.f3668b.size() == 1;
    }

    /* renamed from: t */
    public boolean mo4372t(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f3668b.add(mo4360b(8, i, i2, null));
        this.f3674h |= 8;
        return this.f3668b.size() == 1;
    }

    /* renamed from: u */
    public boolean mo4373u(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f3668b.add(mo4360b(2, i, i2, null));
        this.f3674h |= 2;
        return this.f3668b.size() == 1;
    }

    /* renamed from: w */
    public void mo4374w() {
        this.f3673g.mo4529b(this.f3668b);
        int size = this.f3668b.size();
        for (int i = 0; i < size; i++) {
            C0700b c0700b = this.f3668b.get(i);
            int i2 = c0700b.f3675a;
            if (i2 == 1) {
                m4119c(c0700b);
            } else if (i2 == 2) {
                m4121f(c0700b);
            } else if (i2 == 4) {
                m4122g(c0700b);
            } else if (i2 == 8) {
                m4120d(c0700b);
            }
            Runnable runnable = this.f3671e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f3668b.clear();
    }

    /* renamed from: x */
    void mo4375x(List<C0700b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mo4359a(list.get(i));
        }
        list.clear();
    }

    /* renamed from: y */
    public void mo4376y() {
        mo4375x(this.f3668b);
        mo4375x(this.f3669c);
        this.f3674h = 0;
    }
}
