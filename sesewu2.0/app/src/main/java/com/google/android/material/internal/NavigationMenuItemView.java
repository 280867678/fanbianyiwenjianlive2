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
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuView;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements MenuView.AbstractC3582a {

    /* renamed from: P */
    public static final int[] f2267P = {16842912};

    /* renamed from: A */
    public MenuItemImpl f2268A;

    /* renamed from: B */
    public ColorStateList f2269B;

    /* renamed from: C */
    public boolean f2270C;

    /* renamed from: D */
    public Drawable f2271D;

    /* renamed from: O */
    public final AccessibilityDelegateCompat f2272O;

    /* renamed from: v */
    public int f2273v;

    /* renamed from: w */
    public boolean f2274w;

    /* renamed from: x */
    public boolean f2275x;

    /* renamed from: y */
    public final CheckedTextView f2276y;

    /* renamed from: z */
    public FrameLayout f2277z;

    /* renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    /* loaded from: classes.dex */
    public class C0402a extends AccessibilityDelegateCompat {
        public C0402a() {
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
            bVar.f16854a.setCheckable(NavigationMenuItemView.this.f2275x);
        }
    }

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f2277z == null) {
                this.f2277z = (FrameLayout) ((ViewStub) findViewById(R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.f2277z.removeAllViews();
            this.f2277z.addView(view);
        }
    }

    @Override // tencent.p457o.MenuView.AbstractC3582a
    /* renamed from: d */
    public void mo6624d(MenuItemImpl iVar, int i) {
        StateListDrawable stateListDrawable;
        this.f2268A = iVar;
        int i2 = iVar.f15157a;
        if (i2 > 0) {
            setId(i2);
        }
        setVisibility(iVar.isVisible() ? 0 : 8);
        boolean z = true;
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f2267P, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            setBackground(stateListDrawable);
        }
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setTitle(iVar.f15161e);
        setIcon(iVar.getIcon());
        setActionView(iVar.getActionView());
        setContentDescription(iVar.f15173q);
        setTooltipText(iVar.f15174r);
        MenuItemImpl iVar2 = this.f2268A;
        if (!(iVar2.f15161e == null && iVar2.getIcon() == null && this.f2268A.getActionView() != null)) {
            z = false;
        }
        if (z) {
            this.f2276y.setVisibility(8);
            FrameLayout frameLayout = this.f2277z;
            if (frameLayout != null) {
                LinearLayoutCompat.C0055a aVar = (LinearLayoutCompat.C0055a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f2277z.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.f2276y.setVisibility(0);
        FrameLayout frameLayout2 = this.f2277z;
        if (frameLayout2 != null) {
            LinearLayoutCompat.C0055a aVar2 = (LinearLayoutCompat.C0055a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f2277z.setLayoutParams(aVar2);
        }
    }

    @Override // tencent.p457o.MenuView.AbstractC3582a
    public MenuItemImpl getItemData() {
        return this.f2268A;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl iVar = this.f2268A;
        if (iVar != null && iVar.isCheckable() && this.f2268A.isChecked()) {
            ViewGroup.mergeDrawableStates(onCreateDrawableState, f2267P);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f2275x != z) {
            this.f2275x = z;
            this.f2272O.mo6603h(this.f2276y, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.f2276y.setChecked(z);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f2270C) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.f2269B);
            }
            int i = this.f2273v;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f2274w) {
            if (this.f2271D == null) {
                Drawable drawable2 = getResources().getDrawable(R.drawable.navigation_empty_icon, getContext().getTheme());
                this.f2271D = drawable2;
                if (drawable2 != null) {
                    int i2 = this.f2273v;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f2271D;
        }
        this.f2276y.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.f2276y.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.f2273v = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f2269B = colorStateList;
        this.f2270C = colorStateList != null;
        MenuItemImpl iVar = this.f2268A;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.f2276y.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f2274w = z;
    }

    public void setTextAppearance(int i) {
        this.f2276y.setTextAppearance(i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f2276y.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f2276y.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C0402a aVar = new C0402a();
        this.f2272O = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(R.id.design_menu_item_text);
        this.f2276y = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        ViewCompat.m6522q(checkedTextView, aVar);
    }
}
