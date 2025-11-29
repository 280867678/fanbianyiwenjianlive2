package android.support.design.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.view.PointerIconCompat;
import android.support.p019v4.view.ViewCompat;
import android.support.p022v7.view.menu.MenuItemImpl;
import android.support.p022v7.view.menu.MenuView;
import android.support.p022v7.widget.TooltipCompat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public class BottomNavigationItemView extends FrameLayout implements MenuView.ItemView {

    /* renamed from: a */
    public static final int f964a = -1;

    /* renamed from: b */
    private static final int[] f965b = {16842912};

    /* renamed from: c */
    private final int f966c;

    /* renamed from: d */
    private final int f967d;

    /* renamed from: e */
    private final float f968e;

    /* renamed from: f */
    private final float f969f;

    /* renamed from: g */
    private boolean f970g;

    /* renamed from: h */
    private ImageView f971h;

    /* renamed from: i */
    private final TextView f972i;

    /* renamed from: j */
    private final TextView f973j;

    /* renamed from: k */
    private int f974k;

    /* renamed from: l */
    private MenuItemImpl f975l;

    /* renamed from: m */
    private ColorStateList f976m;

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public boolean prefersCondensedTitle() {
        return false;
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void setShortcut(boolean z, char c) {
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public boolean showsIcon() {
        return true;
    }

    public BottomNavigationItemView(@AbstractC0208af Context context) {
        this(context, null);
    }

    public BottomNavigationItemView(@AbstractC0208af Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomNavigationItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f974k = -1;
        Resources resources = getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C0318R.dimen.design_bottom_navigation_text_size);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C0318R.dimen.design_bottom_navigation_active_text_size);
        this.f966c = resources.getDimensionPixelSize(C0318R.dimen.design_bottom_navigation_margin);
        this.f967d = dimensionPixelSize - dimensionPixelSize2;
        float f = dimensionPixelSize2;
        float f2 = dimensionPixelSize;
        this.f968e = (f * 1.0f) / f2;
        this.f969f = (f2 * 1.0f) / f;
        LayoutInflater.from(context).inflate(C0318R.C0322layout.design_bottom_navigation_item, (ViewGroup) this, true);
        setBackgroundResource(C0318R.C0320drawable.design_bottom_navigation_item_background);
        this.f971h = (ImageView) findViewById(C0318R.C0321id.icon);
        this.f972i = (TextView) findViewById(C0318R.C0321id.smallLabel);
        this.f973j = (TextView) findViewById(C0318R.C0321id.largeLabel);
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void initialize(MenuItemImpl menuItemImpl, int i) {
        this.f975l = menuItemImpl;
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setIcon(menuItemImpl.getIcon());
        setTitle(menuItemImpl.getTitle());
        setId(menuItemImpl.getItemId());
        setContentDescription(menuItemImpl.getContentDescription());
        TooltipCompat.setTooltipText(this, menuItemImpl.getTooltipText());
    }

    public void setItemPosition(int i) {
        this.f974k = i;
    }

    public int getItemPosition() {
        return this.f974k;
    }

    public void setShiftingMode(boolean z) {
        this.f970g = z;
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f975l;
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void setTitle(CharSequence charSequence) {
        this.f972i.setText(charSequence);
        this.f973j.setText(charSequence);
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void setChecked(boolean z) {
        TextView textView = this.f973j;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f973j;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f972i;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f972i;
        textView4.setPivotY(textView4.getBaseline());
        if (this.f970g) {
            if (z) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f971h.getLayoutParams();
                layoutParams.gravity = 49;
                layoutParams.topMargin = this.f966c;
                this.f971h.setLayoutParams(layoutParams);
                this.f973j.setVisibility(0);
                this.f973j.setScaleX(1.0f);
                this.f973j.setScaleY(1.0f);
            } else {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f971h.getLayoutParams();
                layoutParams2.gravity = 17;
                layoutParams2.topMargin = this.f966c;
                this.f971h.setLayoutParams(layoutParams2);
                this.f973j.setVisibility(4);
                this.f973j.setScaleX(0.5f);
                this.f973j.setScaleY(0.5f);
            }
            this.f972i.setVisibility(4);
        } else if (z) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f971h.getLayoutParams();
            layoutParams3.gravity = 49;
            layoutParams3.topMargin = this.f966c + this.f967d;
            this.f971h.setLayoutParams(layoutParams3);
            this.f973j.setVisibility(0);
            this.f972i.setVisibility(4);
            this.f973j.setScaleX(1.0f);
            this.f973j.setScaleY(1.0f);
            this.f972i.setScaleX(this.f968e);
            this.f972i.setScaleY(this.f968e);
        } else {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f971h.getLayoutParams();
            layoutParams4.gravity = 49;
            layoutParams4.topMargin = this.f966c;
            this.f971h.setLayoutParams(layoutParams4);
            this.f973j.setVisibility(4);
            this.f972i.setVisibility(0);
            this.f973j.setScaleX(this.f969f);
            this.f973j.setScaleY(this.f969f);
            this.f972i.setScaleX(1.0f);
            this.f972i.setScaleY(1.0f);
        }
        refreshDrawableState();
    }

    @Override // android.view.View, android.support.p022v7.view.menu.MenuView.ItemView
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f972i.setEnabled(z);
        this.f973j.setEnabled(z);
        this.f971h.setEnabled(z);
        if (z) {
            ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(getContext(), 1002));
        } else {
            ViewCompat.setPointerIcon(this, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl menuItemImpl = this.f975l;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.f975l.isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f965b);
        }
        return onCreateDrawableState;
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = DrawableCompat.wrap(drawable).mutate();
            DrawableCompat.setTintList(drawable, this.f976m);
        }
        this.f971h.setImageDrawable(drawable);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f976m = colorStateList;
        MenuItemImpl menuItemImpl = this.f975l;
        if (menuItemImpl != null) {
            setIcon(menuItemImpl.getIcon());
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f972i.setTextColor(colorStateList);
        this.f973j.setTextColor(colorStateList);
    }

    public void setItemBackground(int i) {
        ViewCompat.setBackground(this, i == 0 ? null : ContextCompat.getDrawable(getContext(), i));
    }
}
