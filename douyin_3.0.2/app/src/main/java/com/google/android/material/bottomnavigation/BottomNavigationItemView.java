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
import com.google.android.material.C3846R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class BottomNavigationItemView extends FrameLayout implements MenuView.AbstractC0160a {

    /* renamed from: a */
    public static final int f21873a = -1;

    /* renamed from: b */
    private static final int[] f21874b = {16842912};

    /* renamed from: c */
    private final int f21875c;

    /* renamed from: d */
    private float f21876d;

    /* renamed from: e */
    private float f21877e;

    /* renamed from: f */
    private float f21878f;

    /* renamed from: g */
    private int f21879g;

    /* renamed from: h */
    private boolean f21880h;

    /* renamed from: i */
    private ImageView f21881i;

    /* renamed from: j */
    private final TextView f21882j;

    /* renamed from: k */
    private final TextView f21883k;

    /* renamed from: l */
    private int f21884l;

    /* renamed from: m */
    private MenuItemImpl f21885m;

    /* renamed from: n */
    private ColorStateList f21886n;

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public void mo14767a(boolean z, char c) {
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public boolean mo14769a() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: c */
    public boolean mo14765c() {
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
        this.f21884l = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(C3846R.C3849layout.design_bottom_navigation_item, (ViewGroup) this, true);
        setBackgroundResource(C3846R.C3847drawable.design_bottom_navigation_item_background);
        this.f21875c = resources.getDimensionPixelSize(C3846R.dimen.design_bottom_navigation_margin);
        this.f21881i = (ImageView) findViewById(C3846R.C3848id.icon);
        this.f21882j = (TextView) findViewById(C3846R.C3848id.smallLabel);
        this.f21883k = (TextView) findViewById(C3846R.C3848id.largeLabel);
        ViewCompat.m35228e((View) this.f21882j, 2);
        ViewCompat.m35228e((View) this.f21883k, 2);
        setFocusable(true);
        m15311a(this.f21882j.getTextSize(), this.f21883k.getTextSize());
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public void mo14768a(MenuItemImpl iVar, int i) {
        this.f21885m = iVar;
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setIcon(iVar.getIcon());
        setTitle(iVar.getTitle());
        setId(iVar.getItemId());
        if (!TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(iVar.getContentDescription());
        }
        TooltipCompat.m37758a(this, iVar.getTooltipText());
        setVisibility(iVar.isVisible() ? 0 : 8);
    }

    public void setItemPosition(int i) {
        this.f21884l = i;
    }

    public int getItemPosition() {
        return this.f21884l;
    }

    public void setShifting(boolean z) {
        if (this.f21880h != z) {
            this.f21880h = z;
            if (this.f21885m != null) {
                setChecked(this.f21885m.isChecked());
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f21879g != i) {
            this.f21879g = i;
            if (this.f21885m != null) {
                setChecked(this.f21885m.isChecked());
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public MenuItemImpl getItemData() {
        return this.f21885m;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setTitle(CharSequence charSequence) {
        this.f21882j.setText(charSequence);
        this.f21883k.setText(charSequence);
        MenuItemImpl iVar = this.f21885m;
        if (iVar == null || TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setChecked(boolean z) {
        TextView textView = this.f21883k;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f21883k;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f21882j;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f21882j;
        textView4.setPivotY(textView4.getBaseline());
        switch (this.f21879g) {
            case -1:
                if (!this.f21880h) {
                    if (!z) {
                        m15309a(this.f21881i, this.f21875c, 49);
                        TextView textView5 = this.f21883k;
                        float f = this.f21878f;
                        m15310a(textView5, f, f, 4);
                        m15310a(this.f21882j, 1.0f, 1.0f, 0);
                        break;
                    } else {
                        m15309a(this.f21881i, (int) (this.f21875c + this.f21876d), 49);
                        m15310a(this.f21883k, 1.0f, 1.0f, 0);
                        TextView textView6 = this.f21882j;
                        float f2 = this.f21877e;
                        m15310a(textView6, f2, f2, 4);
                        break;
                    }
                } else {
                    if (z) {
                        m15309a(this.f21881i, this.f21875c, 49);
                        m15310a(this.f21883k, 1.0f, 1.0f, 0);
                    } else {
                        m15309a(this.f21881i, this.f21875c, 17);
                        m15310a(this.f21883k, 0.5f, 0.5f, 4);
                    }
                    this.f21882j.setVisibility(4);
                    break;
                }
            case 0:
                if (z) {
                    m15309a(this.f21881i, this.f21875c, 49);
                    m15310a(this.f21883k, 1.0f, 1.0f, 0);
                } else {
                    m15309a(this.f21881i, this.f21875c, 17);
                    m15310a(this.f21883k, 0.5f, 0.5f, 4);
                }
                this.f21882j.setVisibility(4);
                break;
            case 1:
                if (!z) {
                    m15309a(this.f21881i, this.f21875c, 49);
                    TextView textView7 = this.f21883k;
                    float f3 = this.f21878f;
                    m15310a(textView7, f3, f3, 4);
                    m15310a(this.f21882j, 1.0f, 1.0f, 0);
                    break;
                } else {
                    m15309a(this.f21881i, (int) (this.f21875c + this.f21876d), 49);
                    m15310a(this.f21883k, 1.0f, 1.0f, 0);
                    TextView textView8 = this.f21882j;
                    float f4 = this.f21877e;
                    m15310a(textView8, f4, f4, 4);
                    break;
                }
            case 2:
                m15309a(this.f21881i, this.f21875c, 17);
                this.f21883k.setVisibility(8);
                this.f21882j.setVisibility(8);
                break;
        }
        refreshDrawableState();
        setSelected(z);
    }

    /* renamed from: a */
    private void m15309a(@NonNull View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    private void m15310a(@NonNull View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    @Override // android.view.View, androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f21882j.setEnabled(z);
        this.f21883k.setEnabled(z);
        this.f21881i.setEnabled(z);
        if (z) {
            ViewCompat.m35288a(this, PointerIconCompat.m34611a(getContext(), 1002));
        } else {
            ViewCompat.m35288a(this, (PointerIconCompat) null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl iVar = this.f21885m;
        if (iVar != null && iVar.isCheckable() && this.f21885m.isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f21874b);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = DrawableCompat.m35677g(drawable).mutate();
            DrawableCompat.m35688a(drawable, this.f21886n);
        }
        this.f21881i.setImageDrawable(drawable);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f21886n = colorStateList;
        MenuItemImpl iVar = this.f21885m;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f21881i.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.f21881i.setLayoutParams(layoutParams);
    }

    public void setTextAppearanceInactive(@StyleRes int i) {
        TextViewCompat.m34561a(this.f21882j, i);
        m15311a(this.f21882j.getTextSize(), this.f21883k.getTextSize());
    }

    public void setTextAppearanceActive(@StyleRes int i) {
        TextViewCompat.m34561a(this.f21883k, i);
        m15311a(this.f21882j.getTextSize(), this.f21883k.getTextSize());
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f21882j.setTextColor(colorStateList);
            this.f21883k.setTextColor(colorStateList);
        }
    }

    /* renamed from: a */
    private void m15311a(float f, float f2) {
        this.f21876d = f - f2;
        this.f21877e = (f2 * 1.0f) / f;
        this.f21878f = (f * 1.0f) / f2;
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : ContextCompat.m35941a(getContext(), i));
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        ViewCompat.m35300a(this, drawable);
    }
}
