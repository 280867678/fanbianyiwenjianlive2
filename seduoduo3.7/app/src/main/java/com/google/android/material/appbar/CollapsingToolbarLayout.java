package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0072R;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.lody.virtual.remote.InstalledAppInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: a */
    public static final int f22195a = C3162R.C3169style.Widget_Design_CollapsingToolbar;

    /* renamed from: A */
    public int f22196A;

    /* renamed from: B */
    public boolean f22197B;

    /* renamed from: C */
    public int f22198C;

    /* renamed from: D */
    public boolean f22199D;

    /* renamed from: b */
    public boolean f22200b;

    /* renamed from: c */
    public int f22201c;
    @Nullable

    /* renamed from: d */
    public ViewGroup f22202d;
    @Nullable

    /* renamed from: e */
    public View f22203e;

    /* renamed from: f */
    public View f22204f;

    /* renamed from: g */
    public int f22205g;

    /* renamed from: h */
    public int f22206h;

    /* renamed from: i */
    public int f22207i;

    /* renamed from: j */
    public int f22208j;

    /* renamed from: k */
    public final Rect f22209k;
    @NonNull

    /* renamed from: l */
    public final CollapsingTextHelper f22210l;
    @NonNull

    /* renamed from: m */
    public final ElevationOverlayProvider f22211m;

    /* renamed from: n */
    public boolean f22212n;

    /* renamed from: o */
    public boolean f22213o;
    @Nullable

    /* renamed from: p */
    public Drawable f22214p;
    @Nullable

    /* renamed from: q */
    public Drawable f22215q;

    /* renamed from: r */
    public int f22216r;

    /* renamed from: s */
    public boolean f22217s;

    /* renamed from: t */
    public ValueAnimator f22218t;

    /* renamed from: u */
    public long f22219u;

    /* renamed from: v */
    public int f22220v;

    /* renamed from: w */
    public AppBarLayout.OnOffsetChangedListener f22221w;

    /* renamed from: x */
    public int f22222x;

    /* renamed from: y */
    public int f22223y;
    @Nullable

    /* renamed from: z */
    public WindowInsetsCompat f22224z;

    /* loaded from: classes.dex */
    private class OffsetUpdateListener implements AppBarLayout.OnOffsetChangedListener {
        public OffsetUpdateListener() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        /* renamed from: a */
        public void mo8481a(AppBarLayout appBarLayout, int i) {
            int height;
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f22222x = i;
            WindowInsetsCompat windowInsetsCompat = collapsingToolbarLayout.f22224z;
            int j = windowInsetsCompat != null ? windowInsetsCompat.m39481j() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                ViewOffsetHelper e = CollapsingToolbarLayout.m21720e(childAt);
                int i3 = layoutParams.f22225a;
                if (i3 == 1) {
                    e.m21684b(MathUtils.m39902a(-i, 0, CollapsingToolbarLayout.this.m21724c(childAt)));
                } else if (i3 == 2) {
                    e.m21684b(Math.round((-i) * layoutParams.f22226b));
                }
            }
            CollapsingToolbarLayout.this.m21721e();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f22215q != null && j > 0) {
                ViewCompat.m39662O(collapsingToolbarLayout2);
            }
            int height2 = (CollapsingToolbarLayout.this.getHeight() - ViewCompat.m39590s(CollapsingToolbarLayout.this)) - j;
            float f = height2;
            CollapsingToolbarLayout.this.f22210l.m20612i(Math.min(1.0f, (height - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) / f));
            CollapsingToolbarLayout collapsingToolbarLayout3 = CollapsingToolbarLayout.this;
            collapsingToolbarLayout3.f22210l.m20634c(collapsingToolbarLayout3.f22222x + height2);
            CollapsingToolbarLayout.this.f22210l.m20614h(Math.abs(i) / f);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TitleCollapseMode {
    }

    public CollapsingToolbarLayout(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    /* renamed from: e */
    public static ViewOffsetHelper m21720e(@NonNull View view) {
        ViewOffsetHelper viewOffsetHelper = (ViewOffsetHelper) view.getTag(C3162R.C3166id.view_offset_helper);
        if (viewOffsetHelper != null) {
            return viewOffsetHelper;
        }
        ViewOffsetHelper viewOffsetHelper2 = new ViewOffsetHelper(view);
        view.setTag(C3162R.C3166id.view_offset_helper, viewOffsetHelper2);
        return viewOffsetHelper2;
    }

    /* renamed from: f */
    public static boolean m21718f(View view) {
        return (view instanceof Toolbar) || (Build.VERSION.SDK_INT >= 21 && (view instanceof android.widget.Toolbar));
    }

    /* renamed from: a */
    public WindowInsetsCompat m21731a(@NonNull WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.m39594o(this) ? windowInsetsCompat : null;
        if (!ObjectsCompat.m39792a(this.f22224z, windowInsetsCompat2)) {
            this.f22224z = windowInsetsCompat2;
            requestLayout();
        }
        return windowInsetsCompat.m39488c();
    }

    /* renamed from: b */
    public final boolean m21727b() {
        return this.f22223y == 1;
    }

    /* renamed from: c */
    public final int m21724c(@NonNull View view) {
        return ((getHeight() - m21720e(view).m21685b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: d */
    public final void m21723d() {
        View view;
        if (!this.f22212n && (view = this.f22204f) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f22204f);
            }
        }
        if (this.f22212n && this.f22202d != null) {
            if (this.f22204f == null) {
                this.f22204f = new View(getContext());
            }
            if (this.f22204f.getParent() == null) {
                this.f22202d.addView(this.f22204f, -1, -1);
            }
        }
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m21737a();
        if (this.f22202d == null && (drawable = this.f22214p) != null && this.f22216r > 0) {
            drawable.mutate().setAlpha(this.f22216r);
            this.f22214p.draw(canvas);
        }
        if (this.f22212n && this.f22213o) {
            if (this.f22202d == null || this.f22214p == null || this.f22216r <= 0 || !m21727b() || this.f22210l.m20602p() >= this.f22210l.m20601q()) {
                this.f22210l.m20659a(canvas);
            } else {
                int save = canvas.save();
                canvas.clipRect(this.f22214p.getBounds(), Region.Op.DIFFERENCE);
                this.f22210l.m20659a(canvas);
                canvas.restoreToCount(save);
            }
        }
        if (this.f22215q != null && this.f22216r > 0) {
            WindowInsetsCompat windowInsetsCompat = this.f22224z;
            int j = windowInsetsCompat != null ? windowInsetsCompat.m39481j() : 0;
            if (j > 0) {
                this.f22215q.setBounds(0, -this.f22222x, getWidth(), j - this.f22222x);
                this.f22215q.mutate().setAlpha(this.f22216r);
                this.f22215q.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.f22214p == null || this.f22216r <= 0 || !m21717g(view)) {
            z = false;
        } else {
            m21733a(this.f22214p, view, getWidth(), getHeight());
            this.f22214p.mutate().setAlpha(this.f22216r);
            this.f22214p.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f22215q;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f22214p;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        CollapsingTextHelper collapsingTextHelper = this.f22210l;
        if (collapsingTextHelper != null) {
            z |= collapsingTextHelper.m20649a(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    /* renamed from: g */
    public final boolean m21717g(View view) {
        View view2 = this.f22203e;
        if (view2 == null || view2 == this) {
            if (view == this.f22202d) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    public int getCollapsedTitleGravity() {
        return this.f22210l.m20618g();
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        return this.f22210l.m20613i();
    }

    @Nullable
    public Drawable getContentScrim() {
        return this.f22214p;
    }

    public int getExpandedTitleGravity() {
        return this.f22210l.m20605m();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f22208j;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f22207i;
    }

    public int getExpandedTitleMarginStart() {
        return this.f22205g;
    }

    public int getExpandedTitleMarginTop() {
        return this.f22206h;
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        return this.f22210l.m20603o();
    }

    public int getHyphenationFrequency() {
        return this.f22210l.m20600r();
    }

    public int getLineCount() {
        return this.f22210l.m20599s();
    }

    public float getLineSpacingAdd() {
        return this.f22210l.m20598t();
    }

    public float getLineSpacingMultiplier() {
        return this.f22210l.m20597u();
    }

    public int getMaxLines() {
        return this.f22210l.m20596v();
    }

    public int getScrimAlpha() {
        return this.f22216r;
    }

    public long getScrimAnimationDuration() {
        return this.f22219u;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.f22220v;
        if (i >= 0) {
            return i + this.f22196A + this.f22198C;
        }
        WindowInsetsCompat windowInsetsCompat = this.f22224z;
        int j = windowInsetsCompat != null ? windowInsetsCompat.m39481j() : 0;
        int s = ViewCompat.m39590s(this);
        if (s > 0) {
            return Math.min((s * 2) + j, getHeight());
        }
        return getHeight() / 3;
    }

    @Nullable
    public Drawable getStatusBarScrim() {
        return this.f22215q;
    }

    @Nullable
    public CharSequence getTitle() {
        if (this.f22212n) {
            return this.f22210l.m20595w();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f22223y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            m21730a(appBarLayout);
            ViewCompat.m39620b(this, ViewCompat.m39594o(appBarLayout));
            if (this.f22221w == null) {
                this.f22221w = new OffsetUpdateListener();
            }
            appBarLayout.m21792a(this.f22221w);
            ViewCompat.m39661P(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.OnOffsetChangedListener onOffsetChangedListener = this.f22221w;
        if (onOffsetChangedListener != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).m21784b(onOffsetChangedListener);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        WindowInsetsCompat windowInsetsCompat = this.f22224z;
        if (windowInsetsCompat != null) {
            int j = windowInsetsCompat.m39481j();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!ViewCompat.m39594o(childAt) && childAt.getTop() < j) {
                    ViewCompat.m39609e(childAt, j);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            m21720e(getChildAt(i6)).m21682d();
        }
        m21735a(i, i2, i3, i4, false);
        m21719f();
        m21721e();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            m21720e(getChildAt(i7)).m21687a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        m21737a();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        WindowInsetsCompat windowInsetsCompat = this.f22224z;
        int j = windowInsetsCompat != null ? windowInsetsCompat.m39481j() : 0;
        if ((mode == 0 || this.f22197B) && j > 0) {
            this.f22196A = j;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + j, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
        }
        if (this.f22199D && this.f22210l.m20596v() > 1) {
            m21719f();
            m21735a(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int s = this.f22210l.m20599s();
            if (s > 1) {
                this.f22198C = Math.round(this.f22210l.m20607l()) * (s - 1);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.f22198C, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
            }
        }
        if (this.f22202d != null) {
            View view = this.f22203e;
            if (view == null || view == this) {
                setMinimumHeight(m21726b(this.f22202d));
            } else {
                setMinimumHeight(m21726b(view));
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.f22214p;
        if (drawable != null) {
            m21734a(drawable, i, i2);
        }
    }

    public void setCollapsedTitleGravity(int i) {
        this.f22210l.m20646b(i);
    }

    public void setCollapsedTitleTextAppearance(@StyleRes int i) {
        this.f22210l.m20666a(i);
    }

    public void setCollapsedTitleTextColor(@ColorInt int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTypeface(@Nullable Typeface typeface) {
        this.f22210l.m20654a(typeface);
    }

    public void setContentScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f22214p;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f22214p = drawable3;
            Drawable drawable4 = this.f22214p;
            if (drawable4 != null) {
                m21734a(drawable4, getWidth(), getHeight());
                this.f22214p.setCallback(this);
                this.f22214p.setAlpha(this.f22216r);
            }
            ViewCompat.m39662O(this);
        }
    }

    public void setContentScrimColor(@ColorInt int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(@DrawableRes int i) {
        setContentScrim(ContextCompat.m40140c(getContext(), i));
    }

    public void setExpandedTitleColor(@ColorInt int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.f22210l.m20623e(i);
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.f22208j = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.f22207i = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f22205g = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.f22206h = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(@StyleRes int i) {
        this.f22210l.m20628d(i);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f22210l.m20633c(colorStateList);
    }

    public void setExpandedTitleTypeface(@Nullable Typeface typeface) {
        this.f22210l.m20632c(typeface);
    }

    public void setExtraMultilineHeightEnabled(boolean z) {
        this.f22199D = z;
    }

    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.f22197B = z;
    }

    public void setHyphenationFrequency(int i) {
        this.f22210l.m20619f(i);
    }

    public void setLineSpacingAdd(float f) {
        this.f22210l.m20608k(f);
    }

    public void setLineSpacingMultiplier(@FloatRange(from = 0.0d) float f) {
        this.f22210l.m20606l(f);
    }

    public void setMaxLines(int i) {
        this.f22210l.m20616g(i);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.f22210l.m20626d(z);
    }

    public void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.f22216r) {
            if (!(this.f22214p == null || (viewGroup = this.f22202d) == null)) {
                ViewCompat.m39662O(viewGroup);
            }
            this.f22216r = i;
            ViewCompat.m39662O(this);
        }
    }

    public void setScrimAnimationDuration(@IntRange(from = 0) long j) {
        this.f22219u = j;
    }

    public void setScrimVisibleHeightTrigger(@IntRange(from = 0) int i) {
        if (this.f22220v != i) {
            this.f22220v = i;
            m21721e();
        }
    }

    public void setScrimsShown(boolean z) {
        m21728a(z, ViewCompat.m39666K(this) && !isInEditMode());
    }

    public void setStatusBarScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f22215q;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f22215q = drawable3;
            Drawable drawable4 = this.f22215q;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f22215q.setState(getDrawableState());
                }
                DrawableCompat.m39968a(this.f22215q, ViewCompat.m39591r(this));
                this.f22215q.setVisible(getVisibility() == 0, false);
                this.f22215q.setCallback(this);
                this.f22215q.setAlpha(this.f22216r);
            }
            ViewCompat.m39662O(this);
        }
    }

    public void setStatusBarScrimColor(@ColorInt int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(@DrawableRes int i) {
        setStatusBarScrim(ContextCompat.m40140c(getContext(), i));
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.f22210l.m20638b(charSequence);
        m21725c();
    }

    public void setTitleCollapseMode(int i) {
        this.f22223y = i;
        boolean b = m21727b();
        this.f22210l.m20631c(b);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            m21730a((AppBarLayout) parent);
        }
        if (b && this.f22214p == null) {
            setContentScrimColor(this.f22211m.m20861b(getResources().getDimension(C3162R.dimen.design_appbar_elevation)));
        }
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.f22212n) {
            this.f22212n = z;
            m21725c();
            m21723d();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f22215q;
        if (!(drawable == null || drawable.isVisible() == z)) {
            this.f22215q.setVisible(z, false);
        }
        Drawable drawable2 = this.f22214p;
        if (drawable2 != null && drawable2.isVisible() != z) {
            this.f22214p.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f22214p || drawable == this.f22215q;
    }

    public CollapsingToolbarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.collapsingToolbarLayoutStyle);
    }

    /* renamed from: b */
    public static int m21726b(@NonNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: f */
    public final void m21719f() {
        if (this.f22202d != null && this.f22212n && TextUtils.isEmpty(this.f22210l.m20595w())) {
            setTitle(m21722d(this.f22202d));
        }
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f22210l.m20643b(colorStateList);
    }

    public CollapsingToolbarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22195a), attributeSet, i);
        this.f22200b = true;
        this.f22209k = new Rect();
        this.f22220v = -1;
        this.f22196A = 0;
        this.f22198C = 0;
        Context context2 = getContext();
        this.f22210l = new CollapsingTextHelper(this);
        this.f22210l.m20644b(AnimationUtils.f22136e);
        this.f22210l.m20626d(false);
        this.f22211m = new ElevationOverlayProvider(context2);
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.CollapsingToolbarLayout, i, f22195a, new int[0]);
        this.f22210l.m20623e(c.getInt(C3162R.styleable.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        this.f22210l.m20646b(c.getInt(C3162R.styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = c.getDimensionPixelSize(C3162R.styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.f22208j = dimensionPixelSize;
        this.f22207i = dimensionPixelSize;
        this.f22206h = dimensionPixelSize;
        this.f22205g = dimensionPixelSize;
        if (c.hasValue(C3162R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.f22205g = c.getDimensionPixelSize(C3162R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (c.hasValue(C3162R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.f22207i = c.getDimensionPixelSize(C3162R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (c.hasValue(C3162R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.f22206h = c.getDimensionPixelSize(C3162R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (c.hasValue(C3162R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.f22208j = c.getDimensionPixelSize(C3162R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.f22212n = c.getBoolean(C3162R.styleable.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(c.getText(C3162R.styleable.CollapsingToolbarLayout_title));
        this.f22210l.m20628d(C3162R.C3169style.TextAppearance_Design_CollapsingToolbar_Expanded);
        this.f22210l.m20666a(C0072R.C0079style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (c.hasValue(C3162R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            this.f22210l.m20628d(c.getResourceId(C3162R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (c.hasValue(C3162R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            this.f22210l.m20666a(c.getResourceId(C3162R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        this.f22220v = c.getDimensionPixelSize(C3162R.styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        if (c.hasValue(C3162R.styleable.CollapsingToolbarLayout_maxLines)) {
            this.f22210l.m20616g(c.getInt(C3162R.styleable.CollapsingToolbarLayout_maxLines, 1));
        }
        this.f22219u = c.getInt(C3162R.styleable.CollapsingToolbarLayout_scrimAnimationDuration, IjkMediaCodecInfo.RANK_LAST_CHANCE);
        setContentScrim(c.getDrawable(C3162R.styleable.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(c.getDrawable(C3162R.styleable.CollapsingToolbarLayout_statusBarScrim));
        setTitleCollapseMode(c.getInt(C3162R.styleable.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.f22201c = c.getResourceId(C3162R.styleable.CollapsingToolbarLayout_toolbarId, -1);
        this.f22197B = c.getBoolean(C3162R.styleable.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
        this.f22199D = c.getBoolean(C3162R.styleable.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
        c.recycle();
        setWillNotDraw(false);
        ViewCompat.m39640a(this, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.appbar.CollapsingToolbarLayout.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* renamed from: a */
            public WindowInsetsCompat mo19878a(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
                return CollapsingToolbarLayout.this.m21731a(windowInsetsCompat);
            }
        });
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: c */
    public final void m21725c() {
        setContentDescription(getTitle());
    }

    /* renamed from: e */
    public final void m21721e() {
        if (this.f22214p != null || this.f22215q != null) {
            setScrimsShown(getHeight() + this.f22222x < getScrimVisibleHeightTrigger());
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    /* renamed from: a */
    public final void m21730a(AppBarLayout appBarLayout) {
        if (m21727b()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    /* renamed from: a */
    public final void m21734a(@NonNull Drawable drawable, int i, int i2) {
        m21733a(drawable, this.f22202d, i, i2);
    }

    /* renamed from: a */
    public final void m21733a(@NonNull Drawable drawable, @Nullable View view, int i, int i2) {
        if (m21727b() && view != null && this.f22212n) {
            i2 = view.getBottom();
        }
        drawable.setBounds(0, 0, i, i2);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends FrameLayout.LayoutParams {

        /* renamed from: a */
        public int f22225a;

        /* renamed from: b */
        public float f22226b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f22225a = 0;
            this.f22226b = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3162R.styleable.CollapsingToolbarLayout_Layout);
            this.f22225a = obtainStyledAttributes.getInt(C3162R.styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            m21716a(obtainStyledAttributes.getFloat(C3162R.styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m21716a(float f) {
            this.f22226b = f;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f22225a = 0;
            this.f22226b = 0.5f;
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f22225a = 0;
            this.f22226b = 0.5f;
        }
    }

    /* renamed from: d */
    public static CharSequence m21722d(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (Build.VERSION.SDK_INT < 21 || !(view instanceof android.widget.Toolbar)) {
            return null;
        }
        return ((android.widget.Toolbar) view).getTitle();
    }

    /* renamed from: a */
    public final void m21737a() {
        if (this.f22200b) {
            ViewGroup viewGroup = null;
            this.f22202d = null;
            this.f22203e = null;
            int i = this.f22201c;
            if (i != -1) {
                this.f22202d = (ViewGroup) findViewById(i);
                ViewGroup viewGroup2 = this.f22202d;
                if (viewGroup2 != null) {
                    this.f22203e = m21732a(viewGroup2);
                }
            }
            if (this.f22202d == null) {
                int childCount = getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i2);
                    if (m21718f(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                    i2++;
                }
                this.f22202d = viewGroup;
            }
            m21723d();
            this.f22200b = false;
        }
    }

    @NonNull
    /* renamed from: a */
    public final View m21732a(@NonNull View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return view;
    }

    /* renamed from: a */
    public final void m21735a(int i, int i2, int i3, int i4, boolean z) {
        View view;
        if (this.f22212n && (view = this.f22204f) != null) {
            boolean z2 = false;
            this.f22213o = ViewCompat.m39667J(view) && this.f22204f.getVisibility() == 0;
            if (this.f22213o || z) {
                if (ViewCompat.m39591r(this) == 1) {
                    z2 = true;
                }
                m21729a(z2);
                this.f22210l.m20645b(z2 ? this.f22207i : this.f22205g, this.f22209k.top + this.f22206h, (i3 - i) - (z2 ? this.f22205g : this.f22207i), (i4 - i2) - this.f22208j);
                this.f22210l.m20637b(z);
            }
        }
    }

    /* renamed from: a */
    public final void m21729a(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.f22203e;
        if (view == null) {
            view = this.f22202d;
        }
        int c = m21724c(view);
        DescendantOffsetUtils.m20590a(this, this.f22204f, this.f22209k);
        ViewGroup viewGroup = this.f22202d;
        int i4 = 0;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            i4 = toolbar.getTitleMarginStart();
            i2 = toolbar.getTitleMarginEnd();
            i = toolbar.getTitleMarginTop();
            i3 = toolbar.getTitleMarginBottom();
        } else if (Build.VERSION.SDK_INT < 24 || !(viewGroup instanceof android.widget.Toolbar)) {
            i3 = 0;
            i2 = 0;
            i = 0;
        } else {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            i4 = toolbar2.getTitleMarginStart();
            i2 = toolbar2.getTitleMarginEnd();
            i = toolbar2.getTitleMarginTop();
            i3 = toolbar2.getTitleMarginBottom();
        }
        CollapsingTextHelper collapsingTextHelper = this.f22210l;
        int i5 = this.f22209k.left + (z ? i2 : i4);
        Rect rect = this.f22209k;
        int i6 = rect.top + c + i;
        int i7 = rect.right;
        if (z) {
            i2 = i4;
        }
        collapsingTextHelper.m20662a(i5, i6, i7 - i2, (this.f22209k.bottom + c) - i3);
    }

    /* renamed from: a */
    public void m21728a(boolean z, boolean z2) {
        if (this.f22217s != z) {
            int i = 255;
            if (z2) {
                if (!z) {
                    i = 0;
                }
                m21736a(i);
            } else {
                if (!z) {
                    i = 0;
                }
                setScrimAlpha(i);
            }
            this.f22217s = z;
        }
    }

    /* renamed from: a */
    public final void m21736a(int i) {
        m21737a();
        ValueAnimator valueAnimator = this.f22218t;
        if (valueAnimator == null) {
            this.f22218t = new ValueAnimator();
            this.f22218t.setDuration(this.f22219u);
            this.f22218t.setInterpolator(i > this.f22216r ? AnimationUtils.f22134c : AnimationUtils.f22135d);
            this.f22218t.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.CollapsingToolbarLayout.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator2) {
                    CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                }
            });
        } else if (valueAnimator.isRunning()) {
            this.f22218t.cancel();
        }
        this.f22218t.setIntValues(this.f22216r, i);
        this.f22218t.start();
    }
}
