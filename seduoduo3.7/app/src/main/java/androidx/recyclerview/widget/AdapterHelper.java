package androidx.recyclerview.widget;

import androidx.core.util.Pools;
import androidx.recyclerview.widget.OpReorderer;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class AdapterHelper implements OpReorderer.Callback {

    /* renamed from: a */
    public Pools.Pool<UpdateOp> f4928a;

    /* renamed from: b */
    public final ArrayList<UpdateOp> f4929b;

    /* renamed from: c */
    public final ArrayList<UpdateOp> f4930c;

    /* renamed from: d */
    public final Callback f4931d;

    /* renamed from: e */
    public Runnable f4932e;

    /* renamed from: f */
    public final boolean f4933f;

    /* renamed from: g */
    public final OpReorderer f4934g;

    /* renamed from: h */
    public int f4935h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Callback {
        /* renamed from: a */
        RecyclerView.ViewHolder mo37448a(int i);

        /* renamed from: a */
        void mo37447a(int i, int i2);

        /* renamed from: a */
        void mo37446a(int i, int i2, Object obj);

        /* renamed from: a */
        void mo37445a(UpdateOp updateOp);

        /* renamed from: b */
        void mo37444b(int i, int i2);

        /* renamed from: b */
        void mo37443b(UpdateOp updateOp);

        /* renamed from: c */
        void mo37442c(int i, int i2);

        /* renamed from: d */
        void mo37440d(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class UpdateOp {

        /* renamed from: a */
        public int f4936a;

        /* renamed from: b */
        public int f4937b;

        /* renamed from: c */
        public Object f4938c;

        /* renamed from: d */
        public int f4939d;

        public UpdateOp(int i, int i2, int i3, Object obj) {
            this.f4936a = i;
            this.f4937b = i2;
            this.f4939d = i3;
            this.f4938c = obj;
        }

        /* renamed from: a */
        public String m37925a() {
            int i = this.f4936a;
            return i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || UpdateOp.class != obj.getClass()) {
                return false;
            }
            UpdateOp updateOp = (UpdateOp) obj;
            int i = this.f4936a;
            if (i != updateOp.f4936a) {
                return false;
            }
            if (i == 8 && Math.abs(this.f4939d - this.f4937b) == 1 && this.f4939d == updateOp.f4937b && this.f4937b == updateOp.f4939d) {
                return true;
            }
            if (this.f4939d != updateOp.f4939d || this.f4937b != updateOp.f4937b) {
                return false;
            }
            Object obj2 = this.f4938c;
            if (obj2 != null) {
                if (!obj2.equals(updateOp.f4938c)) {
                    return false;
                }
            } else if (updateOp.f4938c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f4936a * 31) + this.f4937b) * 31) + this.f4939d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m37925a() + ",s:" + this.f4937b + "c:" + this.f4939d + ",p:" + this.f4938c + "]";
        }
    }

    public AdapterHelper(Callback callback) {
        this(callback, false);
    }

    /* renamed from: a */
    public void m37949a() {
        int size = this.f4930c.size();
        for (int i = 0; i < size; i++) {
            this.f4931d.mo37443b(this.f4930c.get(i));
        }
        m37943a(this.f4930c);
        this.f4935h = 0;
    }

    /* renamed from: b */
    public final boolean m37941b(int i) {
        int size = this.f4930c.size();
        for (int i2 = 0; i2 < size; i2++) {
            UpdateOp updateOp = this.f4930c.get(i2);
            int i3 = updateOp.f4936a;
            if (i3 == 8) {
                if (m37947a(updateOp.f4939d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = updateOp.f4937b;
                int i5 = updateOp.f4939d + i4;
                while (i4 < i5) {
                    if (m37947a(i4, i2 + 1) == i) {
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

    /* renamed from: c */
    public final void m37935c(UpdateOp updateOp) {
        m37926g(updateOp);
    }

    /* renamed from: d */
    public final void m37931d(UpdateOp updateOp) {
        char c;
        boolean z;
        int i = updateOp.f4937b;
        int i2 = updateOp.f4939d + i;
        int i3 = 0;
        char c2 = 65535;
        int i4 = i;
        while (i4 < i2) {
            if (this.f4931d.mo37448a(i4) != null || m37941b(i4)) {
                if (c2 == 0) {
                    m37927f(mo37618a(2, i, i3, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 1;
            } else {
                if (c2 == 1) {
                    m37926g(mo37618a(2, i, i3, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 0;
            }
            if (z) {
                i4 -= i3;
                i2 -= i3;
                i3 = 1;
            } else {
                i3++;
            }
            i4++;
            c2 = c;
        }
        if (i3 != updateOp.f4939d) {
            mo37617a(updateOp);
            updateOp = mo37618a(2, i, i3, null);
        }
        if (c2 == 0) {
            m37927f(updateOp);
        } else {
            m37926g(updateOp);
        }
    }

    /* renamed from: e */
    public void m37930e() {
        this.f4934g.m37621b(this.f4929b);
        int size = this.f4929b.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = this.f4929b.get(i);
            int i2 = updateOp.f4936a;
            if (i2 == 1) {
                m37939b(updateOp);
            } else if (i2 == 2) {
                m37931d(updateOp);
            } else if (i2 == 4) {
                m37929e(updateOp);
            } else if (i2 == 8) {
                m37935c(updateOp);
            }
            Runnable runnable = this.f4932e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f4929b.clear();
    }

    /* renamed from: f */
    public void m37928f() {
        m37943a(this.f4929b);
        m37943a(this.f4930c);
        this.f4935h = 0;
    }

    /* renamed from: g */
    public final void m37926g(UpdateOp updateOp) {
        this.f4930c.add(updateOp);
        int i = updateOp.f4936a;
        if (i == 1) {
            this.f4931d.mo37442c(updateOp.f4937b, updateOp.f4939d);
        } else if (i == 2) {
            this.f4931d.mo37444b(updateOp.f4937b, updateOp.f4939d);
        } else if (i == 4) {
            this.f4931d.mo37446a(updateOp.f4937b, updateOp.f4939d, updateOp.f4938c);
        } else if (i == 8) {
            this.f4931d.mo37447a(updateOp.f4937b, updateOp.f4939d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + updateOp);
        }
    }

    public AdapterHelper(Callback callback, boolean z) {
        this.f4928a = new Pools.SimplePool(30);
        this.f4929b = new ArrayList<>();
        this.f4930c = new ArrayList<>();
        this.f4935h = 0;
        this.f4931d = callback;
        this.f4933f = z;
        this.f4934g = new OpReorderer(this);
    }

    /* renamed from: c */
    public boolean m37938c() {
        return this.f4929b.size() > 0;
    }

    /* renamed from: c */
    public int m37937c(int i) {
        return m37947a(i, 0);
    }

    /* renamed from: c */
    public boolean m37936c(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f4929b.add(mo37618a(2, i, i2, null));
        this.f4935h |= 2;
        return this.f4929b.size() == 1;
    }

    /* renamed from: f */
    public final void m37927f(UpdateOp updateOp) {
        int i;
        int i2 = updateOp.f4936a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int d = m37932d(updateOp.f4937b, i2);
        int i3 = updateOp.f4937b;
        int i4 = updateOp.f4936a;
        if (i4 == 2) {
            i = 0;
        } else if (i4 == 4) {
            i = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + updateOp);
        }
        int i5 = i3;
        int i6 = 1;
        for (int i7 = 1; i7 < updateOp.f4939d; i7++) {
            int d2 = m37932d(updateOp.f4937b + (i * i7), updateOp.f4936a);
            int i8 = updateOp.f4936a;
            if (i8 == 2 ? d2 == d : i8 == 4 && d2 == d + 1) {
                i6++;
            } else {
                UpdateOp a = mo37618a(updateOp.f4936a, d, i6, updateOp.f4938c);
                m37944a(a, i5);
                mo37617a(a);
                if (updateOp.f4936a == 4) {
                    i5 += i6;
                }
                d = d2;
                i6 = 1;
            }
        }
        Object obj = updateOp.f4938c;
        mo37617a(updateOp);
        if (i6 > 0) {
            UpdateOp a2 = mo37618a(updateOp.f4936a, d, i6, obj);
            m37944a(a2, i5);
            mo37617a(a2);
        }
    }

    /* renamed from: a */
    public void m37944a(UpdateOp updateOp, int i) {
        this.f4931d.mo37445a(updateOp);
        int i2 = updateOp.f4936a;
        if (i2 == 2) {
            this.f4931d.mo37440d(i, updateOp.f4939d);
        } else if (i2 == 4) {
            this.f4931d.mo37446a(i, updateOp.f4939d, updateOp.f4938c);
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    /* renamed from: b */
    public final void m37939b(UpdateOp updateOp) {
        m37926g(updateOp);
    }

    /* renamed from: b */
    public boolean m37940b(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f4929b.add(mo37618a(1, i, i2, null));
        this.f4935h |= 1;
        return this.f4929b.size() == 1;
    }

    /* renamed from: a */
    public int m37947a(int i, int i2) {
        int size = this.f4930c.size();
        while (i2 < size) {
            UpdateOp updateOp = this.f4930c.get(i2);
            int i3 = updateOp.f4936a;
            if (i3 == 8) {
                int i4 = updateOp.f4937b;
                if (i4 == i) {
                    i = updateOp.f4939d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (updateOp.f4939d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = updateOp.f4937b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = updateOp.f4939d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += updateOp.f4939d;
                }
            }
            i2++;
        }
        return i;
    }

    /* renamed from: b */
    public void m37942b() {
        m37949a();
        int size = this.f4929b.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = this.f4929b.get(i);
            int i2 = updateOp.f4936a;
            if (i2 == 1) {
                this.f4931d.mo37443b(updateOp);
                this.f4931d.mo37442c(updateOp.f4937b, updateOp.f4939d);
            } else if (i2 == 2) {
                this.f4931d.mo37443b(updateOp);
                this.f4931d.mo37440d(updateOp.f4937b, updateOp.f4939d);
            } else if (i2 == 4) {
                this.f4931d.mo37443b(updateOp);
                this.f4931d.mo37446a(updateOp.f4937b, updateOp.f4939d, updateOp.f4938c);
            } else if (i2 == 8) {
                this.f4931d.mo37443b(updateOp);
                this.f4931d.mo37447a(updateOp.f4937b, updateOp.f4939d);
            }
            Runnable runnable = this.f4932e;
            if (runnable != null) {
                runnable.run();
            }
        }
        m37943a(this.f4929b);
        this.f4935h = 0;
    }

    /* renamed from: e */
    public final void m37929e(UpdateOp updateOp) {
        int i = updateOp.f4937b;
        int i2 = updateOp.f4939d + i;
        int i3 = i;
        int i4 = 0;
        char c = 65535;
        while (i < i2) {
            if (this.f4931d.mo37448a(i) != null || m37941b(i)) {
                if (c == 0) {
                    m37927f(mo37618a(4, i3, i4, updateOp.f4938c));
                    i3 = i;
                    i4 = 0;
                }
                c = 1;
            } else {
                if (c == 1) {
                    m37926g(mo37618a(4, i3, i4, updateOp.f4938c));
                    i3 = i;
                    i4 = 0;
                }
                c = 0;
            }
            i4++;
            i++;
        }
        if (i4 != updateOp.f4939d) {
            Object obj = updateOp.f4938c;
            mo37617a(updateOp);
            updateOp = mo37618a(4, i3, i4, obj);
        }
        if (c == 0) {
            m37927f(updateOp);
        } else {
            m37926g(updateOp);
        }
    }

    /* renamed from: d */
    public final int m37932d(int i, int i2) {
        for (int size = this.f4930c.size() - 1; size >= 0; size--) {
            UpdateOp updateOp = this.f4930c.get(size);
            int i3 = updateOp.f4936a;
            if (i3 == 8) {
                int i4 = updateOp.f4937b;
                int i5 = updateOp.f4939d;
                if (i4 >= i5) {
                    i5 = i4;
                    i4 = i5;
                }
                if (i < i4 || i > i5) {
                    int i6 = updateOp.f4937b;
                    if (i < i6) {
                        if (i2 == 1) {
                            updateOp.f4937b = i6 + 1;
                            updateOp.f4939d++;
                        } else if (i2 == 2) {
                            updateOp.f4937b = i6 - 1;
                            updateOp.f4939d--;
                        }
                    }
                } else {
                    int i7 = updateOp.f4937b;
                    if (i4 == i7) {
                        if (i2 == 1) {
                            updateOp.f4939d++;
                        } else if (i2 == 2) {
                            updateOp.f4939d--;
                        }
                        i++;
                    } else {
                        if (i2 == 1) {
                            updateOp.f4937b = i7 + 1;
                        } else if (i2 == 2) {
                            updateOp.f4937b = i7 - 1;
                        }
                        i--;
                    }
                }
            } else {
                int i8 = updateOp.f4937b;
                if (i8 <= i) {
                    if (i3 == 1) {
                        i -= updateOp.f4939d;
                    } else if (i3 == 2) {
                        i += updateOp.f4939d;
                    }
                } else if (i2 == 1) {
                    updateOp.f4937b = i8 + 1;
                } else if (i2 == 2) {
                    updateOp.f4937b = i8 - 1;
                }
            }
        }
        for (int size2 = this.f4930c.size() - 1; size2 >= 0; size2--) {
            UpdateOp updateOp2 = this.f4930c.get(size2);
            if (updateOp2.f4936a == 8) {
                int i9 = updateOp2.f4939d;
                if (i9 == updateOp2.f4937b || i9 < 0) {
                    this.f4930c.remove(size2);
                    mo37617a(updateOp2);
                }
            } else if (updateOp2.f4939d <= 0) {
                this.f4930c.remove(size2);
                mo37617a(updateOp2);
            }
        }
        return i;
    }

    /* renamed from: a */
    public boolean m37945a(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.f4929b.add(mo37618a(4, i, i2, obj));
        this.f4935h |= 4;
        return this.f4929b.size() == 1;
    }

    /* renamed from: a */
    public boolean m37946a(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 == 1) {
            this.f4929b.add(mo37618a(8, i, i2, null));
            this.f4935h |= 8;
            return this.f4929b.size() == 1;
        }
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    /* renamed from: a */
    public int m37948a(int i) {
        int size = this.f4929b.size();
        for (int i2 = 0; i2 < size; i2++) {
            UpdateOp updateOp = this.f4929b.get(i2);
            int i3 = updateOp.f4936a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = updateOp.f4937b;
                    if (i4 <= i) {
                        int i5 = updateOp.f4939d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = updateOp.f4937b;
                    if (i6 == i) {
                        i = updateOp.f4939d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (updateOp.f4939d <= i) {
                            i++;
                        }
                    }
                }
            } else if (updateOp.f4937b <= i) {
                i += updateOp.f4939d;
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    /* renamed from: a */
    public UpdateOp mo37618a(int i, int i2, int i3, Object obj) {
        UpdateOp a = this.f4928a.mo32039a();
        if (a == null) {
            return new UpdateOp(i, i2, i3, obj);
        }
        a.f4936a = i;
        a.f4937b = i2;
        a.f4939d = i3;
        a.f4938c = obj;
        return a;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    /* renamed from: a */
    public void mo37617a(UpdateOp updateOp) {
        if (!this.f4933f) {
            updateOp.f4938c = null;
            this.f4928a.mo32038a(updateOp);
        }
    }

    /* renamed from: d */
    public boolean m37933d(int i) {
        return (i & this.f4935h) != 0;
    }

    /* renamed from: d */
    public boolean m37934d() {
        return !this.f4930c.isEmpty() && !this.f4929b.isEmpty();
    }

    /* renamed from: a */
    public void m37943a(List<UpdateOp> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mo37617a(list.get(i));
        }
        list.clear();
    }
}
