package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.AbstractC0143n;
import androidx.appcompat.view.menu.C0130i;
import androidx.appcompat.widget.C0248i0;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.p005d.C0477f;
import androidx.core.graphics.drawable.C0485a;
import androidx.core.widget.C0507i;
import p006b.p007a.C0863a;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2552e;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2555h;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements AbstractC0143n.AbstractC0144a {

    /* renamed from: v */
    private static final int[] f18800v = {16842912};

    /* renamed from: A */
    private FrameLayout f18801A;

    /* renamed from: B */
    private C0130i f18802B;

    /* renamed from: C */
    private ColorStateList f18803C;

    /* renamed from: D */
    private boolean f18804D;

    /* renamed from: G */
    private Drawable f18805G;

    /* renamed from: H */
    private final C1083a f18806H;

    /* renamed from: w */
    private int f18807w;

    /* renamed from: x */
    private boolean f18808x;

    /* renamed from: y */
    boolean f18809y;

    /* renamed from: z */
    private final CheckedTextView f18810z;

    /* renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    /* loaded from: classes.dex */
    class C4847a extends C1083a {
        C4847a() {
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            c1116c.m21719a0(NavigationMenuItemView.this.f18809y);
        }
    }

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C4847a c4847a = new C4847a();
        this.f18806H = c4847a;
        setOrientation(0);
        LayoutInflater.from(context).inflate(C2555h.f11095l, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(C2551d.f10987m));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(C2553f.f11054g);
        this.f18810z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C1150w.m21529n0(checkedTextView, c4847a);
    }

    /* renamed from: B */
    private void m9475B() {
        LinearLayoutCompat.C0183a c0183a;
        int i;
        if (m9472E()) {
            this.f18810z.setVisibility(8);
            FrameLayout frameLayout = this.f18801A;
            if (frameLayout == null) {
                return;
            }
            c0183a = (LinearLayoutCompat.C0183a) frameLayout.getLayoutParams();
            i = -1;
        } else {
            this.f18810z.setVisibility(0);
            FrameLayout frameLayout2 = this.f18801A;
            if (frameLayout2 == null) {
                return;
            }
            c0183a = (LinearLayoutCompat.C0183a) frameLayout2.getLayoutParams();
            i = -2;
        }
        ((ViewGroup.MarginLayoutParams) c0183a).width = i;
        this.f18801A.setLayoutParams(c0183a);
    }

    /* renamed from: C */
    private StateListDrawable m9474C() {
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(C0863a.f4253w, typedValue, true)) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(f18800v, new ColorDrawable(typedValue.data));
            stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            return stateListDrawable;
        }
        return null;
    }

    /* renamed from: E */
    private boolean m9472E() {
        return this.f18802B.getTitle() == null && this.f18802B.getIcon() == null && this.f18802B.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f18801A == null) {
                this.f18801A = (FrameLayout) ((ViewStub) findViewById(C2553f.f11052f)).inflate();
            }
            this.f18801A.removeAllViews();
            this.f18801A.addView(view);
        }
    }

    /* renamed from: D */
    public void m9473D() {
        FrameLayout frameLayout = this.f18801A;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f18810z.setCompoundDrawables(null, null, null, null);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: d */
    public boolean mo9471d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: e */
    public void mo9470e(C0130i c0130i, int i) {
        this.f18802B = c0130i;
        if (c0130i.getItemId() > 0) {
            setId(c0130i.getItemId());
        }
        setVisibility(c0130i.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            C1150w.m21521r0(this, m9474C());
        }
        setCheckable(c0130i.isCheckable());
        setChecked(c0130i.isChecked());
        setEnabled(c0130i.isEnabled());
        setTitle(c0130i.getTitle());
        setIcon(c0130i.getIcon());
        setActionView(c0130i.getActionView());
        setContentDescription(c0130i.getContentDescription());
        C0248i0.m25674a(this, c0130i.getTooltipText());
        m9475B();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    public C0130i getItemData() {
        return this.f18802B;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        C0130i c0130i = this.f18802B;
        if (c0130i != null && c0130i.isCheckable() && this.f18802B.isChecked()) {
            ViewGroup.mergeDrawableStates(onCreateDrawableState, f18800v);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f18809y != z) {
            this.f18809y = z;
            this.f18806H.mo21837l(this.f18810z, IjkMediaMeta.FF_PROFILE_H264_INTRA);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.f18810z.setChecked(z);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f18804D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = C0485a.m24537r(drawable).mutate();
                C0485a.m24540o(drawable, this.f18803C);
            }
            int i = this.f18807w;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f18808x) {
            if (this.f18805G == null) {
                Drawable m24593a = C0477f.m24593a(getResources(), C2552e.f11015h, getContext().getTheme());
                this.f18805G = m24593a;
                if (m24593a != null) {
                    int i2 = this.f18807w;
                    m24593a.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f18805G;
        }
        C0507i.m24427l(this.f18810z, drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.f18810z.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.f18807w = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIconTintList(ColorStateList colorStateList) {
        this.f18803C = colorStateList;
        this.f18804D = colorStateList != null;
        C0130i c0130i = this.f18802B;
        if (c0130i != null) {
            setIcon(c0130i.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.f18810z.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f18808x = z;
    }

    public void setTextAppearance(int i) {
        C0507i.m24422q(this.f18810z, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f18810z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f18810z.setText(charSequence);
    }
}
