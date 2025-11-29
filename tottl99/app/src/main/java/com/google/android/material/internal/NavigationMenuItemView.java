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
import androidx.appcompat.view.menu.AbstractC0133n;
import androidx.appcompat.view.menu.C0120i;
import androidx.appcompat.widget.C0237i0;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.p005d.C0466f;
import androidx.core.graphics.drawable.C0474a;
import androidx.core.widget.C0496i;
import p006b.p007a.C0845a;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2534e;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2537h;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements AbstractC0133n.AbstractC0134a {

    /* renamed from: v */
    private static final int[] f18787v = {16842912};

    /* renamed from: A */
    private FrameLayout f18788A;

    /* renamed from: B */
    private C0120i f18789B;

    /* renamed from: C */
    private ColorStateList f18790C;

    /* renamed from: D */
    private boolean f18791D;

    /* renamed from: G */
    private Drawable f18792G;

    /* renamed from: H */
    private final C1065a f18793H;

    /* renamed from: w */
    private int f18794w;

    /* renamed from: x */
    private boolean f18795x;

    /* renamed from: y */
    boolean f18796y;

    /* renamed from: z */
    private final CheckedTextView f18797z;

    /* renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    /* loaded from: classes.dex */
    class C4823a extends C1065a {
        C4823a() {
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            c1098c.mo6014a0(NavigationMenuItemView.this.f18796y);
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
        C4823a c4823a = new C4823a();
        this.f18793H = c4823a;
        setOrientation(0);
        LayoutInflater.from(context).inflate(C2537h.f11089l, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(C2533d.f10981m));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(C2535f.f11048g);
        this.f18797z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C1132w.m6319n0(checkedTextView, c4823a);
    }

    /* renamed from: B */
    private void m21541B() {
        LinearLayoutCompat.C0172a c0172a;
        int i;
        if (m21543E()) {
            this.f18797z.setVisibility(8);
            FrameLayout frameLayout = this.f18788A;
            if (frameLayout == null) {
                return;
            }
            c0172a = (LinearLayoutCompat.C0172a) frameLayout.getLayoutParams();
            i = -1;
        } else {
            this.f18797z.setVisibility(0);
            FrameLayout frameLayout2 = this.f18788A;
            if (frameLayout2 == null) {
                return;
            }
            c0172a = (LinearLayoutCompat.C0172a) frameLayout2.getLayoutParams();
            i = -2;
        }
        ((ViewGroup.MarginLayoutParams) c0172a).width = i;
        this.f18788A.setLayoutParams(c0172a);
    }

    /* renamed from: C */
    private StateListDrawable m21542C() {
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(C0845a.f4247w, typedValue, true)) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(f18787v, new ColorDrawable(typedValue.data));
            stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            return stateListDrawable;
        }
        return null;
    }

    /* renamed from: E */
    private boolean m21543E() {
        return this.f18789B.getTitle() == null && this.f18789B.getIcon() == null && this.f18789B.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f18788A == null) {
                this.f18788A = (FrameLayout) ((ViewStub) findViewById(C2535f.f11046f)).inflate();
            }
            this.f18788A.removeAllViews();
            this.f18788A.addView(view);
        }
    }

    /* renamed from: D */
    public void mo17452D() {
        FrameLayout frameLayout = this.f18788A;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f18797z.setCompoundDrawables(null, null, null, null);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    /* renamed from: d */
    public boolean mo442d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    /* renamed from: e */
    public void mo443e(C0120i c0120i, int i) {
        this.f18789B = c0120i;
        if (c0120i.getItemId() > 0) {
            setId(c0120i.getItemId());
        }
        setVisibility(c0120i.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            C1132w.m6327r0(this, m21542C());
        }
        setCheckable(c0120i.isCheckable());
        setChecked(c0120i.isChecked());
        setEnabled(c0120i.isEnabled());
        setTitle(c0120i.getTitle());
        setIcon(c0120i.getIcon());
        setActionView(c0120i.getActionView());
        setContentDescription(c0120i.getContentDescription());
        C0237i0.m1265a(this, c0120i.getTooltipText());
        m21541B();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    public C0120i getItemData() {
        return this.f18789B;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        C0120i c0120i = this.f18789B;
        if (c0120i != null && c0120i.isCheckable() && this.f18789B.isChecked()) {
            ViewGroup.mergeDrawableStates(onCreateDrawableState, f18787v);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f18796y != z) {
            this.f18796y = z;
            this.f18793H.mo4556l(this.f18797z, IjkMediaMeta.FF_PROFILE_H264_INTRA);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.f18797z.setChecked(z);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f18791D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = C0474a.m2578r(drawable).mutate();
                C0474a.m2575o(drawable, this.f18790C);
            }
            int i = this.f18794w;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f18795x) {
            if (this.f18792G == null) {
                Drawable m2520a = C0466f.m2520a(getResources(), C2534e.f11009h, getContext().getTheme());
                this.f18792G = m2520a;
                if (m2520a != null) {
                    int i2 = this.f18794w;
                    m2520a.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f18792G;
        }
        C0496i.m2703l(this.f18797z, drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.f18797z.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.f18794w = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIconTintList(ColorStateList colorStateList) {
        this.f18790C = colorStateList;
        this.f18791D = colorStateList != null;
        C0120i c0120i = this.f18789B;
        if (c0120i != null) {
            setIcon(c0120i.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.f18797z.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f18795x = z;
    }

    public void setTextAppearance(int i) {
        C0496i.m2708q(this.f18797z, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f18797z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f18797z.setText(charSequence);
    }
}
