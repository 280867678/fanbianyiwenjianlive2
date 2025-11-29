package android.support.design.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.design.C0101a;
import android.support.design.internal.ThemeEnforcement;
import android.support.design.p015a.AnimationUtils;
import android.support.design.widget.AppBarLayout;
import android.support.p025v4.content.ContextCompat;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.p028b.C0300a;
import android.support.p025v4.p033f.ObjectsCompat;
import android.support.p025v4.view.OnApplyWindowInsetsListener;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.WindowInsetsCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.imsdk.TIMImageElem;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: a */
    final CollapsingTextHelper f1136a;

    /* renamed from: b */
    Drawable f1137b;

    /* renamed from: c */
    int f1138c;

    /* renamed from: d */
    WindowInsetsCompat f1139d;

    /* renamed from: e */
    private boolean f1140e;

    /* renamed from: f */
    private int f1141f;

    /* renamed from: g */
    private Toolbar f1142g;

    /* renamed from: h */
    private View f1143h;

    /* renamed from: i */
    private View f1144i;

    /* renamed from: j */
    private int f1145j;

    /* renamed from: k */
    private int f1146k;

    /* renamed from: l */
    private int f1147l;

    /* renamed from: m */
    private int f1148m;

    /* renamed from: n */
    private final Rect f1149n;

    /* renamed from: o */
    private boolean f1150o;

    /* renamed from: p */
    private boolean f1151p;

    /* renamed from: q */
    private Drawable f1152q;

    /* renamed from: r */
    private int f1153r;

    /* renamed from: s */
    private boolean f1154s;

    /* renamed from: t */
    private ValueAnimator f1155t;

    /* renamed from: u */
    private long f1156u;

    /* renamed from: v */
    private int f1157v;

    /* renamed from: w */
    private AppBarLayout.AbstractC0147c f1158w;

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1140e = true;
        this.f1149n = new Rect();
        this.f1157v = -1;
        this.f1136a = new CollapsingTextHelper(this);
        this.f1136a.m25087a(AnimationUtils.f826e);
        TypedArray a = ThemeEnforcement.m25469a(context, attributeSet, C0101a.C0110i.CollapsingToolbarLayout, i, C0101a.C0109h.Widget_Design_CollapsingToolbar, new int[0]);
        this.f1136a.m25090a(a.getInt(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        this.f1136a.m25078b(a.getInt(C0101a.C0110i.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = a.getDimensionPixelSize(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.f1148m = dimensionPixelSize;
        this.f1147l = dimensionPixelSize;
        this.f1146k = dimensionPixelSize;
        this.f1145j = dimensionPixelSize;
        if (a.hasValue(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.f1145j = a.getDimensionPixelSize(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (a.hasValue(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.f1147l = a.getDimensionPixelSize(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (a.hasValue(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.f1146k = a.getDimensionPixelSize(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (a.hasValue(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.f1148m = a.getDimensionPixelSize(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.f1150o = a.getBoolean(C0101a.C0110i.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(a.getText(C0101a.C0110i.CollapsingToolbarLayout_title));
        this.f1136a.m25068d(C0101a.C0109h.TextAppearance_Design_CollapsingToolbar_Expanded);
        this.f1136a.m25071c(C0512a.C0521i.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (a.hasValue(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            this.f1136a.m25068d(a.getResourceId(C0101a.C0110i.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (a.hasValue(C0101a.C0110i.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            this.f1136a.m25071c(a.getResourceId(C0101a.C0110i.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        this.f1157v = a.getDimensionPixelSize(C0101a.C0110i.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        this.f1156u = a.getInt(C0101a.C0110i.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        setContentScrim(a.getDrawable(C0101a.C0110i.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(a.getDrawable(C0101a.C0110i.CollapsingToolbarLayout_statusBarScrim));
        this.f1141f = a.getResourceId(C0101a.C0110i.CollapsingToolbarLayout_toolbarId, -1);
        a.recycle();
        setWillNotDraw(false);
        ViewCompat.m23689a(this, new OnApplyWindowInsetsListener() { // from class: android.support.design.widget.CollapsingToolbarLayout.1
            @Override // android.support.p025v4.view.OnApplyWindowInsetsListener
            /* renamed from: a */
            public WindowInsetsCompat mo3359a(View view, WindowInsetsCompat adVar) {
                return CollapsingToolbarLayout.this.m25330a(adVar);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            ViewCompat.m23678b(this, ViewCompat.m23658p((View) parent));
            if (this.f1158w == null) {
                this.f1158w = new C0173b();
            }
            ((AppBarLayout) parent).m25432a(this.f1158w);
            ViewCompat.m23659o(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.AbstractC0147c cVar = this.f1158w;
        if (cVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).m25423b(cVar);
        }
        super.onDetachedFromWindow();
    }

    /* renamed from: a */
    WindowInsetsCompat m25330a(WindowInsetsCompat adVar) {
        WindowInsetsCompat adVar2 = ViewCompat.m23658p(this) ? adVar : null;
        if (!ObjectsCompat.m24269a(this.f1139d, adVar2)) {
            this.f1139d = adVar2;
            requestLayout();
        }
        return adVar.m23764f();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m25324c();
        if (this.f1142g == null && (drawable = this.f1152q) != null && this.f1153r > 0) {
            drawable.mutate().setAlpha(this.f1153r);
            this.f1152q.draw(canvas);
        }
        if (this.f1150o && this.f1151p) {
            this.f1136a.m25085a(canvas);
        }
        if (this.f1137b != null && this.f1153r > 0) {
            WindowInsetsCompat adVar = this.f1139d;
            int b = adVar != null ? adVar.m23768b() : 0;
            if (b > 0) {
                this.f1137b.setBounds(0, -this.f1138c, getWidth(), b - this.f1138c);
                this.f1137b.mutate().setAlpha(this.f1153r);
                this.f1137b.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.f1152q == null || this.f1153r <= 0 || !m25323c(view)) {
            z = false;
        } else {
            this.f1152q.mutate().setAlpha(this.f1153r);
            this.f1152q.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.f1152q;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
    }

    /* renamed from: c */
    private void m25324c() {
        if (this.f1140e) {
            Toolbar toolbar = null;
            this.f1142g = null;
            this.f1143h = null;
            int i = this.f1141f;
            if (i != -1) {
                this.f1142g = (Toolbar) findViewById(i);
                Toolbar toolbar2 = this.f1142g;
                if (toolbar2 != null) {
                    this.f1143h = m25321d(toolbar2);
                }
            }
            if (this.f1142g == null) {
                int childCount = getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i2);
                    if (childAt instanceof Toolbar) {
                        toolbar = (Toolbar) childAt;
                        break;
                    }
                    i2++;
                }
                this.f1142g = toolbar;
            }
            m25322d();
            this.f1140e = false;
        }
    }

    /* renamed from: c */
    private boolean m25323c(View view) {
        View view2 = this.f1143h;
        if (view2 == null || view2 == this) {
            if (view == this.f1142g) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    private View m25321d(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return view;
    }

    /* renamed from: d */
    private void m25322d() {
        View view;
        if (!this.f1150o && (view = this.f1144i) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1144i);
            }
        }
        if (this.f1150o && this.f1142g != null) {
            if (this.f1144i == null) {
                this.f1144i = new View(getContext());
            }
            if (this.f1144i.getParent() == null) {
                this.f1142g.addView(this.f1144i, -1, -1);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m25324c();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        WindowInsetsCompat adVar = this.f1139d;
        int b = adVar != null ? adVar.m23768b() : 0;
        if (mode == 0 && b > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + b, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        WindowInsetsCompat adVar = this.f1139d;
        if (adVar != null) {
            int b = adVar.m23768b();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!ViewCompat.m23658p(childAt) && childAt.getTop() < b) {
                    ViewCompat.m23672e(childAt, b);
                }
            }
        }
        if (this.f1150o && (view = this.f1144i) != null) {
            boolean z2 = true;
            this.f1151p = ViewCompat.m23648z(view) && this.f1144i.getVisibility() == 0;
            if (this.f1151p) {
                if (ViewCompat.m23671f(this) != 1) {
                    z2 = false;
                }
                View view2 = this.f1143h;
                if (view2 == null) {
                    view2 = this.f1142g;
                }
                int b2 = m25325b(view2);
                DescendantOffsetUtils.m25053b(this, this.f1144i, this.f1149n);
                this.f1136a.m25077b(this.f1149n.left + (z2 ? this.f1142g.getTitleMarginEnd() : this.f1142g.getTitleMarginStart()), this.f1149n.top + b2 + this.f1142g.getTitleMarginTop(), this.f1149n.right + (z2 ? this.f1142g.getTitleMarginStart() : this.f1142g.getTitleMarginEnd()), (this.f1149n.bottom + b2) - this.f1142g.getTitleMarginBottom());
                this.f1136a.m25088a(z2 ? this.f1147l : this.f1145j, this.f1149n.top + this.f1146k, (i3 - i) - (z2 ? this.f1145j : this.f1147l), (i4 - i2) - this.f1148m);
                this.f1136a.m25062h();
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            m25329a(getChildAt(i6)).m24940a();
        }
        if (this.f1142g != null) {
            if (this.f1150o && TextUtils.isEmpty(this.f1136a.m25061i())) {
                setTitle(this.f1142g.getTitle());
            }
            View view3 = this.f1143h;
            if (view3 == null || view3 == this) {
                setMinimumHeight(m25319e(this.f1142g));
            } else {
                setMinimumHeight(m25319e(view3));
            }
        }
        m25326b();
    }

    /* renamed from: e */
    private static int m25319e(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: a */
    static ViewOffsetHelper m25329a(View view) {
        ViewOffsetHelper pVar = (ViewOffsetHelper) view.getTag(C0101a.C0106e.view_offset_helper);
        if (pVar != null) {
            return pVar;
        }
        ViewOffsetHelper pVar2 = new ViewOffsetHelper(view);
        view.setTag(C0101a.C0106e.view_offset_helper, pVar2);
        return pVar2;
    }

    public void setTitle(CharSequence charSequence) {
        this.f1136a.m25082a(charSequence);
        m25320e();
    }

    public CharSequence getTitle() {
        if (this.f1150o) {
            return this.f1136a.m25061i();
        }
        return null;
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.f1150o) {
            this.f1150o = z;
            m25320e();
            m25322d();
            requestLayout();
        }
    }

    public void setScrimsShown(boolean z) {
        m25327a(z, ViewCompat.m23651w(this) && !isInEditMode());
    }

    /* renamed from: a */
    public void m25327a(boolean z, boolean z2) {
        if (this.f1154s != z) {
            int i = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
            if (z2) {
                if (!z) {
                    i = 0;
                }
                m25331a(i);
            } else {
                if (!z) {
                    i = 0;
                }
                setScrimAlpha(i);
            }
            this.f1154s = z;
        }
    }

    /* renamed from: a */
    private void m25331a(int i) {
        m25324c();
        ValueAnimator valueAnimator = this.f1155t;
        if (valueAnimator == null) {
            this.f1155t = new ValueAnimator();
            this.f1155t.setDuration(this.f1156u);
            this.f1155t.setInterpolator(i > this.f1153r ? AnimationUtils.f824c : AnimationUtils.f825d);
            this.f1155t.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.CollapsingToolbarLayout.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                }
            });
        } else if (valueAnimator.isRunning()) {
            this.f1155t.cancel();
        }
        this.f1155t.setIntValues(this.f1153r, i);
        this.f1155t.start();
    }

    void setScrimAlpha(int i) {
        Toolbar toolbar;
        if (i != this.f1153r) {
            if (!(this.f1152q == null || (toolbar = this.f1142g) == null)) {
                ViewCompat.m23675d(toolbar);
            }
            this.f1153r = i;
            ViewCompat.m23675d(this);
        }
    }

    int getScrimAlpha() {
        return this.f1153r;
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f1152q;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f1152q = drawable3;
            Drawable drawable4 = this.f1152q;
            if (drawable4 != null) {
                drawable4.setBounds(0, 0, getWidth(), getHeight());
                this.f1152q.setCallback(this);
                this.f1152q.setAlpha(this.f1153r);
            }
            ViewCompat.m23675d(this);
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(ContextCompat.m24404a(getContext(), i));
    }

    public Drawable getContentScrim() {
        return this.f1152q;
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f1137b;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f1137b = drawable3;
            Drawable drawable4 = this.f1137b;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f1137b.setState(getDrawableState());
                }
                DrawableCompat.m24193b(this.f1137b, ViewCompat.m23671f(this));
                this.f1137b.setVisible(getVisibility() == 0, false);
                this.f1137b.setCallback(this);
                this.f1137b.setAlpha(this.f1153r);
            }
            ViewCompat.m23675d(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1137b;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f1152q;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        CollapsingTextHelper cVar = this.f1136a;
        if (cVar != null) {
            z |= cVar.m25081a(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1152q || drawable == this.f1137b;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f1137b;
        if (!(drawable == null || drawable.isVisible() == z)) {
            this.f1137b.setVisible(z, false);
        }
        Drawable drawable2 = this.f1152q;
        if (drawable2 != null && drawable2.isVisible() != z) {
            this.f1152q.setVisible(z, false);
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(ContextCompat.m24404a(getContext(), i));
    }

    public Drawable getStatusBarScrim() {
        return this.f1137b;
    }

    public void setCollapsedTitleTextAppearance(int i) {
        this.f1136a.m25071c(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.f1136a.m25086a(colorStateList);
    }

    public void setCollapsedTitleGravity(int i) {
        this.f1136a.m25078b(i);
    }

    public int getCollapsedTitleGravity() {
        return this.f1136a.m25073c();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.f1136a.m25068d(i);
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.f1136a.m25076b(colorStateList);
    }

    public void setExpandedTitleGravity(int i) {
        this.f1136a.m25090a(i);
    }

    public int getExpandedTitleGravity() {
        return this.f1136a.m25080b();
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.f1136a.m25083a(typeface);
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.f1136a.m25070d();
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.f1136a.m25075b(typeface);
    }

    public Typeface getExpandedTitleTypeface() {
        return this.f1136a.m25067e();
    }

    public int getExpandedTitleMarginStart() {
        return this.f1145j;
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f1145j = i;
        requestLayout();
    }

    public int getExpandedTitleMarginTop() {
        return this.f1146k;
    }

    public void setExpandedTitleMarginTop(int i) {
        this.f1146k = i;
        requestLayout();
    }

    public int getExpandedTitleMarginEnd() {
        return this.f1147l;
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.f1147l = i;
        requestLayout();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f1148m;
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.f1148m = i;
        requestLayout();
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.f1157v != i) {
            this.f1157v = i;
            m25326b();
        }
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.f1157v;
        if (i >= 0) {
            return i;
        }
        WindowInsetsCompat adVar = this.f1139d;
        int b = adVar != null ? adVar.m23768b() : 0;
        int j = ViewCompat.m23664j(this);
        if (j > 0) {
            return Math.min((j * 2) + b, getHeight());
        }
        return getHeight() / 3;
    }

    public void setScrimAnimationDuration(long j) {
        this.f1156u = j;
    }

    public long getScrimAnimationDuration() {
        return this.f1156u;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0172a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C0172a generateDefaultLayoutParams() {
        return new C0172a(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0172a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0172a(layoutParams);
    }

    /* renamed from: android.support.design.widget.CollapsingToolbarLayout$a */
    /* loaded from: classes.dex */
    public static class C0172a extends FrameLayout.LayoutParams {

        /* renamed from: a */
        int f1161a;

        /* renamed from: b */
        float f1162b;

        public C0172a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1161a = 0;
            this.f1162b = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0101a.C0110i.CollapsingToolbarLayout_Layout);
            this.f1161a = obtainStyledAttributes.getInt(C0101a.C0110i.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            m25318a(obtainStyledAttributes.getFloat(C0101a.C0110i.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            obtainStyledAttributes.recycle();
        }

        public C0172a(int i, int i2) {
            super(i, i2);
            this.f1161a = 0;
            this.f1162b = 0.5f;
        }

        public C0172a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1161a = 0;
            this.f1162b = 0.5f;
        }

        /* renamed from: a */
        public void m25318a(float f) {
            this.f1162b = f;
        }
    }

    /* renamed from: b */
    final void m25326b() {
        if (this.f1152q != null || this.f1137b != null) {
            setScrimsShown(getHeight() + this.f1138c < getScrimVisibleHeightTrigger());
        }
    }

    /* renamed from: b */
    final int m25325b(View view) {
        return ((getHeight() - m25329a(view).m24936c()) - view.getHeight()) - ((C0172a) view.getLayoutParams()).bottomMargin;
    }

    /* renamed from: e */
    private void m25320e() {
        setContentDescription(getTitle());
    }

    /* renamed from: android.support.design.widget.CollapsingToolbarLayout$b */
    /* loaded from: classes.dex */
    private class C0173b implements AppBarLayout.AbstractC0147c {
        C0173b() {
        }

        @Override // android.support.design.widget.AppBarLayout.AbstractC0145a
        /* renamed from: a */
        public void mo6485a(AppBarLayout appBarLayout, int i) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f1138c = i;
            int b = collapsingToolbarLayout.f1139d != null ? CollapsingToolbarLayout.this.f1139d.m23768b() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                C0172a aVar = (C0172a) childAt.getLayoutParams();
                ViewOffsetHelper a = CollapsingToolbarLayout.m25329a(childAt);
                switch (aVar.f1161a) {
                    case 1:
                        a.m24939a(C0300a.m24485a(-i, 0, CollapsingToolbarLayout.this.m25325b(childAt)));
                        break;
                    case 2:
                        a.m24939a(Math.round((-i) * aVar.f1162b));
                        break;
                }
            }
            CollapsingToolbarLayout.this.m25326b();
            if (CollapsingToolbarLayout.this.f1137b != null && b > 0) {
                ViewCompat.m23675d(CollapsingToolbarLayout.this);
            }
            CollapsingToolbarLayout.this.f1136a.m25093a(Math.abs(i) / ((CollapsingToolbarLayout.this.getHeight() - ViewCompat.m23664j(CollapsingToolbarLayout.this)) - b));
        }
    }
}
