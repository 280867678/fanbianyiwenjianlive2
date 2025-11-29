package com.seven.movie.commonres.widget.bottomnavigationviewex;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemSelectedListener;
import com.google.android.material.internal.ThemeEnforcement;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue.Application;
import java.lang.ref.WeakReference;

@SuppressLint({"RestrictedApi"})
public class BottomNavigationViewInner extends BottomNavigationView {
    private static boolean isNavigationItemClicking;
    private boolean animationRecord;
    private BottomNavigationItemView[] mButtons;
    private int mItemHeight;
    private float mLargeLabelSize;
    private BottomNavigationMenuView mMenuView;
    private MyOnNavigationItemSelectedListener mMyOnNavigationItemSelectedListener;
    private BottomNavigationViewExOnPageChangeListener mPageChangeListener;
    private float mScaleDownFactor;
    private float mScaleUpFactor;
    private float mShiftAmount;
    private float mSmallLabelSize;
    private ViewPager mViewPager;
    private boolean textVisibility;
    private boolean visibilityHeightRecord;
    private boolean visibilityTextSizeRecord;

    private static class BottomNavigationViewExOnPageChangeListener implements OnPageChangeListener {
        private final WeakReference<BottomNavigationViewInner> mBnveRef;

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public BottomNavigationViewExOnPageChangeListener(BottomNavigationViewInner bottomNavigationViewInner) {
            this.mBnveRef = new WeakReference(bottomNavigationViewInner);
        }

        public void onPageSelected(int i) {
            BottomNavigationViewInner bottomNavigationViewInner = (BottomNavigationViewInner) this.mBnveRef.get();
            if (bottomNavigationViewInner != null && !BottomNavigationViewInner.isNavigationItemClicking) {
                bottomNavigationViewInner.setCurrentItem(i);
            }
        }
    }

    private static class MyOnNavigationItemSelectedListener implements OnNavigationItemSelectedListener {
        private SparseIntArray items;
        private OnNavigationItemSelectedListener listener;
        private int previousPosition = -1;
        private boolean smoothScroll;
        private final WeakReference<ViewPager> viewPagerRef;

        MyOnNavigationItemSelectedListener(ViewPager viewPager, BottomNavigationViewInner bottomNavigationViewInner, boolean z, OnNavigationItemSelectedListener onNavigationItemSelectedListener) {
            this.viewPagerRef = new WeakReference(viewPager);
            this.listener = onNavigationItemSelectedListener;
            this.smoothScroll = z;
            viewPager = bottomNavigationViewInner.getMenu();
            bottomNavigationViewInner = viewPager.size();
            this.items = new SparseIntArray(bottomNavigationViewInner);
            for (z = false; z < bottomNavigationViewInner; z++) {
                this.items.put(viewPager.getItem(z).getItemId(), z);
            }
        }

        public void setOnNavigationItemSelectedListener(OnNavigationItemSelectedListener onNavigationItemSelectedListener) {
            this.listener = onNavigationItemSelectedListener;
        }

        public boolean onNavigationItemSelected(MenuItem menuItem) {
            int i = this.items.get(menuItem.getItemId());
            if (this.previousPosition == i) {
                return true;
            }
            OnNavigationItemSelectedListener onNavigationItemSelectedListener = this.listener;
            if (onNavigationItemSelectedListener != null && !onNavigationItemSelectedListener.onNavigationItemSelected(menuItem)) {
                return false;
            }
            ViewPager viewPager = (ViewPager) this.viewPagerRef.get();
            if (viewPager == null) {
                return false;
            }
            BottomNavigationViewInner.isNavigationItemClicking = true;
            viewPager.setCurrentItem(this.items.get(menuItem.getItemId()), this.smoothScroll);
            BottomNavigationViewInner.isNavigationItemClicking = false;
            this.previousPosition = i;
            return true;
        }
    }

    public BottomNavigationViewInner(Context context) {
        this(context, null);
    }

    public BottomNavigationViewInner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomNavigationViewInner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.textVisibility = true;
        context = ThemeEnforcement.obtainTintedStyledAttributes(context, attributeSet, R$styleable.BottomNavigationView, i, R$style.Widget_Design_BottomNavigationView, new int[]{R$styleable.BottomNavigationView_itemTextAppearanceInactive, R$styleable.BottomNavigationView_itemTextAppearanceActive});
        if (context.hasValue(R$styleable.BottomNavigationView_itemIconTint) == null) {
            clearIconTintColor();
        }
        context.recycle();
    }

    public BottomNavigationViewInner setIconVisibility(boolean z) {
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        BottomNavigationItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
        int length = bottomNavigationItemViews.length;
        int i = 0;
        while (true) {
            String str = Application.icon;
            if (i >= length) {
                break;
            }
            Object obj = bottomNavigationItemViews[i];
            ((ImageView) getField(obj.getClass(), obj, str)).setVisibility(z ? 0 : 4);
            i++;
        }
        if (!z) {
            if (!this.visibilityHeightRecord) {
                this.visibilityHeightRecord = true;
                this.mItemHeight = getItemHeight();
            }
            z = bottomNavigationItemViews[0];
            if (z) {
                final ImageView imageView = (ImageView) getField(z.getClass(), z, str);
                if (imageView != null) {
                    imageView.post(new Runnable() {
                        public void run() {
                            BottomNavigationViewInner bottomNavigationViewInner = BottomNavigationViewInner.this;
                            bottomNavigationViewInner.setItemHeight(bottomNavigationViewInner.mItemHeight - imageView.getMeasuredHeight());
                        }
                    });
                }
            }
        } else if (!this.visibilityHeightRecord) {
            return this;
        } else {
            setItemHeight(this.mItemHeight);
        }
        bottomNavigationMenuView.updateMenuView();
        return this;
    }

    public BottomNavigationViewInner setTextVisibility(boolean z) {
        this.textVisibility = z;
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        for (Object obj : getBottomNavigationItemViews()) {
            TextView textView = (TextView) getField(obj.getClass(), obj, "largeLabel");
            TextView textView2 = (TextView) getField(obj.getClass(), obj, "smallLabel");
            if (!z) {
                if (!(this.visibilityTextSizeRecord || this.animationRecord)) {
                    this.visibilityTextSizeRecord = true;
                    this.mLargeLabelSize = textView.getTextSize();
                    this.mSmallLabelSize = textView2.getTextSize();
                }
                textView.setTextSize(0, 0.0f);
                textView2.setTextSize(0, 0.0f);
            } else if (!this.visibilityTextSizeRecord) {
                break;
            } else {
                textView.setTextSize(0, this.mLargeLabelSize);
                textView2.setTextSize(0, this.mSmallLabelSize);
            }
        }
        if (!z) {
            if (!this.visibilityHeightRecord) {
                this.visibilityHeightRecord = true;
                this.mItemHeight = getItemHeight();
            }
            setItemHeight(this.mItemHeight - getFontHeight(this.mSmallLabelSize));
        } else if (!this.visibilityHeightRecord) {
            return this;
        } else {
            setItemHeight(this.mItemHeight);
        }
        bottomNavigationMenuView.updateMenuView();
        return this;
    }

    private static int getFontHeight(float f) {
        Paint paint = new Paint();
        paint.setTextSize(f);
        f = paint.getFontMetrics();
        return ((int) Math.ceil((double) (f.descent - f.top))) + 2;
    }

    public BottomNavigationViewInner enableAnimation(boolean z) {
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        for (Object obj : getBottomNavigationItemViews()) {
            TextView textView = (TextView) getField(obj.getClass(), obj, "largeLabel");
            TextView textView2 = (TextView) getField(obj.getClass(), obj, "smallLabel");
            String str = "scaleDownFactor";
            String str2 = "scaleUpFactor";
            String str3 = "shiftAmount";
            if (!z) {
                if (!this.animationRecord) {
                    this.animationRecord = true;
                    this.mShiftAmount = ((Float) getField(obj.getClass(), obj, str3)).floatValue();
                    this.mScaleUpFactor = ((Float) getField(obj.getClass(), obj, str2)).floatValue();
                    this.mScaleDownFactor = ((Float) getField(obj.getClass(), obj, str)).floatValue();
                    this.mLargeLabelSize = textView.getTextSize();
                    this.mSmallLabelSize = textView2.getTextSize();
                }
                setField(obj.getClass(), obj, str3, Integer.valueOf(0));
                setField(obj.getClass(), obj, str2, Integer.valueOf(1));
                setField(obj.getClass(), obj, str, Integer.valueOf(1));
                textView.setTextSize(0, this.mSmallLabelSize);
            } else if (!this.animationRecord) {
                return this;
            } else {
                setField(obj.getClass(), obj, str3, Float.valueOf(this.mShiftAmount));
                setField(obj.getClass(), obj, str2, Float.valueOf(this.mScaleUpFactor));
                setField(obj.getClass(), obj, str, Float.valueOf(this.mScaleDownFactor));
                textView.setTextSize(0, this.mLargeLabelSize);
            }
        }
        bottomNavigationMenuView.updateMenuView();
        return this;
    }

    @Deprecated
    public BottomNavigationViewInner enableShiftingMode(boolean z) {
        setLabelVisibilityMode(z ^ 1);
        return this;
    }

    @Deprecated
    public BottomNavigationViewInner enableItemShiftingMode(boolean z) {
        setItemHorizontalTranslationEnabled(z);
        return this;
    }

    public int getCurrentItem() {
        BottomNavigationItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
        Menu menu = getMenu();
        for (int i = 0; i < bottomNavigationItemViews.length; i++) {
            if (menu.getItem(i).isChecked()) {
                return i;
            }
        }
        return 0;
    }

    public int getMenuItemPosition(MenuItem menuItem) {
        menuItem = menuItem.getItemId();
        Menu menu = getMenu();
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            if (menu.getItem(i).getItemId() == menuItem) {
                return i;
            }
        }
        return -1;
    }

    public BottomNavigationViewInner setCurrentItem(int i) {
        setSelectedItemId(getMenu().getItem(i).getItemId());
        return this;
    }

    public OnNavigationItemSelectedListener getOnNavigationItemSelectedListener() {
        return (OnNavigationItemSelectedListener) getField(BottomNavigationView.class, this, "selectedListener");
    }

    public void setOnNavigationItemSelectedListener(OnNavigationItemSelectedListener onNavigationItemSelectedListener) {
        MyOnNavigationItemSelectedListener myOnNavigationItemSelectedListener = this.mMyOnNavigationItemSelectedListener;
        if (myOnNavigationItemSelectedListener == null) {
            super.setOnNavigationItemSelectedListener(onNavigationItemSelectedListener);
        } else {
            myOnNavigationItemSelectedListener.setOnNavigationItemSelectedListener(onNavigationItemSelectedListener);
        }
    }

    public BottomNavigationMenuView getBottomNavigationMenuView() {
        if (this.mMenuView == null) {
            this.mMenuView = (BottomNavigationMenuView) getField(BottomNavigationView.class, this, "menuView");
        }
        return this.mMenuView;
    }

    public BottomNavigationViewInner clearIconTintColor() {
        getBottomNavigationMenuView().setIconTintList(null);
        return this;
    }

    public BottomNavigationItemView[] getBottomNavigationItemViews() {
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.mButtons;
        if (bottomNavigationItemViewArr != null) {
            return bottomNavigationItemViewArr;
        }
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        this.mButtons = (BottomNavigationItemView[]) getField(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "buttons");
        return this.mButtons;
    }

    public BottomNavigationItemView getBottomNavigationItemView(int i) {
        return getBottomNavigationItemViews()[i];
    }

    public ImageView getIconAt(int i) {
        return (ImageView) getField(BottomNavigationItemView.class, getBottomNavigationItemView(i), Application.icon);
    }

    public TextView getSmallLabelAt(int i) {
        return (TextView) getField(BottomNavigationItemView.class, getBottomNavigationItemView(i), "smallLabel");
    }

    public TextView getLargeLabelAt(int i) {
        return (TextView) getField(BottomNavigationItemView.class, getBottomNavigationItemView(i), "largeLabel");
    }

    public int getItemCount() {
        BottomNavigationItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
        if (bottomNavigationItemViews == null) {
            return 0;
        }
        return bottomNavigationItemViews.length;
    }

    public BottomNavigationViewInner setSmallTextSize(float f) {
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            getSmallLabelAt(i).setTextSize(f);
        }
        this.mMenuView.updateMenuView();
        return this;
    }

    public BottomNavigationViewInner setLargeTextSize(float f) {
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            TextView largeLabelAt = getLargeLabelAt(i);
            if (largeLabelAt != null) {
                largeLabelAt.setTextSize(f);
            }
        }
        this.mMenuView.updateMenuView();
        return this;
    }

    public BottomNavigationViewInner setTextSize(float f) {
        setLargeTextSize(f);
        setSmallTextSize(f);
        return this;
    }

    public BottomNavigationViewInner setIconSizeAt(int i, float f, float f2) {
        i = getIconAt(i);
        LayoutParams layoutParams = i.getLayoutParams();
        layoutParams.width = dp2px(getContext(), f);
        layoutParams.height = dp2px(getContext(), f2);
        i.setLayoutParams(layoutParams);
        this.mMenuView.updateMenuView();
        return this;
    }

    public BottomNavigationViewInner setIconSize(float f, float f2) {
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            setIconSizeAt(i, f, f2);
        }
        return this;
    }

    public BottomNavigationViewInner setIconSize(float f) {
        setItemIconSize(dp2px(getContext(), f));
        return this;
    }

    public BottomNavigationViewInner setItemHeight(int i) {
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        setField(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "itemHeight", Integer.valueOf(i));
        bottomNavigationMenuView.updateMenuView();
        return this;
    }

    public int getItemHeight() {
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        return ((Integer) getField(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "itemHeight")).intValue();
    }

    public static int dp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public BottomNavigationViewInner setTypeface(Typeface typeface, int i) {
        int itemCount = getItemCount();
        for (int i2 = 0; i2 < itemCount; i2++) {
            getLargeLabelAt(i2).setTypeface(typeface, i);
            getSmallLabelAt(i2).setTypeface(typeface, i);
        }
        this.mMenuView.updateMenuView();
        return this;
    }

    public BottomNavigationViewInner setTypeface(Typeface typeface) {
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            getLargeLabelAt(i).setTypeface(typeface);
            getSmallLabelAt(i).setTypeface(typeface);
        }
        this.mMenuView.updateMenuView();
        return this;
    }

    private <T> T getField(Class cls, Object obj, String str) {
        try {
            cls = cls.getDeclaredField(str);
            cls.setAccessible(true);
            return cls.get(obj);
        } catch (Class cls2) {
            cls2.printStackTrace();
            return null;
        } catch (Class cls22) {
            cls22.printStackTrace();
            return null;
        }
    }

    private void setField(Class cls, Object obj, String str, Object obj2) {
        try {
            cls = cls.getDeclaredField(str);
            cls.setAccessible(true);
            cls.set(obj, obj2);
        } catch (Class cls2) {
            cls2.printStackTrace();
        } catch (Class cls22) {
            cls22.printStackTrace();
        }
    }

    public BottomNavigationViewInner setupWithViewPager(ViewPager viewPager) {
        return setupWithViewPager(viewPager, false);
    }

    public BottomNavigationViewInner setupWithViewPager(ViewPager viewPager, boolean z) {
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 != null) {
            OnPageChangeListener onPageChangeListener = this.mPageChangeListener;
            if (onPageChangeListener != null) {
                viewPager2.removeOnPageChangeListener(onPageChangeListener);
            }
        }
        if (viewPager == null) {
            this.mViewPager = null;
            super.setOnNavigationItemSelectedListener(null);
            return this;
        }
        this.mViewPager = viewPager;
        if (this.mPageChangeListener == null) {
            this.mPageChangeListener = new BottomNavigationViewExOnPageChangeListener(this);
        }
        viewPager.addOnPageChangeListener(this.mPageChangeListener);
        this.mMyOnNavigationItemSelectedListener = new MyOnNavigationItemSelectedListener(viewPager, this, z, getOnNavigationItemSelectedListener());
        super.setOnNavigationItemSelectedListener(this.mMyOnNavigationItemSelectedListener);
        return this;
    }

    public BottomNavigationViewInner enableShiftingMode(int i, boolean z) {
        getBottomNavigationItemView(i).setShifting(z);
        return this;
    }

    public BottomNavigationViewInner setItemBackground(int i, int i2) {
        getBottomNavigationItemView(i).setItemBackground(i2);
        return this;
    }

    public BottomNavigationViewInner setIconTintList(int i, ColorStateList colorStateList) {
        getBottomNavigationItemView(i).setIconTintList(colorStateList);
        return this;
    }

    public BottomNavigationViewInner setTextTintList(int i, ColorStateList colorStateList) {
        getBottomNavigationItemView(i).setTextColor(colorStateList);
        return this;
    }

    public BottomNavigationViewInner setIconsMarginTop(int i) {
        for (int i2 = 0; i2 < getItemCount(); i2++) {
            setIconMarginTop(i2, i);
        }
        return this;
    }

    public BottomNavigationViewInner setIconMarginTop(int i, int i2) {
        setField(BottomNavigationItemView.class, getBottomNavigationItemView(i), "defaultMargin", Integer.valueOf(i2));
        this.mMenuView.updateMenuView();
        return this;
    }
}
