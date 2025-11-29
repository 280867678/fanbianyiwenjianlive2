package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ScrollEventAdapter extends RecyclerView.OnScrollListener {

    /* renamed from: a */
    public ViewPager2.OnPageChangeCallback f6467a;
    @NonNull

    /* renamed from: b */
    public final ViewPager2 f6468b;
    @NonNull

    /* renamed from: c */
    public final RecyclerView f6469c;
    @NonNull

    /* renamed from: d */
    public final LinearLayoutManager f6470d;

    /* renamed from: e */
    public int f6471e;

    /* renamed from: f */
    public int f6472f;

    /* renamed from: g */
    public ScrollEventValues f6473g = new ScrollEventValues();

    /* renamed from: h */
    public int f6474h;

    /* renamed from: i */
    public int f6475i;

    /* renamed from: j */
    public boolean f6476j;

    /* renamed from: k */
    public boolean f6477k;

    /* renamed from: l */
    public boolean f6478l;

    /* renamed from: m */
    public boolean f6479m;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ScrollEventValues {

        /* renamed from: a */
        public int f6480a;

        /* renamed from: b */
        public float f6481b;

        /* renamed from: c */
        public int f6482c;

        /* renamed from: a */
        public void m36164a() {
            this.f6480a = -1;
            this.f6481b = 0.0f;
            this.f6482c = 0;
        }
    }

    public ScrollEventAdapter(@NonNull ViewPager2 viewPager2) {
        this.f6468b = viewPager2;
        this.f6469c = this.f6468b.f6493k;
        this.f6470d = (LinearLayoutManager) this.f6469c.getLayoutManager();
        m36166h();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /* renamed from: a */
    public void mo20989a(@NonNull RecyclerView recyclerView, int i) {
        boolean z = true;
        if (!(this.f6471e == 1 && this.f6472f == 1) && i == 1) {
            m36174a(false);
        } else if (!m36168f() || i != 2) {
            if (m36168f() && i == 0) {
                m36165i();
                if (!this.f6477k) {
                    int i2 = this.f6473g.f6480a;
                    if (i2 != -1) {
                        m36177a(i2, 0.0f, 0);
                    }
                } else {
                    ScrollEventValues scrollEventValues = this.f6473g;
                    if (scrollEventValues.f6482c == 0) {
                        int i3 = this.f6474h;
                        int i4 = scrollEventValues.f6480a;
                        if (i3 != i4) {
                            m36178a(i4);
                        }
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    m36172b(0);
                    m36166h();
                }
            }
            if (this.f6471e == 2 && i == 0 && this.f6478l) {
                m36165i();
                ScrollEventValues scrollEventValues2 = this.f6473g;
                if (scrollEventValues2.f6482c == 0) {
                    int i5 = this.f6475i;
                    int i6 = scrollEventValues2.f6480a;
                    if (i5 != i6) {
                        if (i6 == -1) {
                            i6 = 0;
                        }
                        m36178a(i6);
                    }
                    m36172b(0);
                    m36166h();
                }
            }
        } else if (this.f6477k) {
            m36172b(2);
            this.f6476j = true;
        }
    }

    /* renamed from: b */
    public double m36173b() {
        m36165i();
        ScrollEventValues scrollEventValues = this.f6473g;
        return scrollEventValues.f6480a + scrollEventValues.f6481b;
    }

    /* renamed from: c */
    public int m36171c() {
        return this.f6472f;
    }

    /* renamed from: d */
    public boolean m36170d() {
        return this.f6479m;
    }

    /* renamed from: e */
    public boolean m36169e() {
        return this.f6472f == 0;
    }

    /* renamed from: f */
    public final boolean m36168f() {
        int i = this.f6471e;
        return i == 1 || i == 4;
    }

    /* renamed from: g */
    public void m36167g() {
        this.f6478l = true;
    }

    /* renamed from: h */
    public final void m36166h() {
        this.f6471e = 0;
        this.f6472f = 0;
        this.f6473g.m36164a();
        this.f6474h = -1;
        this.f6475i = -1;
        this.f6476j = false;
        this.f6477k = false;
        this.f6479m = false;
        this.f6478l = false;
    }

    /* renamed from: i */
    public final void m36165i() {
        int i;
        ScrollEventValues scrollEventValues = this.f6473g;
        scrollEventValues.f6480a = this.f6470d.m37719I();
        int i2 = scrollEventValues.f6480a;
        if (i2 == -1) {
            scrollEventValues.m36164a();
            return;
        }
        View c = this.f6470d.mo37339c(i2);
        if (c == null) {
            scrollEventValues.m36164a();
            return;
        }
        int k = this.f6470d.m37308k(c);
        int m = this.f6470d.m37304m(c);
        int n = this.f6470d.m37302n(c);
        int d = this.f6470d.m37328d(c);
        ViewGroup.LayoutParams layoutParams = c.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            k += marginLayoutParams.leftMargin;
            m += marginLayoutParams.rightMargin;
            n += marginLayoutParams.topMargin;
            d += marginLayoutParams.bottomMargin;
        }
        r3 = c.getHeight() + n + d;
        int width = m + c.getWidth() + k;
        if (this.f6470d.m37711Q() == 0) {
            i = (c.getLeft() - k) - this.f6469c.getPaddingLeft();
            if (this.f6468b.m36153c()) {
                i = -i;
            }
        } else {
            i = (c.getTop() - n) - this.f6469c.getPaddingTop();
        }
        scrollEventValues.f6482c = -i;
        int i3 = scrollEventValues.f6482c;
        if (i3 >= 0) {
            scrollEventValues.f6481b = width == 0 ? 0.0f : i3 / width;
        } else if (new AnimateLayoutChangeDetector(this.f6470d).m36188c()) {
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        } else {
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(scrollEventValues.f6482c)));
        }
    }

    /* renamed from: b */
    public final void m36172b(int i) {
        if ((this.f6471e != 3 || this.f6472f != 0) && this.f6472f != i) {
            this.f6472f = i;
            ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f6467a;
            if (onPageChangeCallback != null) {
                onPageChangeCallback.mo14720a(i);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        if ((r5 < 0) == r3.f6468b.m36153c()) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo20988a(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.f6477k = r4
            r3.m36165i()
            boolean r0 = r3.f6476j
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L3f
            r3.f6476j = r2
            if (r6 > 0) goto L22
            if (r6 != 0) goto L20
            if (r5 >= 0) goto L16
            r5 = 1
            goto L17
        L16:
            r5 = 0
        L17:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.f6468b
            boolean r6 = r6.m36153c()
            if (r5 != r6) goto L20
            goto L22
        L20:
            r5 = 0
            goto L23
        L22:
            r5 = 1
        L23:
            if (r5 == 0) goto L2f
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r5 = r3.f6473g
            int r6 = r5.f6482c
            if (r6 == 0) goto L2f
            int r5 = r5.f6480a
            int r5 = r5 + r4
            goto L33
        L2f:
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r5 = r3.f6473g
            int r5 = r5.f6480a
        L33:
            r3.f6475i = r5
            int r5 = r3.f6474h
            int r6 = r3.f6475i
            if (r5 == r6) goto L4d
            r3.m36178a(r6)
            goto L4d
        L3f:
            int r5 = r3.f6471e
            if (r5 != 0) goto L4d
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r5 = r3.f6473g
            int r5 = r5.f6480a
            if (r5 != r1) goto L4a
            r5 = 0
        L4a:
            r3.m36178a(r5)
        L4d:
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r5 = r3.f6473g
            int r5 = r5.f6480a
            if (r5 != r1) goto L54
            r5 = 0
        L54:
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r6 = r3.f6473g
            float r0 = r6.f6481b
            int r6 = r6.f6482c
            r3.m36177a(r5, r0, r6)
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r5 = r3.f6473g
            int r5 = r5.f6480a
            int r6 = r3.f6475i
            if (r5 == r6) goto L67
            if (r6 != r1) goto L77
        L67:
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r5 = r3.f6473g
            int r5 = r5.f6482c
            if (r5 != 0) goto L77
            int r5 = r3.f6472f
            if (r5 == r4) goto L77
            r3.m36172b(r2)
            r3.m36166h()
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.ScrollEventAdapter.mo20988a(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /* renamed from: a */
    public final void m36174a(boolean z) {
        this.f6479m = z;
        this.f6471e = z ? 4 : 1;
        int i = this.f6475i;
        if (i != -1) {
            this.f6474h = i;
            this.f6475i = -1;
        } else if (this.f6474h == -1) {
            this.f6474h = m36179a();
        }
        m36172b(1);
    }

    /* renamed from: a */
    public void m36176a(int i, boolean z) {
        this.f6471e = z ? 2 : 3;
        boolean z2 = false;
        this.f6479m = false;
        if (this.f6475i != i) {
            z2 = true;
        }
        this.f6475i = i;
        m36172b(2);
        if (z2) {
            m36178a(i);
        }
    }

    /* renamed from: a */
    public void m36175a(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        this.f6467a = onPageChangeCallback;
    }

    /* renamed from: a */
    public final void m36178a(int i) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f6467a;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.mo9832b(i);
        }
    }

    /* renamed from: a */
    public final void m36177a(int i, float f, int i2) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f6467a;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.mo14719a(i, f, i2);
        }
    }

    /* renamed from: a */
    public final int m36179a() {
        return this.f6470d.m37719I();
    }
}
