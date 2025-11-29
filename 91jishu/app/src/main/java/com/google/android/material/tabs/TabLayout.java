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
import androidx.viewpager.widget.AbstractC0834a;
import androidx.viewpager.widget.ViewPager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import com.google.android.material.theme.p325a.C5035a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p007a.C0872j;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p037k.AbstractC1078e;
import p006b.p028g.p037k.C1079f;
import p006b.p028g.p037k.C1080g;
import p006b.p028g.p038l.C1135h;
import p006b.p028g.p038l.C1146s;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p169n.C2571a;
import p063c.p118i.p119a.p166b.p169n.C2575b;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p178w.C2596b;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2610i;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@ViewPager.AbstractC0823e
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: a */
    private static final int f19238a = C2558k.f11167o;

    /* renamed from: b */
    private static final AbstractC1078e<C4984g> f19239b = new C1080g(16);

    /* renamed from: A */
    int f19240A;

    /* renamed from: B */
    int f19241B;

    /* renamed from: C */
    boolean f19242C;

    /* renamed from: D */
    boolean f19243D;

    /* renamed from: G */
    int f19244G;

    /* renamed from: H */
    boolean f19245H;

    /* renamed from: I */
    private C4988b f19246I;

    /* renamed from: J */
    private AbstractC4978c f19247J;

    /* renamed from: K */
    private final ArrayList<AbstractC4978c> f19248K;

    /* renamed from: L */
    private AbstractC4978c f19249L;

    /* renamed from: M */
    private ValueAnimator f19250M;

    /* renamed from: N */
    ViewPager f19251N;

    /* renamed from: O */
    private AbstractC0834a f19252O;

    /* renamed from: P */
    private DataSetObserver f19253P;

    /* renamed from: Q */
    private C4985h f19254Q;

    /* renamed from: R */
    private C4977b f19255R;

    /* renamed from: S */
    private boolean f19256S;

    /* renamed from: T */
    private final AbstractC1078e<TabView> f19257T;

    /* renamed from: c */
    private final ArrayList<C4984g> f19258c;

    /* renamed from: d */
    private C4984g f19259d;

    /* renamed from: e */
    final C4981f f19260e;

    /* renamed from: f */
    int f19261f;

    /* renamed from: g */
    int f19262g;

    /* renamed from: h */
    int f19263h;

    /* renamed from: i */
    int f19264i;

    /* renamed from: j */
    int f19265j;

    /* renamed from: k */
    ColorStateList f19266k;

    /* renamed from: l */
    ColorStateList f19267l;

    /* renamed from: m */
    ColorStateList f19268m;

    /* renamed from: n */
    Drawable f19269n;

    /* renamed from: o */
    private int f19270o;

    /* renamed from: p */
    PorterDuff.Mode f19271p;

    /* renamed from: q */
    float f19272q;

    /* renamed from: r */
    float f19273r;

    /* renamed from: s */
    final int f19274s;

    /* renamed from: t */
    int f19275t;

    /* renamed from: u */
    private final int f19276u;

    /* renamed from: v */
    private final int f19277v;

    /* renamed from: w */
    private final int f19278w;

    /* renamed from: x */
    private int f19279x;

    /* renamed from: y */
    int f19280y;

    /* renamed from: z */
    int f19281z;

    /* loaded from: classes.dex */
    public final class TabView extends LinearLayout {

        /* renamed from: a */
        private C4984g f19282a;

        /* renamed from: b */
        private TextView f19283b;

        /* renamed from: c */
        private ImageView f19284c;

        /* renamed from: d */
        private View f19285d;

        /* renamed from: e */
        private C2571a f19286e;

        /* renamed from: f */
        private View f19287f;

        /* renamed from: g */
        private TextView f19288g;

        /* renamed from: h */
        private ImageView f19289h;

        /* renamed from: i */
        private Drawable f19290i;

        /* renamed from: j */
        private int f19291j = 2;

        /* renamed from: com.google.android.material.tabs.TabLayout$TabView$a */
        /* loaded from: classes.dex */
        public class View$OnLayoutChangeListenerC4975a implements View.OnLayoutChangeListener {

            /* renamed from: a */
            final /* synthetic */ View f19293a;

            View$OnLayoutChangeListenerC4975a(View view) {
                TabView.this = r1;
                this.f19293a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (this.f19293a.getVisibility() == 0) {
                    TabView.this.m8891s(this.f19293a);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TabView(Context context) {
            super(context);
            TabLayout.this = r4;
            m8889u(context);
            C1150w.m21596C0(this, r4.f19261f, r4.f19262g, r4.f19263h, r4.f19264i);
            setGravity(17);
            setOrientation(!r4.f19242C ? 1 : 0);
            setClickable(true);
            C1150w.m21590F0(this, C1146s.m21603b(getContext(), 1002));
        }

        /* renamed from: f */
        private void m8904f(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC4975a(view));
        }

        /* renamed from: g */
        private float m8903g(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }

        private C2571a getBadge() {
            return this.f19286e;
        }

        private C2571a getOrCreateBadge() {
            if (this.f19286e == null) {
                this.f19286e = C2571a.m16732c(getContext());
            }
            m8892r();
            C2571a c2571a = this.f19286e;
            if (c2571a != null) {
                return c2571a;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        /* renamed from: h */
        private void m8902h(boolean z) {
            setClipChildren(z);
            setClipToPadding(z);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z);
                viewGroup.setClipToPadding(z);
            }
        }

        /* renamed from: i */
        private FrameLayout m8901i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* renamed from: j */
        public void m8900j(Canvas canvas) {
            Drawable drawable = this.f19290i;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f19290i.draw(canvas);
            }
        }

        /* renamed from: k */
        private FrameLayout m8899k(View view) {
            if ((view == this.f19284c || view == this.f19283b) && C2575b.f11786a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* renamed from: l */
        public boolean m8898l() {
            return this.f19286e != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: m */
        private void m8897m() {
            FrameLayout frameLayout;
            if (C2575b.f11786a) {
                frameLayout = m8901i();
                addView(frameLayout, 0);
            } else {
                frameLayout = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(C2555h.f11088e, (ViewGroup) frameLayout, false);
            this.f19284c = imageView;
            frameLayout.addView(imageView, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: n */
        private void m8896n() {
            FrameLayout frameLayout;
            if (C2575b.f11786a) {
                frameLayout = m8901i();
                addView(frameLayout);
            } else {
                frameLayout = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(C2555h.f11089f, (ViewGroup) frameLayout, false);
            this.f19283b = textView;
            frameLayout.addView(textView);
        }

        /* renamed from: p */
        private void m8894p(View view) {
            if (m8898l() && view != null) {
                m8902h(false);
                C2575b.m16685a(this.f19286e, view, m8899k(view));
                this.f19285d = view;
            }
        }

        /* renamed from: q */
        private void m8893q() {
            if (!m8898l()) {
                return;
            }
            m8902h(true);
            View view = this.f19285d;
            if (view == null) {
                return;
            }
            C2575b.m16682d(this.f19286e, view);
            this.f19285d = null;
        }

        /* renamed from: r */
        private void m8892r() {
            C4984g c4984g;
            View view;
            View view2;
            C4984g c4984g2;
            if (!m8898l()) {
                return;
            }
            if (this.f19287f == null) {
                if (this.f19284c != null && (c4984g2 = this.f19282a) != null && c4984g2.m8871f() != null) {
                    View view3 = this.f19285d;
                    view = this.f19284c;
                    if (view3 != view) {
                        m8893q();
                        view2 = this.f19284c;
                        m8894p(view2);
                        return;
                    }
                    m8891s(view);
                    return;
                } else if (this.f19283b != null && (c4984g = this.f19282a) != null && c4984g.m8869h() == 1) {
                    View view4 = this.f19285d;
                    view = this.f19283b;
                    if (view4 != view) {
                        m8893q();
                        view2 = this.f19283b;
                        m8894p(view2);
                        return;
                    }
                    m8891s(view);
                    return;
                }
            }
            m8893q();
        }

        /* renamed from: s */
        public void m8891s(View view) {
            if (!m8898l() || view != this.f19285d) {
                return;
            }
            C2575b.m16681e(this.f19286e, view, m8899k(view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [android.graphics.drawable.RippleDrawable] */
        /* JADX WARN: Type inference failed for: r2v3, types: [android.graphics.drawable.LayerDrawable] */
        /* renamed from: u */
        public void m8889u(Context context) {
            int i = TabLayout.this.f19274s;
            GradientDrawable gradientDrawable = null;
            if (i != 0) {
                Drawable m22740d = C0873a.m22740d(context, i);
                this.f19290i = m22740d;
                if (m22740d != null && m22740d.isStateful()) {
                    this.f19290i.setState(getDrawableState());
                }
            } else {
                this.f19290i = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            if (TabLayout.this.f19268m != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList m16621a = C2596b.m16621a(TabLayout.this.f19268m);
                if (Build.VERSION.SDK_INT >= 21) {
                    boolean z = TabLayout.this.f19245H;
                    if (z) {
                        gradientDrawable2 = null;
                    }
                    if (!z) {
                        gradientDrawable = gradientDrawable3;
                    }
                    gradientDrawable2 = new RippleDrawable(m16621a, gradientDrawable2, gradientDrawable);
                } else {
                    Drawable m24537r = C0485a.m24537r(gradientDrawable3);
                    C0485a.m24540o(m24537r, m16621a);
                    gradientDrawable2 = new LayerDrawable(new Drawable[]{gradientDrawable2, m24537r});
                }
            }
            C1150w.m21521r0(this, gradientDrawable2);
            TabLayout.this.invalidate();
        }

        /* renamed from: w */
        private void m8887w(TextView textView, ImageView imageView) {
            C4984g c4984g = this.f19282a;
            CharSequence charSequence = null;
            Drawable mutate = (c4984g == null || c4984g.m8871f() == null) ? null : C0485a.m24537r(this.f19282a.m8871f()).mutate();
            C4984g c4984g2 = this.f19282a;
            CharSequence m8868i = c4984g2 != null ? c4984g2.m8868i() : null;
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
            boolean z = !TextUtils.isEmpty(m8868i);
            if (textView != null) {
                if (z) {
                    textView.setText(m8868i);
                    if (this.f19282a.f19315g == 1) {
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
                int m9292c = (!z || imageView.getVisibility() != 0) ? 0 : (int) C4889s.m9292c(getContext(), 8);
                if (TabLayout.this.f19242C) {
                    if (m9292c != C1135h.m21652a(marginLayoutParams)) {
                        C1135h.m21650c(marginLayoutParams, m9292c);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (m9292c != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = m9292c;
                    C1135h.m21650c(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            C4984g c4984g3 = this.f19282a;
            if (c4984g3 != null) {
                charSequence = c4984g3.f19312d;
            }
            if (!z) {
                m8868i = charSequence;
            }
            C0248i0.m25674a(this, m8868i);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f19290i;
            boolean z = false;
            if (drawable != null && drawable.isStateful()) {
                z = false | this.f19290i.setState(drawableState);
            }
            if (z) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public int getContentHeight() {
            View[] viewArr = {this.f19283b, this.f19284c, this.f19287f};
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
            View[] viewArr = {this.f19283b, this.f19284c, this.f19287f};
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

        public C4984g getTab() {
            return this.f19282a;
        }

        /* renamed from: o */
        void m8895o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            C2571a c2571a = this.f19286e;
            if (c2571a != null && c2571a.isVisible()) {
                CharSequence contentDescription = getContentDescription();
                accessibilityNodeInfo.setContentDescription(((Object) contentDescription) + ", " + ((Object) this.f19286e.m16727h()));
            }
            C1116c m21739H0 = C1116c.m21739H0(accessibilityNodeInfo);
            m21739H0.m21709f0(C1116c.C1119c.m21662a(0, 1, this.f19282a.m8870g(), 1, false, isSelected()));
            if (isSelected()) {
                m21739H0.m21713d0(false);
                m21739H0.m21727T(C1116c.C1117a.f5737e);
            }
            m21739H0.m21675w0(getResources().getString(C2557j.f11122h));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f19275t, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.f19283b != null) {
                float f = TabLayout.this.f19272q;
                int i3 = this.f19291j;
                ImageView imageView = this.f19284c;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f19283b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = TabLayout.this.f19273r;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.f19283b.getTextSize();
                int lineCount = this.f19283b.getLineCount();
                int m24435d = C0507i.m24435d(this.f19283b);
                int i4 = (f > textSize ? 1 : (f == textSize ? 0 : -1));
                if (i4 == 0 && (m24435d < 0 || i3 == m24435d)) {
                    return;
                }
                if (TabLayout.this.f19241B == 1 && i4 > 0 && lineCount == 1 && ((layout = this.f19283b.getLayout()) == null || m8903g(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                    z = false;
                }
                if (!z) {
                    return;
                }
                this.f19283b.setTextSize(0, f);
                this.f19283b.setMaxLines(i3);
                super.onMeasure(i, i2);
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f19282a != null) {
                if (!performClick) {
                    playSoundEffect(0);
                }
                this.f19282a.m8865l();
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
            TextView textView = this.f19283b;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.f19284c;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f19287f;
            if (view != null) {
                view.setSelected(z);
            }
        }

        void setTab(C4984g c4984g) {
            if (c4984g != this.f19282a) {
                this.f19282a = c4984g;
                m8890t();
            }
        }

        /* renamed from: t */
        final void m8890t() {
            C4984g c4984g = this.f19282a;
            Drawable drawable = null;
            View m8872e = c4984g != null ? c4984g.m8872e() : null;
            if (m8872e != null) {
                ViewParent parent = m8872e.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(m8872e);
                    }
                    addView(m8872e);
                }
                this.f19287f = m8872e;
                TextView textView = this.f19283b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f19284c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f19284c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) m8872e.findViewById(16908308);
                this.f19288g = textView2;
                if (textView2 != null) {
                    this.f19291j = C0507i.m24435d(textView2);
                }
                this.f19289h = (ImageView) m8872e.findViewById(16908294);
            } else {
                View view = this.f19287f;
                if (view != null) {
                    removeView(view);
                    this.f19287f = null;
                }
                this.f19288g = null;
                this.f19289h = null;
            }
            if (this.f19287f == null) {
                if (this.f19284c == null) {
                    m8897m();
                }
                if (c4984g != null && c4984g.m8871f() != null) {
                    drawable = C0485a.m24537r(c4984g.m8871f()).mutate();
                }
                if (drawable != null) {
                    C0485a.m24540o(drawable, TabLayout.this.f19267l);
                    PorterDuff.Mode mode = TabLayout.this.f19271p;
                    if (mode != null) {
                        C0485a.m24539p(drawable, mode);
                    }
                }
                if (this.f19283b == null) {
                    m8896n();
                    this.f19291j = C0507i.m24435d(this.f19283b);
                }
                C0507i.m24422q(this.f19283b, TabLayout.this.f19265j);
                ColorStateList colorStateList = TabLayout.this.f19266k;
                if (colorStateList != null) {
                    this.f19283b.setTextColor(colorStateList);
                }
                m8887w(this.f19283b, this.f19284c);
                m8892r();
                m8904f(this.f19284c);
                m8904f(this.f19283b);
            } else {
                TextView textView3 = this.f19288g;
                if (textView3 != null || this.f19289h != null) {
                    m8887w(textView3, this.f19289h);
                }
            }
            if (c4984g != null && !TextUtils.isEmpty(c4984g.f19312d)) {
                setContentDescription(c4984g.f19312d);
            }
            setSelected(c4984g != null && c4984g.m8867j());
        }

        /* renamed from: v */
        final void m8888v() {
            ImageView imageView;
            setOrientation(!TabLayout.this.f19242C ? 1 : 0);
            TextView textView = this.f19288g;
            if (textView == null && this.f19289h == null) {
                textView = this.f19283b;
                imageView = this.f19284c;
            } else {
                imageView = this.f19289h;
            }
            m8887w(textView, imageView);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$a */
    /* loaded from: classes.dex */
    public class C4976a implements ValueAnimator.AnimatorUpdateListener {
        C4976a() {
            TabLayout.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$b */
    /* loaded from: classes.dex */
    public class C4977b implements ViewPager.AbstractC0827i {

        /* renamed from: a */
        private boolean f19296a;

        C4977b() {
            TabLayout.this = r1;
        }

        /* renamed from: a */
        void m8886a(boolean z) {
            this.f19296a = z;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0827i
        /* renamed from: b */
        public void mo8885b(ViewPager viewPager, AbstractC0834a abstractC0834a, AbstractC0834a abstractC0834a2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f19251N == viewPager) {
                tabLayout.m8943G(abstractC0834a2, this.f19296a);
            }
        }
    }

    @Deprecated
    /* renamed from: com.google.android.material.tabs.TabLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC4978c<T extends C4984g> {
        /* renamed from: a */
        void mo8856a(T t);

        /* renamed from: b */
        void mo8855b(T t);

        /* renamed from: c */
        void mo8854c(T t);
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC4979d extends AbstractC4978c<C4984g> {
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$e */
    /* loaded from: classes.dex */
    public class C4980e extends DataSetObserver {
        C4980e() {
            TabLayout.this = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m8910z();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m8910z();
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$f */
    /* loaded from: classes.dex */
    public class C4981f extends LinearLayout {

        /* renamed from: a */
        ValueAnimator f19299a;

        /* renamed from: c */
        float f19301c;

        /* renamed from: b */
        int f19300b = -1;

        /* renamed from: d */
        private int f19302d = -1;

        /* renamed from: com.google.android.material.tabs.TabLayout$f$a */
        /* loaded from: classes.dex */
        public class C4982a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            final /* synthetic */ View f19304a;

            /* renamed from: b */
            final /* synthetic */ View f19305b;

            C4982a(View view, View view2) {
                C4981f.this = r1;
                this.f19304a = view;
                this.f19305b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4981f.this.m8878g(this.f19304a, this.f19305b, valueAnimator.getAnimatedFraction());
            }
        }

        /* renamed from: com.google.android.material.tabs.TabLayout$f$b */
        /* loaded from: classes.dex */
        public class C4983b extends AnimatorListenerAdapter {

            /* renamed from: a */
            final /* synthetic */ int f19307a;

            C4983b(int i) {
                C4981f.this = r1;
                this.f19307a = i;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C4981f.this.f19300b = this.f19307a;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                C4981f.this.f19300b = this.f19307a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4981f(Context context) {
            super(context);
            TabLayout.this = r1;
            setWillNotDraw(false);
        }

        /* renamed from: d */
        private void m8881d() {
            View childAt = getChildAt(this.f19300b);
            C4988b c4988b = TabLayout.this.f19246I;
            TabLayout tabLayout = TabLayout.this;
            c4988b.m8848d(tabLayout, childAt, tabLayout.f19269n);
        }

        /* renamed from: g */
        public void m8878g(View view, View view2, float f) {
            if (view != null && view.getWidth() > 0) {
                C4988b c4988b = TabLayout.this.f19246I;
                TabLayout tabLayout = TabLayout.this;
                c4988b.mo8849c(tabLayout, view, view2, f, tabLayout.f19269n);
            } else {
                Drawable drawable = TabLayout.this.f19269n;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f19269n.getBounds().bottom);
            }
            C1150w.m21549d0(this);
        }

        /* renamed from: h */
        private void m8877h(boolean z, int i, int i2) {
            View childAt = getChildAt(this.f19300b);
            View childAt2 = getChildAt(i);
            if (childAt2 == null) {
                m8881d();
                return;
            }
            C4982a c4982a = new C4982a(childAt, childAt2);
            if (!z) {
                this.f19299a.removeAllUpdateListeners();
                this.f19299a.addUpdateListener(c4982a);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f19299a = valueAnimator;
            valueAnimator.setInterpolator(C2560a.f11731b);
            valueAnimator.setDuration(i2);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(c4982a);
            valueAnimator.addListener(new C4983b(i));
            valueAnimator.start();
        }

        /* renamed from: b */
        void m8883b(int i, int i2) {
            ValueAnimator valueAnimator = this.f19299a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f19299a.cancel();
            }
            m8877h(true, i, i2);
        }

        /* renamed from: c */
        boolean m8882c() {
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
            int height = TabLayout.this.f19269n.getBounds().height();
            if (height < 0) {
                height = TabLayout.this.f19269n.getIntrinsicHeight();
            }
            int i = TabLayout.this.f19240A;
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
                if (TabLayout.this.f19269n.getBounds().width() > 0) {
                    Rect bounds = TabLayout.this.f19269n.getBounds();
                    TabLayout.this.f19269n.setBounds(bounds.left, i2, bounds.right, height);
                    TabLayout tabLayout = TabLayout.this;
                    Drawable drawable = tabLayout.f19269n;
                    if (tabLayout.f19270o != 0) {
                        drawable = C0485a.m24537r(drawable);
                        if (Build.VERSION.SDK_INT == 21) {
                            drawable.setColorFilter(TabLayout.this.f19270o, PorterDuff.Mode.SRC_IN);
                        } else {
                            C0485a.m24541n(drawable, TabLayout.this.f19270o);
                        }
                    }
                    drawable.draw(canvas);
                }
                super.draw(canvas);
            }
            i2 = getHeight() - height;
            height = getHeight();
            if (TabLayout.this.f19269n.getBounds().width() > 0) {
            }
            super.draw(canvas);
        }

        /* renamed from: e */
        void m8880e(int i, float f) {
            ValueAnimator valueAnimator = this.f19299a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f19299a.cancel();
            }
            this.f19300b = i;
            this.f19301c = f;
            m8878g(getChildAt(i), getChildAt(this.f19300b + 1), this.f19301c);
        }

        /* renamed from: f */
        void m8879f(int i) {
            Rect bounds = TabLayout.this.f19269n.getBounds();
            TabLayout.this.f19269n.setBounds(bounds.left, 0, bounds.right, i);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.f19299a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m8881d();
            } else {
                m8877h(false, this.f19300b, -1);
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
            if (tabLayout.f19280y != 1 && tabLayout.f19241B != 2) {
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
            if (i3 * childCount <= getMeasuredWidth() - (((int) C4889s.m9292c(getContext(), 16)) * 2)) {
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
                tabLayout2.f19280y = 0;
                tabLayout2.m8936N(false);
            }
            if (!z) {
                return;
            }
            super.onMeasure(i, i2);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT >= 23 || this.f19302d == i) {
                return;
            }
            requestLayout();
            this.f19302d = i;
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$g */
    /* loaded from: classes.dex */
    public static class C4984g {

        /* renamed from: a */
        private Object f19309a;

        /* renamed from: b */
        private Drawable f19310b;

        /* renamed from: c */
        private CharSequence f19311c;

        /* renamed from: d */
        private CharSequence f19312d;

        /* renamed from: f */
        private View f19314f;

        /* renamed from: h */
        public TabLayout f19316h;

        /* renamed from: i */
        public TabView f19317i;

        /* renamed from: e */
        private int f19313e = -1;

        /* renamed from: g */
        private int f19315g = 1;

        /* renamed from: j */
        private int f19318j = -1;

        /* renamed from: e */
        public View m8872e() {
            return this.f19314f;
        }

        /* renamed from: f */
        public Drawable m8871f() {
            return this.f19310b;
        }

        /* renamed from: g */
        public int m8870g() {
            return this.f19313e;
        }

        /* renamed from: h */
        public int m8869h() {
            return this.f19315g;
        }

        /* renamed from: i */
        public CharSequence m8868i() {
            return this.f19311c;
        }

        /* renamed from: j */
        public boolean m8867j() {
            TabLayout tabLayout = this.f19316h;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.f19313e;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: k */
        void m8866k() {
            this.f19316h = null;
            this.f19317i = null;
            this.f19309a = null;
            this.f19310b = null;
            this.f19318j = -1;
            this.f19311c = null;
            this.f19312d = null;
            this.f19313e = -1;
            this.f19314f = null;
        }

        /* renamed from: l */
        public void m8865l() {
            TabLayout tabLayout = this.f19316h;
            if (tabLayout != null) {
                tabLayout.m8945E(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: m */
        public C4984g m8864m(CharSequence charSequence) {
            this.f19312d = charSequence;
            m8858s();
            return this;
        }

        /* renamed from: n */
        public C4984g m8863n(int i) {
            return m8862o(LayoutInflater.from(this.f19317i.getContext()).inflate(i, (ViewGroup) this.f19317i, false));
        }

        /* renamed from: o */
        public C4984g m8862o(View view) {
            this.f19314f = view;
            m8858s();
            return this;
        }

        /* renamed from: p */
        public C4984g m8861p(Drawable drawable) {
            this.f19310b = drawable;
            TabLayout tabLayout = this.f19316h;
            if (tabLayout.f19280y == 1 || tabLayout.f19241B == 2) {
                tabLayout.m8936N(true);
            }
            m8858s();
            if (C2575b.f11786a && this.f19317i.m8898l() && this.f19317i.f19286e.isVisible()) {
                this.f19317i.invalidate();
            }
            return this;
        }

        /* renamed from: q */
        void m8860q(int i) {
            this.f19313e = i;
        }

        /* renamed from: r */
        public C4984g m8859r(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f19312d) && !TextUtils.isEmpty(charSequence)) {
                this.f19317i.setContentDescription(charSequence);
            }
            this.f19311c = charSequence;
            m8858s();
            return this;
        }

        /* renamed from: s */
        void m8858s() {
            TabView tabView = this.f19317i;
            if (tabView != null) {
                tabView.m8890t();
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$h */
    /* loaded from: classes.dex */
    public static class C4985h implements ViewPager.AbstractC0828j {

        /* renamed from: a */
        private final WeakReference<TabLayout> f19319a;

        /* renamed from: b */
        private int f19320b;

        /* renamed from: c */
        private int f19321c;

        public C4985h(TabLayout tabLayout) {
            this.f19319a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: a */
        public void mo4875a(int i, float f, int i2) {
            TabLayout tabLayout = this.f19319a.get();
            if (tabLayout != null) {
                int i3 = this.f19321c;
                boolean z = false;
                boolean z2 = i3 != 2 || this.f19320b == 1;
                if (i3 != 2 || this.f19320b != 0) {
                    z = true;
                }
                tabLayout.m8941I(i, f, z2, z);
            }
        }

        /* renamed from: b */
        void m8857b() {
            this.f19321c = 0;
            this.f19320b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: c */
        public void mo4874c(int i) {
            this.f19320b = this.f19321c;
            this.f19321c = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: d */
        public void mo4873d(int i) {
            TabLayout tabLayout = this.f19319a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
                return;
            }
            int i2 = this.f19321c;
            tabLayout.m8944F(tabLayout.m8913w(i), i2 == 0 || (i2 == 2 && this.f19320b == 0));
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$i */
    /* loaded from: classes.dex */
    public static class C4986i implements AbstractC4979d {

        /* renamed from: a */
        private final ViewPager f19322a;

        public C4986i(ViewPager viewPager) {
            this.f19322a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC4978c
        /* renamed from: a */
        public void mo8856a(C4984g c4984g) {
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC4978c
        /* renamed from: b */
        public void mo8855b(C4984g c4984g) {
            this.f19322a.setCurrentItem(c4984g.m8870g());
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC4978c
        /* renamed from: c */
        public void mo8854c(C4984g c4984g) {
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10889V);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f19238a;
        this.f19258c = new ArrayList<>();
        this.f19269n = new GradientDrawable();
        this.f19270o = 0;
        this.f19275t = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        this.f19248K = new ArrayList<>();
        this.f19257T = new C1079f(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        C4981f c4981f = new C4981f(context2);
        this.f19260e = c4981f;
        super.addView(c4981f, 0, new FrameLayout.LayoutParams(-2, -1));
        int[] iArr = C2559l.f11562k7;
        int i3 = C2559l.f11272I7;
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, iArr, i, i2, i3);
        if (getBackground() instanceof ColorDrawable) {
            C2606h c2606h = new C2606h();
            c2606h.m16585a0(ColorStateList.valueOf(((ColorDrawable) getBackground()).getColor()));
            c2606h.m16596P(context2);
            c2606h.m16586Z(C1150w.m21512w(this));
            C1150w.m21521r0(this, c2606h);
        }
        setSelectedTabIndicator(C2587c.m16643d(context2, m9304h, C2559l.f11628q7));
        setSelectedTabIndicatorColor(m9304h.getColor(C2559l.f11661t7, 0));
        c4981f.m8879f(m9304h.getDimensionPixelSize(C2559l.f11694w7, -1));
        setSelectedTabIndicatorGravity(m9304h.getInt(C2559l.f11683v7, 0));
        setTabIndicatorFullWidth(m9304h.getBoolean(C2559l.f11672u7, true));
        setTabIndicatorAnimationMode(m9304h.getInt(C2559l.f11650s7, 0));
        int dimensionPixelSize = m9304h.getDimensionPixelSize(C2559l.f11198B7, 0);
        this.f19264i = dimensionPixelSize;
        this.f19263h = dimensionPixelSize;
        this.f19262g = dimensionPixelSize;
        this.f19261f = dimensionPixelSize;
        this.f19261f = m9304h.getDimensionPixelSize(C2559l.f11231E7, dimensionPixelSize);
        this.f19262g = m9304h.getDimensionPixelSize(C2559l.f11242F7, this.f19262g);
        this.f19263h = m9304h.getDimensionPixelSize(C2559l.f11220D7, this.f19263h);
        this.f19264i = m9304h.getDimensionPixelSize(C2559l.f11209C7, this.f19264i);
        int resourceId = m9304h.getResourceId(i3, C2558k.f11156d);
        this.f19265j = resourceId;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(resourceId, C0872j.f4541Z2);
        try {
            this.f19272q = obtainStyledAttributes.getDimensionPixelSize(C0872j.f4547a3, 0);
            this.f19266k = C2587c.m16646a(context2, obtainStyledAttributes, C0872j.f4563d3);
            obtainStyledAttributes.recycle();
            int i4 = C2559l.f11282J7;
            if (m9304h.hasValue(i4)) {
                this.f19266k = C2587c.m16646a(context2, m9304h, i4);
            }
            int i5 = C2559l.f11262H7;
            if (m9304h.hasValue(i5)) {
                this.f19266k = m8921o(this.f19266k.getDefaultColor(), m9304h.getColor(i5, 0));
            }
            this.f19267l = C2587c.m16646a(context2, m9304h, C2559l.f11606o7);
            this.f19271p = C4889s.m9286i(m9304h.getInt(C2559l.f11617p7, -1), null);
            this.f19268m = C2587c.m16646a(context2, m9304h, C2559l.f11252G7);
            this.f19281z = m9304h.getInt(C2559l.f11639r7, IjkMediaCodecInfo.RANK_SECURE);
            this.f19276u = m9304h.getDimensionPixelSize(C2559l.f11727z7, -1);
            this.f19277v = m9304h.getDimensionPixelSize(C2559l.f11716y7, -1);
            this.f19274s = m9304h.getResourceId(C2559l.f11573l7, 0);
            this.f19279x = m9304h.getDimensionPixelSize(C2559l.f11584m7, 0);
            this.f19241B = m9304h.getInt(C2559l.f11187A7, 1);
            this.f19280y = m9304h.getInt(C2559l.f11595n7, 0);
            this.f19242C = m9304h.getBoolean(C2559l.f11705x7, false);
            this.f19245H = m9304h.getBoolean(C2559l.f11292K7, false);
            m9304h.recycle();
            Resources resources = getResources();
            this.f19273r = resources.getDimensionPixelSize(C2551d.f10997r);
            this.f19278w = resources.getDimensionPixelSize(C2551d.f10995q);
            m8924l();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: D */
    private void m8946D(int i) {
        TabView tabView = (TabView) this.f19260e.getChildAt(i);
        this.f19260e.removeViewAt(i);
        if (tabView != null) {
            tabView.m8895o();
            this.f19257T.mo12928a(tabView);
        }
        requestLayout();
    }

    /* renamed from: K */
    private void m8939K(ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.f19251N;
        if (viewPager2 != null) {
            C4985h c4985h = this.f19254Q;
            if (c4985h != null) {
                viewPager2.m22882J(c4985h);
            }
            C4977b c4977b = this.f19255R;
            if (c4977b != null) {
                this.f19251N.m22883I(c4977b);
            }
        }
        AbstractC4978c abstractC4978c = this.f19249L;
        if (abstractC4978c != null) {
            m8947C(abstractC4978c);
            this.f19249L = null;
        }
        if (viewPager != null) {
            this.f19251N = viewPager;
            if (this.f19254Q == null) {
                this.f19254Q = new C4985h(this);
            }
            this.f19254Q.m8857b();
            viewPager.m22871c(this.f19254Q);
            C4986i c4986i = new C4986i(viewPager);
            this.f19249L = c4986i;
            m8933c(c4986i);
            AbstractC0834a adapter = viewPager.getAdapter();
            if (adapter != null) {
                m8943G(adapter, z);
            }
            if (this.f19255R == null) {
                this.f19255R = new C4977b();
            }
            this.f19255R.m8886a(z);
            viewPager.m22872b(this.f19255R);
            m8942H(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f19251N = null;
            m8943G(null, false);
        }
        this.f19256S = z2;
    }

    /* renamed from: L */
    private void m8938L() {
        int size = this.f19258c.size();
        for (int i = 0; i < size; i++) {
            this.f19258c.get(i).m8858s();
        }
    }

    /* renamed from: M */
    private void m8937M(LinearLayout.LayoutParams layoutParams) {
        float f;
        if (this.f19241B == 1 && this.f19280y == 0) {
            layoutParams.width = 0;
            f = 1.0f;
        } else {
            layoutParams.width = -2;
            f = 0.0f;
        }
        layoutParams.weight = f;
    }

    /* renamed from: g */
    private void m8929g(TabItem tabItem) {
        C4984g m8911y = m8911y();
        CharSequence charSequence = tabItem.f19235a;
        if (charSequence != null) {
            m8911y.m8859r(charSequence);
        }
        Drawable drawable = tabItem.f19236b;
        if (drawable != null) {
            m8911y.m8861p(drawable);
        }
        int i = tabItem.f19237c;
        if (i != 0) {
            m8911y.m8863n(i);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            m8911y.m8864m(tabItem.getContentDescription());
        }
        m8932d(m8911y);
    }

    private int getDefaultHeight() {
        int size = this.f19258c.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                C4984g c4984g = this.f19258c.get(i);
                if (c4984g != null && c4984g.m8871f() != null && !TextUtils.isEmpty(c4984g.m8868i())) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return (!z || this.f19242C) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i = this.f19276u;
        if (i != -1) {
            return i;
        }
        int i2 = this.f19241B;
        if (i2 != 0 && i2 != 2) {
            return 0;
        }
        return this.f19278w;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f19260e.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* renamed from: h */
    private void m8928h(C4984g c4984g) {
        TabView tabView = c4984g.f19317i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.f19260e.addView(tabView, c4984g.m8870g(), m8920p());
    }

    /* renamed from: i */
    private void m8927i(View view) {
        if (view instanceof TabItem) {
            m8929g((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: j */
    private void m8926j(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() == null || !C1150w.m21565S(this) || this.f19260e.m8882c()) {
            m8942H(i, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int m8923m = m8923m(i, 0.0f);
        if (scrollX != m8923m) {
            m8914v();
            this.f19250M.setIntValues(scrollX, m8923m);
            this.f19250M.start();
        }
        this.f19260e.m8883b(i, this.f19281z);
    }

    /* renamed from: k */
    private void m8925k(int i) {
        C4981f c4981f;
        int i2;
        if (i != 0) {
            i2 = 1;
            if (i == 1) {
                c4981f = this.f19260e;
                c4981f.setGravity(i2);
            } else if (i != 2) {
                return;
            }
        } else {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        }
        c4981f = this.f19260e;
        i2 = 8388611;
        c4981f.setGravity(i2);
    }

    /* renamed from: l */
    private void m8924l() {
        int i = this.f19241B;
        C1150w.m21596C0(this.f19260e, (i == 0 || i == 2) ? Math.max(0, this.f19279x - this.f19261f) : 0, 0, 0, 0);
        int i2 = this.f19241B;
        if (i2 == 0) {
            m8925k(this.f19280y);
        } else if (i2 == 1 || i2 == 2) {
            if (this.f19280y == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f19260e.setGravity(1);
        }
        m8936N(true);
    }

    /* renamed from: m */
    private int m8923m(int i, float f) {
        int i2 = this.f19241B;
        int i3 = 0;
        if (i2 == 0 || i2 == 2) {
            View childAt = this.f19260e.getChildAt(i);
            int i4 = i + 1;
            View childAt2 = i4 < this.f19260e.getChildCount() ? this.f19260e.getChildAt(i4) : null;
            int width = childAt != null ? childAt.getWidth() : 0;
            if (childAt2 != null) {
                i3 = childAt2.getWidth();
            }
            int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
            int i5 = (int) ((width + i3) * 0.5f * f);
            return C1150w.m21599B(this) == 0 ? left + i5 : left - i5;
        }
        return 0;
    }

    /* renamed from: n */
    private void m8922n(C4984g c4984g, int i) {
        c4984g.m8860q(i);
        this.f19258c.add(i, c4984g);
        int size = this.f19258c.size();
        while (true) {
            i++;
            if (i < size) {
                this.f19258c.get(i).m8860q(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: o */
    private static ColorStateList m8921o(int i, int i2) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i});
    }

    /* renamed from: p */
    private LinearLayout.LayoutParams m8920p() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m8937M(layoutParams);
        return layoutParams;
    }

    /* renamed from: r */
    private TabView m8918r(C4984g c4984g) {
        AbstractC1078e<TabView> abstractC1078e = this.f19257T;
        TabView mo12927b = abstractC1078e != null ? abstractC1078e.mo12927b() : null;
        if (mo12927b == null) {
            mo12927b = new TabView(getContext());
        }
        mo12927b.setTab(c4984g);
        mo12927b.setFocusable(true);
        mo12927b.setMinimumWidth(getTabMinWidth());
        mo12927b.setContentDescription(TextUtils.isEmpty(c4984g.f19312d) ? c4984g.f19311c : c4984g.f19312d);
        return mo12927b;
    }

    /* renamed from: s */
    private void m8917s(C4984g c4984g) {
        for (int size = this.f19248K.size() - 1; size >= 0; size--) {
            this.f19248K.get(size).mo8856a(c4984g);
        }
    }

    private void setSelectedTabView(int i) {
        int childCount = this.f19260e.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = this.f19260e.getChildAt(i2);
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
    private void m8916t(C4984g c4984g) {
        for (int size = this.f19248K.size() - 1; size >= 0; size--) {
            this.f19248K.get(size).mo8855b(c4984g);
        }
    }

    /* renamed from: u */
    private void m8915u(C4984g c4984g) {
        for (int size = this.f19248K.size() - 1; size >= 0; size--) {
            this.f19248K.get(size).mo8854c(c4984g);
        }
    }

    /* renamed from: v */
    private void m8914v() {
        if (this.f19250M == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f19250M = valueAnimator;
            valueAnimator.setInterpolator(C2560a.f11731b);
            this.f19250M.setDuration(this.f19281z);
            this.f19250M.addUpdateListener(new C4976a());
        }
    }

    /* renamed from: A */
    protected boolean m8949A(C4984g c4984g) {
        return f19239b.mo12928a(c4984g);
    }

    /* renamed from: B */
    public void m8948B() {
        for (int childCount = this.f19260e.getChildCount() - 1; childCount >= 0; childCount--) {
            m8946D(childCount);
        }
        Iterator<C4984g> it = this.f19258c.iterator();
        while (it.hasNext()) {
            C4984g next = it.next();
            it.remove();
            next.m8866k();
            m8949A(next);
        }
        this.f19259d = null;
    }

    @Deprecated
    /* renamed from: C */
    public void m8947C(AbstractC4978c abstractC4978c) {
        this.f19248K.remove(abstractC4978c);
    }

    /* renamed from: E */
    public void m8945E(C4984g c4984g) {
        m8944F(c4984g, true);
    }

    /* renamed from: F */
    public void m8944F(C4984g c4984g, boolean z) {
        C4984g c4984g2 = this.f19259d;
        if (c4984g2 == c4984g) {
            if (c4984g2 == null) {
                return;
            }
            m8917s(c4984g);
            m8926j(c4984g.m8870g());
            return;
        }
        int m8870g = c4984g != null ? c4984g.m8870g() : -1;
        if (z) {
            if ((c4984g2 == null || c4984g2.m8870g() == -1) && m8870g != -1) {
                m8942H(m8870g, 0.0f, true);
            } else {
                m8926j(m8870g);
            }
            if (m8870g != -1) {
                setSelectedTabView(m8870g);
            }
        }
        this.f19259d = c4984g;
        if (c4984g2 != null) {
            m8915u(c4984g2);
        }
        if (c4984g == null) {
            return;
        }
        m8916t(c4984g);
    }

    /* renamed from: G */
    void m8943G(AbstractC0834a abstractC0834a, boolean z) {
        DataSetObserver dataSetObserver;
        AbstractC0834a abstractC0834a2 = this.f19252O;
        if (abstractC0834a2 != null && (dataSetObserver = this.f19253P) != null) {
            abstractC0834a2.m22827u(dataSetObserver);
        }
        this.f19252O = abstractC0834a;
        if (z && abstractC0834a != null) {
            if (this.f19253P == null) {
                this.f19253P = new C4980e();
            }
            abstractC0834a.m22835m(this.f19253P);
        }
        m8910z();
    }

    /* renamed from: H */
    public void m8942H(int i, float f, boolean z) {
        m8941I(i, f, z, true);
    }

    /* renamed from: I */
    public void m8941I(int i, float f, boolean z, boolean z2) {
        int round = Math.round(i + f);
        if (round < 0 || round >= this.f19260e.getChildCount()) {
            return;
        }
        if (z2) {
            this.f19260e.m8880e(i, f);
        }
        ValueAnimator valueAnimator = this.f19250M;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f19250M.cancel();
        }
        scrollTo(m8923m(i, f), 0);
        if (!z) {
            return;
        }
        setSelectedTabView(round);
    }

    /* renamed from: J */
    public void m8940J(ViewPager viewPager, boolean z) {
        m8939K(viewPager, z, false);
    }

    /* renamed from: N */
    void m8936N(boolean z) {
        for (int i = 0; i < this.f19260e.getChildCount(); i++) {
            View childAt = this.f19260e.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            m8937M((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m8927i(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        m8927i(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m8927i(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m8927i(view);
    }

    @Deprecated
    /* renamed from: c */
    public void m8933c(AbstractC4978c abstractC4978c) {
        if (!this.f19248K.contains(abstractC4978c)) {
            this.f19248K.add(abstractC4978c);
        }
    }

    /* renamed from: d */
    public void m8932d(C4984g c4984g) {
        m8930f(c4984g, this.f19258c.isEmpty());
    }

    /* renamed from: e */
    public void m8931e(C4984g c4984g, int i, boolean z) {
        if (c4984g.f19316h == this) {
            m8922n(c4984g, i);
            m8928h(c4984g);
            if (!z) {
                return;
            }
            c4984g.m8865l();
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    /* renamed from: f */
    public void m8930f(C4984g c4984g, boolean z) {
        m8931e(c4984g, this.f19258c.size(), z);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        C4984g c4984g = this.f19259d;
        if (c4984g != null) {
            return c4984g.m8870g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f19258c.size();
    }

    public int getTabGravity() {
        return this.f19280y;
    }

    public ColorStateList getTabIconTint() {
        return this.f19267l;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f19244G;
    }

    public int getTabIndicatorGravity() {
        return this.f19240A;
    }

    int getTabMaxWidth() {
        return this.f19275t;
    }

    public int getTabMode() {
        return this.f19241B;
    }

    public ColorStateList getTabRippleColor() {
        return this.f19268m;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f19269n;
    }

    public ColorStateList getTabTextColors() {
        return this.f19266k;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2610i.m16540e(this);
        if (this.f19251N == null) {
            ViewParent parent = getParent();
            if (!(parent instanceof ViewPager)) {
                return;
            }
            m8939K((ViewPager) parent, true, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f19256S) {
            setupWithViewPager(null);
            this.f19256S = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i = 0; i < this.f19260e.getChildCount(); i++) {
            View childAt = this.f19260e.getChildAt(i);
            if (childAt instanceof TabView) {
                ((TabView) childAt).m8900j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1116c.m21739H0(accessibilityNodeInfo).m21711e0(C1116c.C1118b.m21663b(1, getTabCount(), false, 1));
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
        int round = Math.round(C4889s.m9292c(getContext(), getDefaultHeight()));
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
            int i3 = this.f19277v;
            if (i3 <= 0) {
                i3 = (int) (size - C4889s.m9292c(getContext(), 56));
            }
            this.f19275t = i3;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i4 = this.f19241B;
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
    protected C4984g m8919q() {
        C4984g mo12927b = f19239b.mo12927b();
        return mo12927b == null ? new C4984g() : mo12927b;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C2610i.m16541d(this, f);
    }

    public void setInlineLabel(boolean z) {
        if (this.f19242C != z) {
            this.f19242C = z;
            for (int i = 0; i < this.f19260e.getChildCount(); i++) {
                View childAt = this.f19260e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m8888v();
                }
            }
            m8924l();
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(AbstractC4978c abstractC4978c) {
        AbstractC4978c abstractC4978c2 = this.f19247J;
        if (abstractC4978c2 != null) {
            m8947C(abstractC4978c2);
        }
        this.f19247J = abstractC4978c;
        if (abstractC4978c != null) {
            m8933c(abstractC4978c);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(AbstractC4979d abstractC4979d) {
        setOnTabSelectedListener((AbstractC4978c) abstractC4979d);
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m8914v();
        this.f19250M.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(int i) {
        setSelectedTabIndicator(i != 0 ? C0873a.m22740d(getContext(), i) : null);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f19269n != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f19269n = drawable;
        }
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.f19270o = i;
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.f19240A != i) {
            this.f19240A = i;
            C1150w.m21549d0(this.f19260e);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.f19260e.m8879f(i);
    }

    public void setTabGravity(int i) {
        if (this.f19280y != i) {
            this.f19280y = i;
            m8924l();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f19267l != colorStateList) {
            this.f19267l = colorStateList;
            m8938L();
        }
    }

    public void setTabIconTintResource(int i) {
        setTabIconTint(C0873a.m22741c(getContext(), i));
    }

    public void setTabIndicatorAnimationMode(int i) {
        C4988b c4988b;
        this.f19244G = i;
        if (i == 0) {
            c4988b = new C4988b();
        } else if (i != 1) {
            throw new IllegalArgumentException(i + " is not a valid TabIndicatorAnimationMode");
        } else {
            c4988b = new C4987a();
        }
        this.f19246I = c4988b;
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.f19243D = z;
        C1150w.m21549d0(this.f19260e);
    }

    public void setTabMode(int i) {
        if (i != this.f19241B) {
            this.f19241B = i;
            m8924l();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f19268m != colorStateList) {
            this.f19268m = colorStateList;
            for (int i = 0; i < this.f19260e.getChildCount(); i++) {
                View childAt = this.f19260e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m8889u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i) {
        setTabRippleColor(C0873a.m22741c(getContext(), i));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f19266k != colorStateList) {
            this.f19266k = colorStateList;
            m8938L();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(AbstractC0834a abstractC0834a) {
        m8943G(abstractC0834a, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.f19245H != z) {
            this.f19245H = z;
            for (int i = 0; i < this.f19260e.getChildCount(); i++) {
                View childAt = this.f19260e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m8889u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        m8940J(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* renamed from: w */
    public C4984g m8913w(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.f19258c.get(i);
    }

    /* renamed from: x */
    public boolean m8912x() {
        return this.f19243D;
    }

    /* renamed from: y */
    public C4984g m8911y() {
        C4984g m8919q = m8919q();
        m8919q.f19316h = this;
        m8919q.f19317i = m8918r(m8919q);
        if (m8919q.f19318j != -1) {
            m8919q.f19317i.setId(m8919q.f19318j);
        }
        return m8919q;
    }

    /* renamed from: z */
    void m8910z() {
        int currentItem;
        m8948B();
        AbstractC0834a abstractC0834a = this.f19252O;
        if (abstractC0834a != null) {
            int mo4847e = abstractC0834a.mo4847e();
            for (int i = 0; i < mo4847e; i++) {
                m8930f(m8911y().m8859r(this.f19252O.mo5362g(i)), false);
            }
            ViewPager viewPager = this.f19251N;
            if (viewPager == null || mo4847e <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            m8945E(m8913w(currentItem));
        }
    }
}
