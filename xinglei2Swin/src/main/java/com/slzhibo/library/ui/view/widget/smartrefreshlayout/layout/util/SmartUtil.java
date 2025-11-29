package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util;

import android.content.res.Resources;
import android.graphics.PointF;
import android.os.Build.VERSION;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

public class SmartUtil implements Interpolator {
    public static int INTERPOLATOR_DECELERATE = 1;
    public static int INTERPOLATOR_VISCOUS_FLUID = 0;
    private static final float VISCOUS_FLUID_NORMALIZE = (1.0f / viscousFluid(1.0f));
    private static final float VISCOUS_FLUID_OFFSET = (1.0f - (VISCOUS_FLUID_NORMALIZE * viscousFluid(1.0f)));
    private static final float VISCOUS_FLUID_SCALE = 8.0f;
    private static float density = Resources.getSystem().getDisplayMetrics().density;
    private int type;

    public SmartUtil(int i) {
        this.type = i;
    }

    public static int measureViewHeight(View view) {
        LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i = layoutParams.height;
        if (i > 0) {
            i = MeasureSpec.makeMeasureSpec(i, 1073741824);
        } else {
            i = MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(childMeasureSpec, i);
        return view.getMeasuredHeight();
    }

    @RequiresApi(api = 21)
    public static void scrollListBy(@NonNull AbsListView absListView, int i) {
        if (VERSION.SDK_INT >= 19) {
            absListView.scrollListBy(i);
        } else if (absListView instanceof ListView) {
            int firstVisiblePosition = absListView.getFirstVisiblePosition();
            if (firstVisiblePosition != -1) {
                View childAt = absListView.getChildAt(0);
                if (childAt != null) {
                    absListView.setSelectionFromTop(firstVisiblePosition, childAt.getTop() - i);
                }
            }
        } else {
            absListView.smoothScrollBy(i, 0);
        }
    }

    public static boolean isScrollableView(View view) {
        if (!((view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof ScrollingView) || (view instanceof WebView))) {
            if ((view instanceof NestedScrollingChild) == null) {
                return null;
            }
        }
        return true;
    }

    public static boolean isContentView(View view) {
        if (!(isScrollableView(view) || (view instanceof ViewPager))) {
            if ((view instanceof NestedScrollingParent) == null) {
                return null;
            }
        }
        return true;
    }

    public static void fling(View view, int i) {
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i);
        } else if (view instanceof AbsListView) {
            if (VERSION.SDK_INT >= 21) {
                ((AbsListView) view).fling(i);
            }
        } else if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).fling(i);
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).fling(0, i);
        }
    }

    public static boolean canRefresh(@NonNull View view, PointF pointF) {
        if (canScrollVertically(view, -1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (isTransformedTouchPointInView(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if ("fixed".equals(childAt.getTag()) == null) {
                        if ("fixed-bottom".equals(childAt.getTag()) == null) {
                            pointF.offset(pointF2.x, pointF2.y);
                            view = canRefresh(childAt, pointF);
                            pointF.offset(-pointF2.x, -pointF2.y);
                            return view;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean canLoadMore(@NonNull View view, PointF pointF, boolean z) {
        boolean z2 = true;
        if (canScrollVertically(view, 1) && view.getVisibility() == 0) {
            return false;
        }
        if (!(!(view instanceof ViewGroup) || pointF == null || isScrollableView(view))) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (isTransformedTouchPointInView(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if ("fixed".equals(childAt.getTag()) == null) {
                        if ("fixed-top".equals(childAt.getTag()) == null) {
                            pointF.offset(pointF2.x, pointF2.y);
                            view = canLoadMore(childAt, pointF, z);
                            pointF.offset(-pointF2.x, -pointF2.y);
                            return view;
                        }
                    }
                    return false;
                }
            }
        }
        if (!z) {
            if (canScrollVertically(view, -1) == null) {
                z2 = false;
            }
        }
        return z2;
    }

    public static boolean canScrollVertically(@NonNull View view, int i) {
        if (VERSION.SDK_INT >= 14) {
            return view.canScrollVertically(i);
        }
        boolean z = true;
        if (view instanceof AbsListView) {
            ViewGroup viewGroup = (ViewGroup) view;
            AbsListView absListView = (AbsListView) view;
            int childCount = viewGroup.getChildCount();
            if (i > 0) {
                if (childCount > 0) {
                    childCount--;
                    if (absListView.getLastVisiblePosition() >= childCount) {
                        if (viewGroup.getChildAt(childCount).getBottom() > view.getPaddingBottom()) {
                        }
                    }
                    return z;
                }
                z = false;
                return z;
            }
            if (childCount > 0) {
                if (absListView.getFirstVisiblePosition() <= 0) {
                    if (viewGroup.getChildAt(0).getTop() < view.getPaddingTop()) {
                    }
                }
                return z;
            }
            z = false;
            return z;
        } else if (i > 0) {
            if (view.getScrollY() >= null) {
                z = false;
            }
            return z;
        } else {
            if (view.getScrollY() <= null) {
                z = false;
            }
            return z;
        }
    }

    public static boolean isTransformedTouchPointInView(@NonNull View view, @NonNull View view2, float f, float f2, PointF pointF) {
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = new float[]{f, f2};
        fArr[0] = fArr[0] + ((float) (view.getScrollX() - view2.getLeft()));
        fArr[1] = fArr[1] + ((float) (view.getScrollY() - view2.getTop()));
        view = (fArr[0] < null || fArr[1] < null || fArr[0] >= ((float) view2.getWidth()) || fArr[1] >= ((float) view2.getHeight())) ? null : true;
        if (!(view == null || pointF == null)) {
            pointF.set(fArr[0] - f, fArr[1] - f2);
        }
        return view;
    }

    public static int dp2px(float f) {
        return (int) ((f * density) + 0.5f);
    }

    public static float px2dp(int i) {
        return ((float) i) / density;
    }

    private static float viscousFluid(float f) {
        f *= 8.0f;
        if (f < 1.0f) {
            return f - (1.0f - ((float) Math.exp((double) (-f))));
        }
        return ((1.0f - ((float) Math.exp((double) (1.0f - f)))) * 0.63212055f) + 0.36787945f;
    }

    public float getInterpolation(float f) {
        if (this.type == INTERPOLATOR_DECELERATE) {
            f = 1.0f - f;
            return 1.0f - (f * f);
        }
        float viscousFluid = VISCOUS_FLUID_NORMALIZE * viscousFluid(f);
        if (viscousFluid > 0.0f) {
            viscousFluid += VISCOUS_FLUID_OFFSET;
        }
        return viscousFluid;
    }
}
