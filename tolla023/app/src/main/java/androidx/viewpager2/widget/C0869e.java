package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* renamed from: androidx.viewpager2.widget.e */
/* loaded from: classes.dex */
public final class C0869e extends RecyclerView.AbstractC0695t {

    /* renamed from: a */
    private ViewPager2.AbstractC0853i f4184a;

    /* renamed from: b */
    private final ViewPager2 f4185b;

    /* renamed from: c */
    private final RecyclerView f4186c;

    /* renamed from: d */
    private final LinearLayoutManager f4187d;

    /* renamed from: e */
    private int f4188e;

    /* renamed from: f */
    private int f4189f;

    /* renamed from: g */
    private C0870a f4190g = new C0870a();

    /* renamed from: h */
    private int f4191h;

    /* renamed from: i */
    private int f4192i;

    /* renamed from: j */
    private boolean f4193j;

    /* renamed from: k */
    private boolean f4194k;

    /* renamed from: l */
    private boolean f4195l;

    /* renamed from: m */
    private boolean f4196m;

    /* renamed from: androidx.viewpager2.widget.e$a */
    /* loaded from: classes.dex */
    public static final class C0870a {

        /* renamed from: a */
        int f4197a;

        /* renamed from: b */
        float f4198b;

        /* renamed from: c */
        int f4199c;

        C0870a() {
        }

        /* renamed from: a */
        void m23789a() {
            this.f4197a = -1;
            this.f4198b = 0.0f;
            this.f4199c = 0;
        }
    }

    public C0869e(ViewPager2 viewPager2) {
        this.f4185b = viewPager2;
        RecyclerView recyclerView = viewPager2.f4143k;
        this.f4186c = recyclerView;
        this.f4187d = (LinearLayoutManager) recyclerView.getLayoutManager();
        m23793n();
    }

    /* renamed from: c */
    private void m23804c(int i, float f, int i2) {
        ViewPager2.AbstractC0853i abstractC0853i = this.f4184a;
        if (abstractC0853i != null) {
            abstractC0853i.mo23808b(i, f, i2);
        }
    }

    /* renamed from: d */
    private void m23803d(int i) {
        ViewPager2.AbstractC0853i abstractC0853i = this.f4184a;
        if (abstractC0853i != null) {
            abstractC0853i.mo23807c(i);
        }
    }

    /* renamed from: e */
    private void m23802e(int i) {
        if ((this.f4188e == 3 && this.f4189f == 0) || this.f4189f == i) {
            return;
        }
        this.f4189f = i;
        ViewPager2.AbstractC0853i abstractC0853i = this.f4184a;
        if (abstractC0853i == null) {
            return;
        }
        abstractC0853i.mo23809a(i);
    }

    /* renamed from: f */
    private int m23801f() {
        return this.f4187d.m24872k2();
    }

    /* renamed from: k */
    private boolean m23796k() {
        int i = this.f4188e;
        return i == 1 || i == 4;
    }

    /* renamed from: n */
    private void m23793n() {
        this.f4188e = 0;
        this.f4189f = 0;
        this.f4190g.m23789a();
        this.f4191h = -1;
        this.f4192i = -1;
        this.f4193j = false;
        this.f4194k = false;
        this.f4196m = false;
        this.f4195l = false;
    }

    /* renamed from: p */
    private void m23791p(boolean z) {
        this.f4196m = z;
        this.f4188e = z ? 4 : 1;
        int i = this.f4192i;
        if (i != -1) {
            this.f4191h = i;
            this.f4192i = -1;
        } else if (this.f4191h == -1) {
            this.f4191h = m23801f();
        }
        m23802e(1);
    }

    /* renamed from: q */
    private void m23790q() {
        int top;
        C0870a c0870a = this.f4190g;
        int m24872k2 = this.f4187d.m24872k2();
        c0870a.f4197a = m24872k2;
        if (m24872k2 == -1) {
            c0870a.m23789a();
            return;
        }
        View mo24683N = this.f4187d.mo24683N(m24872k2);
        if (mo24683N == null) {
            c0870a.m23789a();
            return;
        }
        int m24645l0 = this.f4187d.m24645l0(mo24683N);
        int m24633q0 = this.f4187d.m24633q0(mo24683N);
        int m24626t0 = this.f4187d.m24626t0(mo24683N);
        int m24675S = this.f4187d.m24675S(mo24683N);
        ViewGroup.LayoutParams layoutParams = mo24683N.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            m24645l0 += marginLayoutParams.leftMargin;
            m24633q0 += marginLayoutParams.rightMargin;
            m24626t0 += marginLayoutParams.topMargin;
            m24675S += marginLayoutParams.bottomMargin;
        }
        int height = mo24683N.getHeight() + m24626t0 + m24675S;
        int width = mo24683N.getWidth() + m24645l0 + m24633q0;
        if (this.f4187d.m24858y2() == 0) {
            top = (mo24683N.getLeft() - m24645l0) - this.f4186c.getPaddingLeft();
            if (this.f4185b.m23865d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (mo24683N.getTop() - m24626t0) - this.f4186c.getPaddingTop();
        }
        int i = -top;
        c0870a.f4199c = i;
        if (i >= 0) {
            c0870a.f4198b = height == 0 ? 0.0f : i / height;
        } else if (!new C0864a(this.f4187d).m23814d()) {
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(c0870a.f4199c)));
        } else {
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
    /* renamed from: a */
    public void mo8930a(RecyclerView recyclerView, int i) {
        boolean z = true;
        if (!(this.f4188e == 1 && this.f4189f == 1) && i == 1) {
            m23791p(false);
        } else if (m23796k() && i == 2) {
            if (!this.f4194k) {
                return;
            }
            m23802e(2);
            this.f4193j = true;
        } else {
            if (m23796k() && i == 0) {
                m23790q();
                if (!this.f4194k) {
                    int i2 = this.f4190g.f4197a;
                    if (i2 != -1) {
                        m23804c(i2, 0.0f, 0);
                    }
                } else {
                    C0870a c0870a = this.f4190g;
                    if (c0870a.f4199c == 0) {
                        int i3 = this.f4191h;
                        int i4 = c0870a.f4197a;
                        if (i3 != i4) {
                            m23803d(i4);
                        }
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    m23802e(0);
                    m23793n();
                }
            }
            if (this.f4188e != 2 || i != 0 || !this.f4195l) {
                return;
            }
            m23790q();
            C0870a c0870a2 = this.f4190g;
            if (c0870a2.f4199c != 0) {
                return;
            }
            int i5 = this.f4192i;
            int i6 = c0870a2.f4197a;
            if (i5 != i6) {
                if (i6 == -1) {
                    i6 = 0;
                }
                m23803d(i6);
            }
            m23802e(0);
            m23793n();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
        if (r3.f4191h != r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
        if ((r5 < 0) == r3.f4185b.m23865d()) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6970b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        boolean z;
        this.f4194k = true;
        m23790q();
        if (this.f4193j) {
            this.f4193j = false;
            if (i2 <= 0) {
                if (i2 == 0) {
                }
                z = false;
                if (z) {
                    C0870a c0870a = this.f4190g;
                    if (c0870a.f4199c != 0) {
                        i3 = c0870a.f4197a + 1;
                        this.f4192i = i3;
                    }
                }
                i3 = this.f4190g.f4197a;
                this.f4192i = i3;
            }
            z = true;
            if (z) {
            }
            i3 = this.f4190g.f4197a;
            this.f4192i = i3;
        } else if (this.f4188e == 0) {
            i3 = this.f4190g.f4197a;
            if (i3 == -1) {
                i3 = 0;
            }
            m23803d(i3);
        }
        C0870a c0870a2 = this.f4190g;
        int i4 = c0870a2.f4197a;
        if (i4 == -1) {
            i4 = 0;
        }
        m23804c(i4, c0870a2.f4198b, c0870a2.f4199c);
        C0870a c0870a3 = this.f4190g;
        int i5 = c0870a3.f4197a;
        int i6 = this.f4192i;
        if ((i5 == i6 || i6 == -1) && c0870a3.f4199c == 0 && this.f4189f != 1) {
            m23802e(0);
            m23793n();
        }
    }

    /* renamed from: g */
    public double m23800g() {
        m23790q();
        C0870a c0870a = this.f4190g;
        return c0870a.f4197a + c0870a.f4198b;
    }

    /* renamed from: h */
    public int m23799h() {
        return this.f4189f;
    }

    /* renamed from: i */
    public boolean m23798i() {
        return this.f4196m;
    }

    /* renamed from: j */
    public boolean m23797j() {
        return this.f4189f == 0;
    }

    /* renamed from: l */
    public void m23795l() {
        this.f4195l = true;
    }

    /* renamed from: m */
    public void m23794m(int i, boolean z) {
        this.f4188e = z ? 2 : 3;
        boolean z2 = false;
        this.f4196m = false;
        if (this.f4192i != i) {
            z2 = true;
        }
        this.f4192i = i;
        m23802e(2);
        if (z2) {
            m23803d(i);
        }
    }

    /* renamed from: o */
    public void m23792o(ViewPager2.AbstractC0853i abstractC0853i) {
        this.f4184a = abstractC0853i;
    }
}
