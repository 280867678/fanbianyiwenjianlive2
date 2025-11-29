package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* renamed from: androidx.viewpager2.widget.e */
/* loaded from: classes.dex */
public final class C0861e extends RecyclerView.AbstractC0695t {

    /* renamed from: a */
    private ViewPager2.AbstractC0845i f4199a;

    /* renamed from: b */
    private final ViewPager2 f4200b;

    /* renamed from: c */
    private final RecyclerView f4201c;

    /* renamed from: d */
    private final LinearLayoutManager f4202d;

    /* renamed from: e */
    private int f4203e;

    /* renamed from: f */
    private int f4204f;

    /* renamed from: g */
    private C0862a f4205g = new C0862a();

    /* renamed from: h */
    private int f4206h;

    /* renamed from: i */
    private int f4207i;

    /* renamed from: j */
    private boolean f4208j;

    /* renamed from: k */
    private boolean f4209k;

    /* renamed from: l */
    private boolean f4210l;

    /* renamed from: m */
    private boolean f4211m;

    /* renamed from: androidx.viewpager2.widget.e$a */
    /* loaded from: classes.dex */
    public static final class C0862a {

        /* renamed from: a */
        int f4212a;

        /* renamed from: b */
        float f4213b;

        /* renamed from: c */
        int f4214c;

        C0862a() {
        }

        /* renamed from: a */
        void m22744a() {
            this.f4212a = -1;
            this.f4213b = 0.0f;
            this.f4214c = 0;
        }
    }

    public C0861e(ViewPager2 viewPager2) {
        this.f4200b = viewPager2;
        RecyclerView recyclerView = viewPager2.f4158k;
        this.f4201c = recyclerView;
        this.f4202d = (LinearLayoutManager) recyclerView.getLayoutManager();
        m22748n();
    }

    /* renamed from: c */
    private void m22759c(int i, float f, int i2) {
        ViewPager2.AbstractC0845i abstractC0845i = this.f4199a;
        if (abstractC0845i != null) {
            abstractC0845i.mo22763b(i, f, i2);
        }
    }

    /* renamed from: d */
    private void m22758d(int i) {
        ViewPager2.AbstractC0845i abstractC0845i = this.f4199a;
        if (abstractC0845i != null) {
            abstractC0845i.mo22762c(i);
        }
    }

    /* renamed from: e */
    private void m22757e(int i) {
        if ((this.f4203e == 3 && this.f4204f == 0) || this.f4204f == i) {
            return;
        }
        this.f4204f = i;
        ViewPager2.AbstractC0845i abstractC0845i = this.f4199a;
        if (abstractC0845i == null) {
            return;
        }
        abstractC0845i.mo22764a(i);
    }

    /* renamed from: f */
    private int m22756f() {
        return this.f4202d.m23837k2();
    }

    /* renamed from: k */
    private boolean m22751k() {
        int i = this.f4203e;
        return i == 1 || i == 4;
    }

    /* renamed from: n */
    private void m22748n() {
        this.f4203e = 0;
        this.f4204f = 0;
        this.f4205g.m22744a();
        this.f4206h = -1;
        this.f4207i = -1;
        this.f4208j = false;
        this.f4209k = false;
        this.f4211m = false;
        this.f4210l = false;
    }

    /* renamed from: p */
    private void m22746p(boolean z) {
        this.f4211m = z;
        this.f4203e = z ? 4 : 1;
        int i = this.f4207i;
        if (i != -1) {
            this.f4206h = i;
            this.f4207i = -1;
        } else if (this.f4206h == -1) {
            this.f4206h = m22756f();
        }
        m22757e(1);
    }

    /* renamed from: q */
    private void m22745q() {
        int top;
        C0862a c0862a = this.f4205g;
        int m23837k2 = this.f4202d.m23837k2();
        c0862a.f4212a = m23837k2;
        if (m23837k2 == -1) {
            c0862a.m22744a();
            return;
        }
        View mo23649N = this.f4202d.mo23649N(m23837k2);
        if (mo23649N == null) {
            c0862a.m22744a();
            return;
        }
        int m23611l0 = this.f4202d.m23611l0(mo23649N);
        int m23599q0 = this.f4202d.m23599q0(mo23649N);
        int m23592t0 = this.f4202d.m23592t0(mo23649N);
        int m23641S = this.f4202d.m23641S(mo23649N);
        ViewGroup.LayoutParams layoutParams = mo23649N.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            m23611l0 += marginLayoutParams.leftMargin;
            m23599q0 += marginLayoutParams.rightMargin;
            m23592t0 += marginLayoutParams.topMargin;
            m23641S += marginLayoutParams.bottomMargin;
        }
        int height = mo23649N.getHeight() + m23592t0 + m23641S;
        int width = mo23649N.getWidth() + m23611l0 + m23599q0;
        if (this.f4202d.m23823y2() == 0) {
            top = (mo23649N.getLeft() - m23611l0) - this.f4201c.getPaddingLeft();
            if (this.f4200b.m22820d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (mo23649N.getTop() - m23592t0) - this.f4201c.getPaddingTop();
        }
        int i = -top;
        c0862a.f4214c = i;
        if (i >= 0) {
            c0862a.f4213b = height == 0 ? 0.0f : i / height;
        } else if (!new C0856a(this.f4202d).m22769d()) {
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(c0862a.f4214c)));
        } else {
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
    /* renamed from: a */
    public void mo8020a(RecyclerView recyclerView, int i) {
        boolean z = true;
        if (!(this.f4203e == 1 && this.f4204f == 1) && i == 1) {
            m22746p(false);
        } else if (m22751k() && i == 2) {
            if (!this.f4209k) {
                return;
            }
            m22757e(2);
            this.f4208j = true;
        } else {
            if (m22751k() && i == 0) {
                m22745q();
                if (!this.f4209k) {
                    int i2 = this.f4205g.f4212a;
                    if (i2 != -1) {
                        m22759c(i2, 0.0f, 0);
                    }
                } else {
                    C0862a c0862a = this.f4205g;
                    if (c0862a.f4214c == 0) {
                        int i3 = this.f4206h;
                        int i4 = c0862a.f4212a;
                        if (i3 != i4) {
                            m22758d(i4);
                        }
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    m22757e(0);
                    m22748n();
                }
            }
            if (this.f4203e != 2 || i != 0 || !this.f4210l) {
                return;
            }
            m22745q();
            C0862a c0862a2 = this.f4205g;
            if (c0862a2.f4214c != 0) {
                return;
            }
            int i5 = this.f4207i;
            int i6 = c0862a2.f4212a;
            if (i5 != i6) {
                if (i6 == -1) {
                    i6 = 0;
                }
                m22758d(i6);
            }
            m22757e(0);
            m22748n();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
        if (r3.f4206h != r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
        if ((r5 < 0) == r3.f4200b.m22820d()) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6483b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        boolean z;
        this.f4209k = true;
        m22745q();
        if (this.f4208j) {
            this.f4208j = false;
            if (i2 <= 0) {
                if (i2 == 0) {
                }
                z = false;
                if (z) {
                    C0862a c0862a = this.f4205g;
                    if (c0862a.f4214c != 0) {
                        i3 = c0862a.f4212a + 1;
                        this.f4207i = i3;
                    }
                }
                i3 = this.f4205g.f4212a;
                this.f4207i = i3;
            }
            z = true;
            if (z) {
            }
            i3 = this.f4205g.f4212a;
            this.f4207i = i3;
        } else if (this.f4203e == 0) {
            i3 = this.f4205g.f4212a;
            if (i3 == -1) {
                i3 = 0;
            }
            m22758d(i3);
        }
        C0862a c0862a2 = this.f4205g;
        int i4 = c0862a2.f4212a;
        if (i4 == -1) {
            i4 = 0;
        }
        m22759c(i4, c0862a2.f4213b, c0862a2.f4214c);
        C0862a c0862a3 = this.f4205g;
        int i5 = c0862a3.f4212a;
        int i6 = this.f4207i;
        if ((i5 == i6 || i6 == -1) && c0862a3.f4214c == 0 && this.f4204f != 1) {
            m22757e(0);
            m22748n();
        }
    }

    /* renamed from: g */
    public double m22755g() {
        m22745q();
        C0862a c0862a = this.f4205g;
        return c0862a.f4212a + c0862a.f4213b;
    }

    /* renamed from: h */
    public int m22754h() {
        return this.f4204f;
    }

    /* renamed from: i */
    public boolean m22753i() {
        return this.f4211m;
    }

    /* renamed from: j */
    public boolean m22752j() {
        return this.f4204f == 0;
    }

    /* renamed from: l */
    public void m22750l() {
        this.f4210l = true;
    }

    /* renamed from: m */
    public void m22749m(int i, boolean z) {
        this.f4203e = z ? 2 : 3;
        boolean z2 = false;
        this.f4211m = false;
        if (this.f4207i != i) {
            z2 = true;
        }
        this.f4207i = i;
        m22757e(2);
        if (z2) {
            m22758d(i);
        }
    }

    /* renamed from: o */
    public void m22747o(ViewPager2.AbstractC0845i abstractC0845i) {
        this.f4199a = abstractC0845i;
    }
}
