package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.C4209R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class BottomNavigationItemView extends FrameLayout implements MenuView.AbstractC0164a {

    /* renamed from: a */
    public static final int f23899a = -1;

    /* renamed from: b */
    private static final int[] f23900b = {16842912};

    /* renamed from: c */
    private final int f23901c;

    /* renamed from: d */
    private float f23902d;

    /* renamed from: e */
    private float f23903e;

    /* renamed from: f */
    private float f23904f;

    /* renamed from: g */
    private int f23905g;

    /* renamed from: h */
    private boolean f23906h;

    /* renamed from: i */
    private ImageView f23907i;

    /* renamed from: j */
    private final TextView f23908j;

    /* renamed from: k */
    private final TextView f23909k;

    /* renamed from: l */
    private int f23910l;

    /* renamed from: m */
    private MenuItemImpl f23911m;

    /* renamed from: n */
    private ColorStateList f23912n;

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public void mo17352a(boolean z, char c) {
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public boolean mo17354a() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: c */
    public boolean mo17350c() {
        return true;
    }

    public BottomNavigationItemView(@NonNull Context context) {
        this(context, null);
    }

    public BottomNavigationItemView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomNavigationItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23910l = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(C4209R.C4212layout.design_bottom_navigation_item, (ViewGroup) this, true);
        setBackgroundResource(C4209R.C4210drawable.design_bottom_navigation_item_background);
        this.f23901c = resources.getDimensionPixelSize(C4209R.dimen.design_bottom_navigation_margin);
        this.f23907i = (ImageView) findViewById(C4209R.C4211id.icon);
        this.f23908j = (TextView) findViewById(C4209R.C4211id.smallLabel);
        this.f23909k = (TextView) findViewById(C4209R.C4211id.largeLabel);
        ViewCompat.m38990e((View) this.f23908j, 2);
        ViewCompat.m38990e((View) this.f23909k, 2);
        setFocusable(true);
        m17896a(this.f23908j.getTextSize(), this.f23909k.getTextSize());
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public void mo17353a(MenuItemImpl iVar, int i) {
        this.f23911m = iVar;
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setIcon(iVar.getIcon());
        setTitle(iVar.getTitle());
        setId(iVar.getItemId());
        if (!TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(iVar.getContentDescription());
        }
        TooltipCompat.m42678a(this, iVar.getTooltipText());
        setVisibility(iVar.isVisible() ? 0 : 8);
    }

    public void setItemPosition(int i) {
        this.f23910l = i;
    }

    public int getItemPosition() {
        return this.f23910l;
    }

    public void setShifting(boolean z) {
        if (this.f23906h != z) {
            this.f23906h = z;
            if (this.f23911m != null) {
                setChecked(this.f23911m.isChecked());
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f23905g != i) {
            this.f23905g = i;
            if (this.f23911m != null) {
                setChecked(this.f23911m.isChecked());
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public MenuItemImpl getItemData() {
        return this.f23911m;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setTitle(CharSequence charSequence) {
        this.f23908j.setText(charSequence);
        this.f23909k.setText(charSequence);
        MenuItemImpl iVar = this.f23911m;
        if (iVar == null || TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setChecked(boolean z) {
        TextView textView = this.f23909k;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f23909k;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f23908j;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f23908j;
        textView4.setPivotY(textView4.getBaseline());
        switch (this.f23905g) {
            case -1:
                if (!this.f23906h) {
                    if (!z) {
                        m17894a(this.f23907i, this.f23901c, 49);
                        TextView textView5 = this.f23909k;
                        float f = this.f23904f;
                        m17895a(textView5, f, f, 4);
                        m17895a(this.f23908j, 1.0f, 1.0f, 0);
                        break;
                    } else {
                        m17894a(this.f23907i, (int) (this.f23901c + this.f23902d), 49);
                        m17895a(this.f23909k, 1.0f, 1.0f, 0);
                        TextView textView6 = this.f23908j;
                        float f2 = this.f23903e;
                        m17895a(textView6, f2, f2, 4);
                        break;
                    }
                } else {
                    if (z) {
                        m17894a(this.f23907i, this.f23901c, 49);
                        m17895a(this.f23909k, 1.0f, 1.0f, 0);
                    } else {
                        m17894a(this.f23907i, this.f23901c, 17);
                        m17895a(this.f23909k, 0.5f, 0.5f, 4);
                    }
                    this.f23908j.setVisibility(4);
                    break;
                }
            case 0:
                if (z) {
                    m17894a(this.f23907i, this.f23901c, 49);
                    m17895a(this.f23909k, 1.0f, 1.0f, 0);
                } else {
                    m17894a(this.f23907i, this.f23901c, 17);
                    m17895a(this.f23909k, 0.5f, 0.5f, 4);
                }
                this.f23908j.setVisibility(4);
                break;
            case 1:
                if (!z) {
                    m17894a(this.f23907i, this.f23901c, 49);
                    TextView textView7 = this.f23909k;
                    float f3 = this.f23904f;
                    m17895a(textView7, f3, f3, 4);
                    m17895a(this.f23908j, 1.0f, 1.0f, 0);
                    break;
                } else {
                    m17894a(this.f23907i, (int) (this.f23901c + this.f23902d), 49);
                    m17895a(this.f23909k, 1.0f, 1.0f, 0);
                    TextView textView8 = this.f23908j;
                    float f4 = this.f23903e;
                    m17895a(textView8, f4, f4, 4);
                    break;
                }
            case 2:
                m17894a(this.f23907i, this.f23901c, 17);
                this.f23909k.setVisibility(8);
                this.f23908j.setVisibility(8);
                break;
        }
        refreshDrawableState();
        setSelected(z);
    }

    /* renamed from: a */
    private void m17894a(@NonNull View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    private void m17895a(@NonNull View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    @Override // android.view.View, androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f23908j.setEnabled(z);
        this.f23909k.setEnabled(z);
        this.f23907i.setEnabled(z);
        if (z) {
            ViewCompat.m39057a(this, PointerIconCompat.m38622a(getContext(), 1002));
        } else {
            ViewCompat.m39057a(this, (PointerIconCompat) null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl iVar = this.f23911m;
        if (iVar != null && iVar.isCheckable() && this.f23911m.isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f23900b);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = DrawableCompat.m39476g(drawable).mutate();
            DrawableCompat.m39487a(drawable, this.f23912n);
        }
        this.f23907i.setImageDrawable(drawable);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f23912n = colorStateList;
        MenuItemImpl iVar = this.f23911m;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f23907i.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.f23907i.setLayoutParams(layoutParams);
    }

    public void setTextAppearanceInactive(@StyleRes int i) {
        TextViewCompat.m38265a(this.f23908j, i);
        m17896a(this.f23908j.getTextSize(), this.f23909k.getTextSize());
    }

    public void setTextAppearanceActive(@StyleRes int i) {
        TextViewCompat.m38265a(this.f23909k, i);
        m17896a(this.f23908j.getTextSize(), this.f23909k.getTextSize());
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f23908j.setTextColor(colorStateList);
            this.f23909k.setTextColor(colorStateList);
        }
    }

    /* renamed from: a */
    private void m17896a(float f, float f2) {
        this.f23902d = f - f2;
        this.f23903e = (f2 * 1.0f) / f;
        this.f23904f = (f * 1.0f) / f2;
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : ContextCompat.m39737a(getContext(), i));
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        ViewCompat.m39067a(this, drawable);
    }
}
