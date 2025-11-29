package me.listenzz.navigation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.support.v4.view.GravityCompat;

public class Style implements Cloneable {
    private static int INVALID_COLOR = Integer.MAX_VALUE;
    private static Drawable defaultShadow = new ColorDrawable(Color.parseColor("#F0F0F0"));
    private Drawable backIcon;
    private String badgeColor;
    private Context context;
    private int elevation;
    private Integer navigationBarColor;
    private int screenBackgroundColor = -1;
    private Drawable shadow;
    private int statusBarColor;
    private boolean statusBarColorAnimated = true;
    private boolean statusBarHidden = false;
    private BarStyle statusBarStyle = BarStyle.LightContent;
    private boolean swipeBackEnabled;
    private String tabBarBackgroundColor;
    private String tabBarItemColor;
    private String tabBarSelectedItemColor;
    private Drawable tabBarShadow;
    private int titleGravity;
    private int titleTextColor;
    private int titleTextSize;
    private float toolbarAlpha;
    private int toolbarBackgroundColor;
    private int toolbarButtonTextSize;
    private int toolbarHeight;
    private boolean toolbarShadowHidden;
    private int toolbarTintColor;

    protected Style(Context context2) {
        int i = INVALID_COLOR;
        this.toolbarTintColor = i;
        this.titleTextColor = i;
        this.titleTextSize = 17;
        this.elevation = -1;
        Drawable drawable = defaultShadow;
        this.shadow = drawable;
        this.titleGravity = GravityCompat.START;
        this.toolbarButtonTextSize = 15;
        this.toolbarAlpha = 1.0f;
        this.toolbarShadowHidden = false;
        this.tabBarBackgroundColor = "#FFFFFF";
        this.tabBarItemColor = null;
        this.tabBarSelectedItemColor = null;
        this.tabBarShadow = drawable;
        this.badgeColor = "#FF3B30";
        this.context = context2;
        this.statusBarColor = AppUtils.fetchContextColor(context2, R.attr.colorPrimaryDark);
        this.toolbarBackgroundColor = AppUtils.fetchContextColor(context2, R.attr.colorPrimary);
        this.toolbarHeight = AppUtils.fetchContextDimension(context2, R.attr.actionBarSize);
    }

    public void setScreenBackgroundColor(int i) {
        this.screenBackgroundColor = i;
    }

    public int getScreenBackgroundColor() {
        return this.screenBackgroundColor;
    }

    public int getToolbarHeight() {
        return this.toolbarHeight;
    }

    public void setToolbarHeight(int i) {
        this.toolbarHeight = i;
    }

    public void setTabBarBackgroundColor(String str) {
        this.tabBarBackgroundColor = str;
    }

    public String getTabBarBackgroundColor() {
        return this.tabBarBackgroundColor;
    }

    public void setTabBarItemColor(String str) {
        this.tabBarItemColor = str;
    }

    public String getTabBarItemColor() {
        return this.tabBarItemColor;
    }

    public String getTabBarSelectedItemColor() {
        return this.tabBarSelectedItemColor;
    }

    public void setTabBarSelectedItemColor(String str) {
        this.tabBarSelectedItemColor = str;
    }

    public void setStatusBarStyle(BarStyle barStyle) {
        this.statusBarStyle = barStyle;
    }

    public BarStyle getStatusBarStyle() {
        return this.statusBarStyle;
    }

    public void setStatusBarColor(int i) {
        this.statusBarColor = i;
    }

    public int getStatusBarColor() {
        return this.statusBarColor;
    }

    public boolean isStatusBarColorAnimated() {
        return this.statusBarColorAnimated;
    }

    public void setStatusBarColorAnimated(boolean z) {
        this.statusBarColorAnimated = z;
    }

    public boolean isStatusBarHidden() {
        return this.statusBarHidden;
    }

    public void setStatusBarHidden(boolean z) {
        this.statusBarHidden = z;
    }

    public void setToolbarBackgroundColor(int i) {
        if (this.toolbarBackgroundColor == this.statusBarColor) {
            this.statusBarColor = i;
        }
        this.toolbarBackgroundColor = i;
    }

    public int getToolbarBackgroundColor() {
        int i = this.toolbarBackgroundColor;
        if (i != INVALID_COLOR) {
            return i;
        }
        return this.statusBarStyle == BarStyle.LightContent ? -16777216 : -1;
    }

    public void setElevation(int i) {
        this.elevation = AppUtils.dp2px(this.context, (float) i);
    }

    public int getElevation() {
        int i = this.elevation;
        if (i != -1) {
            return i;
        }
        this.elevation = AppUtils.dp2px(this.context, 4.0f);
        return this.elevation;
    }

    public void setToolbarTintColor(int i) {
        this.toolbarTintColor = i;
    }

    public int getToolbarTintColor() {
        int i = this.toolbarTintColor;
        if (i != INVALID_COLOR) {
            return i;
        }
        if (this.statusBarStyle == BarStyle.LightContent) {
            return -1;
        }
        if (this.toolbarBackgroundColor == INVALID_COLOR) {
            return Color.parseColor("#666666");
        }
        return -16777216;
    }

    public void setBackIcon(Drawable drawable) {
        this.backIcon = drawable;
    }

    @NonNull
    private Drawable getDefaultBackIcon() {
        Drawable drawable = ContextCompat.getDrawable(this.context, R.drawable.nav_ic_arrow_back);
        if (drawable != null) {
            return drawable;
        }
        throw new NullPointerException("should not happen");
    }

    public Drawable getBackIcon() {
        Drawable drawable;
        if (this.backIcon == null) {
            this.backIcon = getDefaultBackIcon();
        }
        if (this.backIcon.getConstantState() != null) {
            drawable = DrawableCompat.wrap(this.backIcon.getConstantState().newDrawable()).mutate();
        } else {
            drawable = this.backIcon;
        }
        Drawable mutate = DrawableCompat.wrap(drawable).mutate();
        DrawableCompat.setTint(mutate, getToolbarTintColor());
        return mutate;
    }

    public void setTitleTextColor(int i) {
        this.titleTextColor = i;
    }

    public int getTitleTextColor() {
        int i = this.titleTextColor;
        if (i != INVALID_COLOR) {
            return i;
        }
        if (this.statusBarStyle == BarStyle.LightContent) {
            return -1;
        }
        if (this.toolbarBackgroundColor == INVALID_COLOR) {
            return Color.parseColor("#666666");
        }
        return -16777216;
    }

    public void setTitleTextSize(int i) {
        this.titleTextSize = i;
    }

    public int getTitleTextSize() {
        return this.titleTextSize;
    }

    public float getToolbarAlpha() {
        return this.toolbarAlpha;
    }

    public void setToolbarAlpha(float f) {
        this.toolbarAlpha = f;
    }

    public boolean isToolbarShadowHidden() {
        return this.toolbarShadowHidden;
    }

    public void setToolbarShadowHidden(boolean z) {
        this.toolbarShadowHidden = z;
    }

    public Drawable getShadow() {
        return this.shadow;
    }

    public void setShadow(Drawable drawable) {
        this.shadow = drawable;
    }

    public Drawable getTabBarShadow() {
        return this.tabBarShadow;
    }

    public void setTabBarShadow(Drawable drawable) {
        this.tabBarShadow = drawable;
    }

    public void setToolbarButtonTextSize(int i) {
        this.toolbarButtonTextSize = i;
    }

    public int getToolbarButtonTextSize() {
        return this.toolbarButtonTextSize;
    }

    public void setTitleGravity(int i) {
        this.titleGravity = i;
    }

    public int getTitleGravity() {
        return this.titleGravity;
    }

    public boolean isSwipeBackEnabled() {
        return this.swipeBackEnabled;
    }

    public void setSwipeBackEnabled(boolean z) {
        this.swipeBackEnabled = z;
    }

    public String getBadgeColor() {
        return this.badgeColor;
    }

    public void setBadgeColor(String str) {
        this.badgeColor = str;
    }

    public Integer getNavigationBarColor() {
        return this.navigationBarColor;
    }

    public void setNavigationBarColor(Integer num) {
        this.navigationBarColor = num;
    }

    @Override // java.lang.Object
    public Style clone() throws CloneNotSupportedException {
        return (Style) super.clone();
    }
}
