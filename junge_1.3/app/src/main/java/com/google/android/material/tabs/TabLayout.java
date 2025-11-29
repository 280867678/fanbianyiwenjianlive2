package com.google.android.material.tabs;

import a.h.j.m;
import a.h.j.w.b;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import b.b.a.a.e.a;
import b.b.a.a.r.o;
import com.junge.algorithmAide.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

@ViewPager.d
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {
    public static final a.h.i.c<g> P = new a.h.i.d(16);
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public c E;
    public c G;
    public ValueAnimator H;
    public ViewPager I;
    public a.w.a.a J;
    public DataSetObserver K;
    public h L;
    public b M;
    public boolean N;

    /* renamed from: c  reason: collision with root package name */
    public g f2790c;

    /* renamed from: e  reason: collision with root package name */
    public final f f2792e;

    /* renamed from: f  reason: collision with root package name */
    public int f2793f;

    /* renamed from: g  reason: collision with root package name */
    public int f2794g;
    public int h;
    public int i;
    public int j;
    public ColorStateList k;
    public ColorStateList l;
    public ColorStateList m;
    public Drawable n;
    public PorterDuff.Mode o;
    public float p;
    public float q;
    public final int r;
    public final int t;
    public final int u;
    public final int v;
    public int w;
    public int x;
    public int y;
    public int z;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<g> f2789b = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    public final RectF f2791d = new RectF();
    public int s = Integer.MAX_VALUE;
    public final ArrayList<c> F = new ArrayList<>();
    public final a.h.i.c<i> O = new a.h.i.c<>(12);

    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* loaded from: classes.dex */
    public class b implements ViewPager.h {

        /* renamed from: a  reason: collision with root package name */
        public boolean f2796a;

        public b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void a(ViewPager viewPager, a.w.a.a aVar, a.w.a.a aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.I == viewPager) {
                tabLayout.k(aVar2, this.f2796a);
            }
        }
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface c<T extends g> {
        void a(T t);

        void b(T t);

        void c(T t);
    }

    /* loaded from: classes.dex */
    public interface d extends c<g> {
    }

    /* loaded from: classes.dex */
    public class e extends DataSetObserver {
        public e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.i();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.i();
        }
    }

    /* loaded from: classes.dex */
    public class f extends LinearLayout {

        /* renamed from: b  reason: collision with root package name */
        public int f2799b;

        /* renamed from: f  reason: collision with root package name */
        public float f2803f;
        public ValueAnimator j;

        /* renamed from: e  reason: collision with root package name */
        public int f2802e = -1;

        /* renamed from: g  reason: collision with root package name */
        public int f2804g = -1;
        public int h = -1;
        public int i = -1;
        public int k = -1;
        public int l = -1;

        /* renamed from: c  reason: collision with root package name */
        public final Paint f2800c = new Paint();

        /* renamed from: d  reason: collision with root package name */
        public final GradientDrawable f2801d = new GradientDrawable();

        /* loaded from: classes.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f2805a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ int f2806b;

            public a(int i, int i2) {
                this.f2805a = i;
                this.f2806b = i2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                f fVar = f.this;
                int i = fVar.k;
                int i2 = this.f2805a;
                TimeInterpolator timeInterpolator = b.b.a.a.c.a.f2029a;
                int round = Math.round((i2 - i) * animatedFraction) + i;
                int i3 = f.this.l;
                int round2 = Math.round(animatedFraction * (this.f2806b - i3)) + i3;
                if (round != fVar.h || round2 != fVar.i) {
                    fVar.h = round;
                    fVar.i = round2;
                    WeakHashMap<View, String> weakHashMap = m.f910a;
                    fVar.postInvalidateOnAnimation();
                }
            }
        }

        /* loaded from: classes.dex */
        public class b extends AnimatorListenerAdapter {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f2808a;

            public b(int i) {
                this.f2808a = i;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                f fVar = f.this;
                fVar.f2802e = this.f2808a;
                fVar.f2803f = 0.0f;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                f.this.f2802e = this.f2808a;
            }
        }

        public f(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        public final void a(i iVar, RectF rectF) {
            int contentWidth = iVar.getContentWidth();
            int r = (int) b.b.a.a.a.r(getContext(), 24);
            if (contentWidth < r) {
                contentWidth = r;
            }
            int right = (iVar.getRight() + iVar.getLeft()) / 2;
            int i = contentWidth / 2;
            rectF.set(right - i, 0.0f, right + i, 0.0f);
        }

        public final void b() {
            int i;
            View childAt = getChildAt(this.f2802e);
            int i2 = -1;
            if (childAt == null || childAt.getWidth() <= 0) {
                i = -1;
            } else {
                int left = childAt.getLeft();
                int right = childAt.getRight();
                TabLayout tabLayout = TabLayout.this;
                if (!tabLayout.C && (childAt instanceof i)) {
                    a((i) childAt, tabLayout.f2791d);
                    RectF rectF = TabLayout.this.f2791d;
                    left = (int) rectF.left;
                    right = (int) rectF.right;
                }
                if (this.f2803f <= 0.0f || this.f2802e >= getChildCount() - 1) {
                    i2 = left;
                    i = right;
                } else {
                    View childAt2 = getChildAt(this.f2802e + 1);
                    int left2 = childAt2.getLeft();
                    int right2 = childAt2.getRight();
                    TabLayout tabLayout2 = TabLayout.this;
                    if (!tabLayout2.C && (childAt2 instanceof i)) {
                        a((i) childAt2, tabLayout2.f2791d);
                        RectF rectF2 = TabLayout.this.f2791d;
                        left2 = (int) rectF2.left;
                        right2 = (int) rectF2.right;
                    }
                    float f2 = this.f2803f;
                    float f3 = 1.0f - f2;
                    i2 = (int) ((left * f3) + (left2 * f2));
                    i = (int) ((f3 * right) + (right2 * f2));
                }
            }
            if (i2 != this.h || i != this.i) {
                this.h = i2;
                this.i = i;
                WeakHashMap<View, String> weakHashMap = m.f910a;
                postInvalidateOnAnimation();
            }
        }

        public final void c(boolean z, int i, int i2) {
            View childAt = getChildAt(i);
            if (childAt == null) {
                b();
                return;
            }
            int left = childAt.getLeft();
            int right = childAt.getRight();
            TabLayout tabLayout = TabLayout.this;
            if (!tabLayout.C && (childAt instanceof i)) {
                a((i) childAt, tabLayout.f2791d);
                RectF rectF = TabLayout.this.f2791d;
                left = (int) rectF.left;
                right = (int) rectF.right;
            }
            int i3 = this.h;
            int i4 = this.i;
            if (i3 != left || i4 != right) {
                if (z) {
                    this.k = i3;
                    this.l = i4;
                }
                a aVar = new a(left, right);
                if (z) {
                    ValueAnimator valueAnimator = new ValueAnimator();
                    this.j = valueAnimator;
                    valueAnimator.setInterpolator(b.b.a.a.c.a.f2030b);
                    valueAnimator.setDuration(i2);
                    valueAnimator.setFloatValues(0.0f, 1.0f);
                    valueAnimator.addUpdateListener(aVar);
                    valueAnimator.addListener(new b(i));
                    valueAnimator.start();
                    return;
                }
                this.j.removeAllUpdateListeners();
                this.j.addUpdateListener(aVar);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void draw(android.graphics.Canvas r6) {
            /*
                r5 = this;
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r0 = r0.n
                r1 = 0
                if (r0 == 0) goto L_0x000c
                int r0 = r0.getIntrinsicHeight()
                goto L_0x000d
            L_0x000c:
                r0 = 0
            L_0x000d:
                int r2 = r5.f2799b
                if (r2 < 0) goto L_0x0012
                r0 = r2
            L_0x0012:
                com.google.android.material.tabs.TabLayout r2 = com.google.android.material.tabs.TabLayout.this
                int r2 = r2.z
                if (r2 == 0) goto L_0x0031
                r3 = 1
                r4 = 2
                if (r2 == r3) goto L_0x0023
                if (r2 == r4) goto L_0x003a
                r0 = 3
                if (r2 == r0) goto L_0x0036
                r0 = 0
                goto L_0x003a
            L_0x0023:
                int r1 = r5.getHeight()
                int r1 = r1 - r0
                int r1 = r1 / r4
                int r2 = r5.getHeight()
                int r2 = r2 + r0
                int r0 = r2 / 2
                goto L_0x003a
            L_0x0031:
                int r1 = r5.getHeight()
                int r1 = r1 - r0
            L_0x0036:
                int r0 = r5.getHeight()
            L_0x003a:
                int r2 = r5.h
                if (r2 < 0) goto L_0x0074
                int r3 = r5.i
                if (r3 <= r2) goto L_0x0074
                com.google.android.material.tabs.TabLayout r2 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r2 = r2.n
                if (r2 == 0) goto L_0x0049
                goto L_0x004b
            L_0x0049:
                android.graphics.drawable.GradientDrawable r2 = r5.f2801d
            L_0x004b:
                android.graphics.drawable.Drawable r2 = a.h.b.g.f0(r2)
                android.graphics.drawable.Drawable r2 = r2.mutate()
                int r3 = r5.h
                int r4 = r5.i
                r2.setBounds(r3, r1, r4, r0)
                android.graphics.Paint r0 = r5.f2800c
                if (r0 == 0) goto L_0x0071
                int r1 = android.os.Build.VERSION.SDK_INT
                r3 = 21
                int r0 = r0.getColor()
                if (r1 != r3) goto L_0x006e
                android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
                r2.setColorFilter(r0, r1)
                goto L_0x0071
            L_0x006e:
                a.h.b.g.Y(r2, r0)
            L_0x0071:
                r2.draw(r6)
            L_0x0074:
                super.draw(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.f.draw(android.graphics.Canvas):void");
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.j;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                b();
            } else {
                c(false, this.f2802e, -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                TabLayout tabLayout = TabLayout.this;
                boolean z = true;
                if (tabLayout.x == 1 || tabLayout.A == 2) {
                    int childCount = getChildCount();
                    int i3 = 0;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        if (childAt.getVisibility() == 0) {
                            i3 = Math.max(i3, childAt.getMeasuredWidth());
                        }
                    }
                    if (i3 > 0) {
                        if (i3 * childCount <= getMeasuredWidth() - (((int) b.b.a.a.a.r(getContext(), 16)) * 2)) {
                            boolean z2 = false;
                            for (int i5 = 0; i5 < childCount; i5++) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i5).getLayoutParams();
                                if (layoutParams.width != i3 || layoutParams.weight != 0.0f) {
                                    layoutParams.width = i3;
                                    layoutParams.weight = 0.0f;
                                    z2 = true;
                                }
                            }
                            z = z2;
                        } else {
                            TabLayout tabLayout2 = TabLayout.this;
                            tabLayout2.x = 0;
                            tabLayout2.p(false);
                        }
                        if (z) {
                            super.onMeasure(i, i2);
                        }
                    }
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT < 23 && this.f2804g != i) {
                requestLayout();
                this.f2804g = i;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public Drawable f2810a;

        /* renamed from: b  reason: collision with root package name */
        public CharSequence f2811b;

        /* renamed from: c  reason: collision with root package name */
        public CharSequence f2812c;

        /* renamed from: d  reason: collision with root package name */
        public int f2813d = -1;

        /* renamed from: e  reason: collision with root package name */
        public View f2814e;

        /* renamed from: f  reason: collision with root package name */
        public TabLayout f2815f;

        /* renamed from: g  reason: collision with root package name */
        public i f2816g;

        public g a(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f2812c) && !TextUtils.isEmpty(charSequence)) {
                this.f2816g.setContentDescription(charSequence);
            }
            this.f2811b = charSequence;
            b();
            return this;
        }

        public void b() {
            i iVar = this.f2816g;
            if (iVar != null) {
                iVar.h();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class h implements ViewPager.i {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<TabLayout> f2817a;

        /* renamed from: b  reason: collision with root package name */
        public int f2818b;

        /* renamed from: c  reason: collision with root package name */
        public int f2819c;

        public h(TabLayout tabLayout) {
            this.f2817a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(int i, float f2, int i2) {
            TabLayout tabLayout = this.f2817a.get();
            if (tabLayout != null) {
                int i3 = this.f2819c;
                boolean z = false;
                boolean z2 = i3 != 2 || this.f2818b == 1;
                if (!(i3 == 2 && this.f2818b == 0)) {
                    z = true;
                }
                tabLayout.l(i, f2, z2, z);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void b(int i) {
            this.f2818b = this.f2819c;
            this.f2819c = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void c(int i) {
            TabLayout tabLayout = this.f2817a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
                int i2 = this.f2819c;
                tabLayout.j(tabLayout.g(i), i2 == 0 || (i2 == 2 && this.f2818b == 0));
            }
        }
    }

    /* loaded from: classes.dex */
    public final class i extends LinearLayout {
        public static final /* synthetic */ int m = 0;

        /* renamed from: b  reason: collision with root package name */
        public g f2820b;

        /* renamed from: c  reason: collision with root package name */
        public TextView f2821c;

        /* renamed from: d  reason: collision with root package name */
        public ImageView f2822d;

        /* renamed from: e  reason: collision with root package name */
        public View f2823e;

        /* renamed from: f  reason: collision with root package name */
        public b.b.a.a.e.a f2824f;

        /* renamed from: g  reason: collision with root package name */
        public View f2825g;
        public TextView h;
        public ImageView i;
        public Drawable j;
        public int k = 2;

        public i(Context context) {
            super(context);
            i(context);
            int i = TabLayout.this.f2793f;
            int i2 = TabLayout.this.f2794g;
            int i3 = TabLayout.this.h;
            int i4 = TabLayout.this.i;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            setPaddingRelative(i, i2, i3, i4);
            setGravity(17);
            setOrientation(!TabLayout.this.B ? 1 : 0);
            setClickable(true);
            Context context2 = getContext();
            int i5 = Build.VERSION.SDK_INT;
            PointerIcon systemIcon = i5 >= 24 ? PointerIcon.getSystemIcon(context2, 1002) : null;
            if (i5 >= 24) {
                setPointerIcon(systemIcon);
            }
        }

        private b.b.a.a.e.a getBadge() {
            return this.f2824f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getContentWidth() {
            View[] viewArr = {this.f2821c, this.f2822d, this.f2825g};
            int i = 0;
            int i2 = 0;
            boolean z = false;
            for (int i3 = 0; i3 < 3; i3++) {
                View view = viewArr[i3];
                if (view != null && view.getVisibility() == 0) {
                    i2 = z ? Math.min(i2, view.getLeft()) : view.getLeft();
                    i = z ? Math.max(i, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return i - i2;
        }

        private b.b.a.a.e.a getOrCreateBadge() {
            if (this.f2824f == null) {
                Context context = getContext();
                b.b.a.a.e.a aVar = new b.b.a.a.e.a(context);
                int[] iArr = b.b.a.a.b.f1968c;
                ViewGroup viewGroup = null;
                o.a(context, null, R.attr.badgeStyle, 2131821187);
                o.b(context, null, iArr, R.attr.badgeStyle, 2131821187, new int[0]);
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, iArr, R.attr.badgeStyle, 2131821187);
                int i = obtainStyledAttributes.getInt(4, 4);
                a.C0038a aVar2 = aVar.i;
                if (aVar2.f2097f != i) {
                    aVar2.f2097f = i;
                    double d2 = i;
                    Double.isNaN(d2);
                    Double.isNaN(d2);
                    Double.isNaN(d2);
                    Double.isNaN(d2);
                    Double.isNaN(d2);
                    Double.isNaN(d2);
                    aVar.l = ((int) Math.pow(10.0d, d2 - 1.0d)) - 1;
                    aVar.f2089d.f2289d = true;
                    aVar.e();
                    aVar.invalidateSelf();
                }
                if (obtainStyledAttributes.hasValue(5)) {
                    int max = Math.max(0, obtainStyledAttributes.getInt(5, 0));
                    a.C0038a aVar3 = aVar.i;
                    if (aVar3.f2096e != max) {
                        aVar3.f2096e = max;
                        aVar.f2089d.f2289d = true;
                        aVar.e();
                        aVar.invalidateSelf();
                    }
                }
                int defaultColor = b.b.a.a.a.w(context, obtainStyledAttributes, 0).getDefaultColor();
                aVar.i.f2093b = defaultColor;
                ColorStateList valueOf = ColorStateList.valueOf(defaultColor);
                b.b.a.a.x.g gVar = aVar.f2088c;
                if (gVar.f2342b.f2352d != valueOf) {
                    gVar.p(valueOf);
                    aVar.invalidateSelf();
                }
                if (obtainStyledAttributes.hasValue(2)) {
                    int defaultColor2 = b.b.a.a.a.w(context, obtainStyledAttributes, 2).getDefaultColor();
                    aVar.i.f2094c = defaultColor2;
                    if (aVar.f2089d.f2286a.getColor() != defaultColor2) {
                        aVar.f2089d.f2286a.setColor(defaultColor2);
                        aVar.invalidateSelf();
                    }
                }
                int i2 = obtainStyledAttributes.getInt(1, 8388661);
                a.C0038a aVar4 = aVar.i;
                if (aVar4.j != i2) {
                    aVar4.j = i2;
                    WeakReference<View> weakReference = aVar.p;
                    if (!(weakReference == null || weakReference.get() == null)) {
                        View view = aVar.p.get();
                        WeakReference<ViewGroup> weakReference2 = aVar.q;
                        if (weakReference2 != null) {
                            viewGroup = weakReference2.get();
                        }
                        aVar.p = new WeakReference<>(view);
                        aVar.q = new WeakReference<>(viewGroup);
                        aVar.e();
                        aVar.invalidateSelf();
                    }
                }
                aVar.i.k = obtainStyledAttributes.getDimensionPixelOffset(3, 0);
                aVar.e();
                aVar.i.l = obtainStyledAttributes.getDimensionPixelOffset(6, 0);
                aVar.e();
                obtainStyledAttributes.recycle();
                this.f2824f = aVar;
            }
            f();
            b.b.a.a.e.a aVar5 = this.f2824f;
            if (aVar5 != null) {
                return aVar5;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        public final FrameLayout b(View view) {
            if ((view == this.f2822d || view == this.f2821c) && b.b.a.a.e.b.f2099a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        public final boolean c() {
            return this.f2824f != null;
        }

        public final void d(View view) {
            if (c() && view != null) {
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                }
                b.b.a.a.e.a aVar = this.f2824f;
                FrameLayout b2 = b(view);
                b.b.a.a.e.b.a(aVar, view, b2);
                if (b.b.a.a.e.b.f2099a) {
                    b2.setForeground(aVar);
                } else {
                    view.getOverlay().add(aVar);
                }
                this.f2823e = view;
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.j;
            boolean z = false;
            if (drawable != null && drawable.isStateful()) {
                z = false | this.j.setState(drawableState);
            }
            if (z) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public final void e() {
            if (c()) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.f2823e;
                if (view != null) {
                    b.b.a.a.e.a aVar = this.f2824f;
                    FrameLayout b2 = b(view);
                    boolean z = b.b.a.a.e.b.f2099a;
                    if (aVar != null) {
                        if (b.b.a.a.e.b.f2099a) {
                            b2.setForeground(null);
                        } else {
                            view.getOverlay().remove(aVar);
                        }
                    }
                    this.f2823e = null;
                }
            }
        }

        public final void f() {
            g gVar;
            View view;
            g gVar2;
            if (c()) {
                if (this.f2825g == null) {
                    ImageView imageView = this.f2822d;
                    if (imageView == null || (gVar2 = this.f2820b) == null || gVar2.f2810a == null) {
                        if (!(this.f2821c == null || (gVar = this.f2820b) == null)) {
                            gVar.getClass();
                            View view2 = this.f2823e;
                            TextView textView = this.f2821c;
                            if (view2 != textView) {
                                e();
                                view = this.f2821c;
                            } else {
                                g(textView);
                                return;
                            }
                        }
                    } else if (this.f2823e != imageView) {
                        e();
                        view = this.f2822d;
                    } else {
                        g(imageView);
                        return;
                    }
                    d(view);
                    return;
                }
                e();
            }
        }

        public final void g(View view) {
            if (c() && view == this.f2823e) {
                b.b.a.a.e.b.a(this.f2824f, view, b(view));
            }
        }

        public g getTab() {
            return this.f2820b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void h() {
            FrameLayout frameLayout;
            Drawable drawable;
            FrameLayout frameLayout2;
            g gVar = this.f2820b;
            Drawable drawable2 = null;
            View view = gVar != null ? gVar.f2814e : null;
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(view);
                    }
                    addView(view);
                }
                this.f2825g = view;
                TextView textView = this.f2821c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f2822d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f2822d.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(16908308);
                this.h = textView2;
                if (textView2 != null) {
                    this.k = textView2.getMaxLines();
                }
                this.i = (ImageView) view.findViewById(16908294);
            } else {
                View view2 = this.f2825g;
                if (view2 != null) {
                    removeView(view2);
                    this.f2825g = null;
                }
                this.h = null;
                this.i = null;
            }
            boolean z = false;
            if (this.f2825g == null) {
                if (this.f2822d == null) {
                    if (b.b.a.a.e.b.f2099a) {
                        frameLayout2 = new FrameLayout(getContext());
                        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
                        addView(frameLayout2, 0);
                    } else {
                        frameLayout2 = this;
                    }
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_icon, (ViewGroup) frameLayout2, false);
                    this.f2822d = imageView2;
                    frameLayout2.addView(imageView2, 0);
                }
                if (!(gVar == null || (drawable = gVar.f2810a) == null)) {
                    drawable2 = a.h.b.g.f0(drawable).mutate();
                }
                if (drawable2 != null) {
                    a.h.b.g.Z(drawable2, TabLayout.this.l);
                    PorterDuff.Mode mode = TabLayout.this.o;
                    if (mode != null) {
                        a.h.b.g.a0(drawable2, mode);
                    }
                }
                if (this.f2821c == null) {
                    if (b.b.a.a.e.b.f2099a) {
                        frameLayout = new FrameLayout(getContext());
                        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
                        addView(frameLayout);
                    } else {
                        frameLayout = this;
                    }
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_text, (ViewGroup) frameLayout, false);
                    this.f2821c = textView3;
                    frameLayout.addView(textView3);
                    this.k = this.f2821c.getMaxLines();
                }
                a.h.b.g.X(this.f2821c, TabLayout.this.j);
                ColorStateList colorStateList = TabLayout.this.k;
                if (colorStateList != null) {
                    this.f2821c.setTextColor(colorStateList);
                }
                j(this.f2821c, this.f2822d);
                f();
                ImageView imageView3 = this.f2822d;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new b.b.a.a.a0.a(this, imageView3));
                }
                TextView textView4 = this.f2821c;
                if (textView4 != null) {
                    textView4.addOnLayoutChangeListener(new b.b.a.a.a0.a(this, textView4));
                }
            } else {
                TextView textView5 = this.h;
                if (!(textView5 == null && this.i == null)) {
                    j(textView5, this.i);
                }
            }
            if (gVar != null && !TextUtils.isEmpty(gVar.f2812c)) {
                setContentDescription(gVar.f2812c);
            }
            if (gVar != null) {
                TabLayout tabLayout = gVar.f2815f;
                if (tabLayout != null) {
                    if (tabLayout.getSelectedTabPosition() == gVar.f2813d) {
                        z = true;
                    }
                } else {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
            }
            setSelected(z);
        }

        public final void i(Context context) {
            ColorStateList colorStateList;
            int i = TabLayout.this.r;
            GradientDrawable gradientDrawable = null;
            if (i != 0) {
                Drawable b2 = a.b.d.a.a.b(context, i);
                this.j = b2;
                if (b2 != null && b2.isStateful()) {
                    this.j.setState(getDrawableState());
                }
            } else {
                this.j = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            RippleDrawable rippleDrawable = gradientDrawable2;
            if (TabLayout.this.m != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList colorStateList2 = TabLayout.this.m;
                if (b.b.a.a.v.b.f2325a) {
                    colorStateList = new ColorStateList(new int[][]{b.b.a.a.v.b.j, StateSet.NOTHING}, new int[]{b.b.a.a.v.b.a(colorStateList2, b.b.a.a.v.b.f2330f), b.b.a.a.v.b.a(colorStateList2, b.b.a.a.v.b.f2326b)});
                } else {
                    int[] iArr = b.b.a.a.v.b.f2330f;
                    int[] iArr2 = b.b.a.a.v.b.f2331g;
                    int[] iArr3 = b.b.a.a.v.b.h;
                    int[] iArr4 = b.b.a.a.v.b.i;
                    int[] iArr5 = b.b.a.a.v.b.f2326b;
                    int[] iArr6 = b.b.a.a.v.b.f2327c;
                    int[] iArr7 = b.b.a.a.v.b.f2328d;
                    int[] iArr8 = b.b.a.a.v.b.f2329e;
                    colorStateList = new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, b.b.a.a.v.b.j, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{b.b.a.a.v.b.a(colorStateList2, iArr), b.b.a.a.v.b.a(colorStateList2, iArr2), b.b.a.a.v.b.a(colorStateList2, iArr3), b.b.a.a.v.b.a(colorStateList2, iArr4), 0, b.b.a.a.v.b.a(colorStateList2, iArr5), b.b.a.a.v.b.a(colorStateList2, iArr6), b.b.a.a.v.b.a(colorStateList2, iArr7), b.b.a.a.v.b.a(colorStateList2, iArr8), 0});
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    boolean z = TabLayout.this.D;
                    GradientDrawable gradientDrawable4 = gradientDrawable2;
                    if (z) {
                        gradientDrawable4 = null;
                    }
                    if (!z) {
                        gradientDrawable = gradientDrawable3;
                    }
                    rippleDrawable = new RippleDrawable(colorStateList, gradientDrawable4, gradientDrawable);
                } else {
                    Drawable f0 = a.h.b.g.f0(gradientDrawable3);
                    a.h.b.g.Z(f0, colorStateList);
                    rippleDrawable = new LayerDrawable(new Drawable[]{gradientDrawable2, f0});
                }
            }
            WeakHashMap<View, String> weakHashMap = m.f910a;
            setBackground(rippleDrawable);
            TabLayout.this.invalidate();
        }

        public final void j(TextView textView, ImageView imageView) {
            Drawable drawable;
            g gVar = this.f2820b;
            CharSequence charSequence = null;
            Drawable mutate = (gVar == null || (drawable = gVar.f2810a) == null) ? null : a.h.b.g.f0(drawable).mutate();
            g gVar2 = this.f2820b;
            CharSequence charSequence2 = gVar2 != null ? gVar2.f2811b : null;
            if (imageView != null) {
                if (mutate != null) {
                    imageView.setImageDrawable(mutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(charSequence2);
            if (textView != null) {
                if (z) {
                    textView.setText(charSequence2);
                    this.f2820b.getClass();
                    textView.setVisibility(0);
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int r = (!z || imageView.getVisibility() != 0) ? 0 : (int) b.b.a.a.a.r(getContext(), 8);
                if (TabLayout.this.B) {
                    if (r != marginLayoutParams.getMarginEnd()) {
                        marginLayoutParams.setMarginEnd(r);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (r != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = r;
                    marginLayoutParams.setMarginEnd(0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            g gVar3 = this.f2820b;
            charSequence = gVar3 != null ? gVar3.f2812c : null;
            if (!z) {
            }
            a.b.a.k(this, charSequence);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            Context context;
            int i = Build.VERSION.SDK_INT;
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            b.b.a.a.e.a aVar = this.f2824f;
            if (aVar != null && aVar.isVisible()) {
                CharSequence contentDescription = getContentDescription();
                StringBuilder sb = new StringBuilder();
                sb.append((Object) contentDescription);
                sb.append(", ");
                b.b.a.a.e.a aVar2 = this.f2824f;
                Object obj = null;
                if (aVar2.isVisible()) {
                    if (!aVar2.d()) {
                        obj = aVar2.i.f2098g;
                    } else if (aVar2.i.h > 0 && (context = aVar2.f2087b.get()) != null) {
                        int c2 = aVar2.c();
                        int i2 = aVar2.l;
                        if (c2 <= i2) {
                            obj = context.getResources().getQuantityString(aVar2.i.h, aVar2.c(), Integer.valueOf(aVar2.c()));
                        } else {
                            obj = context.getString(aVar2.i.i, Integer.valueOf(i2));
                        }
                    }
                }
                sb.append(obj);
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            b.c a2 = b.c.a(0, 1, this.f2820b.f2813d, 1, false, isSelected());
            if (i >= 19) {
                accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) a2.f946a);
            }
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                b.a aVar3 = b.a.f940g;
                if (i >= 21) {
                    accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar3.f941a);
                }
            }
            if (i >= 19) {
                accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", "Tab");
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0096, code lost:
            if (((r0 / r2.getPaint().getTextSize()) * r2.getLineWidth(0)) > ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) goto L_0x0098;
         */
        @Override // android.widget.LinearLayout, android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onMeasure(int r8, int r9) {
            /*
                r7 = this;
                int r0 = android.view.View.MeasureSpec.getSize(r8)
                int r1 = android.view.View.MeasureSpec.getMode(r8)
                com.google.android.material.tabs.TabLayout r2 = com.google.android.material.tabs.TabLayout.this
                int r2 = r2.getTabMaxWidth()
                if (r2 <= 0) goto L_0x001e
                if (r1 == 0) goto L_0x0014
                if (r0 <= r2) goto L_0x001e
            L_0x0014:
                com.google.android.material.tabs.TabLayout r8 = com.google.android.material.tabs.TabLayout.this
                int r8 = r8.s
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r0)
            L_0x001e:
                super.onMeasure(r8, r9)
                android.widget.TextView r0 = r7.f2821c
                if (r0 == 0) goto L_0x00a8
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                float r0 = r0.p
                int r1 = r7.k
                android.widget.ImageView r2 = r7.f2822d
                r3 = 1
                if (r2 == 0) goto L_0x0038
                int r2 = r2.getVisibility()
                if (r2 != 0) goto L_0x0038
                r1 = 1
                goto L_0x0046
            L_0x0038:
                android.widget.TextView r2 = r7.f2821c
                if (r2 == 0) goto L_0x0046
                int r2 = r2.getLineCount()
                if (r2 <= r3) goto L_0x0046
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                float r0 = r0.q
            L_0x0046:
                android.widget.TextView r2 = r7.f2821c
                float r2 = r2.getTextSize()
                android.widget.TextView r4 = r7.f2821c
                int r4 = r4.getLineCount()
                android.widget.TextView r5 = r7.f2821c
                int r5 = r5.getMaxLines()
                int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r6 != 0) goto L_0x0060
                if (r5 < 0) goto L_0x00a8
                if (r1 == r5) goto L_0x00a8
            L_0x0060:
                com.google.android.material.tabs.TabLayout r5 = com.google.android.material.tabs.TabLayout.this
                int r5 = r5.A
                r6 = 0
                if (r5 != r3) goto L_0x0099
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 <= 0) goto L_0x0099
                if (r4 != r3) goto L_0x0099
                android.widget.TextView r2 = r7.f2821c
                android.text.Layout r2 = r2.getLayout()
                if (r2 == 0) goto L_0x0098
                float r4 = r2.getLineWidth(r6)
                android.text.TextPaint r2 = r2.getPaint()
                float r2 = r2.getTextSize()
                float r2 = r0 / r2
                float r2 = r2 * r4
                int r4 = r7.getMeasuredWidth()
                int r5 = r7.getPaddingLeft()
                int r4 = r4 - r5
                int r5 = r7.getPaddingRight()
                int r4 = r4 - r5
                float r4 = (float) r4
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 <= 0) goto L_0x0099
            L_0x0098:
                r3 = 0
            L_0x0099:
                if (r3 == 0) goto L_0x00a8
                android.widget.TextView r2 = r7.f2821c
                r2.setTextSize(r6, r0)
                android.widget.TextView r0 = r7.f2821c
                r0.setMaxLines(r1)
                super.onMeasure(r8, r9)
            L_0x00a8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.i.onMeasure(int, int):void");
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f2820b == null) {
                return performClick;
            }
            if (!performClick) {
                playSoundEffect(0);
            }
            g gVar = this.f2820b;
            TabLayout tabLayout = gVar.f2815f;
            if (tabLayout != null) {
                tabLayout.j(gVar, true);
                return true;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            if (isSelected() != z) {
            }
            super.setSelected(z);
            TextView textView = this.f2821c;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.f2822d;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f2825g;
            if (view != null) {
                view.setSelected(z);
            }
        }

        public void setTab(g gVar) {
            if (gVar != this.f2820b) {
                this.f2820b = gVar;
                h();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class j implements d {

        /* renamed from: a  reason: collision with root package name */
        public final ViewPager f2826a;

        public j(ViewPager viewPager) {
            this.f2826a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(g gVar) {
            this.f2826a.setCurrentItem(gVar.f2813d);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(g gVar) {
        }
    }

    /* JADX WARN: Finally extract failed */
    public TabLayout(Context context, AttributeSet attributeSet) {
        super(b.b.a.a.c0.a.a.a(context, attributeSet, R.attr.tabStyle, 2131821173), attributeSet, R.attr.tabStyle);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        f fVar = new f(context2);
        this.f2792e = fVar;
        super.addView(fVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray d2 = o.d(context2, attributeSet, b.b.a.a.b.z, R.attr.tabStyle, 2131821173, 22);
        if (getBackground() instanceof ColorDrawable) {
            b.b.a.a.x.g gVar = new b.b.a.a.x.g();
            gVar.p(ColorStateList.valueOf(((ColorDrawable) getBackground()).getColor()));
            gVar.f2342b.f2350b = new b.b.a.a.o.a(context2);
            gVar.w();
            gVar.o(m.i(this));
            setBackground(gVar);
        }
        int dimensionPixelSize = d2.getDimensionPixelSize(10, -1);
        if (fVar.f2799b != dimensionPixelSize) {
            fVar.f2799b = dimensionPixelSize;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            fVar.postInvalidateOnAnimation();
        }
        int color = d2.getColor(7, 0);
        if (fVar.f2800c.getColor() != color) {
            fVar.f2800c.setColor(color);
            WeakHashMap<View, String> weakHashMap2 = m.f910a;
            fVar.postInvalidateOnAnimation();
        }
        setSelectedTabIndicator(b.b.a.a.a.z(context2, d2, 5));
        setSelectedTabIndicatorGravity(d2.getInt(9, 0));
        setTabIndicatorFullWidth(d2.getBoolean(8, true));
        int dimensionPixelSize2 = d2.getDimensionPixelSize(15, 0);
        this.i = dimensionPixelSize2;
        this.h = dimensionPixelSize2;
        this.f2794g = dimensionPixelSize2;
        this.f2793f = dimensionPixelSize2;
        this.f2793f = d2.getDimensionPixelSize(18, dimensionPixelSize2);
        this.f2794g = d2.getDimensionPixelSize(19, this.f2794g);
        this.h = d2.getDimensionPixelSize(17, this.h);
        this.i = d2.getDimensionPixelSize(16, this.i);
        int resourceId = d2.getResourceId(22, 2131820946);
        this.j = resourceId;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(resourceId, a.b.b.y);
        try {
            this.p = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.k = b.b.a.a.a.w(context2, obtainStyledAttributes, 3);
            obtainStyledAttributes.recycle();
            if (d2.hasValue(23)) {
                this.k = b.b.a.a.a.w(context2, d2, 23);
            }
            if (d2.hasValue(21)) {
                this.k = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{d2.getColor(21, 0), this.k.getDefaultColor()});
            }
            this.l = b.b.a.a.a.w(context2, d2, 3);
            this.o = b.b.a.a.a.I(d2.getInt(4, -1), null);
            this.m = b.b.a.a.a.w(context2, d2, 20);
            this.y = d2.getInt(6, 300);
            this.t = d2.getDimensionPixelSize(13, -1);
            this.u = d2.getDimensionPixelSize(12, -1);
            this.r = d2.getResourceId(0, 0);
            this.w = d2.getDimensionPixelSize(1, 0);
            this.A = d2.getInt(14, 1);
            this.x = d2.getInt(2, 0);
            this.B = d2.getBoolean(11, false);
            this.D = d2.getBoolean(24, false);
            d2.recycle();
            Resources resources = getResources();
            this.q = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.v = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            d();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    private int getDefaultHeight() {
        int size = this.f2789b.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                g gVar = this.f2789b.get(i2);
                if (gVar != null && gVar.f2810a != null && !TextUtils.isEmpty(gVar.f2811b)) {
                    z = true;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        return (!z || this.B) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i2 = this.t;
        if (i2 != -1) {
            return i2;
        }
        int i3 = this.A;
        if (i3 == 0 || i3 == 2) {
            return this.v;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f2792e.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i2) {
        int childCount = this.f2792e.getChildCount();
        if (i2 < childCount) {
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = this.f2792e.getChildAt(i3);
                boolean z = true;
                childAt.setSelected(i3 == i2);
                if (i3 != i2) {
                    z = false;
                }
                childAt.setActivated(z);
                i3++;
            }
        }
    }

    public void a(g gVar, boolean z) {
        int size = this.f2789b.size();
        if (gVar.f2815f == this) {
            gVar.f2813d = size;
            this.f2789b.add(size, gVar);
            int size2 = this.f2789b.size();
            while (true) {
                size++;
                if (size >= size2) {
                    break;
                }
                this.f2789b.get(size).f2813d = size;
            }
            i iVar = gVar.f2816g;
            iVar.setSelected(false);
            iVar.setActivated(false);
            f fVar = this.f2792e;
            int i2 = gVar.f2813d;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            o(layoutParams);
            fVar.addView(iVar, i2, layoutParams);
            if (z) {
                TabLayout tabLayout = gVar.f2815f;
                if (tabLayout != null) {
                    tabLayout.j(gVar, true);
                    return;
                }
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        b(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i2) {
        b(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }

    public final void b(View view) {
        if (view instanceof TabItem) {
            TabItem tabItem = (TabItem) view;
            g h2 = h();
            CharSequence charSequence = tabItem.f2786b;
            if (charSequence != null) {
                h2.a(charSequence);
            }
            Drawable drawable = tabItem.f2787c;
            if (drawable != null) {
                h2.f2810a = drawable;
                TabLayout tabLayout = h2.f2815f;
                if (tabLayout.x == 1 || tabLayout.A == 2) {
                    tabLayout.p(true);
                }
                h2.b();
                if (b.b.a.a.e.b.f2099a) {
                    i iVar = h2.f2816g;
                    int i2 = i.m;
                    if (iVar.c() && h2.f2816g.f2824f.isVisible()) {
                        h2.f2816g.invalidate();
                    }
                }
            }
            int i3 = tabItem.f2788d;
            if (i3 != 0) {
                h2.f2814e = LayoutInflater.from(h2.f2816g.getContext()).inflate(i3, (ViewGroup) h2.f2816g, false);
                h2.b();
            }
            if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
                h2.f2812c = tabItem.getContentDescription();
                h2.b();
            }
            a(h2, this.f2789b.isEmpty());
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void c(int i2) {
        boolean z;
        if (i2 != -1) {
            if (getWindowToken() != null && m.m(this)) {
                f fVar = this.f2792e;
                int childCount = fVar.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        z = false;
                        break;
                    } else if (fVar.getChildAt(i3).getWidth() <= 0) {
                        z = true;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (!z) {
                    int scrollX = getScrollX();
                    int e2 = e(i2, 0.0f);
                    if (scrollX != e2) {
                        f();
                        this.H.setIntValues(scrollX, e2);
                        this.H.start();
                    }
                    f fVar2 = this.f2792e;
                    int i4 = this.y;
                    ValueAnimator valueAnimator = fVar2.j;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        fVar2.j.cancel();
                    }
                    fVar2.c(true, i2, i4);
                    return;
                }
            }
            l(i2, 0.0f, true, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
        if (r0 != 2) goto L_0x0050;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r5 = this;
            int r0 = r5.A
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L_0x000b
            if (r0 != r1) goto L_0x0009
            goto L_0x000b
        L_0x0009:
            r0 = 0
            goto L_0x0014
        L_0x000b:
            int r0 = r5.w
            int r3 = r5.f2793f
            int r0 = r0 - r3
            int r0 = java.lang.Math.max(r2, r0)
        L_0x0014:
            com.google.android.material.tabs.TabLayout$f r3 = r5.f2792e
            java.util.WeakHashMap<android.view.View, java.lang.String> r4 = a.h.j.m.f910a
            r3.setPaddingRelative(r0, r2, r2, r2)
            int r0 = r5.A
            java.lang.String r2 = "TabLayout"
            r3 = 1
            if (r0 == 0) goto L_0x0036
            if (r0 == r3) goto L_0x0027
            if (r0 == r1) goto L_0x0027
            goto L_0x0050
        L_0x0027:
            int r0 = r5.x
            if (r0 != r1) goto L_0x0030
            java.lang.String r0 = "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead"
            android.util.Log.w(r2, r0)
        L_0x0030:
            com.google.android.material.tabs.TabLayout$f r0 = r5.f2792e
            r0.setGravity(r3)
            goto L_0x0050
        L_0x0036:
            int r0 = r5.x
            if (r0 == 0) goto L_0x0043
            if (r0 == r3) goto L_0x003f
            if (r0 == r1) goto L_0x0048
            goto L_0x0050
        L_0x003f:
            com.google.android.material.tabs.TabLayout$f r0 = r5.f2792e
            r1 = 1
            goto L_0x004d
        L_0x0043:
            java.lang.String r0 = "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead"
            android.util.Log.w(r2, r0)
        L_0x0048:
            com.google.android.material.tabs.TabLayout$f r0 = r5.f2792e
            r1 = 8388611(0x800003, float:1.1754948E-38)
        L_0x004d:
            r0.setGravity(r1)
        L_0x0050:
            r5.p(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.d():void");
    }

    public final int e(int i2, float f2) {
        int i3 = this.A;
        int i4 = 0;
        if (i3 != 0 && i3 != 2) {
            return 0;
        }
        View childAt = this.f2792e.getChildAt(i2);
        int i5 = i2 + 1;
        View childAt2 = i5 < this.f2792e.getChildCount() ? this.f2792e.getChildAt(i5) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        if (childAt2 != null) {
            i4 = childAt2.getWidth();
        }
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i6 = (int) ((width + i4) * 0.5f * f2);
        WeakHashMap<View, String> weakHashMap = m.f910a;
        return getLayoutDirection() == 0 ? left + i6 : left - i6;
    }

    public final void f() {
        if (this.H == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.H = valueAnimator;
            valueAnimator.setInterpolator(b.b.a.a.c.a.f2030b);
            this.H.setDuration(this.y);
            this.H.addUpdateListener(new a());
        }
    }

    public g g(int i2) {
        if (i2 < 0 || i2 >= getTabCount()) {
            return null;
        }
        return this.f2789b.get(i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        g gVar = this.f2790c;
        if (gVar != null) {
            return gVar.f2813d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f2789b.size();
    }

    public int getTabGravity() {
        return this.x;
    }

    public ColorStateList getTabIconTint() {
        return this.l;
    }

    public int getTabIndicatorGravity() {
        return this.z;
    }

    public int getTabMaxWidth() {
        return this.s;
    }

    public int getTabMode() {
        return this.A;
    }

    public ColorStateList getTabRippleColor() {
        return this.m;
    }

    public Drawable getTabSelectedIndicator() {
        return this.n;
    }

    public ColorStateList getTabTextColors() {
        return this.k;
    }

    public g h() {
        CharSequence charSequence;
        g a2 = P.a();
        if (a2 == null) {
            a2 = new g();
        }
        a2.f2815f = this;
        a.h.i.c<i> cVar = this.O;
        i a3 = cVar != null ? cVar.a() : null;
        if (a3 == null) {
            a3 = new i(getContext());
        }
        a3.setTab(a2);
        a3.setFocusable(true);
        a3.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(a2.f2812c)) {
            charSequence = a2.f2811b;
        } else {
            charSequence = a2.f2812c;
        }
        a3.setContentDescription(charSequence);
        a2.f2816g = a3;
        return a2;
    }

    public void i() {
        int currentItem;
        for (int childCount = this.f2792e.getChildCount() - 1; childCount >= 0; childCount--) {
            i iVar = (i) this.f2792e.getChildAt(childCount);
            this.f2792e.removeViewAt(childCount);
            if (iVar != null) {
                iVar.setTab(null);
                iVar.setSelected(false);
                this.O.b(iVar);
            }
            requestLayout();
        }
        Iterator<g> it = this.f2789b.iterator();
        while (it.hasNext()) {
            g next = it.next();
            it.remove();
            next.f2815f = null;
            next.f2816g = null;
            next.f2810a = null;
            next.f2811b = null;
            next.f2812c = null;
            next.f2813d = -1;
            next.f2814e = null;
            P.b(next);
        }
        this.f2790c = null;
        a.w.a.a aVar = this.J;
        if (aVar != null) {
            int c2 = aVar.c();
            for (int i2 = 0; i2 < c2; i2++) {
                g h2 = h();
                h2.a(((b.c.a.b.b) this.J).f2600f.get(i2));
                a(h2, false);
            }
            ViewPager viewPager = this.I;
            if (viewPager != null && c2 > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                j(g(currentItem), true);
            }
        }
    }

    public void j(g gVar, boolean z) {
        g gVar2 = this.f2790c;
        if (gVar2 != gVar) {
            int i2 = gVar != null ? gVar.f2813d : -1;
            if (z) {
                if ((gVar2 == null || gVar2.f2813d == -1) && i2 != -1) {
                    l(i2, 0.0f, true, true);
                } else {
                    c(i2);
                }
                if (i2 != -1) {
                    setSelectedTabView(i2);
                }
            }
            this.f2790c = gVar;
            if (gVar2 != null) {
                for (int size = this.F.size() - 1; size >= 0; size--) {
                    this.F.get(size).a(gVar2);
                }
            }
            if (gVar != null) {
                for (int size2 = this.F.size() - 1; size2 >= 0; size2--) {
                    this.F.get(size2).b(gVar);
                }
            }
        } else if (gVar2 != null) {
            for (int size3 = this.F.size() - 1; size3 >= 0; size3--) {
                this.F.get(size3).c(gVar);
            }
            c(gVar.f2813d);
        }
    }

    public void k(a.w.a.a aVar, boolean z) {
        DataSetObserver dataSetObserver;
        a.w.a.a aVar2 = this.J;
        if (!(aVar2 == null || (dataSetObserver = this.K) == null)) {
            aVar2.f1537a.unregisterObserver(dataSetObserver);
        }
        this.J = aVar;
        if (z && aVar != null) {
            if (this.K == null) {
                this.K = new e();
            }
            aVar.f1537a.registerObserver(this.K);
        }
        i();
    }

    public void l(int i2, float f2, boolean z, boolean z2) {
        int round = Math.round(i2 + f2);
        if (round >= 0 && round < this.f2792e.getChildCount()) {
            if (z2) {
                f fVar = this.f2792e;
                ValueAnimator valueAnimator = fVar.j;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    fVar.j.cancel();
                }
                fVar.f2802e = i2;
                fVar.f2803f = f2;
                fVar.b();
            }
            ValueAnimator valueAnimator2 = this.H;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.H.cancel();
            }
            scrollTo(e(i2, f2), 0);
            if (z) {
                setSelectedTabView(round);
            }
        }
    }

    public final void m(ViewPager viewPager, boolean z, boolean z2) {
        List<ViewPager.h> list;
        List<ViewPager.i> list2;
        ViewPager viewPager2 = this.I;
        if (viewPager2 != null) {
            h hVar = this.L;
            if (!(hVar == null || (list2 = viewPager2.S) == null)) {
                list2.remove(hVar);
            }
            b bVar = this.M;
            if (!(bVar == null || (list = this.I.U) == null)) {
                list.remove(bVar);
            }
        }
        c cVar = this.G;
        if (cVar != null) {
            this.F.remove(cVar);
            this.G = null;
        }
        if (viewPager != null) {
            this.I = viewPager;
            if (this.L == null) {
                this.L = new h(this);
            }
            h hVar2 = this.L;
            hVar2.f2819c = 0;
            hVar2.f2818b = 0;
            if (viewPager.S == null) {
                viewPager.S = new ArrayList();
            }
            viewPager.S.add(hVar2);
            j jVar = new j(viewPager);
            this.G = jVar;
            if (!this.F.contains(jVar)) {
                this.F.add(jVar);
            }
            a.w.a.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                k(adapter, z);
            }
            if (this.M == null) {
                this.M = new b();
            }
            b bVar2 = this.M;
            bVar2.f2796a = z;
            if (viewPager.U == null) {
                viewPager.U = new ArrayList();
            }
            viewPager.U.add(bVar2);
            l(viewPager.getCurrentItem(), 0.0f, true, true);
        } else {
            this.I = null;
            k(null, false);
        }
        this.N = z2;
    }

    public final void n() {
        int size = this.f2789b.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f2789b.get(i2).b();
        }
    }

    public final void o(LinearLayout.LayoutParams layoutParams) {
        float f2;
        if (this.A == 1 && this.x == 0) {
            layoutParams.width = 0;
            f2 = 1.0f;
        } else {
            layoutParams.width = -2;
            f2 = 0.0f;
        }
        layoutParams.weight = f2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof b.b.a.a.x.g) {
            b.b.a.a.a.P(this, (b.b.a.a.x.g) background);
        }
        if (this.I == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.N) {
            setupWithViewPager(null);
            this.N = false;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        i iVar;
        Drawable drawable;
        for (int i2 = 0; i2 < this.f2792e.getChildCount(); i2++) {
            View childAt = this.f2792e.getChildAt(i2);
            if ((childAt instanceof i) && (drawable = (iVar = (i) childAt).j) != null) {
                drawable.setBounds(iVar.getLeft(), iVar.getTop(), iVar.getRight(), iVar.getBottom());
                iVar.j.draw(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        b.C0017b a2 = b.C0017b.a(1, getTabCount(), false, 1);
        if (Build.VERSION.SDK_INT >= 19) {
            accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a2.f945a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
        if (r0 != 2) goto L_0x008d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
        if (r7.getMeasuredWidth() != getMeasuredWidth()) goto L_0x0080;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
        if (r7.getMeasuredWidth() < getMeasuredWidth()) goto L_0x0080;
     */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = b.b.a.a.a.r(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            r4 = 0
            r5 = 1
            if (r1 == r2) goto L_0x002e
            if (r1 == 0) goto L_0x001f
            goto L_0x0041
        L_0x001f:
            int r8 = r6.getPaddingTop()
            int r8 = r8 + r0
            int r0 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            goto L_0x0041
        L_0x002e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L_0x0041
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L_0x0041
            android.view.View r1 = r6.getChildAt(r4)
            r1.setMinimumHeight(r0)
        L_0x0041:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L_0x005f
            int r1 = r6.u
            if (r1 <= 0) goto L_0x0050
            goto L_0x005d
        L_0x0050:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = b.b.a.a.a.r(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L_0x005d:
            r6.s = r1
        L_0x005f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto L_0x00ad
            android.view.View r7 = r6.getChildAt(r4)
            int r0 = r6.A
            if (r0 == 0) goto L_0x0082
            if (r0 == r5) goto L_0x0076
            r1 = 2
            if (r0 == r1) goto L_0x0082
            goto L_0x008d
        L_0x0076:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L_0x008d
        L_0x0080:
            r4 = 1
            goto L_0x008d
        L_0x0082:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto L_0x008d
            goto L_0x0080
        L_0x008d:
            if (r4 == 0) goto L_0x00ad
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r1 = r1 + r0
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            int r0 = r0.height
            int r8 = android.widget.HorizontalScrollView.getChildMeasureSpec(r8, r1, r0)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            r7.measure(r0, r8)
        L_0x00ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    public void p(boolean z) {
        for (int i2 = 0; i2 < this.f2792e.getChildCount(); i2++) {
            View childAt = this.f2792e.getChildAt(i2);
            childAt.setMinimumWidth(getTabMinWidth());
            o((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        b.b.a.a.a.O(this, f2);
    }

    public void setInlineLabel(boolean z) {
        ImageView imageView;
        if (this.B != z) {
            this.B = z;
            for (int i2 = 0; i2 < this.f2792e.getChildCount(); i2++) {
                View childAt = this.f2792e.getChildAt(i2);
                if (childAt instanceof i) {
                    i iVar = (i) childAt;
                    iVar.setOrientation(!TabLayout.this.B ? 1 : 0);
                    TextView textView = iVar.h;
                    if (textView == null && iVar.i == null) {
                        textView = iVar.f2821c;
                        imageView = iVar.f2822d;
                    } else {
                        imageView = iVar.i;
                    }
                    iVar.j(textView, imageView);
                }
            }
            d();
        }
    }

    public void setInlineLabelResource(int i2) {
        setInlineLabel(getResources().getBoolean(i2));
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.E;
        if (cVar2 != null) {
            this.F.remove(cVar2);
        }
        this.E = cVar;
        if (cVar != null && !this.F.contains(cVar)) {
            this.F.add(cVar);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        f();
        this.H.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(int i2) {
        setSelectedTabIndicator(i2 != 0 ? a.b.d.a.a.b(getContext(), i2) : null);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.n != drawable) {
            this.n = drawable;
            f fVar = this.f2792e;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            fVar.postInvalidateOnAnimation();
        }
    }

    public void setSelectedTabIndicatorColor(int i2) {
        f fVar = this.f2792e;
        if (fVar.f2800c.getColor() != i2) {
            fVar.f2800c.setColor(i2);
            WeakHashMap<View, String> weakHashMap = m.f910a;
            fVar.postInvalidateOnAnimation();
        }
    }

    public void setSelectedTabIndicatorGravity(int i2) {
        if (this.z != i2) {
            this.z = i2;
            f fVar = this.f2792e;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            fVar.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i2) {
        f fVar = this.f2792e;
        if (fVar.f2799b != i2) {
            fVar.f2799b = i2;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            fVar.postInvalidateOnAnimation();
        }
    }

    public void setTabGravity(int i2) {
        if (this.x != i2) {
            this.x = i2;
            d();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            n();
        }
    }

    public void setTabIconTintResource(int i2) {
        setTabIconTint(a.b.d.a.a.a(getContext(), i2));
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.C = z;
        f fVar = this.f2792e;
        WeakHashMap<View, String> weakHashMap = m.f910a;
        fVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i2) {
        if (i2 != this.A) {
            this.A = i2;
            d();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            for (int i2 = 0; i2 < this.f2792e.getChildCount(); i2++) {
                View childAt = this.f2792e.getChildAt(i2);
                if (childAt instanceof i) {
                    Context context = getContext();
                    int i3 = i.m;
                    ((i) childAt).i(context);
                }
            }
        }
    }

    public void setTabRippleColorResource(int i2) {
        setTabRippleColor(a.b.d.a.a.a(getContext(), i2));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            n();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(a.w.a.a aVar) {
        k(aVar, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.D != z) {
            this.D = z;
            for (int i2 = 0; i2 < this.f2792e.getChildCount(); i2++) {
                View childAt = this.f2792e.getChildAt(i2);
                if (childAt instanceof i) {
                    Context context = getContext();
                    int i3 = i.m;
                    ((i) childAt).i(context);
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i2) {
        setUnboundedRipple(getResources().getBoolean(i2));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        m(viewPager, true, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }
}
