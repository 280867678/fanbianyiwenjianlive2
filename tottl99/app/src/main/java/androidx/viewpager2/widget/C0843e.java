package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* renamed from: androidx.viewpager2.widget.e */
/* loaded from: classes.dex */
public final class C0843e extends RecyclerView.AbstractC0678t {

    /* renamed from: a */
    private ViewPager2.AbstractC0827i f4193a;

    /* renamed from: b */
    private final ViewPager2 f4194b;

    /* renamed from: c */
    private final RecyclerView f4195c;

    /* renamed from: d */
    private final LinearLayoutManager f4196d;

    /* renamed from: e */
    private int f4197e;

    /* renamed from: f */
    private int f4198f;

    /* renamed from: g */
    private C0844a f4199g = new C0844a();

    /* renamed from: h */
    private int f4200h;

    /* renamed from: i */
    private int f4201i;

    /* renamed from: j */
    private boolean f4202j;

    /* renamed from: k */
    private boolean f4203k;

    /* renamed from: l */
    private boolean f4204l;

    /* renamed from: m */
    private boolean f4205m;

    /* renamed from: androidx.viewpager2.widget.e$a */
    /* loaded from: classes.dex */
    public static final class C0844a {

        /* renamed from: a */
        int f4206a;

        /* renamed from: b */
        float f4207b;

        /* renamed from: c */
        int f4208c;

        C0844a() {
        }

        /* renamed from: a */
        void mo5025a() {
            this.f4206a = -1;
            this.f4207b = 0.0f;
            this.f4208c = 0;
        }
    }

    public C0843e(ViewPager2 viewPager2) {
        this.f4194b = viewPager2;
        RecyclerView recyclerView = viewPager2.f4152k;
        this.f4195c = recyclerView;
        this.f4196d = (LinearLayoutManager) recyclerView.getLayoutManager();
        m4844n();
    }

    /* renamed from: c */
    private void m4839c(int i, float f, int i2) {
        ViewPager2.AbstractC0827i abstractC0827i = this.f4193a;
        if (abstractC0827i != null) {
            abstractC0827i.mo4997b(i, f, i2);
        }
    }

    /* renamed from: d */
    private void m4840d(int i) {
        ViewPager2.AbstractC0827i abstractC0827i = this.f4193a;
        if (abstractC0827i != null) {
            abstractC0827i.mo4977c(i);
        }
    }

    /* renamed from: e */
    private void m4841e(int i) {
        if ((this.f4197e == 3 && this.f4198f == 0) || this.f4198f == i) {
            return;
        }
        this.f4198f = i;
        ViewPager2.AbstractC0827i abstractC0827i = this.f4193a;
        if (abstractC0827i == null) {
            return;
        }
        abstractC0827i.mo4976a(i);
    }

    /* renamed from: f */
    private int m4842f() {
        return this.f4196d.mo3713k2();
    }

    /* renamed from: k */
    private boolean m4843k() {
        int i = this.f4197e;
        return i == 1 || i == 4;
    }

    /* renamed from: n */
    private void m4844n() {
        this.f4197e = 0;
        this.f4198f = 0;
        this.f4199g.mo5025a();
        this.f4200h = -1;
        this.f4201i = -1;
        this.f4202j = false;
        this.f4203k = false;
        this.f4205m = false;
        this.f4204l = false;
    }

    /* renamed from: p */
    private void m4845p(boolean z) {
        this.f4205m = z;
        this.f4197e = z ? 4 : 1;
        int i = this.f4201i;
        if (i != -1) {
            this.f4200h = i;
            this.f4201i = -1;
        } else if (this.f4200h == -1) {
            this.f4200h = m4842f();
        }
        m4841e(1);
    }

    /* renamed from: q */
    private void m4846q() {
        int top;
        C0844a c0844a = this.f4199g;
        int mo3713k2 = this.f4196d.mo3713k2();
        c0844a.f4206a = mo3713k2;
        if (mo3713k2 == -1) {
            c0844a.mo5025a();
            return;
        }
        View mo3697N = this.f4196d.mo3697N(mo3713k2);
        if (mo3697N == null) {
            c0844a.mo5025a();
            return;
        }
        int mo3987l0 = this.f4196d.mo3987l0(mo3697N);
        int mo3998q0 = this.f4196d.mo3998q0(mo3697N);
        int mo4005t0 = this.f4196d.mo4005t0(mo3697N);
        int mo3953S = this.f4196d.mo3953S(mo3697N);
        ViewGroup.LayoutParams layoutParams = mo3697N.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            mo3987l0 += marginLayoutParams.leftMargin;
            mo3998q0 += marginLayoutParams.rightMargin;
            mo4005t0 += marginLayoutParams.topMargin;
            mo3953S += marginLayoutParams.bottomMargin;
        }
        int height = mo3697N.getHeight() + mo4005t0 + mo3953S;
        int width = mo3697N.getWidth() + mo3987l0 + mo3998q0;
        if (this.f4196d.mo3724y2() == 0) {
            top = (mo3697N.getLeft() - mo3987l0) - this.f4195c.getPaddingLeft();
            if (this.f4194b.mo4947d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (mo3697N.getTop() - mo4005t0) - this.f4195c.getPaddingTop();
        }
        int i = -top;
        c0844a.f4208c = i;
        if (i >= 0) {
            c0844a.f4207b = height == 0 ? 0.0f : i / height;
        } else if (!new C0838a(this.f4196d).mo5011d()) {
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(c0844a.f4208c)));
        } else {
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0678t
    /* renamed from: a */
    public void mo4199a(RecyclerView recyclerView, int i) {
        boolean z = true;
        if (!(this.f4197e == 1 && this.f4198f == 1) && i == 1) {
            m4845p(false);
        } else if (m4843k() && i == 2) {
            if (!this.f4203k) {
                return;
            }
            m4841e(2);
            this.f4202j = true;
        } else {
            if (m4843k() && i == 0) {
                m4846q();
                if (!this.f4203k) {
                    int i2 = this.f4199g.f4206a;
                    if (i2 != -1) {
                        m4839c(i2, 0.0f, 0);
                    }
                } else {
                    C0844a c0844a = this.f4199g;
                    if (c0844a.f4208c == 0) {
                        int i3 = this.f4200h;
                        int i4 = c0844a.f4206a;
                        if (i3 != i4) {
                            m4840d(i4);
                        }
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    m4841e(0);
                    m4844n();
                }
            }
            if (this.f4197e != 2 || i != 0 || !this.f4204l) {
                return;
            }
            m4846q();
            C0844a c0844a2 = this.f4199g;
            if (c0844a2.f4208c != 0) {
                return;
            }
            int i5 = this.f4201i;
            int i6 = c0844a2.f4206a;
            if (i5 != i6) {
                if (i6 == -1) {
                    i6 = 0;
                }
                m4840d(i6);
            }
            m4841e(0);
            m4844n();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
        if (r3.f4200h != r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
        if ((r5 < 0) == r3.f4194b.mo4947d()) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0678t
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo4200b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        boolean z;
        this.f4203k = true;
        m4846q();
        if (this.f4202j) {
            this.f4202j = false;
            if (i2 <= 0) {
                if (i2 == 0) {
                }
                z = false;
                if (z) {
                    C0844a c0844a = this.f4199g;
                    if (c0844a.f4208c != 0) {
                        i3 = c0844a.f4206a + 1;
                        this.f4201i = i3;
                    }
                }
                i3 = this.f4199g.f4206a;
                this.f4201i = i3;
            }
            z = true;
            if (z) {
            }
            i3 = this.f4199g.f4206a;
            this.f4201i = i3;
        } else if (this.f4197e == 0) {
            i3 = this.f4199g.f4206a;
            if (i3 == -1) {
                i3 = 0;
            }
            m4840d(i3);
        }
        C0844a c0844a2 = this.f4199g;
        int i4 = c0844a2.f4206a;
        if (i4 == -1) {
            i4 = 0;
        }
        m4839c(i4, c0844a2.f4207b, c0844a2.f4208c);
        C0844a c0844a3 = this.f4199g;
        int i5 = c0844a3.f4206a;
        int i6 = this.f4201i;
        if ((i5 == i6 || i6 == -1) && c0844a3.f4208c == 0 && this.f4198f != 1) {
            m4841e(0);
            m4844n();
        }
    }

    /* renamed from: g */
    public double mo5018g() {
        m4846q();
        C0844a c0844a = this.f4199g;
        return c0844a.f4206a + c0844a.f4207b;
    }

    /* renamed from: h */
    public int mo5019h() {
        return this.f4198f;
    }

    /* renamed from: i */
    public boolean mo5020i() {
        return this.f4205m;
    }

    /* renamed from: j */
    public boolean mo5021j() {
        return this.f4198f == 0;
    }

    /* renamed from: l */
    public void mo5022l() {
        this.f4204l = true;
    }

    /* renamed from: m */
    public void mo5023m(int i, boolean z) {
        this.f4197e = z ? 2 : 3;
        boolean z2 = false;
        this.f4205m = false;
        if (this.f4201i != i) {
            z2 = true;
        }
        this.f4201i = i;
        m4841e(2);
        if (z2) {
            m4840d(i);
        }
    }

    /* renamed from: o */
    public void mo5024o(ViewPager2.AbstractC0827i abstractC0827i) {
        this.f4193a = abstractC0827i;
    }
}
