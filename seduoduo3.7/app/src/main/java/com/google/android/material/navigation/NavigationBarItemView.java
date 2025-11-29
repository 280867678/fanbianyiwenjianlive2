package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;
import com.p380ut.device.AidConstants;

/* loaded from: classes.dex */
public abstract class NavigationBarItemView extends FrameLayout implements MenuView.ItemView {

    /* renamed from: a */
    public static final int[] f23125a = {16842912};

    /* renamed from: c */
    public float f23127c;

    /* renamed from: d */
    public float f23128d;

    /* renamed from: e */
    public float f23129e;

    /* renamed from: f */
    public int f23130f;

    /* renamed from: g */
    public boolean f23131g;
    @Nullable

    /* renamed from: m */
    public MenuItemImpl f23137m;
    @Nullable

    /* renamed from: n */
    public ColorStateList f23138n;
    @Nullable

    /* renamed from: o */
    public Drawable f23139o;
    @Nullable

    /* renamed from: p */
    public Drawable f23140p;
    @Nullable

    /* renamed from: q */
    public BadgeDrawable f23141q;

    /* renamed from: l */
    public int f23136l = -1;

    /* renamed from: h */
    public ImageView f23132h = (ImageView) findViewById(C3162R.C3166id.navigation_bar_item_icon_view);

    /* renamed from: i */
    public final ViewGroup f23133i = (ViewGroup) findViewById(C3162R.C3166id.navigation_bar_item_labels_group);

    /* renamed from: j */
    public final TextView f23134j = (TextView) findViewById(C3162R.C3166id.navigation_bar_item_small_label_view);

    /* renamed from: k */
    public final TextView f23135k = (TextView) findViewById(C3162R.C3166id.navigation_bar_item_large_label_view);

    /* renamed from: b */
    public final int f23126b = getResources().getDimensionPixelSize(getItemDefaultMarginResId());

    public NavigationBarItemView(@NonNull Context context) {
        super(context);
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        setBackgroundResource(getItemBackgroundResId());
        ViewGroup viewGroup = this.f23133i;
        viewGroup.setTag(C3162R.C3166id.mtrl_view_tag_bottom_padding, Integer.valueOf(viewGroup.getPaddingBottom()));
        ViewCompat.m39602h(this.f23134j, 2);
        ViewCompat.m39602h(this.f23135k, 2);
        setFocusable(true);
        m20463a(this.f23134j.getTextSize(), this.f23135k.getTextSize());
        ImageView imageView = this.f23132h;
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.material.navigation.NavigationBarItemView.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    if (NavigationBarItemView.this.f23132h.getVisibility() == 0) {
                        NavigationBarItemView navigationBarItemView = NavigationBarItemView.this;
                        navigationBarItemView.m20451d(navigationBarItemView.f23132h);
                    }
                }
            });
        }
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < indexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconHeight() {
        BadgeDrawable badgeDrawable = this.f23141q;
        int minimumHeight = badgeDrawable != null ? badgeDrawable.getMinimumHeight() / 2 : 0;
        return Math.max(minimumHeight, ((FrameLayout.LayoutParams) this.f23132h.getLayoutParams()).topMargin) + this.f23132h.getMeasuredWidth() + minimumHeight;
    }

    private int getSuggestedIconWidth() {
        BadgeDrawable badgeDrawable = this.f23141q;
        int minimumWidth = badgeDrawable == null ? 0 : badgeDrawable.getMinimumWidth() - this.f23141q.m21658e();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f23132h.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.f23132h.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* renamed from: a */
    public boolean mo20464a() {
        return false;
    }

    /* renamed from: b */
    public final boolean m20455b() {
        return this.f23141q != null;
    }

    /* renamed from: c */
    public void m20453c() {
        m20452c(this.f23132h);
    }

    /* renamed from: d */
    public final void m20451d(View view) {
        if (m20455b()) {
            BadgeUtils.m21614b(this.f23141q, view, m20462a(view));
        }
    }

    @Nullable
    public BadgeDrawable getBadge() {
        return this.f23141q;
    }

    @DrawableRes
    public int getItemBackgroundResId() {
        return C3162R.C3165drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    @Nullable
    public MenuItemImpl getItemData() {
        return this.f23137m;
    }

    @DimenRes
    public int getItemDefaultMarginResId() {
        return C3162R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    @LayoutRes
    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f23136l;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f23133i.getLayoutParams();
        return getSuggestedIconHeight() + layoutParams.topMargin + this.f23133i.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f23133i.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.f23133i.getMeasuredWidth() + layoutParams.rightMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    @NonNull
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl menuItemImpl = this.f23137m;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.f23137m.isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f23125a);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        BadgeDrawable badgeDrawable = this.f23141q;
        if (badgeDrawable != null && badgeDrawable.isVisible()) {
            CharSequence title = this.f23137m.getTitle();
            if (!TextUtils.isEmpty(this.f23137m.getContentDescription())) {
                title = this.f23137m.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f23141q.m21662c()));
        }
        AccessibilityNodeInfoCompat a = AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo);
        a.m39408b(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m39342a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            a.m39389e(false);
            a.m39410b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3722e);
        }
        a.m39378h(getResources().getString(C3162R.string.item_view_role_description));
    }

    public void setBadge(@NonNull BadgeDrawable badgeDrawable) {
        this.f23141q = badgeDrawable;
        ImageView imageView = this.f23132h;
        if (imageView != null) {
            m20454b(imageView);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    public void setChecked(boolean z) {
        TextView textView = this.f23135k;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f23135k;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f23134j;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f23134j;
        textView4.setPivotY(textView4.getBaseline());
        int i = this.f23130f;
        if (i != -1) {
            if (i == 0) {
                if (z) {
                    m20459a(this.f23132h, this.f23126b, 49);
                    ViewGroup viewGroup = this.f23133i;
                    m20460a(viewGroup, ((Integer) viewGroup.getTag(C3162R.C3166id.mtrl_view_tag_bottom_padding)).intValue());
                    this.f23135k.setVisibility(0);
                } else {
                    m20459a(this.f23132h, this.f23126b, 17);
                    m20460a(this.f23133i, 0);
                    this.f23135k.setVisibility(4);
                }
                this.f23134j.setVisibility(4);
            } else if (i == 1) {
                ViewGroup viewGroup2 = this.f23133i;
                m20460a(viewGroup2, ((Integer) viewGroup2.getTag(C3162R.C3166id.mtrl_view_tag_bottom_padding)).intValue());
                if (z) {
                    m20459a(this.f23132h, (int) (this.f23126b + this.f23127c), 49);
                    m20461a(this.f23135k, 1.0f, 1.0f, 0);
                    TextView textView5 = this.f23134j;
                    float f = this.f23128d;
                    m20461a(textView5, f, f, 4);
                } else {
                    m20459a(this.f23132h, this.f23126b, 49);
                    TextView textView6 = this.f23135k;
                    float f2 = this.f23129e;
                    m20461a(textView6, f2, f2, 4);
                    m20461a(this.f23134j, 1.0f, 1.0f, 0);
                }
            } else if (i == 2) {
                m20459a(this.f23132h, this.f23126b, 17);
                this.f23135k.setVisibility(8);
                this.f23134j.setVisibility(8);
            }
        } else if (this.f23131g) {
            if (z) {
                m20459a(this.f23132h, this.f23126b, 49);
                ViewGroup viewGroup3 = this.f23133i;
                m20460a(viewGroup3, ((Integer) viewGroup3.getTag(C3162R.C3166id.mtrl_view_tag_bottom_padding)).intValue());
                this.f23135k.setVisibility(0);
            } else {
                m20459a(this.f23132h, this.f23126b, 17);
                m20460a(this.f23133i, 0);
                this.f23135k.setVisibility(4);
            }
            this.f23134j.setVisibility(4);
        } else {
            ViewGroup viewGroup4 = this.f23133i;
            m20460a(viewGroup4, ((Integer) viewGroup4.getTag(C3162R.C3166id.mtrl_view_tag_bottom_padding)).intValue());
            if (z) {
                m20459a(this.f23132h, (int) (this.f23126b + this.f23127c), 49);
                m20461a(this.f23135k, 1.0f, 1.0f, 0);
                TextView textView7 = this.f23134j;
                float f3 = this.f23128d;
                m20461a(textView7, f3, f3, 4);
            } else {
                m20459a(this.f23132h, this.f23126b, 49);
                TextView textView8 = this.f23135k;
                float f4 = this.f23129e;
                m20461a(textView8, f4, f4, 4);
                m20461a(this.f23134j, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f23134j.setEnabled(z);
        this.f23135k.setEnabled(z);
        this.f23132h.setEnabled(z);
        if (z) {
            ViewCompat.m39639a(this, PointerIconCompat.m39679a(getContext(), AidConstants.EVENT_REQUEST_FAILED));
        } else {
            ViewCompat.m39639a(this, (PointerIconCompat) null);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (drawable != this.f23139o) {
            this.f23139o = drawable;
            if (drawable != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = DrawableCompat.m39953i(drawable).mutate();
                this.f23140p = drawable;
                ColorStateList colorStateList = this.f23138n;
                if (colorStateList != null) {
                    DrawableCompat.m39966a(this.f23140p, colorStateList);
                }
            }
            this.f23132h.setImageDrawable(drawable);
        }
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f23132h.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.f23132h.setLayoutParams(layoutParams);
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        Drawable drawable;
        this.f23138n = colorStateList;
        if (this.f23137m != null && (drawable = this.f23140p) != null) {
            DrawableCompat.m39966a(drawable, this.f23138n);
            this.f23140p.invalidateSelf();
        }
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : ContextCompat.m40140c(getContext(), i));
    }

    public void setItemPosition(int i) {
        this.f23136l = i;
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f23130f != i) {
            this.f23130f = i;
            if (this.f23137m != null) {
                setChecked(this.f23137m.isChecked());
            }
        }
    }

    public void setShifting(boolean z) {
        if (this.f23131g != z) {
            this.f23131g = z;
            if (this.f23137m != null) {
                setChecked(this.f23137m.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(@StyleRes int i) {
        TextViewCompat.m39178d(this.f23135k, i);
        m20463a(this.f23134j.getTextSize(), this.f23135k.getTextSize());
    }

    public void setTextAppearanceInactive(@StyleRes int i) {
        TextViewCompat.m39178d(this.f23134j, i);
        m20463a(this.f23134j.getTextSize(), this.f23135k.getTextSize());
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f23134j.setTextColor(colorStateList);
            this.f23135k.setTextColor(colorStateList);
        }
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.f23134j.setText(charSequence);
        this.f23135k.setText(charSequence);
        MenuItemImpl menuItemImpl = this.f23137m;
        if (menuItemImpl == null || TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(charSequence);
        }
        MenuItemImpl menuItemImpl2 = this.f23137m;
        if (menuItemImpl2 != null && !TextUtils.isEmpty(menuItemImpl2.getTooltipText())) {
            charSequence = this.f23137m.getTooltipText();
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 21 || i > 23) {
            TooltipCompat.m41589a(this, charSequence);
        }
    }

    /* renamed from: b */
    public final void m20454b(@Nullable View view) {
        if (m20455b() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            BadgeUtils.m21615a(this.f23141q, view, m20462a(view));
        }
    }

    /* renamed from: c */
    public final void m20452c(@Nullable View view) {
        if (m20455b()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                BadgeUtils.m21616a(this.f23141q, view);
            }
            this.f23141q = null;
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* renamed from: a */
    public void mo20458a(@NonNull MenuItemImpl menuItemImpl, int i) {
        CharSequence charSequence;
        this.f23137m = menuItemImpl;
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setIcon(menuItemImpl.getIcon());
        setTitle(menuItemImpl.getTitle());
        setId(menuItemImpl.getItemId());
        if (!TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(menuItemImpl.getContentDescription());
        }
        if (!TextUtils.isEmpty(menuItemImpl.getTooltipText())) {
            charSequence = menuItemImpl.getTooltipText();
        } else {
            charSequence = menuItemImpl.getTitle();
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 21 || i2 > 23) {
            TooltipCompat.m41589a(this, charSequence);
        }
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        if (!(drawable == null || drawable.getConstantState() == null)) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        ViewCompat.m39644a(this, drawable);
    }

    /* renamed from: a */
    public static void m20459a(@NonNull View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public static void m20461a(@NonNull View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    /* renamed from: a */
    public static void m20460a(@NonNull View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    /* renamed from: a */
    public final void m20463a(float f, float f2) {
        this.f23127c = f - f2;
        this.f23128d = (f2 * 1.0f) / f;
        this.f23129e = (f * 1.0f) / f2;
    }

    @Nullable
    /* renamed from: a */
    public final FrameLayout m20462a(View view) {
        ImageView imageView = this.f23132h;
        if (view != imageView || !BadgeUtils.f22289a) {
            return null;
        }
        return (FrameLayout) imageView.getParent();
    }
}
