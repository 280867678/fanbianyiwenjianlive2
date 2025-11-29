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
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.h0;
import androidx.core.content.c;
import androidx.core.graphics.drawable.a;
import androidx.core.view.ViewCompat;
import androidx.core.view.a0;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class BottomNavigationItemView extends FrameLayout implements n.a {
    public static final int A0 = -1;
    private static final int[] B0 = {16842912};
    private final int o0;
    private float p0;
    private float q0;
    private float r0;
    private int s0;
    private boolean t0;
    private ImageView u0;
    private final TextView v0;
    private final TextView w0;
    private int x0;
    private i y0;
    private ColorStateList z0;

    public BottomNavigationItemView(@NonNull Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void a(i iVar, int i) {
        this.y0 = iVar;
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setIcon(iVar.getIcon());
        setTitle(iVar.getTitle());
        setId(iVar.getItemId());
        if (!TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(iVar.getContentDescription());
        }
        h0.a(this, iVar.getTooltipText());
        setVisibility(iVar.isVisible() ? 0 : 8);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void a(boolean z, char c2) {
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean a() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean b() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.y0;
    }

    public int getItemPosition() {
        return this.x0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        i iVar = this.y0;
        if (iVar != null && iVar.isCheckable() && this.y0.isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, B0);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setChecked(boolean z) {
        TextView textView = this.w0;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.w0;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.v0;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.v0;
        textView4.setPivotY(textView4.getBaseline());
        int i = this.s0;
        if (i != -1) {
            if (i == 0) {
                if (z) {
                    a(this.u0, this.o0, 49);
                    a(this.w0, 1.0f, 1.0f, 0);
                } else {
                    a(this.u0, this.o0, 17);
                    a(this.w0, 0.5f, 0.5f, 4);
                }
                this.v0.setVisibility(4);
            } else if (i != 1) {
                if (i == 2) {
                    a(this.u0, this.o0, 17);
                    this.w0.setVisibility(8);
                    this.v0.setVisibility(8);
                }
            } else if (z) {
                a(this.u0, (int) (this.o0 + this.p0), 49);
                a(this.w0, 1.0f, 1.0f, 0);
                TextView textView5 = this.v0;
                float f = this.q0;
                a(textView5, f, f, 4);
            } else {
                a(this.u0, this.o0, 49);
                TextView textView6 = this.w0;
                float f2 = this.r0;
                a(textView6, f2, f2, 4);
                a(this.v0, 1.0f, 1.0f, 0);
            }
        } else if (this.t0) {
            if (z) {
                a(this.u0, this.o0, 49);
                a(this.w0, 1.0f, 1.0f, 0);
            } else {
                a(this.u0, this.o0, 17);
                a(this.w0, 0.5f, 0.5f, 4);
            }
            this.v0.setVisibility(4);
        } else if (z) {
            a(this.u0, (int) (this.o0 + this.p0), 49);
            a(this.w0, 1.0f, 1.0f, 0);
            TextView textView7 = this.v0;
            float f3 = this.q0;
            a(textView7, f3, f3, 4);
        } else {
            a(this.u0, this.o0, 49);
            TextView textView8 = this.w0;
            float f4 = this.r0;
            a(textView8, f4, f4, 4);
            a(this.v0, 1.0f, 1.0f, 0);
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View, androidx.appcompat.view.menu.n.a
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.v0.setEnabled(z);
        this.w0.setEnabled(z);
        this.u0.setEnabled(z);
        if (z) {
            ViewCompat.a(this, a0.a(getContext(), 1002));
        } else {
            ViewCompat.a(this, (a0) null);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = a.i(drawable).mutate();
            a.a(drawable, this.z0);
        }
        this.u0.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.u0.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.u0.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.z0 = colorStateList;
        i iVar = this.y0;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : c.c(getContext(), i));
    }

    public void setItemPosition(int i) {
        this.x0 = i;
    }

    public void setLabelVisibilityMode(int i) {
        if (this.s0 != i) {
            this.s0 = i;
            if (this.y0 != null) {
                setChecked(this.y0.isChecked());
            }
        }
    }

    public void setShifting(boolean z) {
        if (this.t0 != z) {
            this.t0 = z;
            if (this.y0 != null) {
                setChecked(this.y0.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(@StyleRes int i) {
        TextViewCompat.e(this.w0, i);
        a(this.v0.getTextSize(), this.w0.getTextSize());
    }

    public void setTextAppearanceInactive(@StyleRes int i) {
        TextViewCompat.e(this.v0, i);
        a(this.v0.getTextSize(), this.w0.getTextSize());
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.v0.setTextColor(colorStateList);
            this.w0.setTextColor(colorStateList);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setTitle(CharSequence charSequence) {
        this.v0.setText(charSequence);
        this.w0.setText(charSequence);
        i iVar = this.y0;
        if (iVar == null || TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
    }

    public BottomNavigationItemView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomNavigationItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.x0 = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(R.layout.design_bottom_navigation_item, (ViewGroup) this, true);
        setBackgroundResource(R.drawable.design_bottom_navigation_item_background);
        this.o0 = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_margin);
        this.u0 = (ImageView) findViewById(R.id.icon);
        this.v0 = (TextView) findViewById(R.id.smallLabel);
        this.w0 = (TextView) findViewById(R.id.largeLabel);
        ViewCompat.l((View) this.v0, 2);
        ViewCompat.l((View) this.w0, 2);
        setFocusable(true);
        a(this.v0.getTextSize(), this.w0.getTextSize());
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        ViewCompat.a(this, drawable);
    }

    private void a(@NonNull View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    private void a(@NonNull View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    private void a(float f, float f2) {
        this.p0 = f - f2;
        this.q0 = (f2 * 1.0f) / f;
        this.r0 = (f * 1.0f) / f2;
    }
}
