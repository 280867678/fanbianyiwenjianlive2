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
import androidx.appcompat.widget.C0237i0;
import androidx.core.graphics.drawable.C0474a;
import androidx.core.widget.C0496i;
import androidx.viewpager.widget.AbstractC0817a;
import androidx.viewpager.widget.ViewPager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import com.google.android.material.theme.p326a.C5011a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p007a.C0854j;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p037k.AbstractC1060e;
import p006b.p028g.p037k.C1061f;
import p006b.p028g.p037k.C1062g;
import p006b.p028g.p038l.C1117h;
import p006b.p028g.p038l.C1128s;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p169n.C2553a;
import p063c.p118i.p119a.p166b.p169n.C2557b;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p178w.C2578b;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2592i;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@ViewPager.AbstractC0806e
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: a */
    private static final int f19225a = C2540k.f11161o;

    /* renamed from: b */
    private static final AbstractC1060e<C4960g> f19226b = new C1062g(16);

    /* renamed from: A */
    int f19227A;

    /* renamed from: B */
    int f19228B;

    /* renamed from: C */
    boolean f19229C;

    /* renamed from: D */
    boolean f19230D;

    /* renamed from: G */
    int f19231G;

    /* renamed from: H */
    boolean f19232H;

    /* renamed from: I */
    private C4964b f19233I;

    /* renamed from: J */
    private AbstractC4954c f19234J;

    /* renamed from: K */
    private final ArrayList<AbstractC4954c> f19235K;

    /* renamed from: L */
    private AbstractC4954c f19236L;

    /* renamed from: M */
    private ValueAnimator f19237M;

    /* renamed from: N */
    ViewPager f19238N;

    /* renamed from: O */
    private AbstractC0817a f19239O;

    /* renamed from: P */
    private DataSetObserver f19240P;

    /* renamed from: Q */
    private C4961h f19241Q;

    /* renamed from: R */
    private C4953b f19242R;

    /* renamed from: S */
    private boolean f19243S;

    /* renamed from: T */
    private final AbstractC1060e<TabView> f19244T;

    /* renamed from: c */
    private final ArrayList<C4960g> f19245c;

    /* renamed from: d */
    private C4960g f19246d;

    /* renamed from: e */
    final C4957f f19247e;

    /* renamed from: f */
    int f19248f;

    /* renamed from: g */
    int f19249g;

    /* renamed from: h */
    int f19250h;

    /* renamed from: i */
    int f19251i;

    /* renamed from: j */
    int f19252j;

    /* renamed from: k */
    ColorStateList f19253k;

    /* renamed from: l */
    ColorStateList f19254l;

    /* renamed from: m */
    ColorStateList f19255m;

    /* renamed from: n */
    Drawable f19256n;

    /* renamed from: o */
    private int f19257o;

    /* renamed from: p */
    PorterDuff.Mode f19258p;

    /* renamed from: q */
    float f19259q;

    /* renamed from: r */
    float f19260r;

    /* renamed from: s */
    final int f19261s;

    /* renamed from: t */
    int f19262t;

    /* renamed from: u */
    private final int f19263u;

    /* renamed from: v */
    private final int f19264v;

    /* renamed from: w */
    private final int f19265w;

    /* renamed from: x */
    private int f19266x;

    /* renamed from: y */
    int f19267y;

    /* renamed from: z */
    int f19268z;

    /* loaded from: classes.dex */
    public final class TabView extends LinearLayout {

        /* renamed from: a */
        private C4960g f19269a;

        /* renamed from: b */
        private TextView f19270b;

        /* renamed from: c */
        private ImageView f19271c;

        /* renamed from: d */
        private View f19272d;

        /* renamed from: e */
        private C2553a f19273e;

        /* renamed from: f */
        private View f19274f;

        /* renamed from: g */
        private TextView f19275g;

        /* renamed from: h */
        private ImageView f19276h;

        /* renamed from: i */
        private Drawable f19277i;

        /* renamed from: j */
        private int f19278j = 2;

        /* renamed from: com.google.android.material.tabs.TabLayout$TabView$a */
        /* loaded from: classes.dex */
        public class View$OnLayoutChangeListenerC4951a implements View.OnLayoutChangeListener {

            /* renamed from: a */
            final /* synthetic */ View f19280a;

            View$OnLayoutChangeListenerC4951a(View view) {
                TabView.this = r1;
                this.f19280a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (this.f19280a.getVisibility() == 0) {
                    TabView.this.m22188s(this.f19280a);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TabView(Context context) {
            super(context);
            TabLayout.this = r4;
            m22189u(context);
            C1132w.m6252C0(this, r4.f19248f, r4.f19249g, r4.f19250h, r4.f19251i);
            setGravity(17);
            setOrientation(!r4.f19229C ? 1 : 0);
            setClickable(true);
            C1132w.m6258F0(this, C1128s.m6244b(getContext(), 1002));
        }

        /* renamed from: f */
        private void m22176f(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC4951a(view));
        }

        /* renamed from: g */
        private float m22177g(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }

        private C2553a getBadge() {
            return this.f19273e;
        }

        private C2553a getOrCreateBadge() {
            if (this.f19273e == null) {
                this.f19273e = C2553a.m12682c(getContext());
            }
            m22187r();
            C2553a c2553a = this.f19273e;
            if (c2553a != null) {
                return c2553a;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        /* renamed from: h */
        private void m22178h(boolean z) {
            setClipChildren(z);
            setClipToPadding(z);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z);
                viewGroup.setClipToPadding(z);
            }
        }

        /* renamed from: i */
        private FrameLayout m22179i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* renamed from: j */
        public void m22180j(Canvas canvas) {
            Drawable drawable = this.f19277i;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f19277i.draw(canvas);
            }
        }

        /* renamed from: k */
        private FrameLayout m22181k(View view) {
            if ((view == this.f19271c || view == this.f19270b) && C2557b.f11780a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* renamed from: l */
        public boolean m22182l() {
            return this.f19273e != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: m */
        private void m22183m() {
            FrameLayout frameLayout;
            if (C2557b.f11780a) {
                frameLayout = m22179i();
                addView(frameLayout, 0);
            } else {
                frameLayout = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(C2537h.f11082e, (ViewGroup) frameLayout, false);
            this.f19271c = imageView;
            frameLayout.addView(imageView, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: n */
        private void m22184n() {
            FrameLayout frameLayout;
            if (C2557b.f11780a) {
                frameLayout = m22179i();
                addView(frameLayout);
            } else {
                frameLayout = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(C2537h.f11083f, (ViewGroup) frameLayout, false);
            this.f19270b = textView;
            frameLayout.addView(textView);
        }

        /* renamed from: p */
        private void m22185p(View view) {
            if (m22182l() && view != null) {
                m22178h(false);
                C2557b.m12731a(this.f19273e, view, m22181k(view));
                this.f19272d = view;
            }
        }

        /* renamed from: q */
        private void m22186q() {
            if (!m22182l()) {
                return;
            }
            m22178h(true);
            View view = this.f19272d;
            if (view == null) {
                return;
            }
            C2557b.m12734d(this.f19273e, view);
            this.f19272d = null;
        }

        /* renamed from: r */
        private void m22187r() {
            C4960g c4960g;
            View view;
            View view2;
            C4960g c4960g2;
            if (!m22182l()) {
                return;
            }
            if (this.f19274f == null) {
                if (this.f19271c != null && (c4960g2 = this.f19269a) != null && c4960g2.mo18046f() != null) {
                    View view3 = this.f19272d;
                    view = this.f19271c;
                    if (view3 != view) {
                        m22186q();
                        view2 = this.f19271c;
                        m22185p(view2);
                        return;
                    }
                    m22188s(view);
                    return;
                } else if (this.f19270b != null && (c4960g = this.f19269a) != null && c4960g.mo18048h() == 1) {
                    View view4 = this.f19272d;
                    view = this.f19270b;
                    if (view4 != view) {
                        m22186q();
                        view2 = this.f19270b;
                        m22185p(view2);
                        return;
                    }
                    m22188s(view);
                    return;
                }
            }
            m22186q();
        }

        /* renamed from: s */
        public void m22188s(View view) {
            if (!m22182l() || view != this.f19272d) {
                return;
            }
            C2557b.m12735e(this.f19273e, view, m22181k(view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [android.graphics.drawable.RippleDrawable] */
        /* JADX WARN: Type inference failed for: r2v3, types: [android.graphics.drawable.LayerDrawable] */
        /* renamed from: u */
        public void m22189u(Context context) {
            int i = TabLayout.this.f19261s;
            GradientDrawable gradientDrawable = null;
            if (i != 0) {
                Drawable m4860d = C0855a.m4860d(context, i);
                this.f19277i = m4860d;
                if (m4860d != null && m4860d.isStateful()) {
                    this.f19277i.setState(getDrawableState());
                }
            } else {
                this.f19277i = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            if (TabLayout.this.f19255m != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList m12802a = C2578b.m12802a(TabLayout.this.f19255m);
                if (Build.VERSION.SDK_INT >= 21) {
                    boolean z = TabLayout.this.f19232H;
                    if (z) {
                        gradientDrawable2 = null;
                    }
                    if (!z) {
                        gradientDrawable = gradientDrawable3;
                    }
                    gradientDrawable2 = new RippleDrawable(m12802a, gradientDrawable2, gradientDrawable);
                } else {
                    Drawable m2578r = C0474a.m2578r(gradientDrawable3);
                    C0474a.m2575o(m2578r, m12802a);
                    gradientDrawable2 = new LayerDrawable(new Drawable[]{gradientDrawable2, m2578r});
                }
            }
            C1132w.m6327r0(this, gradientDrawable2);
            TabLayout.this.invalidate();
        }

        /* renamed from: w */
        private void m22190w(TextView textView, ImageView imageView) {
            C4960g c4960g = this.f19269a;
            CharSequence charSequence = null;
            Drawable mutate = (c4960g == null || c4960g.mo18046f() == null) ? null : C0474a.m2578r(this.f19269a.mo18046f()).mutate();
            C4960g c4960g2 = this.f19269a;
            CharSequence mo18049i = c4960g2 != null ? c4960g2.mo18049i() : null;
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
            boolean z = !TextUtils.isEmpty(mo18049i);
            if (textView != null) {
                if (z) {
                    textView.setText(mo18049i);
                    if (this.f19269a.f19302g == 1) {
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
                int m21733c = (!z || imageView.getVisibility() != 0) ? 0 : (int) C4865s.m21733c(getContext(), 8);
                if (TabLayout.this.f19229C) {
                    if (m21733c != C1117h.m6195a(marginLayoutParams)) {
                        C1117h.m6197c(marginLayoutParams, m21733c);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (m21733c != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = m21733c;
                    C1117h.m6197c(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            C4960g c4960g3 = this.f19269a;
            if (c4960g3 != null) {
                charSequence = c4960g3.f19299d;
            }
            if (!z) {
                mo18049i = charSequence;
            }
            C0237i0.m1265a(this, mo18049i);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f19277i;
            boolean z = false;
            if (drawable != null && drawable.isStateful()) {
                z = false | this.f19277i.setState(drawableState);
            }
            if (z) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public int getContentHeight() {
            View[] viewArr = {this.f19270b, this.f19271c, this.f19274f};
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
            View[] viewArr = {this.f19270b, this.f19271c, this.f19274f};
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

        public C4960g getTab() {
            return this.f19269a;
        }

        /* renamed from: o */
        void mo18018o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            C2553a c2553a = this.f19273e;
            if (c2553a != null && c2553a.isVisible()) {
                CharSequence contentDescription = getContentDescription();
                accessibilityNodeInfo.setContentDescription(((Object) contentDescription) + ", " + ((Object) this.f19273e.mo9209h()));
            }
            C1098c m6090H0 = C1098c.m6090H0(accessibilityNodeInfo);
            m6090H0.mo6024f0(C1098c.C1101c.m6181a(0, 1, this.f19269a.mo18047g(), 1, false, isSelected()));
            if (isSelected()) {
                m6090H0.mo6020d0(false);
                m6090H0.mo6008T(C1098c.C1099a.f5731e);
            }
            m6090H0.mo6053w0(getResources().getString(C2539j.f11116h));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f19262t, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.f19270b != null) {
                float f = TabLayout.this.f19259q;
                int i3 = this.f19278j;
                ImageView imageView = this.f19271c;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f19270b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = TabLayout.this.f19260r;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.f19270b.getTextSize();
                int lineCount = this.f19270b.getLineCount();
                int m2695d = C0496i.m2695d(this.f19270b);
                int i4 = (f > textSize ? 1 : (f == textSize ? 0 : -1));
                if (i4 == 0 && (m2695d < 0 || i3 == m2695d)) {
                    return;
                }
                if (TabLayout.this.f19228B == 1 && i4 > 0 && lineCount == 1 && ((layout = this.f19270b.getLayout()) == null || m22177g(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                    z = false;
                }
                if (!z) {
                    return;
                }
                this.f19270b.setTextSize(0, f);
                this.f19270b.setMaxLines(i3);
                super.onMeasure(i, i2);
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f19269a != null) {
                if (!performClick) {
                    playSoundEffect(0);
                }
                this.f19269a.mo18052l();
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
            TextView textView = this.f19270b;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.f19271c;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f19274f;
            if (view != null) {
                view.setSelected(z);
            }
        }

        void setTab(C4960g c4960g) {
            if (c4960g != this.f19269a) {
                this.f19269a = c4960g;
                mo18024t();
            }
        }

        /* renamed from: t */
        final void mo18024t() {
            C4960g c4960g = this.f19269a;
            Drawable drawable = null;
            View mo18045e = c4960g != null ? c4960g.mo18045e() : null;
            if (mo18045e != null) {
                ViewParent parent = mo18045e.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(mo18045e);
                    }
                    addView(mo18045e);
                }
                this.f19274f = mo18045e;
                TextView textView = this.f19270b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f19271c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f19271c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) mo18045e.findViewById(16908308);
                this.f19275g = textView2;
                if (textView2 != null) {
                    this.f19278j = C0496i.m2695d(textView2);
                }
                this.f19276h = (ImageView) mo18045e.findViewById(16908294);
            } else {
                View view = this.f19274f;
                if (view != null) {
                    removeView(view);
                    this.f19274f = null;
                }
                this.f19275g = null;
                this.f19276h = null;
            }
            if (this.f19274f == null) {
                if (this.f19271c == null) {
                    m22183m();
                }
                if (c4960g != null && c4960g.mo18046f() != null) {
                    drawable = C0474a.m2578r(c4960g.mo18046f()).mutate();
                }
                if (drawable != null) {
                    C0474a.m2575o(drawable, TabLayout.this.f19254l);
                    PorterDuff.Mode mode = TabLayout.this.f19258p;
                    if (mode != null) {
                        C0474a.m2576p(drawable, mode);
                    }
                }
                if (this.f19270b == null) {
                    m22184n();
                    this.f19278j = C0496i.m2695d(this.f19270b);
                }
                C0496i.m2708q(this.f19270b, TabLayout.this.f19252j);
                ColorStateList colorStateList = TabLayout.this.f19253k;
                if (colorStateList != null) {
                    this.f19270b.setTextColor(colorStateList);
                }
                m22190w(this.f19270b, this.f19271c);
                m22187r();
                m22176f(this.f19271c);
                m22176f(this.f19270b);
            } else {
                TextView textView3 = this.f19275g;
                if (textView3 != null || this.f19276h != null) {
                    m22190w(textView3, this.f19276h);
                }
            }
            if (c4960g != null && !TextUtils.isEmpty(c4960g.f19299d)) {
                setContentDescription(c4960g.f19299d);
            }
            setSelected(c4960g != null && c4960g.mo18050j());
        }

        /* renamed from: v */
        final void mo18025v() {
            ImageView imageView;
            setOrientation(!TabLayout.this.f19229C ? 1 : 0);
            TextView textView = this.f19275g;
            if (textView == null && this.f19276h == null) {
                textView = this.f19270b;
                imageView = this.f19271c;
            } else {
                imageView = this.f19276h;
            }
            m22190w(textView, imageView);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$a */
    /* loaded from: classes.dex */
    public class C4952a implements ValueAnimator.AnimatorUpdateListener {
        C4952a() {
            TabLayout.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$b */
    /* loaded from: classes.dex */
    public class C4953b implements ViewPager.AbstractC0810i {

        /* renamed from: a */
        private boolean f19283a;

        C4953b() {
            TabLayout.this = r1;
        }

        /* renamed from: a */
        void mo18028a(boolean z) {
            this.f19283a = z;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0810i
        /* renamed from: b */
        public void mo4845b(ViewPager viewPager, AbstractC0817a abstractC0817a, AbstractC0817a abstractC0817a2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f19238N == viewPager) {
                tabLayout.mo17954G(abstractC0817a2, this.f19283a);
            }
        }
    }

    @Deprecated
    /* renamed from: com.google.android.material.tabs.TabLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC4954c<T extends C4960g> {
        /* renamed from: a */
        void mo18029a(T t);

        /* renamed from: b */
        void mo18030b(T t);

        /* renamed from: c */
        void mo18031c(T t);
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC4955d extends AbstractC4954c<C4960g> {
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$e */
    /* loaded from: classes.dex */
    public class C4956e extends DataSetObserver {
        C4956e() {
            TabLayout.this = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.mo18013z();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.mo18013z();
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$f */
    /* loaded from: classes.dex */
    public class C4957f extends LinearLayout {

        /* renamed from: a */
        ValueAnimator f19286a;

        /* renamed from: c */
        float f19288c;

        /* renamed from: b */
        int f19287b = -1;

        /* renamed from: d */
        private int f19289d = -1;

        /* renamed from: com.google.android.material.tabs.TabLayout$f$a */
        /* loaded from: classes.dex */
        public class C4958a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            final /* synthetic */ View f19291a;

            /* renamed from: b */
            final /* synthetic */ View f19292b;

            C4958a(View view, View view2) {
                C4957f.this = r1;
                this.f19291a = view;
                this.f19292b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4957f.this.m22201g(this.f19291a, this.f19292b, valueAnimator.getAnimatedFraction());
            }
        }

        /* renamed from: com.google.android.material.tabs.TabLayout$f$b */
        /* loaded from: classes.dex */
        public class C4959b extends AnimatorListenerAdapter {

            /* renamed from: a */
            final /* synthetic */ int f19294a;

            C4959b(int i) {
                C4957f.this = r1;
                this.f19294a = i;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C4957f.this.f19287b = this.f19294a;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                C4957f.this.f19287b = this.f19294a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4957f(Context context) {
            super(context);
            TabLayout.this = r1;
            setWillNotDraw(false);
        }

        /* renamed from: d */
        private void m22200d() {
            View childAt = getChildAt(this.f19287b);
            C4964b c4964b = TabLayout.this.f19233I;
            TabLayout tabLayout = TabLayout.this;
            c4964b.mo18062d(tabLayout, childAt, tabLayout.f19256n);
        }

        /* renamed from: g */
        public void m22201g(View view, View view2, float f) {
            if (view != null && view.getWidth() > 0) {
                C4964b c4964b = TabLayout.this.f19233I;
                TabLayout tabLayout = TabLayout.this;
                c4964b.mo18061c(tabLayout, view, view2, f, tabLayout.f19256n);
            } else {
                Drawable drawable = TabLayout.this.f19256n;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f19256n.getBounds().bottom);
            }
            C1132w.m6299d0(this);
        }

        /* renamed from: h */
        private void m22202h(boolean z, int i, int i2) {
            View childAt = getChildAt(this.f19287b);
            View childAt2 = getChildAt(i);
            if (childAt2 == null) {
                m22200d();
                return;
            }
            C4958a c4958a = new C4958a(childAt, childAt2);
            if (!z) {
                this.f19286a.removeAllUpdateListeners();
                this.f19286a.addUpdateListener(c4958a);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f19286a = valueAnimator;
            valueAnimator.setInterpolator(C2542a.f11725b);
            valueAnimator.setDuration(i2);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(c4958a);
            valueAnimator.addListener(new C4959b(i));
            valueAnimator.start();
        }

        /* renamed from: b */
        void mo18034b(int i, int i2) {
            ValueAnimator valueAnimator = this.f19286a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f19286a.cancel();
            }
            m22202h(true, i, i2);
        }

        /* renamed from: c */
        boolean mo18035c() {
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
            int height = TabLayout.this.f19256n.getBounds().height();
            if (height < 0) {
                height = TabLayout.this.f19256n.getIntrinsicHeight();
            }
            int i = TabLayout.this.f19227A;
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
                if (TabLayout.this.f19256n.getBounds().width() > 0) {
                    Rect bounds = TabLayout.this.f19256n.getBounds();
                    TabLayout.this.f19256n.setBounds(bounds.left, i2, bounds.right, height);
                    TabLayout tabLayout = TabLayout.this;
                    Drawable drawable = tabLayout.f19256n;
                    if (tabLayout.f19257o != 0) {
                        drawable = C0474a.m2578r(drawable);
                        if (Build.VERSION.SDK_INT == 21) {
                            drawable.setColorFilter(TabLayout.this.f19257o, PorterDuff.Mode.SRC_IN);
                        } else {
                            C0474a.m2574n(drawable, TabLayout.this.f19257o);
                        }
                    }
                    drawable.draw(canvas);
                }
                super.draw(canvas);
            }
            i2 = getHeight() - height;
            height = getHeight();
            if (TabLayout.this.f19256n.getBounds().width() > 0) {
            }
            super.draw(canvas);
        }

        /* renamed from: e */
        void mo18037e(int i, float f) {
            ValueAnimator valueAnimator = this.f19286a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f19286a.cancel();
            }
            this.f19287b = i;
            this.f19288c = f;
            m22201g(getChildAt(i), getChildAt(this.f19287b + 1), this.f19288c);
        }

        /* renamed from: f */
        void mo18038f(int i) {
            Rect bounds = TabLayout.this.f19256n.getBounds();
            TabLayout.this.f19256n.setBounds(bounds.left, 0, bounds.right, i);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.f19286a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m22200d();
            } else {
                m22202h(false, this.f19287b, -1);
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
            if (tabLayout.f19267y != 1 && tabLayout.f19228B != 2) {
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
            if (i3 * childCount <= getMeasuredWidth() - (((int) C4865s.m21733c(getContext(), 16)) * 2)) {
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
                tabLayout2.f19267y = 0;
                tabLayout2.mo17958N(false);
            }
            if (!z) {
                return;
            }
            super.onMeasure(i, i2);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT >= 23 || this.f19289d == i) {
                return;
            }
            requestLayout();
            this.f19289d = i;
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$g */
    /* loaded from: classes.dex */
    public static class C4960g {

        /* renamed from: a */
        private Object f19296a;

        /* renamed from: b */
        private Drawable f19297b;

        /* renamed from: c */
        private CharSequence f19298c;

        /* renamed from: d */
        private CharSequence f19299d;

        /* renamed from: f */
        private View f19301f;

        /* renamed from: h */
        public TabLayout f19303h;

        /* renamed from: i */
        public TabView f19304i;

        /* renamed from: e */
        private int f19300e = -1;

        /* renamed from: g */
        private int f19302g = 1;

        /* renamed from: j */
        private int f19305j = -1;

        /* renamed from: e */
        public View mo18045e() {
            return this.f19301f;
        }

        /* renamed from: f */
        public Drawable mo18046f() {
            return this.f19297b;
        }

        /* renamed from: g */
        public int mo18047g() {
            return this.f19300e;
        }

        /* renamed from: h */
        public int mo18048h() {
            return this.f19302g;
        }

        /* renamed from: i */
        public CharSequence mo18049i() {
            return this.f19298c;
        }

        /* renamed from: j */
        public boolean mo18050j() {
            TabLayout tabLayout = this.f19303h;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.f19300e;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: k */
        void mo18051k() {
            this.f19303h = null;
            this.f19304i = null;
            this.f19296a = null;
            this.f19297b = null;
            this.f19305j = -1;
            this.f19298c = null;
            this.f19299d = null;
            this.f19300e = -1;
            this.f19301f = null;
        }

        /* renamed from: l */
        public void mo18052l() {
            TabLayout tabLayout = this.f19303h;
            if (tabLayout != null) {
                tabLayout.mo17952E(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: m */
        public C4960g mo18053m(CharSequence charSequence) {
            this.f19299d = charSequence;
            mo18059s();
            return this;
        }

        /* renamed from: n */
        public C4960g mo18054n(int i) {
            return mo18055o(LayoutInflater.from(this.f19304i.getContext()).inflate(i, (ViewGroup) this.f19304i, false));
        }

        /* renamed from: o */
        public C4960g mo18055o(View view) {
            this.f19301f = view;
            mo18059s();
            return this;
        }

        /* renamed from: p */
        public C4960g mo18056p(Drawable drawable) {
            this.f19297b = drawable;
            TabLayout tabLayout = this.f19303h;
            if (tabLayout.f19267y == 1 || tabLayout.f19228B == 2) {
                tabLayout.mo17958N(true);
            }
            mo18059s();
            if (C2557b.f11780a && this.f19304i.m22182l() && this.f19304i.f19273e.isVisible()) {
                this.f19304i.invalidate();
            }
            return this;
        }

        /* renamed from: q */
        void mo18057q(int i) {
            this.f19300e = i;
        }

        /* renamed from: r */
        public C4960g mo18058r(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f19299d) && !TextUtils.isEmpty(charSequence)) {
                this.f19304i.setContentDescription(charSequence);
            }
            this.f19298c = charSequence;
            mo18059s();
            return this;
        }

        /* renamed from: s */
        void mo18059s() {
            TabView tabView = this.f19304i;
            if (tabView != null) {
                tabView.mo18024t();
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$h */
    /* loaded from: classes.dex */
    public static class C4961h implements ViewPager.AbstractC0811j {

        /* renamed from: a */
        private final WeakReference<TabLayout> f19306a;

        /* renamed from: b */
        private int f19307b;

        /* renamed from: c */
        private int f19308c;

        public C4961h(TabLayout tabLayout) {
            this.f19306a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: a */
        public void mo4844a(int i, float f, int i2) {
            TabLayout tabLayout = this.f19306a.get();
            if (tabLayout != null) {
                int i3 = this.f19308c;
                boolean z = false;
                boolean z2 = i3 != 2 || this.f19307b == 1;
                if (i3 != 2 || this.f19307b != 0) {
                    z = true;
                }
                tabLayout.mo17956I(i, f, z2, z);
            }
        }

        /* renamed from: b */
        void mo18060b() {
            this.f19308c = 0;
            this.f19307b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: c */
        public void mo4846c(int i) {
            this.f19307b = this.f19308c;
            this.f19308c = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: d */
        public void mo4847d(int i) {
            TabLayout tabLayout = this.f19306a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
                return;
            }
            int i2 = this.f19308c;
            tabLayout.mo17953F(tabLayout.mo18010w(i), i2 == 0 || (i2 == 2 && this.f19307b == 0));
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$i */
    /* loaded from: classes.dex */
    public static class C4962i implements AbstractC4955d {

        /* renamed from: a */
        private final ViewPager f19309a;

        public C4962i(ViewPager viewPager) {
            this.f19309a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC4954c
        /* renamed from: a */
        public void mo18029a(C4960g c4960g) {
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC4954c
        /* renamed from: b */
        public void mo18030b(C4960g c4960g) {
            this.f19309a.setCurrentItem(c4960g.mo18047g());
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC4954c
        /* renamed from: c */
        public void mo18031c(C4960g c4960g) {
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10883V);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f19225a;
        this.f19245c = new ArrayList<>();
        this.f19256n = new GradientDrawable();
        this.f19257o = 0;
        this.f19262t = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        this.f19235K = new ArrayList<>();
        this.f19244T = new C1061f(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        C4957f c4957f = new C4957f(context2);
        this.f19247e = c4957f;
        super.addView(c4957f, 0, new FrameLayout.LayoutParams(-2, -1));
        int[] iArr = C2541l.f11556k7;
        int i3 = C2541l.f11266I7;
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, iArr, i, i2, i3);
        if (getBackground() instanceof ColorDrawable) {
            C2588h c2588h = new C2588h();
            c2588h.mo9303a0(ColorStateList.valueOf(((ColorDrawable) getBackground()).getColor()));
            c2588h.mo9296P(context2);
            c2588h.mo9302Z(C1132w.m6336w(this));
            C1132w.m6327r0(this, c2588h);
        }
        setSelectedTabIndicator(C2569c.m12776d(context2, m21717h, C2541l.f11622q7));
        setSelectedTabIndicatorColor(m21717h.getColor(C2541l.f11655t7, 0));
        c4957f.mo18038f(m21717h.getDimensionPixelSize(C2541l.f11688w7, -1));
        setSelectedTabIndicatorGravity(m21717h.getInt(C2541l.f11677v7, 0));
        setTabIndicatorFullWidth(m21717h.getBoolean(C2541l.f11666u7, true));
        setTabIndicatorAnimationMode(m21717h.getInt(C2541l.f11644s7, 0));
        int dimensionPixelSize = m21717h.getDimensionPixelSize(C2541l.f11192B7, 0);
        this.f19251i = dimensionPixelSize;
        this.f19250h = dimensionPixelSize;
        this.f19249g = dimensionPixelSize;
        this.f19248f = dimensionPixelSize;
        this.f19248f = m21717h.getDimensionPixelSize(C2541l.f11225E7, dimensionPixelSize);
        this.f19249g = m21717h.getDimensionPixelSize(C2541l.f11236F7, this.f19249g);
        this.f19250h = m21717h.getDimensionPixelSize(C2541l.f11214D7, this.f19250h);
        this.f19251i = m21717h.getDimensionPixelSize(C2541l.f11203C7, this.f19251i);
        int resourceId = m21717h.getResourceId(i3, C2540k.f11150d);
        this.f19252j = resourceId;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(resourceId, C0854j.f4535Z2);
        try {
            this.f19259q = obtainStyledAttributes.getDimensionPixelSize(C0854j.f4541a3, 0);
            this.f19253k = C2569c.m12773a(context2, obtainStyledAttributes, C0854j.f4557d3);
            obtainStyledAttributes.recycle();
            int i4 = C2541l.f11276J7;
            if (m21717h.hasValue(i4)) {
                this.f19253k = C2569c.m12773a(context2, m21717h, i4);
            }
            int i5 = C2541l.f11256H7;
            if (m21717h.hasValue(i5)) {
                this.f19253k = m22145o(this.f19253k.getDefaultColor(), m21717h.getColor(i5, 0));
            }
            this.f19254l = C2569c.m12773a(context2, m21717h, C2541l.f11600o7);
            this.f19258p = C4865s.m21739i(m21717h.getInt(C2541l.f11611p7, -1), null);
            this.f19255m = C2569c.m12773a(context2, m21717h, C2541l.f11246G7);
            this.f19268z = m21717h.getInt(C2541l.f11633r7, IjkMediaCodecInfo.RANK_SECURE);
            this.f19263u = m21717h.getDimensionPixelSize(C2541l.f11721z7, -1);
            this.f19264v = m21717h.getDimensionPixelSize(C2541l.f11710y7, -1);
            this.f19261s = m21717h.getResourceId(C2541l.f11567l7, 0);
            this.f19266x = m21717h.getDimensionPixelSize(C2541l.f11578m7, 0);
            this.f19228B = m21717h.getInt(C2541l.f11181A7, 1);
            this.f19267y = m21717h.getInt(C2541l.f11589n7, 0);
            this.f19229C = m21717h.getBoolean(C2541l.f11699x7, false);
            this.f19232H = m21717h.getBoolean(C2541l.f11286K7, false);
            m21717h.recycle();
            Resources resources = getResources();
            this.f19260r = resources.getDimensionPixelSize(C2533d.f10991r);
            this.f19265w = resources.getDimensionPixelSize(C2533d.f10989q);
            m22142l();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: D */
    private void m22131D(int i) {
        TabView tabView = (TabView) this.f19247e.getChildAt(i);
        this.f19247e.removeViewAt(i);
        if (tabView != null) {
            tabView.mo18018o();
            this.f19244T.mo5914a(tabView);
        }
        requestLayout();
    }

    /* renamed from: K */
    private void m22132K(ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.f19238N;
        if (viewPager2 != null) {
            C4961h c4961h = this.f19241Q;
            if (c4961h != null) {
                viewPager2.mo4855J(c4961h);
            }
            C4953b c4953b = this.f19242R;
            if (c4953b != null) {
                this.f19238N.mo4854I(c4953b);
            }
        }
        AbstractC4954c abstractC4954c = this.f19236L;
        if (abstractC4954c != null) {
            mo17951C(abstractC4954c);
            this.f19236L = null;
        }
        if (viewPager != null) {
            this.f19238N = viewPager;
            if (this.f19241Q == null) {
                this.f19241Q = new C4961h(this);
            }
            this.f19241Q.mo18060b();
            viewPager.mo4866c(this.f19241Q);
            C4962i c4962i = new C4962i(viewPager);
            this.f19236L = c4962i;
            mo17963c(c4962i);
            AbstractC0817a adapter = viewPager.getAdapter();
            if (adapter != null) {
                mo17954G(adapter, z);
            }
            if (this.f19242R == null) {
                this.f19242R = new C4953b();
            }
            this.f19242R.mo18028a(z);
            viewPager.mo4865b(this.f19242R);
            mo17955H(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f19238N = null;
            mo17954G(null, false);
        }
        this.f19243S = z2;
    }

    /* renamed from: L */
    private void m22133L() {
        int size = this.f19245c.size();
        for (int i = 0; i < size; i++) {
            this.f19245c.get(i).mo18059s();
        }
    }

    /* renamed from: M */
    private void m22134M(LinearLayout.LayoutParams layoutParams) {
        float f;
        if (this.f19228B == 1 && this.f19267y == 0) {
            layoutParams.width = 0;
            f = 1.0f;
        } else {
            layoutParams.width = -2;
            f = 0.0f;
        }
        layoutParams.weight = f;
    }

    /* renamed from: g */
    private void m22137g(TabItem tabItem) {
        C4960g mo18012y = mo18012y();
        CharSequence charSequence = tabItem.f19222a;
        if (charSequence != null) {
            mo18012y.mo18058r(charSequence);
        }
        Drawable drawable = tabItem.f19223b;
        if (drawable != null) {
            mo18012y.mo18056p(drawable);
        }
        int i = tabItem.f19224c;
        if (i != 0) {
            mo18012y.mo18054n(i);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            mo18012y.mo18053m(tabItem.getContentDescription());
        }
        mo17964d(mo18012y);
    }

    private int getDefaultHeight() {
        int size = this.f19245c.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                C4960g c4960g = this.f19245c.get(i);
                if (c4960g != null && c4960g.mo18046f() != null && !TextUtils.isEmpty(c4960g.mo18049i())) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return (!z || this.f19229C) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i = this.f19263u;
        if (i != -1) {
            return i;
        }
        int i2 = this.f19228B;
        if (i2 != 0 && i2 != 2) {
            return 0;
        }
        return this.f19265w;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f19247e.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* renamed from: h */
    private void m22138h(C4960g c4960g) {
        TabView tabView = c4960g.f19304i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.f19247e.addView(tabView, c4960g.mo18047g(), m22146p());
    }

    /* renamed from: i */
    private void m22139i(View view) {
        if (view instanceof TabItem) {
            m22137g((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: j */
    private void m22140j(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() == null || !C1132w.m6283S(this) || this.f19247e.mo18035c()) {
            mo17955H(i, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int m22143m = m22143m(i, 0.0f);
        if (scrollX != m22143m) {
            m22151v();
            this.f19237M.setIntValues(scrollX, m22143m);
            this.f19237M.start();
        }
        this.f19247e.mo18034b(i, this.f19268z);
    }

    /* renamed from: k */
    private void m22141k(int i) {
        C4957f c4957f;
        int i2;
        if (i != 0) {
            i2 = 1;
            if (i == 1) {
                c4957f = this.f19247e;
                c4957f.setGravity(i2);
            } else if (i != 2) {
                return;
            }
        } else {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        }
        c4957f = this.f19247e;
        i2 = 8388611;
        c4957f.setGravity(i2);
    }

    /* renamed from: l */
    private void m22142l() {
        int i = this.f19228B;
        C1132w.m6252C0(this.f19247e, (i == 0 || i == 2) ? Math.max(0, this.f19266x - this.f19248f) : 0, 0, 0, 0);
        int i2 = this.f19228B;
        if (i2 == 0) {
            m22141k(this.f19267y);
        } else if (i2 == 1 || i2 == 2) {
            if (this.f19267y == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f19247e.setGravity(1);
        }
        mo17958N(true);
    }

    /* renamed from: m */
    private int m22143m(int i, float f) {
        int i2 = this.f19228B;
        int i3 = 0;
        if (i2 == 0 || i2 == 2) {
            View childAt = this.f19247e.getChildAt(i);
            int i4 = i + 1;
            View childAt2 = i4 < this.f19247e.getChildCount() ? this.f19247e.getChildAt(i4) : null;
            int width = childAt != null ? childAt.getWidth() : 0;
            if (childAt2 != null) {
                i3 = childAt2.getWidth();
            }
            int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
            int i5 = (int) ((width + i3) * 0.5f * f);
            return C1132w.m6249B(this) == 0 ? left + i5 : left - i5;
        }
        return 0;
    }

    /* renamed from: n */
    private void m22144n(C4960g c4960g, int i) {
        c4960g.mo18057q(i);
        this.f19245c.add(i, c4960g);
        int size = this.f19245c.size();
        while (true) {
            i++;
            if (i < size) {
                this.f19245c.get(i).mo18057q(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: o */
    private static ColorStateList m22145o(int i, int i2) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i});
    }

    /* renamed from: p */
    private LinearLayout.LayoutParams m22146p() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m22134M(layoutParams);
        return layoutParams;
    }

    /* renamed from: r */
    private TabView m22147r(C4960g c4960g) {
        AbstractC1060e<TabView> abstractC1060e = this.f19244T;
        TabView mo5915b = abstractC1060e != null ? abstractC1060e.mo5915b() : null;
        if (mo5915b == null) {
            mo5915b = new TabView(getContext());
        }
        mo5915b.setTab(c4960g);
        mo5915b.setFocusable(true);
        mo5915b.setMinimumWidth(getTabMinWidth());
        mo5915b.setContentDescription(TextUtils.isEmpty(c4960g.f19299d) ? c4960g.f19298c : c4960g.f19299d);
        return mo5915b;
    }

    /* renamed from: s */
    private void m22148s(C4960g c4960g) {
        for (int size = this.f19235K.size() - 1; size >= 0; size--) {
            this.f19235K.get(size).mo18029a(c4960g);
        }
    }

    private void setSelectedTabView(int i) {
        int childCount = this.f19247e.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = this.f19247e.getChildAt(i2);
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
    private void m22149t(C4960g c4960g) {
        for (int size = this.f19235K.size() - 1; size >= 0; size--) {
            this.f19235K.get(size).mo18030b(c4960g);
        }
    }

    /* renamed from: u */
    private void m22150u(C4960g c4960g) {
        for (int size = this.f19235K.size() - 1; size >= 0; size--) {
            this.f19235K.get(size).mo18031c(c4960g);
        }
    }

    /* renamed from: v */
    private void m22151v() {
        if (this.f19237M == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f19237M = valueAnimator;
            valueAnimator.setInterpolator(C2542a.f11725b);
            this.f19237M.setDuration(this.f19268z);
            this.f19237M.addUpdateListener(new C4952a());
        }
    }

    /* renamed from: A */
    protected boolean mo17949A(C4960g c4960g) {
        return f19226b.mo5914a(c4960g);
    }

    /* renamed from: B */
    public void mo17950B() {
        for (int childCount = this.f19247e.getChildCount() - 1; childCount >= 0; childCount--) {
            m22131D(childCount);
        }
        Iterator<C4960g> it = this.f19245c.iterator();
        while (it.hasNext()) {
            C4960g next = it.next();
            it.remove();
            next.mo18051k();
            mo17949A(next);
        }
        this.f19246d = null;
    }

    @Deprecated
    /* renamed from: C */
    public void mo17951C(AbstractC4954c abstractC4954c) {
        this.f19235K.remove(abstractC4954c);
    }

    /* renamed from: E */
    public void mo17952E(C4960g c4960g) {
        mo17953F(c4960g, true);
    }

    /* renamed from: F */
    public void mo17953F(C4960g c4960g, boolean z) {
        C4960g c4960g2 = this.f19246d;
        if (c4960g2 == c4960g) {
            if (c4960g2 == null) {
                return;
            }
            m22148s(c4960g);
            m22140j(c4960g.mo18047g());
            return;
        }
        int mo18047g = c4960g != null ? c4960g.mo18047g() : -1;
        if (z) {
            if ((c4960g2 == null || c4960g2.mo18047g() == -1) && mo18047g != -1) {
                mo17955H(mo18047g, 0.0f, true);
            } else {
                m22140j(mo18047g);
            }
            if (mo18047g != -1) {
                setSelectedTabView(mo18047g);
            }
        }
        this.f19246d = c4960g;
        if (c4960g2 != null) {
            m22150u(c4960g2);
        }
        if (c4960g == null) {
            return;
        }
        m22149t(c4960g);
    }

    /* renamed from: G */
    void mo17954G(AbstractC0817a abstractC0817a, boolean z) {
        DataSetObserver dataSetObserver;
        AbstractC0817a abstractC0817a2 = this.f19239O;
        if (abstractC0817a2 != null && (dataSetObserver = this.f19240P) != null) {
            abstractC0817a2.mo4941u(dataSetObserver);
        }
        this.f19239O = abstractC0817a;
        if (z && abstractC0817a != null) {
            if (this.f19240P == null) {
                this.f19240P = new C4956e();
            }
            abstractC0817a.mo4937m(this.f19240P);
        }
        mo18013z();
    }

    /* renamed from: H */
    public void mo17955H(int i, float f, boolean z) {
        mo17956I(i, f, z, true);
    }

    /* renamed from: I */
    public void mo17956I(int i, float f, boolean z, boolean z2) {
        int round = Math.round(i + f);
        if (round < 0 || round >= this.f19247e.getChildCount()) {
            return;
        }
        if (z2) {
            this.f19247e.mo18037e(i, f);
        }
        ValueAnimator valueAnimator = this.f19237M;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f19237M.cancel();
        }
        scrollTo(m22143m(i, f), 0);
        if (!z) {
            return;
        }
        setSelectedTabView(round);
    }

    /* renamed from: J */
    public void mo17957J(ViewPager viewPager, boolean z) {
        m22132K(viewPager, z, false);
    }

    /* renamed from: N */
    void mo17958N(boolean z) {
        for (int i = 0; i < this.f19247e.getChildCount(); i++) {
            View childAt = this.f19247e.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            m22134M((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m22139i(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        m22139i(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m22139i(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m22139i(view);
    }

    @Deprecated
    /* renamed from: c */
    public void mo17963c(AbstractC4954c abstractC4954c) {
        if (!this.f19235K.contains(abstractC4954c)) {
            this.f19235K.add(abstractC4954c);
        }
    }

    /* renamed from: d */
    public void mo17964d(C4960g c4960g) {
        mo17966f(c4960g, this.f19245c.isEmpty());
    }

    /* renamed from: e */
    public void mo17965e(C4960g c4960g, int i, boolean z) {
        if (c4960g.f19303h == this) {
            m22144n(c4960g, i);
            m22138h(c4960g);
            if (!z) {
                return;
            }
            c4960g.mo18052l();
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    /* renamed from: f */
    public void mo17966f(C4960g c4960g, boolean z) {
        mo17965e(c4960g, this.f19245c.size(), z);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        C4960g c4960g = this.f19246d;
        if (c4960g != null) {
            return c4960g.mo18047g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f19245c.size();
    }

    public int getTabGravity() {
        return this.f19267y;
    }

    public ColorStateList getTabIconTint() {
        return this.f19254l;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f19231G;
    }

    public int getTabIndicatorGravity() {
        return this.f19227A;
    }

    int getTabMaxWidth() {
        return this.f19262t;
    }

    public int getTabMode() {
        return this.f19228B;
    }

    public ColorStateList getTabRippleColor() {
        return this.f19255m;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f19256n;
    }

    public ColorStateList getTabTextColors() {
        return this.f19253k;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2592i.m12898e(this);
        if (this.f19238N == null) {
            ViewParent parent = getParent();
            if (!(parent instanceof ViewPager)) {
                return;
            }
            m22132K((ViewPager) parent, true, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f19243S) {
            setupWithViewPager(null);
            this.f19243S = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i = 0; i < this.f19247e.getChildCount(); i++) {
            View childAt = this.f19247e.getChildAt(i);
            if (childAt instanceof TabView) {
                ((TabView) childAt).m22180j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1098c.m6090H0(accessibilityNodeInfo).mo6021e0(C1098c.C1100b.m6180b(1, getTabCount(), false, 1));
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
        int round = Math.round(C4865s.m21733c(getContext(), getDefaultHeight()));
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
            int i3 = this.f19264v;
            if (i3 <= 0) {
                i3 = (int) (size - C4865s.m21733c(getContext(), 56));
            }
            this.f19262t = i3;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i4 = this.f19228B;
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
    protected C4960g mo17984q() {
        C4960g mo5915b = f19226b.mo5915b();
        return mo5915b == null ? new C4960g() : mo5915b;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C2592i.m12897d(this, f);
    }

    public void setInlineLabel(boolean z) {
        if (this.f19229C != z) {
            this.f19229C = z;
            for (int i = 0; i < this.f19247e.getChildCount(); i++) {
                View childAt = this.f19247e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).mo18025v();
                }
            }
            m22142l();
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(AbstractC4954c abstractC4954c) {
        AbstractC4954c abstractC4954c2 = this.f19234J;
        if (abstractC4954c2 != null) {
            mo17951C(abstractC4954c2);
        }
        this.f19234J = abstractC4954c;
        if (abstractC4954c != null) {
            mo17963c(abstractC4954c);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(AbstractC4955d abstractC4955d) {
        setOnTabSelectedListener((AbstractC4954c) abstractC4955d);
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m22151v();
        this.f19237M.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(int i) {
        setSelectedTabIndicator(i != 0 ? C0855a.m4860d(getContext(), i) : null);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f19256n != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f19256n = drawable;
        }
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.f19257o = i;
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.f19227A != i) {
            this.f19227A = i;
            C1132w.m6299d0(this.f19247e);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.f19247e.mo18038f(i);
    }

    public void setTabGravity(int i) {
        if (this.f19267y != i) {
            this.f19267y = i;
            m22142l();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f19254l != colorStateList) {
            this.f19254l = colorStateList;
            m22133L();
        }
    }

    public void setTabIconTintResource(int i) {
        setTabIconTint(C0855a.m4859c(getContext(), i));
    }

    public void setTabIndicatorAnimationMode(int i) {
        C4964b c4964b;
        this.f19231G = i;
        if (i == 0) {
            c4964b = new C4964b();
        } else if (i != 1) {
            throw new IllegalArgumentException(i + " is not a valid TabIndicatorAnimationMode");
        } else {
            c4964b = new C4963a();
        }
        this.f19233I = c4964b;
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.f19230D = z;
        C1132w.m6299d0(this.f19247e);
    }

    public void setTabMode(int i) {
        if (i != this.f19228B) {
            this.f19228B = i;
            m22142l();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f19255m != colorStateList) {
            this.f19255m = colorStateList;
            for (int i = 0; i < this.f19247e.getChildCount(); i++) {
                View childAt = this.f19247e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m22189u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i) {
        setTabRippleColor(C0855a.m4859c(getContext(), i));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f19253k != colorStateList) {
            this.f19253k = colorStateList;
            m22133L();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(AbstractC0817a abstractC0817a) {
        mo17954G(abstractC0817a, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.f19232H != z) {
            this.f19232H = z;
            for (int i = 0; i < this.f19247e.getChildCount(); i++) {
                View childAt = this.f19247e.getChildAt(i);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m22189u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        mo17957J(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* renamed from: w */
    public C4960g mo18010w(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.f19245c.get(i);
    }

    /* renamed from: x */
    public boolean mo18011x() {
        return this.f19230D;
    }

    /* renamed from: y */
    public C4960g mo18012y() {
        C4960g mo17984q = mo17984q();
        mo17984q.f19303h = this;
        mo17984q.f19304i = m22147r(mo17984q);
        if (mo17984q.f19305j != -1) {
            mo17984q.f19304i.setId(mo17984q.f19305j);
        }
        return mo17984q;
    }

    /* renamed from: z */
    void mo18013z() {
        int currentItem;
        mo17950B();
        AbstractC0817a abstractC0817a = this.f19239O;
        if (abstractC0817a != null) {
            int mo4931e = abstractC0817a.mo4931e();
            for (int i = 0; i < mo4931e; i++) {
                mo17966f(mo18012y().mo18058r(this.f19239O.mo4933g(i)), false);
            }
            ViewPager viewPager = this.f19238N;
            if (viewPager == null || mo4931e <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            mo17952E(mo18010w(currentItem));
        }
    }
}
