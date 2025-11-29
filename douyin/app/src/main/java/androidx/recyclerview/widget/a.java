package androidx.recyclerview.widget;

import androidx.core.i.h;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AdapterHelper.java */
/* loaded from: classes.dex */
public final class a implements x.a {
    static final int i = 0;
    static final int j = 1;
    private static final boolean k = false;
    private static final String l = "AHT";

    /* renamed from: a  reason: collision with root package name */
    private h.a<b> f1611a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<b> f1612b;

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<b> f1613c;

    /* renamed from: d  reason: collision with root package name */
    final AbstractC0048a f1614d;
    Runnable e;
    final boolean f;
    final x g;
    private int h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdapterHelper.java */
    /* renamed from: androidx.recyclerview.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0048a {
        RecyclerView.a0 a(int i);

        void a(int i, int i2);

        void a(int i, int i2, Object obj);

        void a(b bVar);

        void b(int i, int i2);

        void b(b bVar);

        void c(int i, int i2);

        void d(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdapterHelper.java */
    /* loaded from: classes.dex */
    public static final class b {
        static final int e = 1;
        static final int f = 2;
        static final int g = 4;
        static final int h = 8;
        static final int i = 30;

        /* renamed from: a  reason: collision with root package name */
        int f1615a;

        /* renamed from: b  reason: collision with root package name */
        int f1616b;

        /* renamed from: c  reason: collision with root package name */
        Object f1617c;

        /* renamed from: d  reason: collision with root package name */
        int f1618d;

        b(int i2, int i3, int i4, Object obj) {
            this.f1615a = i2;
            this.f1616b = i3;
            this.f1618d = i4;
            this.f1617c = obj;
        }

        String a() {
            int i2 = this.f1615a;
            return i2 != 1 ? i2 != 2 ? i2 != 4 ? i2 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i2 = this.f1615a;
            if (i2 != bVar.f1615a) {
                return false;
            }
            if (i2 == 8 && Math.abs(this.f1618d - this.f1616b) == 1 && this.f1618d == bVar.f1616b && this.f1616b == bVar.f1618d) {
                return true;
            }
            if (this.f1618d != bVar.f1618d || this.f1616b != bVar.f1616b) {
                return false;
            }
            Object obj2 = this.f1617c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f1617c)) {
                    return false;
                }
            } else if (bVar.f1617c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f1615a * 31) + this.f1616b) * 31) + this.f1618d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f1616b + "c:" + this.f1618d + ",p:" + this.f1617c + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(AbstractC0048a aVar) {
        this(aVar, false);
    }

    private void b(b bVar) {
        g(bVar);
    }

    private void c(b bVar) {
        g(bVar);
    }

    private void d(b bVar) {
        boolean z;
        int i2 = bVar.f1616b;
        int i3 = bVar.f1618d + i2;
        int i4 = 0;
        char c2 = 65535;
        int i5 = i2;
        while (i5 < i3) {
            if (this.f1614d.a(i5) != null || d(i5)) {
                if (c2 == 0) {
                    f(a(2, i2, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c2 = 1;
            } else {
                if (c2 == 1) {
                    g(a(2, i2, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c2 = 0;
            }
            if (z) {
                i5 -= i4;
                i3 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i5++;
        }
        if (i4 != bVar.f1618d) {
            a(bVar);
            bVar = a(2, i2, i4, null);
        }
        if (c2 == 0) {
            f(bVar);
        } else {
            g(bVar);
        }
    }

    private void g(b bVar) {
        this.f1613c.add(bVar);
        int i2 = bVar.f1615a;
        if (i2 == 1) {
            this.f1614d.c(bVar.f1616b, bVar.f1618d);
        } else if (i2 == 2) {
            this.f1614d.b(bVar.f1616b, bVar.f1618d);
        } else if (i2 == 4) {
            this.f1614d.a(bVar.f1616b, bVar.f1618d, bVar.f1617c);
        } else if (i2 == 8) {
            this.f1614d.a(bVar.f1616b, bVar.f1618d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    a a(b... bVarArr) {
        Collections.addAll(this.f1612b, bVarArr);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        this.g.a(this.f1612b);
        int size = this.f1612b.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f1612b.get(i2);
            int i3 = bVar.f1615a;
            if (i3 == 1) {
                b(bVar);
            } else if (i3 == 2) {
                d(bVar);
            } else if (i3 == 4) {
                e(bVar);
            } else if (i3 == 8) {
                c(bVar);
            }
            Runnable runnable = this.e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f1612b.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        a(this.f1612b);
        a(this.f1613c);
        this.h = 0;
    }

    a(AbstractC0048a aVar, boolean z) {
        this.f1611a = new h.b(30);
        this.f1612b = new ArrayList<>();
        this.f1613c = new ArrayList<>();
        this.h = 0;
        this.f1614d = aVar;
        this.f = z;
        this.g = new x(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        int size = this.f1613c.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f1614d.b(this.f1613c.get(i2));
        }
        a(this.f1613c);
        this.h = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(int i2) {
        return a(i2, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return this.f1612b.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(int i2, int i3) {
        if (i3 < 1) {
            return false;
        }
        this.f1612b.add(a(1, i2, i3, null));
        this.h |= 1;
        return this.f1612b.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(int i2) {
        return (i2 & this.h) != 0;
    }

    private void f(b bVar) {
        int i2;
        int i3 = bVar.f1615a;
        if (i3 == 1 || i3 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int d2 = d(bVar.f1616b, i3);
        int i4 = bVar.f1616b;
        int i5 = bVar.f1615a;
        if (i5 == 2) {
            i2 = 0;
        } else if (i5 == 4) {
            i2 = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + bVar);
        }
        int i6 = i4;
        int i7 = 1;
        for (int i8 = 1; i8 < bVar.f1618d; i8++) {
            int d3 = d(bVar.f1616b + (i2 * i8), bVar.f1615a);
            int i9 = bVar.f1615a;
            if (i9 == 2 ? d3 == d2 : i9 == 4 && d3 == d2 + 1) {
                i7++;
            } else {
                b a2 = a(bVar.f1615a, d2, i7, bVar.f1617c);
                a(a2, i6);
                a(a2);
                if (bVar.f1615a == 4) {
                    i6 += i7;
                }
                d2 = d3;
                i7 = 1;
            }
        }
        Object obj = bVar.f1617c;
        a(bVar);
        if (i7 > 0) {
            b a3 = a(bVar.f1615a, d2, i7, obj);
            a(a3, i6);
            a(a3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(int i2, int i3) {
        if (i3 < 1) {
            return false;
        }
        this.f1612b.add(a(2, i2, i3, null));
        this.h |= 2;
        return this.f1612b.size() == 1;
    }

    void a(b bVar, int i2) {
        this.f1614d.a(bVar);
        int i3 = bVar.f1615a;
        if (i3 == 2) {
            this.f1614d.d(i2, bVar.f1618d);
        } else if (i3 == 4) {
            this.f1614d.a(i2, bVar.f1618d, bVar.f1617c);
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        a();
        int size = this.f1612b.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f1612b.get(i2);
            int i3 = bVar.f1615a;
            if (i3 == 1) {
                this.f1614d.b(bVar);
                this.f1614d.c(bVar.f1616b, bVar.f1618d);
            } else if (i3 == 2) {
                this.f1614d.b(bVar);
                this.f1614d.d(bVar.f1616b, bVar.f1618d);
            } else if (i3 == 4) {
                this.f1614d.b(bVar);
                this.f1614d.a(bVar.f1616b, bVar.f1618d, bVar.f1617c);
            } else if (i3 == 8) {
                this.f1614d.b(bVar);
                this.f1614d.a(bVar.f1616b, bVar.f1618d);
            }
            Runnable runnable = this.e;
            if (runnable != null) {
                runnable.run();
            }
        }
        a(this.f1612b);
        this.h = 0;
    }

    int a(int i2, int i3) {
        int size = this.f1613c.size();
        while (i3 < size) {
            b bVar = this.f1613c.get(i3);
            int i4 = bVar.f1615a;
            if (i4 == 8) {
                int i5 = bVar.f1616b;
                if (i5 == i2) {
                    i2 = bVar.f1618d;
                } else {
                    if (i5 < i2) {
                        i2--;
                    }
                    if (bVar.f1618d <= i2) {
                        i2++;
                    }
                }
            } else {
                int i6 = bVar.f1616b;
                if (i6 > i2) {
                    continue;
                } else if (i4 == 2) {
                    int i7 = bVar.f1618d;
                    if (i2 < i6 + i7) {
                        return -1;
                    }
                    i2 -= i7;
                } else if (i4 == 1) {
                    i2 += bVar.f1618d;
                }
            }
            i3++;
        }
        return i2;
    }

    private void e(b bVar) {
        int i2 = bVar.f1616b;
        int i3 = bVar.f1618d + i2;
        int i4 = i2;
        int i5 = 0;
        char c2 = 65535;
        while (i2 < i3) {
            if (this.f1614d.a(i2) != null || d(i2)) {
                if (c2 == 0) {
                    f(a(4, i4, i5, bVar.f1617c));
                    i4 = i2;
                    i5 = 0;
                }
                c2 = 1;
            } else {
                if (c2 == 1) {
                    g(a(4, i4, i5, bVar.f1617c));
                    i4 = i2;
                    i5 = 0;
                }
                c2 = 0;
            }
            i5++;
            i2++;
        }
        if (i5 != bVar.f1618d) {
            Object obj = bVar.f1617c;
            a(bVar);
            bVar = a(4, i4, i5, obj);
        }
        if (c2 == 0) {
            f(bVar);
        } else {
            g(bVar);
        }
    }

    private int d(int i2, int i3) {
        for (int size = this.f1613c.size() - 1; size >= 0; size--) {
            b bVar = this.f1613c.get(size);
            int i4 = bVar.f1615a;
            if (i4 == 8) {
                int i5 = bVar.f1616b;
                int i6 = bVar.f1618d;
                if (i5 >= i6) {
                    i6 = i5;
                    i5 = i6;
                }
                if (i2 < i5 || i2 > i6) {
                    int i7 = bVar.f1616b;
                    if (i2 < i7) {
                        if (i3 == 1) {
                            bVar.f1616b = i7 + 1;
                            bVar.f1618d++;
                        } else if (i3 == 2) {
                            bVar.f1616b = i7 - 1;
                            bVar.f1618d--;
                        }
                    }
                } else {
                    int i8 = bVar.f1616b;
                    if (i5 == i8) {
                        if (i3 == 1) {
                            bVar.f1618d++;
                        } else if (i3 == 2) {
                            bVar.f1618d--;
                        }
                        i2++;
                    } else {
                        if (i3 == 1) {
                            bVar.f1616b = i8 + 1;
                        } else if (i3 == 2) {
                            bVar.f1616b = i8 - 1;
                        }
                        i2--;
                    }
                }
            } else {
                int i9 = bVar.f1616b;
                if (i9 <= i2) {
                    if (i4 == 1) {
                        i2 -= bVar.f1618d;
                    } else if (i4 == 2) {
                        i2 += bVar.f1618d;
                    }
                } else if (i3 == 1) {
                    bVar.f1616b = i9 + 1;
                } else if (i3 == 2) {
                    bVar.f1616b = i9 - 1;
                }
            }
        }
        for (int size2 = this.f1613c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f1613c.get(size2);
            if (bVar2.f1615a == 8) {
                int i10 = bVar2.f1618d;
                if (i10 == bVar2.f1616b || i10 < 0) {
                    this.f1613c.remove(size2);
                    a(bVar2);
                }
            } else if (bVar2.f1618d <= 0) {
                this.f1613c.remove(size2);
                a(bVar2);
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(int i2, int i3, Object obj) {
        if (i3 < 1) {
            return false;
        }
        this.f1612b.add(a(4, i2, i3, obj));
        this.h |= 4;
        return this.f1612b.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(int i2, int i3, int i4) {
        if (i2 == i3) {
            return false;
        }
        if (i4 == 1) {
            this.f1612b.add(a(8, i2, i3, null));
            this.h |= 8;
            return this.f1612b.size() == 1;
        }
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    public int a(int i2) {
        int size = this.f1612b.size();
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = this.f1612b.get(i3);
            int i4 = bVar.f1615a;
            if (i4 != 1) {
                if (i4 == 2) {
                    int i5 = bVar.f1616b;
                    if (i5 <= i2) {
                        int i6 = bVar.f1618d;
                        if (i5 + i6 > i2) {
                            return -1;
                        }
                        i2 -= i6;
                    } else {
                        continue;
                    }
                } else if (i4 == 8) {
                    int i7 = bVar.f1616b;
                    if (i7 == i2) {
                        i2 = bVar.f1618d;
                    } else {
                        if (i7 < i2) {
                            i2--;
                        }
                        if (bVar.f1618d <= i2) {
                            i2++;
                        }
                    }
                }
            } else if (bVar.f1616b <= i2) {
                i2 += bVar.f1618d;
            }
        }
        return i2;
    }

    @Override // androidx.recyclerview.widget.x.a
    public b a(int i2, int i3, int i4, Object obj) {
        b a2 = this.f1611a.a();
        if (a2 == null) {
            return new b(i2, i3, i4, obj);
        }
        a2.f1615a = i2;
        a2.f1616b = i3;
        a2.f1618d = i4;
        a2.f1617c = obj;
        return a2;
    }

    private boolean d(int i2) {
        int size = this.f1613c.size();
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = this.f1613c.get(i3);
            int i4 = bVar.f1615a;
            if (i4 == 8) {
                if (a(bVar.f1618d, i3 + 1) == i2) {
                    return true;
                }
            } else if (i4 == 1) {
                int i5 = bVar.f1616b;
                int i6 = bVar.f1618d + i5;
                while (i5 < i6) {
                    if (a(i5, i3 + 1) == i2) {
                        return true;
                    }
                    i5++;
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.x.a
    public void a(b bVar) {
        if (!this.f) {
            bVar.f1617c = null;
            this.f1611a.a(bVar);
        }
    }

    void a(List<b> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a(list.get(i2));
        }
        list.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return !this.f1613c.isEmpty() && !this.f1612b.isEmpty();
    }
}
