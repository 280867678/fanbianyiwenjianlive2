package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C0248i0;
import androidx.core.graphics.drawable.C0485a;
import androidx.core.widget.C0507i;
import androidx.viewpager.widget.AbstractC0842a;
import androidx.viewpager.widget.ViewPager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import com.google.android.material.theme.p330a.C5108a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p007a.C0880j;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p037k.AbstractC1086e;
import p006b.p028g.p037k.C1087f;
import p006b.p028g.p037k.C1088g;
import p006b.p028g.p038l.C1143h;
import p006b.p028g.p038l.C1154s;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p171n.C2595a;
import p063c.p120j.p121a.p168b.p171n.C2599b;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p180w.C2620b;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2634i;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@ViewPager.AbstractC0830e
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: a */
    private static final int f19411a = C2582k.f11195o;

    /* renamed from: b */
    private static final AbstractC1086e<C5057g> f19412b = new C1088g(16);

    /* renamed from: A */
    int f19413A;

    /* renamed from: B */
    int f19414B;

    /* renamed from: C */
    boolean f19415C;

    /* renamed from: D */
    boolean f19416D;

    /* renamed from: G */
    int f19417G;

    /* renamed from: H */
    boolean f19418H;

    /* renamed from: I */
    private C5061b f19419I;

    /* renamed from: J */
    private AbstractC5051c f19420J;

    /* renamed from: K */
    private final ArrayList<AbstractC5051c> f19421K;

    /* renamed from: L */
    private AbstractC5051c f19422L;

    /* renamed from: M */
    private ValueAnimator f19423M;

    /* renamed from: N */
    ViewPager f19424N;

    /* renamed from: O */
    private AbstractC0842a f19425O;

    /* renamed from: P */
    private DataSetObserver f19426P;

    /* renamed from: Q */
    private C5058h f19427Q;

    /* renamed from: R */
    private C5050b f19428R;

    /* renamed from: S */
    private boolean f19429S;

    /* renamed from: T */
    private final AbstractC1086e<TabView> f19430T;

    /* renamed from: c */
    private final ArrayList<C5057g> f19431c;

    /* renamed from: d */
    private C5057g f19432d;

    /* renamed from: e */
    final C5054f f19433e;

    /* renamed from: f */
    int f19434f;

    /* renamed from: g */
    int f19435g;

    /* renamed from: h */
    int f19436h;

    /* renamed from: i */
    int f19437i;

    /* renamed from: j */
    int f19438j;

    /* renamed from: k */
    ColorStateList f19439k;

    /* renamed from: l */
    ColorStateList f19440l;

    /* renamed from: m */
    ColorStateList f19441m;

    /* renamed from: n */
    Drawable f19442n;

    /* renamed from: o */
    private int f19443o;

    /* renamed from: p */
    PorterDuff.Mode f19444p;

    /* renamed from: q */
    float f19445q;

    /* renamed from: r */
    float f19446r;

    /* renamed from: s */
    final int f19447s;

    /* renamed from: t */
    int f19448t;

    /* renamed from: u */
    private final int f19449u;

    /* renamed from: v */
    private final int f19450v;

    /* renamed from: w */
    private final int f19451w;

    /* renamed from: x */
    private int f19452x;

    /* renamed from: y */
    int f19453y;

    /* renamed from: z */
    int f19454z;

    /* loaded from: classes.dex */
    public final class TabView extends LinearLayout {

        /* renamed from: a */
        private C5057g f19455a;

        /* renamed from: b */
        private TextView f19456b;

        /* renamed from: c */
        private ImageView f19457c;

        /* renamed from: d */
        private View f19458d;

        /* renamed from: e */
        private C2595a f19459e;

        /* renamed from: f */
        private View f19460f;

        /* renamed from: g */
        private TextView f19461g;

        /* renamed from: h */
        private ImageView f19462h;

        /* renamed from: i */
        private Drawable f19463i;

        /* renamed from: j */
        private int f19464j = 2;

        /* renamed from: com.google.android.material.tabs.TabLayout$TabView$a */
        /* loaded from: classes.dex */
        public class View$OnLayoutChangeListenerC5048a implements View.OnLayoutChangeListener {

            /* renamed from: a */
            final /* synthetic */ View f19466a;

            View$OnLayoutChangeListenerC5048a(View view) {
                TabView.this = r1;
                this.f19466a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (this.f19466a.getVisibility() == 0) {
                    TabView.this.m9801s(this.f19466a);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TabView(Context context) {
            super(context);
            TabLayout.this = r4;
            m9799u(context);
            C1158w.m22641C0(this, r4.f19434f, r4.f19435g, r4.f19436h, r4.f19437i);
            setGravity(17);
            setOrientation(!r4.f19415C ? 1 : 0);
            setClickable(true);
            C1158w.m22635F0(this, C1154s.m22648b(getContext(), 1002));
        }

        /* renamed from: f */
        private void m9814f(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC5048a(view));
        }

        /* renamed from: g */
        private float m9813g(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }

        private C2595a getBadge() {
            return this.f19459e;
        }

        private C2595a getOrCreateBadge() {
            if (this.f19459e == null) {
                this.f19459e = C2595a.m17739c(getContext());
            }
            m9802r();
            C2595a c2595a = this.f19459e;
            if (c2595a != null) {
                return c2595a;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        /* renamed from: h */
        private void m9812h(boolean z) {
            setClipChildren(z);
            setClipToPadding(z);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z);
                viewGroup.setClipToPadding(z);
            }
        }

        /* renamed from: i */
        private FrameLayout m9811i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* renamed from: j */
        public void m9810j(Canvas canvas) {
            Drawable drawable = this.f19463i;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f19463i.draw(canvas);
            }
        }

        /* renamed from: k */
        private FrameLayout m9809k(View view) {
            if ((view == this.f19457c || view == this.f19456b) && C2599b.f11814a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* renamed from: l */
        public boolean m9808l() {
            return this.f19459e != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: m */
        private void m9807m() {
            FrameLayout frameLayout;
            if (C2599b.f11814a) {
                frameLayout = m9811i();
                addView(frameLayout, 0);
            } else {
                frameLayout = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(C2579h.f11116e, (ViewGroup) frameLayout, false);
            this.f19457c = imageView;
            frameLayout.addView(imageView, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: n */
        private void m9806n() {
            FrameLayout frameLayout;
            if (C2599b.f11814a) {
                frameLayout = m9811i();
                addView(frameLayout);
            } else {
                frameLayout = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(C2579h.f11117f, (ViewGroup) frameLayout, false);
            this.f19456b = textView;
            frameLayout.addView(textView);
        }

        /* renamed from: p */
        private void m9804p(View view) {
            if (m9808l() && view != null) {
                m9812h(false);
                C2599b.m17692a(this.f19459e, view, m9809k(view));
                this.f19458d = view;
            }
        }

        /* renamed from: q */
        private void m9803q() {
            if (!m9808l()) {
                return;
            }
            m9812h(true);
            View view = this.f19458d;
            if (view == null) {
                return;
            }
            C2599b.m17689d(this.f19459e, view);
            this.f19458d = null;
        }

        /* renamed from: r */
        private void m9802r() {
            C5057g c5057g;
            View view;
            View view2;
            C5057g c5057g2;
            if (!m9808l()) {
                return;
            }
            if (this.f19460f == null) {
                if (this.f19457c != null && (c5057g2 = this.f19455a) != null && c5057g2.m9781f() != null) {
                    View view3 = this.f19458d;
                    view = this.f19457c;
                    if (view3 != view) {
                        m9803q();
                        view2 = this.f19457c;
                        m9804p(view2);
                        return;
                    }
                    m9801s(view);
                    return;
                } else if (this.f19456b != null && (c5057g = this.f19455a) != null && c5057g.m9779h() == 1) {
                    View view4 = this.f19458d;
                    view = this.f19456b;
                    if (view4 != view) {
                        m9803q();
                        view2 = this.f19456b;
                        m9804p(view2);
                        return;
                    }
                    m9801s(view);
                    return;
                }
            }
            m9803q();
        }

        /* renamed from: s */
        public void m9801s(View view) {
            if (!m9808l() || view != this.f19458d) {
                return;
            }
            C2599b.m17688e(this.f19459e, view, m9809k(view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [android.graphics.drawable.RippleDrawable] */
        /* JADX WARN: Type inference failed for: r2v3, types: [android.graphics.drawable.LayerDrawable] */
        /* renamed from: u */
        public void m9799u(Context context) {
            int i = TabLayout.this.f19447s;
            GradientDrawable gradientDrawable = null;
            if (i != 0) {
                Drawable m23785d = C0881a.m23785d(context, i);
                this.f19463i = m23785d;
                if (m23785d != null && m23785d.isStateful()) {
                    this.f19463i.setState(getDrawableState());
                }
            } else {
                this.f19463i = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            if (TabLayout.this.f19441m != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList m17628a = C2620b.m17628a(TabLayout.this.f19441m);
                if (Build.VERSION.SDK_INT >= 21) {
                    boolean z = TabLayout.this.f19418H;
                    if (z) {
                        gradientDrawable2 = null;
                    }
                    if (!z) {
                        gradientDrawable = gradientDrawable3;
                    }
                    gradientDrawable2 = new RippleDrawable(m17628a, gradientDrawable2, gradientDrawable);
                } else {
                    Drawable m25572r = C0485a.m25572r(gradientDrawable3);
                    C0485a.m25575o(m25572r, m17628a);
                    gradientDrawable2 = new LayerDrawable(new Drawable[]{gradientDrawable2, m25572r});
                }
            }
            C1158w.m22566r0(this, gradientDrawable2);
            TabLayout.this.invalidate();
        }

        /* renamed from: w */
        private void m9797w(TextView textView, ImageView imageView) {
            C5057g c5057g = this.f19455a;
            CharSequence charSequence = null;
            Drawable mutate = (c5057g == null || c5057g.m9781f() == null) ? null : C0485a.m25572r(this.f19455a.m9781f()).mutate();
            C5057g c5057g2 = this.f19455a;
            CharSequence m9778i = c5057g2 != null ? c5057g2.m9778i() : null;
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
            boolean z = !TextUtils.isEmpty(m9778i);
            if (textView != null) {
                if (z) {
                    textView.setText(m9778i);
                    if (this.f19455a.f19488g == 1) {
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int m10202c = (!z || imageView.getVisibility() != 0) ? 0 : (int) C4962s.m10202c(getContext(), 8);
                if (TabLayout.this.f19415C) {
                    if (m10202c != C1143h.m22697a(marginLayoutParams)) {
                        C1143h.m22695c(marginLayoutParams, m10202c);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (m10202c != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = m10202c;
                    C1143h.m22695c(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            C5057g c5057g3 = this.f19455a;
            if (c5057g3 != null) {
                charSequence = c5057g3.f19485d;
            }
            if (!z) {
                m9778i = charSequence;
            }
            C0248i0.m26709a(this, m9778i);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f19463i;
            boolean z = false;
            if (drawable != null && drawable.isStateful()) {
                z = false | this.f19463i.setState(drawableState);
            }
            if (z) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public int getContentHeight() {
            View[] viewArr = {this.f19456b, this.f19457c, this.f19460f};
            int i = 0;
            int i2 = 0;
            boolean z = false;
            for (int i3 = 0; i3 < 3; i3++) {
                View view = viewArr[i3];
                if (view != null && view.getVisibility() == 0) {
                    i2 = z ? Math.min(i2, view.getTop()) : view.getTop();
                    i = z ? Math.max(i, view.getBottom()) : view.getBottom();
                    z = true;
                }
            }
            return i - i2;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f19456b, this.f19457c, this.f19460f};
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

        public C5057g getTab() {
            return this.f19455a;
        }

        /* renamed from: o */
        void m9805o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            C2595a c2595a = this.f19459e;
            if (c2595a != null && c2595a.isVisible()) {
                CharSequence contentDescription = getContentDescription();
                accessibilityNodeInfo.setContentDescription(((Object) contentDescription) + ", " + ((Object) this.f19459e.m17734h()));
            }
            C1124c m22784H0 = C1124c.m22784H0(accessibilityNodeInfo);
            m22784H0.m22754f0(C1124c.C1127c.m22707a(0, 1, this.f19455a.m9780g(), 1, false, isSelected()));
            if (isSelected()) {
                m22784H0.m22758d0(false);
                m22784H0.m22772T(C1124c.C1125a.f5722e);
            }
            m22784H0.m22720w0(getResources().getString(C2581j.f11150h));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f19448t, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.f19456b != null) {
                float f = TabLayout.this.f19445q;
                int i3 = this.f19464j;
                ImageView imageView = this.f19457c;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f19456b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = TabLayout.this.f19446r;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.f19456b.getTextSize();
                int lineCount = this.f19456b.getLineCount();
                int m25470d = C0507i.m25470d(this.f19456b);
                int i4 = (f > textSize ? 1 : (f == textSize ? 0 : -1));
                if (i4 == 0 && (m25470d < 0 || i3 == m25470d)) {
                    return;
                }
                if (TabLayout.this.f19414B == 1 && i4 > 0 && lineCount == 1 && ((layout = this.f19456b.getLayout()) == null || m9813g(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                    z = false;
                }
                if (!z) {
                    return;
                }
                this.f19456b.setTextSize(0, f);
                this.f19456b.setMaxLines(i3);
                super.onMeasure(i, i2);
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f19455a != null) {
                if (!performClick) {
                    playSoundEffect(0);
                }
                this.f19455a.m9775l();
                return true;
            }
            return performClick;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z && Build.VERSION.SDK_INT < 16) {
                sendAccessibilityEvent(4);
            }
            TextView textView = this.f19456b;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.f19457c;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f19460f;
            if (view != null) {
                view.setSelected(z);
            }
        }

        void setTab(C5057g c5057g) {
            if (c5057g != this.f19455a) {
                this.f19455a = c5057g;
                m9800t();
            }
        }

        /* renamed from: t */
        final void m9800t() {
            C5057g c5057g = this.f19455a;
            Drawable drawable = null;
            View m9782e = c5057g != null ? c5057g.m9782e() : null;
            if (m9782e != null) {
                ViewParent parent = m9782e.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(m9782e);
                    }
                    addView(m9782e);
                }
                this.f19460f = m9782e;
                TextView textView = this.f19456b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f19457c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f19457c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) m9782e.findViewById(16908308);
                this.f19461g = textView2;
                if (textView2 != null) {
                    this.f19464j = C0507i.m25470d(textView2);
                }
                this.f19462h = (ImageView) m9782e.findViewById(16908294);
            } else {
                View view = this.f19460f;
                if (view != null) {
                    removeView(view);
                    this.f19460f = null;
                }
                this.f19461g = null;
                this.f19462h = null;
            }
            if (this.f19460f == null) {
                if (this.f19457c == null) {
                    m9807m();
                }
                if (c5057g != null && c5057g.m9781f() != null) {
                    drawable = C0485a.m25572r(c5057g.m9781f()).mutate();
                }
                if (drawable != null) {
                    C0485a.m25575o(drawable, TabLayout.this.f19440l);
                    PorterDuff.Mode mode = TabLayout.this.f19444p;
                    if (mode != null) {
                        C0485a.m25574p(drawable, mode);
                    }
                }
                if (this.f19456b == null) {
                    m9806n();
                    this.f19464j = C0507i.m25470d(this.f19456b);
                }
                C0507i.m25457q(this.f19456b, TabLayout.this.f19438j);
                ColorStateList colorStateList = TabLayout.this.f19439k;
                if (colorStateList != null) {
                    this.f19456b.setTextColor(colorStateList);
                }
                m9797w(this.f19456b, this.f19457c);
                m9802r();
                m9814f(this.f19457c);
                m9814f(this.f19456b);
            } else {
                TextView textView3 = this.f19461g;
                if (textView3 != null || this.f19462h != null) {
                    m9797w(textView3, this.f19462h);
                }
            }
            if (c5057g != null && !TextUtils.isEmpty(c5057g.f19485d)) {
                setContentDescription(c5057g.f19485d);
            }
            setSelected(c5057g != null && c5057g.m9777j());
        }

        /* renamed from: v */
        final void m9798v() {
            ImageView imageView;
            setOrientation(!TabLayout.this.f19415C ? 1 : 0);
            TextView textView = this.f19461g;
            if (textView == null && this.f19462h == null) {
                textView = this.f19456b;
                imageView = this.f19457c;
            } else {
                imageView = this.f19462h;
            }
            m9797w(textView, imageView);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$a */
    /* loaded from: classes.dex */
    public class C5049a implements ValueAnimator.AnimatorUpdateListener {
        C5049a() {
            TabLayout.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$b */
    /* loaded from: classes.dex */
    public class C5050b implements ViewPager.AbstractC0834i {

        /* renamed from: a */
        private boolean f19469a;

        C5050b() {
            TabLayout.this = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0834i
        /* renamed from: a */
        public void mo9796a(ViewPager viewPager, AbstractC0842a abstractC0842a, AbstractC0842a abstractC0842a2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f19424N == viewPager) {
                tabLayout.m9853G(abstractC0842a2, this.f19469a);
            }
        }

        /* renamed from: b */
        void m9795b(boolean z) {
            this.f19469a = z;
        }
    }

    @Deprecated
    /* renamed from: com.google.android.material.tabs.TabLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC5051c<T extends C5057g> {
        /* renamed from: a */
        void mo9766a(T t);

        /* renamed from: b */
        void mo9765b(T t);

        /* renamed from: c */
        void mo9764c(T t);
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC5052d extends AbstractC5051c<C5057g> {
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$e */
    /* loaded from: classes.dex */
    public class C5053e extends DataSetObserver {
        C5053e() {
            TabLayout.this = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m9820z();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m9820z();
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$f */
    /* loaded from: classes.dex */
    public class C5054f extends LinearLayout {

        /* renamed from: a */
        ValueAnimator f19472a;

        /* renamed from: c */
        float f19474c;

        /* renamed from: b */
        int f19473b = -1;

        /* renamed from: d */
        private int f19475d = -1;

        /* renamed from: com.google.android.material.tabs.TabLayout$f$a */
        /* loaded from: classes.dex */
        public class C5055a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            final /* synthetic */ View f19477a;

            /* renamed from: b */
            final /* synthetic */ View f19478b;

            C5055a(View view, View view2) {
                C5054f.this = r1;
                this.f19477a = view;
                this.f19478b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5054f.this.m9788g(this.f19477a, this.f19478b, valueAnimator.getAnimatedFraction());
            }
        }

        /* renamed from: com.google.android.material.tabs.TabLayout$f$b */
        /* loaded from: classes.dex */
        public class C5056b extends AnimatorListenerAdapter {

            /* renamed from: a */
            final /* synthetic */ int f19480a;

            C5056b(int i) {
                C5054f.this = r1;
                this.f19480a = i;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C5054f.this.f19473b = this.f19480a;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                C5054f.this.f19473b = this.f19480a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5054f(Context context) {
            super(context);
            TabLayout.this = r1;
            setWillNotDraw(false);
        }

        /* renamed from: d */
        private void m9791d() {
            View childAt = getChildAt(this.f19473b);
            C5061b c5061b = TabLayout.this.f19419I;
            TabLayout tabLayout = TabLayout.this;
            c5061b.m9758d(tabLayout, childAt, tabLayout.f19442n);
        }

        /* renamed from: g */
        public void m9788g(View view, View view2, float f) {
            if (view != null && view.getWidth() > 0) {
                C5061b c5061b = TabLayout.this.f19419I;
                TabLayout tabLayout = TabLayout.this;
                c5061b.mo9759c(tabLayout, view, view2, f, tabLayout.f19442n);
            } else {
                Drawable drawable = TabLayout.this.f19442n;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f19442n.getBounds().bottom);
            }
            C1158w.m22594d0(this);
        }

        /* renamed from: h */
        private void m9787h(boolean z, int i, int i2) {
            View childAt = getChildAt(this.f19473b);
            View childAt2 = getChildAt(i);
            if (childAt2 == null) {
                m9791d();
                return;
            }
            C5055a c5055a = new C5055a(childAt, childAt2);
            if (!z) {
                this.f19472a.removeAllUpdateListeners();
                this.f19472a.addUpdateListener(c5055a);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f19472a = valueAnimator;
            valueAnimator.setInterpolator(C2584a.f11759b);
            valueAnimator.setDuration(i2);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(c5055a);
            valueAnimator.addListener(new C5056b(i));
            valueAnimator.start();
        }

        /* renamed from: b */
        void m9793b(int i, int i2) {
            ValueAnimator valueAnimator = this.f19472a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f19472a.cancel();
            }
            m9787h(true, i, i2);
        }

        /* renamed from: c */
        boolean m9792c() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void draw(Canvas canvas) {
            int height = TabLayout.this.f19442n.getBounds().height();
            if (height < 0) {
                height = TabLayout.this.f19442n.getIntrinsicHeight();
            }
            int i = TabLayout.this.f19413A;
            int i2 = 0;
            if (i != 0) {
                if (i == 1) {
                    i2 = (getHeight() - height) / 2;
                    height = (getHeight() + height) / 2;
                } else if (i != 2) {
                    if (i != 3) {
                        height = 0;
                    }
                }
                if (TabLayout.this.f19442n.getBounds().width() > 0) {
                    Rect bounds = TabLayout.this.f19442n.getBounds();
                    TabLayout.this.f19442n.setBounds(bounds.left, i2, bounds.right, height);
                    TabLayout tabLayout = TabLayout.this;
                    Drawable drawable = tabLayout.f19442n;
                    if (tabLayout.f19443o != 0) {
                        drawable = C0485a.m25572r(drawable);
                        if (Build.VERSION.SDK_INT == 21) {
                            drawable.setColorFilter(TabLayout.this.f19443o, PorterDuff.Mode.SRC_IN);
                        } else {
                            C0485a.m25576n(drawable, TabLayout.this.f19443o);
                        }
                    }
                    drawable.draw(canvas);
                }
                super.draw(canvas);
            }
            i2 = getHeight() - height;
            height = getHeight();
            if (TabLayout.this.f19442n.getBounds().width() > 0) {
            }
            super.draw(canvas);
        }

        /* renamed from: e */
        void m9790e(int i, float f) {
            ValueAnimator valueAnimator = this.f19472a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f19472a.cancel();
            }
            this.f19473b = i;
            this.f19474c = f;
            m9788g(getChildAt(i), getChildAt(this.f19473b + 1), this.f19474c);
        }

        /* renamed from: f */
        void m9789f(int i) {
            Rect bounds = TabLayout.this.f19442n.getBounds();
            TabLayout.this.f19442n.setBounds(bounds.left, 0, bounds.right, i);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.f19472a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m9791d();
            } else {
                m9787h(false, this.f19473b, -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z = true;
            if (tabLayout.f19453y != 1 && tabLayout.f19414B != 2) {
                return;
            }
            int childCount = getChildCount();
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0) {
                    i3 = Math.max(i3, childAt.getMeasuredWidth());
                }
            }
            if (i3 <= 0) {
                return;
            }
            if (i3 * childCount <= getMeasuredWidth() - (((int) C4962s.m10202c(getContext(), 16)) * 2)) {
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
                tabLayout2.f19453y = 0;
                tabLayout2.m9846N(false);
            }
            if (!z) {
                return;
            }
            super.onMeasure(i, i2);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT >= 23 || this.f19475d == i) {
                return;
            }
            requestLayout();
            this.f19475d = i;
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$g */
    /* loaded from: classes.dex */
    public static class C5057g {

        /* renamed from: a */
        private Object f19482a;

        /* renamed from: b */
        private Drawable f19483b;

        /* renamed from: c */
        private CharSequence f19484c;

        /* renamed from: d */
        private CharSequence f19485d;

        /* renamed from: f */
        private View f19487f;

        /* renamed from: h */
        public TabLayout f19489h;

        /* renamed from: i */
        public TabView f19490i;

        /* renamed from: e */
        private int f19486e = -1;

        /* renamed from: g */
        private int f19488g = 1;

        /* renamed from: j */
        private int f19491j = -1;

        /* renamed from: e */
        public View m9782e() {
            return this.f19487f;
        }

        /* renamed from: f */
        public Drawable m9781f() {
            return this.f19483b;
        }

        /* renamed from: g */
        public int m9780g() {
            return this.f19486e;
        }

        /* renamed from: h */
        public int m9779h() {
            return this.f19488g;
        }

        /* renamed from: i */
        public CharSequence m9778i() {
            return this.f19484c;
        }

        /* renamed from: j */
        public boolean m9777j() {
            TabLayout tabLayout = this.f19489h;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.f19486e;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: k */
        void m9776k() {
            this.f19489h = null;
            this.f19490i = null;
            this.f19482a = null;
            this.f19483b = null;
            this.f19491j = -1;
            this.f19484c = null;
            this.f19485d = null;
            this.f19486e = -1;
            this.f19487f = null;
        }

        /* renamed from: l */
        public void m9775l() {
            TabLayout tabLayout = this.f19489h;
            if (tabLayout != null) {
                tabLayout.m9855E(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: m */
        public C5057g m9774m(CharSequence charSequence) {
            this.f19485d = charSequence;
            m9768s();
            return this;
        }

        /* renamed from: n */
        public C5057g m9773n(int i) {
            return m9772o(LayoutInflater.from(this.f19490i.getContext()).inflate(i, (ViewGroup) this.f19490i, false));
        }

        /* renamed from: o */
        public C5057g m9772o(View view) {
            this.f19487f = view;
            m9768s();
            return this;
        }

        /* renamed from: p */
        public C5057g m9771p(Drawable drawable) {
            this.f19483b = drawable;
            TabLayout tabLayout = this.f19489h;
            if (tabLayout.f19453y == 1 || tabLayout.f19414B == 2) {
                tabLayout.m9846N(true);
            }
            m9768s();
            if (C2599b.f11814a && this.f19490i.m9808l() && this.f19490i.f19459e.isVisible()) {
                this.f19490i.invalidate();
            }
            return this;
        }

        /* renamed from: q */
        void m9770q(int i) {
            this.f19486e = i;
        }

        /* renamed from: r */
        public C5057g m9769r(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f19485d) && !TextUtils.isEmpty(charSequence)) {
                this.f19490i.setContentDescription(charSequence);
            }
            this.f19484c = charSequence;
            m9768s();
            return this;
        }

        /* renamed from: s */
        void m9768s() {
            TabView tabView = this.f19490i;
            if (tabView != null) {
                tabView.m9800t();
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$h */
    /* loaded from: classes.dex */
    public static class C5058h implements ViewPager.AbstractC0835j {

        /* renamed from: a */
        private final WeakReference<TabLayout> f19492a;

        /* renamed from: b */
        private int f19493b;

        /* renamed from: c */
        private int f19494c;

        public C5058h(TabLayout tabLayout) {
            this.f19492a = new WeakReference<>(tabLayout);
        }

        /* renamed from: a */
        void m9767a() {
            this.f19494c = 0;
            this.f19493b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
            TabLayout tabLayout = this.f19492a.get();
            if (tabLayout != null) {
                int i3 = this.f19494c;
                boolean z = false;
                boolean z2 = i3 != 2 || this.f19493b == 1;
                if (i3 != 2 || this.f19493b != 0) {
                    z = true;
                }
                tabLayout.m9851I(i, f, z2, z);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
            this.f19493b = this.f19494c;
            this.f19494c = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        public void mo5000d(int i) {
            TabLayout tabLayout = this.f19492a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
                return;
            }
            int i2 = this.f19494c;
            tabLayout.m9854F(tabLayout.m9823w(i), i2 == 0 || (i2 == 2 && this.f19493b == 0));
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$i */
    /* loaded from: classes.dex */
    public static class C5059i implements AbstractC5052d {

        /* renamed from: a */
        private final ViewPager f19495a;

        public C5059i(ViewPager viewPager) {
            this.f19495a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC5051c
        /* renamed from: a */
        public void mo9766a(C5057g c5057g) {
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC5051c
        /* renamed from: b */
        public void mo9765b(C5057g c5057g) {
            this.f19495a.setCurrentItem(c5057g.m9780g());
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC5051c
        /* renamed from: c */
        public void mo9764c(C5057g c5057g) {
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10917V);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f19411a;
        this.f19431c = new ArrayList<>();
        this.f19442n = new GradientDrawable();
        this.f19443o = 0;
        this.f19448t = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        this.f19421K = new ArrayList<>();
        this.f19430T = new C1087f(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        C5054f c5054f = new C5054f(context2);
        this.f19433e = c5054f;
        super.addView(c5054f, 0, new FrameLayout.LayoutParams(-2, -1));
        int[] iArr = C2583l.f11590k7;
        int i3 = C2583l.f11300I7;
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, iArr, i, i2, i3);
        if (getBackground() instanceof ColorDrawable) {
            C2630h c2630h = new C2630h();
            c2630h.m17592a0(ColorStateList.valueOf(((ColorDrawable) getBackground()).getColor()));
            c2630h.m17603P(context2);
            c2630h.m17593Z(C1158w.m22557w(this));
            C1158w.m22566r0(this, c2630h);
        }
        setSelectedTabIndicator(C2611c.m17650d(context2, m10214h, C2583l.f11656q7));
        setSelectedTabIndicatorColor(m10214h.getColor(C2583l.f11689t7, 0));
        c5054f.m9789f(m10214h.getDimensionPixelSize(C2583l.f11722w7, -1));
        setSelectedTabIndicatorGravity(m10214h.getInt(C2583l.f11711v7, 0));
        setTabIndicatorFullWidth(m10214h.getBoolean(C2583l.f11700u7, true));
        setTabIndicatorAnimationMode(m10214h.getInt(C2583l.f11678s7, 0));
        int dimensionPixelSize = m10214h.getDimensionPixelSize(C2583l.f11226B7, 0);
        this.f19437i = dimensionPixelSize;
        this.f19436h = dimensionPixelSize;
        this.f19435g = dimensionPixelSize;
        this.f19434f = dimensionPixelSize;
        this.f19434f = m10214h.getDimensionPixelSize(C2583l.f11259E7, dimensionPixelSize);
        this.f19435g = m10214h.getDimensionPixelSize(C2583l.f11270F7, this.f19435g);
        this.f19436h = m10214h.getDimensionPixelSize(C2583l.f11248D7, this.f19436h);
        this.f19437i = m10214h.getDimensionPixelSize(C2583l.f11237C7, this.f19437i);
        int resourceId = m10214h.getResourceId(i3, C2582k.f11184d);
        this.f19438j = resourceId;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(resourceId, C0880j.f4526Z2);
        try {
            this.f19445q = obtainStyledAttributes.getDimensionPixelSize(C0880j.f4532a3, 0);
            this.f19439k = C2611c.m17653a(context2, obtainStyledAttributes, C0880j.f4548d3);
            obtainStyledAttributes.recycle();
            int i4 = C2583l.f11310J7;
            if (m10214h.hasValue(i4)) {
                this.f19439k = C2611c.m17653a(context2, m10214h, i4);
            }
            int i5 = C2583l.f11290H7;
            if (m10214h.hasValue(i5)) {
                this.f19439k = m9831o(this.f19439k.getDefaultColor(), m10214h.getColor(i5, 0));
            }
            this.f19440l = C2611c.m17653a(context2, m10214h, C2583l.f11634o7);
            this.f19444p = C4962s.m10196i(m10214h.getInt(C2583l.f11645p7, -1), null);
            this.f19441m = C2611c.m17653a(context2, m10214h, C2583l.f11280G7);
            this.f19454z = m10214h.getInt(C2583l.f11667r7, IjkMediaCodecInfo.RANK_SECURE);
            this.f19449u = m10214h.getDimensionPixelSize(C2583l.f11755z7, -1);
            this.f19450v = m10214h.getDimensionPixelSize(C2583l.f11744y7, -1);
            this.f19447s = m10214h.getResourceId(C2583l.f11601l7, 0);
            this.f19452x = m10214h.getDimensionPixelSize(C2583l.f11612m7, 0);
            this.f19414B = m10214h.getInt(C2583l.f11215A7, 1);
            this.f19453y = m10214h.getInt(C2583l.f11623n7, 0);
            this.f19415C = m10214h.getBoolean(C2583l.f11733x7, false);
            this.f19418H = m10214h.getBoolean(C2583l.f11320K7, false);
            m10214h.recycle();
            Resources resources = getResources();
            this.f19446r = resources.getDimensionPixelSize(C2575d.f11025r);
            this.f19451w = resources.getDimensionPixelSize(C2575d.f11023q);
            m9834l();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: D */
    private void m9856D(int i) {
        TabView tabView = (TabView) this.f19433e.getChildAt(i);
        this.f19433e.removeViewAt(i);
        if (tabView != null) {
            tabView.m9805o();
            this.f19430T.mo13839a(tabView);
        }
        requestLayout();
    }

    /* renamed from: K */
    private void m9849K(ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.f19424N;
        if (viewPager2 != null) {
            C5058h c5058h = this.f19427Q;
            if (c5058h != null) {
                viewPager2.removeOnPageChangeListener(c5058h);
            }
            C5050b c5050b = this.f19428R;
            if (c5050b != null) {
                this.f19424N.removeOnAdapterChangeListener(c5050b);
            }
        }
        AbstractC5051c abstractC5051c = this.f19422L;
        if (abstractC5051c != null) {
            m9857C(abstractC5051c);
            this.f19422L = null;
        }
        if (viewPager != null) {
            this.f19424N = viewPager;
            if (this.f19427Q == null) {
                this.f19427Q = new C5058h(this);
            }
            this.f19427Q.m9767a();
            viewPager.addOnPageChangeListener(this.f19427Q);
            C5059i c5059i = new C5059i(viewPager);
            this.f19422L = c5059i;
            m9843c(c5059i);
            AbstractC0842a adapter = viewPager.getAdapter();
            if (adapter != null) {
                m9853G(adapter, z);
            }
            if (this.f19428R == null) {
                this.f19428R = new C5050b();
            }
            this.f19428R.m9795b(z);
            viewPager.addOnAdapterChangeListener(this.f19428R);
            m9852H(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f19424N = null;
            m9853G(null, false);
        }
        this.f19429S = z2;
    }

    /* renamed from: L */
    private void m9848L() {
        int size = this.f19431c.size();
        for (int i = 0; i < size; i++) {
            this.f19431c.get(i).m9768s();
        }
    }

    /* renamed from: M */
    private void m9847M(LinearLayout.LayoutParams layoutParams) {
        float f;
        if (this.f19414B == 1 && this.f19453y == 0) {
            layoutParams.width = 0;
            f = 1.0f;
        } else {
            layoutParams.width = -2;
            f = 0.0f;
        }
        layoutParams.weight = f;
    }

    /* renamed from: g */
    private void m9839g(TabItem tabItem) {
        C5057g m9821y = m9821y();
        CharSequence charSequence = tabItem.f19408a;
        if (charSequence != null) {
            m9821y.m9769r(charSequence);
        }
        Drawable drawable = tabItem.f19409b;
        if (drawable != null) {
            m9821y.m9771p(drawable);
        }
        int i = tabItem.f19410c;
        if (i != 0) {
            m9821y.m9773n(i);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            m9821y.m9774m(tabItem.getContentDescription());
        }
        m9842d(m9821y);
    }

    private int getDefaultHeight() {
        int size = this.f19431c.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                C5057g c5057g = this.f19431c.get(i);
                if (c5057g != null && c5057g.m9781f() != null && !TextUtils.isEmpty(c5057g.m9778i())) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return (!z || this.f19415C) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i = this.f19449u;
        if (i != -1) {
            return i;
        }
        int i2 = this.f19414B;
        if (i2 != 0 && i2 != 2) {
            return 0;
        }
        return this.f19451w;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f19433e.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* renamed from: h */
    private void m9838h(C5057g c5057g) {
        TabView tabView = c5057g.f19490i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.f19433e.addView(tabView, c5057g.m9780g(), m9830p());
    }

    /* renamed from: i */
    private void m9837i(View view) {
        if (view instanceof TabItem) {
            m9839g((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: j */
    private void m9836j(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() == null || !C1158w.m22610S(this) || this.f19433e.m9792c()) {
            m9852H(i, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int m9833m = m9833m(i, 0.0f);
        if (scrollX != m9833m) {
            m9824v();
            this.f19423M.setIntValues(scrollX, m9833m);
            this.f19423M.start();
        }
        this.f19433e.m9793b(i, this.f19454z);
    }

    /* renamed from: k */
    private void m9835k(int i) {
        C5054f c5054f;
        int i2;
        if (i != 0) {
            i2 = 1;
            if (i == 1) {
                c5054f = this.f19433e;
                c5054f.setGravity(i2);
            } else if (i != 2) {
                return;
            }
        } else {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        }
        c5054f = this.f19433e;
        i2 = 8388611;
        c5054f.setGravity(i2);
    }

    /* renamed from: l */
    private void m9834l() {
        int i = this.f19414B;
        C1158w.m22641C0(this.f19433e, (i == 0 || i == 2) ? Math.max(0, this.f19452x - this.f19434f) : 0, 0, 0, 0);
        int i2 = this.f19414B;
        if (i2 == 0) {
            m9835k(this.f19453y);
        } else if (i2 == 1 || i2 == 2) {
            if (this.f19453y == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f19433e.setGravity(1);
        }
        m9846N(true);
    }

    /* renamed from: m */
    private int m9833m(int i, float f) {
        int i2 = this.f19414B;
        int i3 = 0;
        if (i2 == 0 || i2 == 2) {
            View childAt = this.f19433e.getChildAt(i);
            int i4 = i + 1;
            View childAt2 = i4 < this.f19433e.getChildCount() ? this.f19433e.getChildAt(i4) : null;
            int width = childAt != null ? childAt.getWidth() : 0;
            if (childAt2 != null) {
                i3 = childAt2.getWidth();
            }
            int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
            int i5 = (int) ((width + i3) * 0.5f * f);
            return C1158w.m22644B(this) == 0 ? left + i5 : left - i5;
        }
        return 0;
    }

    /* renamed from: n */
    private void m9832n(C5057g c5057g, int i) {
        c5057g.m9770q(i);
        this.f19431c.add(i, c5057g);
        int size = this.f19431c.size();
        while (true) {
            i++;
            if (i < size) {
                this.f19431c.get(i).m9770q(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: o */
    private static ColorStateList m9831o(int i, int i2) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i});
    }

    /* renamed from: p */
    private LinearLayout.LayoutParams m9830p() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m9847M(layoutParams);
        return layoutParams;
    }

    /* renamed from: r */
    private TabView m9828r(C5057g c5057g) {
        AbstractC1086e<TabView> abstractC1086e = this.f19430T;
        TabView mo13838b = abstractC1086e != null ? abstractC1086e.mo13838b() : null;
        if (mo13838b == null) {
            mo13838b = new TabView(getContext());
        }
        mo13838b.setTab(c5057g);
        mo13838b.setFocusable(true);
        mo13838b.setMinimumWidth(getTabMinWidth());
        mo13838b.setContentDescription(TextUtils.isEmpty(c5057g.f19485d) ? c5057g.f19484c : c5057g.f19485d);
        return mo13838b;
    }

    /* renamed from: s */
    private void m9827s(C5057g c5057g) {
        for (int size = this.f19421K.size() - 1; size >= 0; size--) {
            this.f19421K.get(size).mo9766a(c5057g);
        }
    }

    private void setSelectedTabView(int i) {
        int childCount = this.f19433e.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = this.f19433e.getChildAt(i2);
                boolean z = true;
                childAt.setSelected(i2 == i);
                if (i2 != i) {
                    z = false;
                }
                childAt.setActivated(z);
                i2++;
            }
        }
    }

    /* renamed from: t */
    private void m9826t(C5057g c5057g) {
        for (int size = this.f19421K.size() - 1; size >= 0; size--) {
            this.f19421K.get(size).mo9765b(c5057g);
        }
    }

    /* renamed from: u */
    private void m9825u(C5057g c5057g) {
        for (int size = this.f19421K.size() - 1; size >= 0; size--) {
            this.f19421K.get(size).mo9764c(c5057g);
        }
    }

    /* renamed from: v */
    private void m9824v() {
        if (this.f19423M == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f19423M = valueAnimator;
            valueAnimator.setInterpolator(C2584a.f11759b);
            this.f19423M.setDuration(this.f19454z);
            this.f19423M.addUpdateListener(new C5049a());
        }
    }

    /* renamed from: A */
    protected boolean m9859A(C5057g c5057g) {
        return f19412b.mo13839a(c5057g);
    }

    /* renamed from: B */
    public void m9858B() {
        for (int childCount = this.f19433e.getChildCount() - 1; childCount >= 0; childCount--) {
            m9856D(childCount);
        }
        Iterator<C5057g> it = this.f19431c.iterator();
        while (it.hasNext()) {
            C5057g next = it.next();
            it.remove();
            next.m9776k();
            m9859A(next);
        }
        this.f19432d = null;
    }

    @Deprecated
    /* renamed from: C */
    public void m9857C(AbstractC5051c abstractC5051c) {
        this.f19421K.remove(abstractC5051c);
    }

    /* renamed from: E */
    public void m9855E(C5057g c5057g) {
        m9854F(c5057g, true);
    }

    /* renamed from: F */
    public void m9854F(C5057g c5057g, boolean z) {
        C5057g c5057g2 = this.f19432d;
        if (c5057g2 == c5057g) {
            if (c5057g2 == null) {
                return;
            }
            m9827s(c5057g);
            m9836j(c5057g.m9780g());
            return;
        }
        int m9780g = c5057g != null ? c5057g.m9780g() : -1;
        if (z) {
            if ((c5057g2 == null || c5057g2.m9780g() == -1) && m9780g != -1) {
                m9852H(m9780g, 0.0f, true);
            } else {
                m9836j(m9780g);
            }
            if (m9780g != -1) {
                setSelectedTabView(m9780g);
            }
        }
        this.f19432d = c5057g;
        if (c5057g2 != null) {
            m9825u(c5057g2);
        }
        if (c5057g == null) {
            return;
        }
        m9826t(c5057g);
    }

    /* renamed from: G */
    void m9853G(AbstractC0842a abstractC0842a, boolean z) {
        DataSetObserver dataSetObserver;
        AbstractC0842a abstractC0842a2 = this.f19425O;
        if (abstractC0842a2 != null && (dataSetObserver = this.f19426P) != null) {
            abstractC0842a2.m23872u(dataSetObserver);
        }
        this.f19425O = abstractC0842a;
        if (z && abstractC0842a != null) {
            if (this.f19426P == null) {
                this.f19426P = new C5053e();
            }
            abstractC0842a.m23880m(this.f19426P);
        }
        m9820z();
    }

    /* renamed from: H */
    public void m9852H(int i, float f, boolean z) {
        m9851I(i, f, z, true);
    }

    /* renamed from: I */
    public void m9851I(int i, float f, boolean z, boolean z2) {
        int round = Math.round(i + f);
        if (round < 0 || round >= this.f19433e.getChildCount()) {
            return;
        }
        if (z2) {
            this.f19433e.m9790e(i, f);
        }
        ValueAnimator valueAnimator = this.f19423M;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f19423M.cancel();
        }
        scrollTo(m9833m(i, f), 0);
        if (!z) {
            return;
        }
        setSelectedTabView(round);
    }

    /* renamed from: J */
    public void m9850J(ViewPager viewPager, boolean z) {
        m9849K(viewPager, z, false);
    }

    /* renamed from: N */
    void m9846N(boolean z) {
        for (int i = 0; i < this.f19433e.getChildCount(); i++) {
            View childAt = this.f19433e.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            m9847M((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m9837i(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        m9837i(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m9837i(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m9837i(view);
    }

    @Deprecated
    /* renamed from: c */
    public void m9843c(AbstractC5051c abstractC5051c) {
        if (!this.f19421K.contains(abstractC5051c)) {
            this.f19421K.add(abstractC5051c);
        }
    }

    /* renamed from: d */
    public void m9842d(C5057g c5057g) {
        m9840f(c5057g, this.f19431c.isEmpty());
    }

    /* renamed from: e */
    public void m9841e(C5057g c5057g, int i, boolean z) {
        if (c5057g.f19489h == this) {
            m9832n(c5057g, i);
            m9838h(c5057g);
            if (!z) {
                return;
            }
            c5057g.m9775l();
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    /* renamed from: f */
    public void m9840f(C5057g c5057g, boolean z) {
        m9841e(c5057g, this.f19431c.size(), z);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        C5057g c5057g = this.f19432d;
        if (c5057g != null) {
            return c5057g.m9780g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f19431c.size();
    }

    public int getTabGravity() {
        return this.f19453y;
    }

    public ColorStateList getTabIconTint() {
        return this.f19440l;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f19417G;
    }

    public int getTabIndicatorGravity() {
        return this.f19413A;
    }

    int getTabMaxWidth() {
        return this.f19448t;
    }

    public int getTabMode() {
        return this.f19414B;
    }

    public ColorStateList getTabRippleColor() {
        return this.f19441m;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f19442n;
    }

    public ColorStateList getTabTextColors() {
        return this.f19439k;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2634i.m17547e(this);
        if (this.f19424N == null) {
            ViewParent parent = getParent();
            if (!(parent instanceof ViewPager)) {
                return;
            }
            m9849K((ViewPager) parent, true, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f19429S) {
            setupWithViewPager(null);
            this.f19429S = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i = 0; i < this.f19433e.getChildCount(); i++) {
            View childAt = this.f19433e.getChildAt(i);
            if (childAt instanceof TabView) {
                ((TabView) childAt).m9810j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1124c.m22784H0(accessibilityNodeInfo).m22756e0(C1124c.C1126b.m22708b(1, getTabCount(), false, 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
        if (r0 != 2) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
        if (r7.getMeasuredWidth() != getMeasuredWidth()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        if (r7.getMeasuredWidth() < getMeasuredWidth()) goto L25;
     */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i, int i2) {
        int round = Math.round(C4962s.m10202c(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i2);
        boolean z = false;
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(round + getPaddingTop() + getPaddingBottom(), 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i2) >= round) {
            getChildAt(0).setMinimumHeight(round);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int i3 = this.f19450v;
            if (i3 <= 0) {
                i3 = (int) (size - C4962s.m10202c(getContext(), 56));
            }
            this.f19448t = i3;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i4 = this.f19414B;
            if (i4 != 0) {
                if (i4 != 1) {
                }
                if (!z) {
                    return;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), HorizontalScrollView.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
            }
        }
    }

    /* renamed from: q */
    protected C5057g m9829q() {
        C5057g mo13838b = f19412b.mo13838b();
        return mo13838b == null ? new C5057g() : mo13838b;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C2634i.m17548d(this, f);
    }

    public void setInlineLabel(boolean z) {
        if (this.f19415C != z) {
            this.f19415C = z;
            for (int i = 0; i < this.f19433e.getChildCount(); i++) {
                View childAt = this.f19433e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m9798v();
                }
            }
            m9834l();
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(AbstractC5051c abstractC5051c) {
        AbstractC5051c abstractC5051c2 = this.f19420J;
        if (abstractC5051c2 != null) {
            m9857C(abstractC5051c2);
        }
        this.f19420J = abstractC5051c;
        if (abstractC5051c != null) {
            m9843c(abstractC5051c);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(AbstractC5052d abstractC5052d) {
        setOnTabSelectedListener((AbstractC5051c) abstractC5052d);
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m9824v();
        this.f19423M.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(int i) {
        setSelectedTabIndicator(i != 0 ? C0881a.m23785d(getContext(), i) : null);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f19442n != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f19442n = drawable;
        }
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.f19443o = i;
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.f19413A != i) {
            this.f19413A = i;
            C1158w.m22594d0(this.f19433e);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.f19433e.m9789f(i);
    }

    public void setTabGravity(int i) {
        if (this.f19453y != i) {
            this.f19453y = i;
            m9834l();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f19440l != colorStateList) {
            this.f19440l = colorStateList;
            m9848L();
        }
    }

    public void setTabIconTintResource(int i) {
        setTabIconTint(C0881a.m23786c(getContext(), i));
    }

    public void setTabIndicatorAnimationMode(int i) {
        C5061b c5061b;
        this.f19417G = i;
        if (i == 0) {
            c5061b = new C5061b();
        } else if (i != 1) {
            throw new IllegalArgumentException(i + " is not a valid TabIndicatorAnimationMode");
        } else {
            c5061b = new C5060a();
        }
        this.f19419I = c5061b;
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.f19416D = z;
        C1158w.m22594d0(this.f19433e);
    }

    public void setTabMode(int i) {
        if (i != this.f19414B) {
            this.f19414B = i;
            m9834l();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f19441m != colorStateList) {
            this.f19441m = colorStateList;
            for (int i = 0; i < this.f19433e.getChildCount(); i++) {
                View childAt = this.f19433e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m9799u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i) {
        setTabRippleColor(C0881a.m23786c(getContext(), i));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f19439k != colorStateList) {
            this.f19439k = colorStateList;
            m9848L();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(AbstractC0842a abstractC0842a) {
        m9853G(abstractC0842a, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.f19418H != z) {
            this.f19418H = z;
            for (int i = 0; i < this.f19433e.getChildCount(); i++) {
                View childAt = this.f19433e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m9799u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        m9850J(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* renamed from: w */
    public C5057g m9823w(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.f19431c.get(i);
    }

    /* renamed from: x */
    public boolean m9822x() {
        return this.f19416D;
    }

    /* renamed from: y */
    public C5057g m9821y() {
        C5057g m9829q = m9829q();
        m9829q.f19489h = this;
        m9829q.f19490i = m9828r(m9829q);
        if (m9829q.f19491j != -1) {
            m9829q.f19490i.setId(m9829q.f19491j);
        }
        return m9829q;
    }

    /* renamed from: z */
    void m9820z() {
        int currentItem;
        m9858B();
        AbstractC0842a abstractC0842a = this.f19425O;
        if (abstractC0842a != null) {
            int mo4974e = abstractC0842a.mo4974e();
            for (int i = 0; i < mo4974e; i++) {
                m9840f(m9821y().m9769r(this.f19425O.mo5493g(i)), false);
            }
            ViewPager viewPager = this.f19424N;
            if (viewPager == null || mo4974e <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            m9855E(m9823w(currentItem));
        }
    }
}
