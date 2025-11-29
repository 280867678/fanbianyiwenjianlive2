package com.ashokvarma.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.support.annotation.ColorInt;
import android.support.annotation.ColorRes;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import me.listenzz.navigation.AppUtils;
import me.listenzz.navigation.AwesomeActivity;
import me.listenzz.navigation.R;

public class InternalTabBar extends BottomNavigationBar {
    private boolean isInitialized;
    private List<TextView> redPoints = new ArrayList();
    private Drawable shadow = new ColorDrawable(Color.parseColor("#dddddd"));

    public InternalTabBar(Context context) {
        super(context);
    }

    public InternalTabBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InternalTabBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public InternalTabBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (Build.VERSION.SDK_INT >= 21) {
            setElevation(0.0f);
        }
        if (this.shadow != null) {
            this.shadow.setBounds(0, 0, getWidth(), (int) getContext().getResources().getDisplayMetrics().density);
            this.shadow.draw(canvas);
        }
    }

    public void setShadow(@Nullable Drawable drawable) {
        this.shadow = drawable;
        postInvalidate();
    }

    @Override // com.ashokvarma.bottomnavigation.BottomNavigationBar
    public void initialise() {
        super.initialise();
        this.isInitialized = true;
        int size = this.mBottomNavigationTabs.size();
        Context context = getContext();
        for (int i = 0; i < size; i++) {
            BottomNavigationTab bottomNavigationTab = (BottomNavigationTab) this.mBottomNavigationTabs.get(i);
            bottomNavigationTab.iconView.setScaleType(ImageView.ScaleType.CENTER);
            TextView textView = new TextView(context);
            int dp2px = AppUtils.dp2px(context, 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dp2px, dp2px);
            layoutParams.gravity = 53;
            layoutParams.topMargin = AppUtils.dp2px(context, 4.0f);
            layoutParams.rightMargin = AppUtils.dp2px(context, 7.0f);
            bottomNavigationTab.iconContainerView.addView(textView, layoutParams);
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.nav_red_point);
            if ((context instanceof AwesomeActivity) && drawable != null) {
                drawable.setColorFilter(Color.parseColor(((AwesomeActivity) context).getStyle().getBadgeColor()), PorterDuff.Mode.SRC_IN);
            }
            textView.setBackground(drawable);
            textView.setVisibility(8);
            this.redPoints.add(textView);
        }
    }

    public ImageView imageViewAtTab(int i) {
        return ((BottomNavigationTab) this.mBottomNavigationTabs.get(i)).iconView;
    }

    public void setTabIcon(int i, Drawable drawable, Drawable drawable2) {
        ImageView imageViewAtTab = imageViewAtTab(i);
        BottomNavigationTab bottomNavigationTab = (BottomNavigationTab) this.mBottomNavigationTabs.get(i);
        if (drawable2 != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{16842913}, drawable);
            stateListDrawable.addState(new int[]{-16842913}, drawable2);
            stateListDrawable.addState(new int[0], drawable2);
            imageViewAtTab.setImageDrawable(stateListDrawable);
            return;
        }
        DrawableCompat.setTintList(drawable, new ColorStateList(new int[][]{new int[]{16842913}, new int[]{-16842913}, new int[0]}, new int[]{getActiveColor(), getInActiveColor(), getInActiveColor()}));
        imageViewAtTab.setImageDrawable(drawable);
    }

    public void setTabItemColor(String str, String str2) {
        setActiveColor(str);
        setInActiveColor(str2);
        int size = this.mBottomNavigationTabs.size();
        for (int i = 0; i < size; i++) {
            setTabItemColor(i, Color.parseColor(str), Color.parseColor(str2));
        }
    }

    public void setTabItemColor(int i, @ColorInt int i2, @ColorInt int i3) {
        BottomNavigationTab bottomNavigationTab = (BottomNavigationTab) this.mBottomNavigationTabs.get(i);
        ImageView imageViewAtTab = imageViewAtTab(i);
        Drawable drawable = imageViewAtTab.getDrawable();
        if (!(drawable instanceof StateListDrawable)) {
            DrawableCompat.setTintList(drawable, new ColorStateList(new int[][]{new int[]{16842913}, new int[]{-16842913}, new int[0]}, new int[]{i2, i3, i3}));
            imageViewAtTab.setImageDrawable(drawable);
        }
        bottomNavigationTab.setActiveColor(i2);
        bottomNavigationTab.setInactiveColor(i3);
        TextView textView = bottomNavigationTab.labelView;
        if (!bottomNavigationTab.isActive) {
            i2 = i3;
        }
        textView.setTextColor(i2);
    }

    public void setTabItemColor(@ColorRes int i, @ColorRes int i2) {
        setActiveColor(i);
        setInActiveColor(i2);
        int size = this.mBottomNavigationTabs.size();
        for (int i3 = 0; i3 < size; i3++) {
            setTabItemColor(i3, ContextCompat.getColor(getContext(), i), ContextCompat.getColor(getContext(), i2));
        }
    }

    public TextView badgeViewAtTab(int i) {
        return ((BottomNavigationTab) this.mBottomNavigationTabs.get(i)).badgeView;
    }

    public void setBadge(int i, String str) {
        TextView badgeViewAtTab = badgeViewAtTab(i);
        if (TextUtils.isEmpty(str)) {
            badgeViewAtTab.setVisibility(8);
            return;
        }
        badgeViewAtTab.setText(str);
        badgeViewAtTab.setVisibility(0);
    }

    public TextView redPointAtTab(int i) {
        return this.redPoints.get(i);
    }

    public void setRedPoint(int i, boolean z) {
        TextView redPointAtTab = redPointAtTab(i);
        if (!z) {
            redPointAtTab.setVisibility(8);
        } else {
            redPointAtTab.setVisibility(0);
        }
    }

    public void setTabBarBackgroundColor(String str) {
        if (this.isInitialized) {
            findViewById(R.id.bottom_navigation_bar_container).setBackgroundColor(Color.parseColor(str));
        } else {
            setBarBackgroundColor(str);
        }
    }
}
