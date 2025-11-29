package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p179f0.ContextCompat;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuView;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p744x7.BadgeDrawable;
import tencent.p744x7.BadgeUtils;

/* loaded from: classes.dex */
public abstract class NavigationBarItemView extends FrameLayout implements MenuView.AbstractC3582a {

    /* renamed from: q */
    public static final int[] f2284q = {16842912};

    /* renamed from: b */
    public float f2286b;

    /* renamed from: c */
    public float f2287c;

    /* renamed from: d */
    public float f2288d;

    /* renamed from: e */
    public int f2289e;

    /* renamed from: f */
    public boolean f2290f;

    /* renamed from: h */
    public final ViewGroup f2292h;

    /* renamed from: i */
    public final TextView f2293i;

    /* renamed from: j */
    public final TextView f2294j;

    /* renamed from: l */
    public MenuItemImpl f2296l;

    /* renamed from: m */
    public ColorStateList f2297m;

    /* renamed from: n */
    public Drawable f2298n;

    /* renamed from: o */
    public Drawable f2299o;

    /* renamed from: p */
    public BadgeDrawable f2300p;

    /* renamed from: k */
    public int f2295k = -1;

    /* renamed from: g */
    public ImageView f2291g = (ImageView) findViewById(R.id.navigation_bar_item_icon_view);

    /* renamed from: a */
    public final int f2285a = getResources().getDimensionPixelSize(getItemDefaultMarginResId());

    /* renamed from: com.google.android.material.navigation.NavigationBarItemView$a */
    /* loaded from: classes.dex */
    public class View$OnLayoutChangeListenerC0404a implements View.OnLayoutChangeListener {
        public View$OnLayoutChangeListenerC0404a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (NavigationBarItemView.this.f2291g.getVisibility() == 0) {
                NavigationBarItemView navigationBarItemView = NavigationBarItemView.this;
                ImageView imageView = navigationBarItemView.f2291g;
                if (navigationBarItemView.m11751b()) {
                    BadgeUtils.m1261c(navigationBarItemView.f2300p, imageView, null);
                }
            }
        }
    }

    public NavigationBarItemView(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.navigation_bar_item_labels_group);
        this.f2292h = viewGroup;
        TextView textView = (TextView) findViewById(R.id.navigation_bar_item_small_label_view);
        this.f2293i = textView;
        TextView textView2 = (TextView) findViewById(R.id.navigation_bar_item_large_label_view);
        this.f2294j = textView2;
        setBackgroundResource(getItemBackgroundResId());
        viewGroup.setTag(R.id.mtrl_view_tag_bottom_padding, Integer.valueOf(viewGroup.getPaddingBottom()));
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        m11752a(textView.getTextSize(), textView2.getTextSize());
        ImageView imageView = this.f2291g;
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC0404a());
        }
    }

    /* renamed from: c */
    public static void m11750c(View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: e */
    public static void m11749e(View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    /* renamed from: f */
    public static void m11748f(View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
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
        BadgeDrawable aVar = this.f2300p;
        int minimumHeight = aVar != null ? aVar.getMinimumHeight() / 2 : 0;
        return this.f2291g.getMeasuredWidth() + Math.max(minimumHeight, ((FrameLayout.LayoutParams) this.f2291g.getLayoutParams()).topMargin) + minimumHeight;
    }

    private int getSuggestedIconWidth() {
        BadgeDrawable aVar = this.f2300p;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.f2300p.f25327h.f25346k;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f2291g.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f2291g.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    /* renamed from: a */
    public final void m11752a(float f, float f2) {
        this.f2286b = f - f2;
        this.f2287c = (f2 * 1.0f) / f;
        this.f2288d = (f * 1.0f) / f2;
    }

    /* renamed from: b */
    public final boolean m11751b() {
        return this.f2300p != null;
    }

    @Override // tencent.p457o.MenuView.AbstractC3582a
    /* renamed from: d */
    public void mo6624d(MenuItemImpl iVar, int i) {
        CharSequence charSequence;
        this.f2296l = iVar;
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setIcon(iVar.getIcon());
        setTitle(iVar.f15161e);
        setId(iVar.f15157a);
        if (!TextUtils.isEmpty(iVar.f15173q)) {
            setContentDescription(iVar.f15173q);
        }
        if (!TextUtils.isEmpty(iVar.f15174r)) {
            charSequence = iVar.f15174r;
        } else {
            charSequence = iVar.f15161e;
        }
        setTooltipText(charSequence);
        setVisibility(iVar.isVisible() ? 0 : 8);
    }

    public BadgeDrawable getBadge() {
        return this.f2300p;
    }

    public int getItemBackgroundResId() {
        return R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // tencent.p457o.MenuView.AbstractC3582a
    public MenuItemImpl getItemData() {
        return this.f2296l;
    }

    public int getItemDefaultMarginResId() {
        return R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f2295k;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f2292h.getLayoutParams();
        return this.f2292h.getMeasuredHeight() + getSuggestedIconHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f2292h.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), this.f2292h.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl iVar = this.f2296l;
        if (iVar != null && iVar.isCheckable() && this.f2296l.isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f2284q);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        BadgeDrawable aVar = this.f2300p;
        if (aVar != null && aVar.isVisible()) {
            MenuItemImpl iVar = this.f2296l;
            CharSequence charSequence = iVar.f15161e;
            if (!TextUtils.isEmpty(iVar.f15173q)) {
                charSequence = this.f2296l.f15173q;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.f2300p.m1274c()));
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) AccessibilityNodeInfoCompat.C4259c.m5035a(0, 1, getItemVisiblePosition(), 1, false, isSelected()).f16873a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) AccessibilityNodeInfoCompat.C4257a.f16859g.f16868a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(R.string.item_view_role_description));
    }

    public void setBadge(BadgeDrawable aVar) {
        this.f2300p = aVar;
        ImageView imageView = this.f2291g;
        if (imageView != null && m11751b() && imageView != null) {
            setClipChildren(false);
            setClipToPadding(false);
            BadgeUtils.m1263a(this.f2300p, imageView, null);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    public void setChecked(boolean z) {
        TextView textView = this.f2294j;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f2294j;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f2293i;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f2293i;
        textView4.setPivotY(textView4.getBaseline());
        int i = this.f2289e;
        if (i != -1) {
            if (i == 0) {
                if (z) {
                    m11750c(this.f2291g, this.f2285a, 49);
                    ViewGroup viewGroup = this.f2292h;
                    m11748f(viewGroup, ((Integer) viewGroup.getTag(R.id.mtrl_view_tag_bottom_padding)).intValue());
                    this.f2294j.setVisibility(0);
                } else {
                    m11750c(this.f2291g, this.f2285a, 17);
                    m11748f(this.f2292h, 0);
                    this.f2294j.setVisibility(4);
                }
                this.f2293i.setVisibility(4);
            } else if (i == 1) {
                ViewGroup viewGroup2 = this.f2292h;
                m11748f(viewGroup2, ((Integer) viewGroup2.getTag(R.id.mtrl_view_tag_bottom_padding)).intValue());
                if (z) {
                    m11750c(this.f2291g, (int) (this.f2285a + this.f2286b), 49);
                    m11749e(this.f2294j, 1.0f, 1.0f, 0);
                    TextView textView5 = this.f2293i;
                    float f = this.f2287c;
                    m11749e(textView5, f, f, 4);
                } else {
                    m11750c(this.f2291g, this.f2285a, 49);
                    TextView textView6 = this.f2294j;
                    float f2 = this.f2288d;
                    m11749e(textView6, f2, f2, 4);
                    m11749e(this.f2293i, 1.0f, 1.0f, 0);
                }
            } else if (i == 2) {
                m11750c(this.f2291g, this.f2285a, 17);
                this.f2294j.setVisibility(8);
                this.f2293i.setVisibility(8);
            }
        } else if (this.f2290f) {
            if (z) {
                m11750c(this.f2291g, this.f2285a, 49);
                ViewGroup viewGroup3 = this.f2292h;
                m11748f(viewGroup3, ((Integer) viewGroup3.getTag(R.id.mtrl_view_tag_bottom_padding)).intValue());
                this.f2294j.setVisibility(0);
            } else {
                m11750c(this.f2291g, this.f2285a, 17);
                m11748f(this.f2292h, 0);
                this.f2294j.setVisibility(4);
            }
            this.f2293i.setVisibility(4);
        } else {
            ViewGroup viewGroup4 = this.f2292h;
            m11748f(viewGroup4, ((Integer) viewGroup4.getTag(R.id.mtrl_view_tag_bottom_padding)).intValue());
            if (z) {
                m11750c(this.f2291g, (int) (this.f2285a + this.f2286b), 49);
                m11749e(this.f2294j, 1.0f, 1.0f, 0);
                TextView textView7 = this.f2293i;
                float f3 = this.f2287c;
                m11749e(textView7, f3, f3, 4);
            } else {
                m11750c(this.f2291g, this.f2285a, 49);
                TextView textView8 = this.f2294j;
                float f4 = this.f2288d;
                m11749e(textView8, f4, f4, 4);
                m11749e(this.f2293i, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f2293i.setEnabled(z);
        this.f2294j.setEnabled(z);
        this.f2291g.setEnabled(z);
        if (z) {
            setPointerIcon(PointerIcon.getSystemIcon(getContext(), 1002));
        } else {
            ViewCompat.m6520s(this, null);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable != this.f2298n) {
            this.f2298n = drawable;
            if (drawable != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                this.f2299o = drawable;
                ColorStateList colorStateList = this.f2297m;
                if (colorStateList != null) {
                    drawable.setTintList(colorStateList);
                }
            }
            this.f2291g.setImageDrawable(drawable);
        }
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f2291g.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.f2291g.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f2297m = colorStateList;
        if (this.f2296l != null && (drawable = this.f2299o) != null) {
            drawable.setTintList(colorStateList);
            this.f2299o.invalidateSelf();
        }
    }

    public void setItemBackground(int i) {
        Drawable drawable;
        if (i == 0) {
            drawable = null;
        } else {
            Context context = getContext();
            Object obj = ContextCompat.f8603a;
            drawable = context.getDrawable(i);
        }
        setItemBackground(drawable);
    }

    public void setItemPosition(int i) {
        this.f2295k = i;
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f2289e != i) {
            this.f2289e = i;
            MenuItemImpl iVar = this.f2296l;
            if (iVar != null) {
                setChecked(iVar.isChecked());
            }
        }
    }

    public void setShifting(boolean z) {
        if (this.f2290f != z) {
            this.f2290f = z;
            MenuItemImpl iVar = this.f2296l;
            if (iVar != null) {
                setChecked(iVar.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i) {
        this.f2294j.setTextAppearance(i);
        m11752a(this.f2293i.getTextSize(), this.f2294j.getTextSize());
    }

    public void setTextAppearanceInactive(int i) {
        this.f2293i.setTextAppearance(i);
        m11752a(this.f2293i.getTextSize(), this.f2294j.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f2293i.setTextColor(colorStateList);
            this.f2294j.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f2293i.setText(charSequence);
        this.f2294j.setText(charSequence);
        MenuItemImpl iVar = this.f2296l;
        if (iVar == null || TextUtils.isEmpty(iVar.f15173q)) {
            setContentDescription(charSequence);
        }
        MenuItemImpl iVar2 = this.f2296l;
        if (iVar2 != null && !TextUtils.isEmpty(iVar2.f15174r)) {
            charSequence = this.f2296l.f15174r;
        }
        setTooltipText(charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (!(drawable == null || drawable.getConstantState() == null)) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setBackground(drawable);
    }
}
