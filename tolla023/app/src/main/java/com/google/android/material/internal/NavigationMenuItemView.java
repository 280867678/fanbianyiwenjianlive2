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
import p006b.p007a.C0871a;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2576e;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2579h;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements AbstractC0143n.AbstractC0144a {

    /* renamed from: v */
    private static final int[] f18973v = {16842912};

    /* renamed from: A */
    private FrameLayout f18974A;

    /* renamed from: B */
    private C0130i f18975B;

    /* renamed from: C */
    private ColorStateList f18976C;

    /* renamed from: D */
    private boolean f18977D;

    /* renamed from: G */
    private Drawable f18978G;

    /* renamed from: H */
    private final C1091a f18979H;

    /* renamed from: w */
    private int f18980w;

    /* renamed from: x */
    private boolean f18981x;

    /* renamed from: y */
    boolean f18982y;

    /* renamed from: z */
    private final CheckedTextView f18983z;

    /* renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    /* loaded from: classes.dex */
    class C4920a extends C1091a {
        C4920a() {
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            c1124c.m22764a0(NavigationMenuItemView.this.f18982y);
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
        C4920a c4920a = new C4920a();
        this.f18979H = c4920a;
        setOrientation(0);
        LayoutInflater.from(context).inflate(C2579h.f11123l, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(C2575d.f11015m));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(C2577f.f11082g);
        this.f18983z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C1158w.m22574n0(checkedTextView, c4920a);
    }

    /* renamed from: B */
    private void m10385B() {
        LinearLayoutCompat.C0183a c0183a;
        int i;
        if (m10382E()) {
            this.f18983z.setVisibility(8);
            FrameLayout frameLayout = this.f18974A;
            if (frameLayout == null) {
                return;
            }
            c0183a = (LinearLayoutCompat.C0183a) frameLayout.getLayoutParams();
            i = -1;
        } else {
            this.f18983z.setVisibility(0);
            FrameLayout frameLayout2 = this.f18974A;
            if (frameLayout2 == null) {
                return;
            }
            c0183a = (LinearLayoutCompat.C0183a) frameLayout2.getLayoutParams();
            i = -2;
        }
        ((ViewGroup.MarginLayoutParams) c0183a).width = i;
        this.f18974A.setLayoutParams(c0183a);
    }

    /* renamed from: C */
    private StateListDrawable m10384C() {
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(C0871a.f4238w, typedValue, true)) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(f18973v, new ColorDrawable(typedValue.data));
            stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            return stateListDrawable;
        }
        return null;
    }

    /* renamed from: E */
    private boolean m10382E() {
        return this.f18975B.getTitle() == null && this.f18975B.getIcon() == null && this.f18975B.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f18974A == null) {
                this.f18974A = (FrameLayout) ((ViewStub) findViewById(C2577f.f11080f)).inflate();
            }
            this.f18974A.removeAllViews();
            this.f18974A.addView(view);
        }
    }

    /* renamed from: D */
    public void m10383D() {
        FrameLayout frameLayout = this.f18974A;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f18983z.setCompoundDrawables(null, null, null, null);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: d */
    public boolean mo10381d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: e */
    public void mo10380e(C0130i c0130i, int i) {
        this.f18975B = c0130i;
        if (c0130i.getItemId() > 0) {
            setId(c0130i.getItemId());
        }
        setVisibility(c0130i.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            C1158w.m22566r0(this, m10384C());
        }
        setCheckable(c0130i.isCheckable());
        setChecked(c0130i.isChecked());
        setEnabled(c0130i.isEnabled());
        setTitle(c0130i.getTitle());
        setIcon(c0130i.getIcon());
        setActionView(c0130i.getActionView());
        setContentDescription(c0130i.getContentDescription());
        C0248i0.m26709a(this, c0130i.getTooltipText());
        m10385B();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    public C0130i getItemData() {
        return this.f18975B;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        C0130i c0130i = this.f18975B;
        if (c0130i != null && c0130i.isCheckable() && this.f18975B.isChecked()) {
            ViewGroup.mergeDrawableStates(onCreateDrawableState, f18973v);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f18982y != z) {
            this.f18982y = z;
            this.f18979H.mo22882l(this.f18983z, IjkMediaMeta.FF_PROFILE_H264_INTRA);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.f18983z.setChecked(z);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f18977D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = C0485a.m25572r(drawable).mutate();
                C0485a.m25575o(drawable, this.f18976C);
            }
            int i = this.f18980w;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f18981x) {
            if (this.f18978G == null) {
                Drawable m25628a = C0477f.m25628a(getResources(), C2576e.f11043h, getContext().getTheme());
                this.f18978G = m25628a;
                if (m25628a != null) {
                    int i2 = this.f18980w;
                    m25628a.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f18978G;
        }
        C0507i.m25462l(this.f18983z, drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.f18983z.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.f18980w = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIconTintList(ColorStateList colorStateList) {
        this.f18976C = colorStateList;
        this.f18977D = colorStateList != null;
        C0130i c0130i = this.f18975B;
        if (c0130i != null) {
            setIcon(c0130i.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.f18983z.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f18981x = z;
    }

    public void setTextAppearance(int i) {
        C0507i.m25457q(this.f18983z, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f18983z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f18983z.setText(charSequence);
    }
}
