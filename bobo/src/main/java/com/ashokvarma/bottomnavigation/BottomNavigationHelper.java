package com.ashokvarma.bottomnavigation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewAnimationUtils;

class BottomNavigationHelper {
    private BottomNavigationHelper() {
    }

    static int[] getMeasurementsForFixedMode(Context context, int i, int i2, boolean z) {
        int[] iArr = new int[2];
        int dimension = (int) context.getResources().getDimension(R.dimen.fixed_min_width_small_views);
        int dimension2 = (int) context.getResources().getDimension(R.dimen.fixed_min_width);
        int i3 = i / i2;
        if (i3 < dimension && z) {
            dimension2 = (int) context.getResources().getDimension(R.dimen.fixed_min_width);
        } else if (i3 <= dimension2) {
            dimension2 = i3;
        }
        iArr[0] = dimension2;
        return iArr;
    }

    static int[] getMeasurementsForShiftingMode(Context context, int i, int i2, boolean z) {
        int i3;
        int i4;
        double d;
        int[] iArr = new int[2];
        int dimension = (int) context.getResources().getDimension(R.dimen.shifting_min_width_inactive);
        int dimension2 = (int) context.getResources().getDimension(R.dimen.shifting_max_width_inactive);
        double d2 = (double) dimension;
        double d3 = (double) i2;
        Double.isNaN(d3);
        double d4 = 0.5d + d3;
        Double.isNaN(d2);
        double d5 = (double) dimension2;
        Double.isNaN(d3);
        double d6 = 0.75d + d3;
        Double.isNaN(d5);
        double d7 = d5 * d6;
        double d8 = (double) i;
        if (d8 >= d2 * d4) {
            if (d8 > d7) {
                Double.isNaN(d5);
                i3 = (int) (d5 * 1.75d);
                i4 = dimension2;
            } else {
                Double.isNaN(d3);
                double d9 = d3 + 0.625d;
                Double.isNaN(d2);
                double d10 = d2 * d9;
                Double.isNaN(d2);
                double d11 = d2 * d6;
                Double.isNaN(d8);
                int i5 = (int) (d8 / d4);
                double d12 = (double) i5;
                Double.isNaN(d12);
                int i6 = (int) (d12 * 1.5d);
                if (d8 > d10) {
                    Double.isNaN(d8);
                    int i7 = (int) (d8 / d9);
                    double d13 = (double) i7;
                    Double.isNaN(d13);
                    int i8 = (int) (d13 * 1.625d);
                    if (d8 > d11) {
                        Double.isNaN(d8);
                        i4 = (int) (d8 / d6);
                        double d14 = (double) i4;
                        Double.isNaN(d14);
                        d = d14 * 1.75d;
                    } else {
                        i4 = i7;
                        i3 = i8;
                    }
                } else {
                    i4 = i5;
                    i3 = i6;
                }
            }
            iArr[0] = i4;
            iArr[1] = i3;
            return iArr;
        } else if (z) {
            Double.isNaN(d2);
            i3 = (int) (d2 * 1.5d);
            i4 = dimension;
            iArr[0] = i4;
            iArr[1] = i3;
            return iArr;
        } else {
            Double.isNaN(d8);
            i4 = (int) (d8 / d4);
            double d15 = (double) i4;
            Double.isNaN(d15);
            d = d15 * 1.5d;
        }
        i3 = (int) d;
        iArr[0] = i4;
        iArr[1] = i3;
        return iArr;
    }

    static void bindTabWithData(BottomNavigationItem bottomNavigationItem, BottomNavigationTab bottomNavigationTab, BottomNavigationBar bottomNavigationBar) {
        Drawable inactiveIcon;
        Context context = bottomNavigationBar.getContext();
        bottomNavigationTab.setLabel(bottomNavigationItem.getTitle(context));
        bottomNavigationTab.setIcon(bottomNavigationItem.getIcon(context));
        int activeColor = bottomNavigationItem.getActiveColor(context);
        int inActiveColor = bottomNavigationItem.getInActiveColor(context);
        if (activeColor != 0) {
            bottomNavigationTab.setActiveColor(activeColor);
        } else {
            bottomNavigationTab.setActiveColor(bottomNavigationBar.getActiveColor());
        }
        if (inActiveColor != 0) {
            bottomNavigationTab.setInactiveColor(inActiveColor);
        } else {
            bottomNavigationTab.setInactiveColor(bottomNavigationBar.getInActiveColor());
        }
        if (bottomNavigationItem.isInActiveIconAvailable() && (inactiveIcon = bottomNavigationItem.getInactiveIcon(context)) != null) {
            bottomNavigationTab.setInactiveIcon(inactiveIcon);
        }
        bottomNavigationTab.setItemBackgroundColor(bottomNavigationBar.getBackgroundColor());
        BadgeItem badgeItem = bottomNavigationItem.getBadgeItem();
        if (badgeItem != null) {
            badgeItem.bindToBottomTab(bottomNavigationTab);
        }
    }

    static void setBackgroundWithRipple(View view, final View view2, final View view3, final int i, int i2) {
        Animator animator;
        int x = (int) (view.getX() + ((float) (view.getMeasuredWidth() / 2)));
        int measuredHeight = view.getMeasuredHeight() / 2;
        int width = view2.getWidth();
        view2.clearAnimation();
        view3.clearAnimation();
        if (Build.VERSION.SDK_INT >= 21) {
            animator = ViewAnimationUtils.createCircularReveal(view3, x, measuredHeight, 0.0f, (float) width);
        } else {
            view3.setAlpha(0.0f);
            animator = ObjectAnimator.ofFloat(view3, "alpha", 0.0f, 1.0f);
        }
        animator.setDuration((long) i2);
        animator.addListener(new AnimatorListenerAdapter() {
            /* class com.ashokvarma.bottomnavigation.BottomNavigationHelper.AnonymousClass1 */

            public void onAnimationEnd(Animator animator) {
                onCancel();
            }

            public void onAnimationCancel(Animator animator) {
                onCancel();
            }

            private void onCancel() {
                view2.setBackgroundColor(i);
                view3.setVisibility(8);
            }
        });
        view3.setBackgroundColor(i);
        view3.setVisibility(0);
        animator.start();
    }
}
