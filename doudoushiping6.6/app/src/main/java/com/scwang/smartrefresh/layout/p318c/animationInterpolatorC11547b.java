package com.scwang.smartrefresh.layout.p318c;

import android.content.res.Resources;
import android.graphics.PointF;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.view.NestedScrollingChild;
import android.support.p019v4.view.NestedScrollingParent;
import android.support.p019v4.view.ScrollingView;
import android.support.p019v4.view.ViewPager;
import android.support.p019v4.widget.NestedScrollView;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.ScrollView;

/* renamed from: com.scwang.smartrefresh.layout.c.b  reason: invalid class name */
/* loaded from: classes4.dex */
public class animationInterpolatorC11547b implements Interpolator {

    /* renamed from: a */
    public static int f39495a = 0;

    /* renamed from: b */
    public static int f39496b = 1;

    /* renamed from: e */
    private static final float f39498e = 8.0f;

    /* renamed from: c */
    private int f39501c;

    /* renamed from: d */
    private static float f39497d = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: f */
    private static final float f39499f = 1.0f / m33308b(1.0f);

    /* renamed from: g */
    private static final float f39500g = 1.0f - (f39499f * m33308b(1.0f));

    public animationInterpolatorC11547b(int i) {
        this.f39501c = i;
    }

    /* renamed from: a */
    public static int m33314a(View view) {
        int i;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        if (layoutParams.height > 0) {
            i = View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824);
        } else {
            i = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(childMeasureSpec, i);
        return view.getMeasuredHeight();
    }

    /* renamed from: a */
    public static void m33309a(@AbstractC0208af AbsListView absListView, int i) {
        View childAt;
        if (Build.VERSION.SDK_INT >= 19) {
            absListView.scrollListBy(i);
        } else if (absListView instanceof ListView) {
            int firstVisiblePosition = absListView.getFirstVisiblePosition();
            if (firstVisiblePosition != -1 && (childAt = absListView.getChildAt(0)) != null) {
                ((ListView) absListView).setSelectionFromTop(firstVisiblePosition, childAt.getTop() - i);
            }
        } else {
            absListView.smoothScrollBy(i, 0);
        }
    }

    /* renamed from: b */
    public static boolean m33307b(View view) {
        return (view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof ScrollingView) || (view instanceof WebView) || (view instanceof NestedScrollingChild);
    }

    /* renamed from: c */
    public static boolean m33305c(View view) {
        return m33307b(view) || (view instanceof ViewPager) || (view instanceof NestedScrollingParent);
    }

    /* renamed from: a */
    public static void m33313a(View view, int i) {
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i);
        } else if (view instanceof AbsListView) {
            if (Build.VERSION.SDK_INT >= 21) {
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

    /* renamed from: a */
    public static boolean m33312a(@AbstractC0208af View view, PointF pointF) {
        if (m33306b(view, -1) && view.getVisibility() == 0) {
            return false;
        }
        if (!(view instanceof ViewGroup) || pointF == null) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        PointF pointF2 = new PointF();
        for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount - 1);
            if (m33310a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                if ("fixed".equals(childAt.getTag()) || "fixed-bottom".equals(childAt.getTag())) {
                    return false;
                } else {
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean a = m33312a(childAt, pointF);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return a;
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m33311a(@AbstractC0208af View view, PointF pointF, boolean z) {
        if (m33306b(view, 1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null && !m33307b(view)) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (m33310a(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if ("fixed".equals(childAt.getTag()) || "fixed-top".equals(childAt.getTag())) {
                        return false;
                    } else {
                        pointF.offset(pointF2.x, pointF2.y);
                        boolean a = m33311a(childAt, pointF, z);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return a;
                    }
                }
            }
        }
        return z || m33306b(view, -1);
    }

    /* renamed from: b */
    public static boolean m33306b(@AbstractC0208af View view, int i) {
        int i2;
        if (Build.VERSION.SDK_INT >= 14) {
            return view.canScrollVertically(i);
        }
        if (!(view instanceof AbsListView)) {
            return i > 0 ? view.getScrollY() < 0 : view.getScrollY() > 0;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        AbsListView absListView = (AbsListView) view;
        int childCount = viewGroup.getChildCount();
        return i > 0 ? childCount > 0 && (absListView.getLastVisiblePosition() < (i2 = childCount - 1) || viewGroup.getChildAt(i2).getBottom() > view.getPaddingBottom()) : childCount > 0 && (absListView.getFirstVisiblePosition() > 0 || viewGroup.getChildAt(0).getTop() < view.getPaddingTop());
    }

    /* renamed from: a */
    public static boolean m33310a(@AbstractC0208af View view, @AbstractC0208af View view2, float f, float f2, PointF pointF) {
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f, f2};
        fArr[0] = fArr[0] + (view.getScrollX() - view2.getLeft());
        fArr[1] = fArr[1] + (view.getScrollY() - view2.getTop());
        boolean z = fArr[0] >= 0.0f && fArr[1] >= 0.0f && fArr[0] < ((float) view2.getWidth()) && fArr[1] < ((float) view2.getHeight());
        if (z && pointF != null) {
            pointF.set(fArr[0] - f, fArr[1] - f2);
        }
        return z;
    }

    /* renamed from: a */
    public static int m33316a(float f) {
        return (int) ((f * f39497d) + 0.5f);
    }

    /* renamed from: a */
    public static float m33315a(int i) {
        return i / f39497d;
    }

    /* renamed from: b */
    private static float m33308b(float f) {
        float f2 = f * 8.0f;
        if (f2 < 1.0f) {
            return f2 - (1.0f - ((float) Math.exp(-f2)));
        }
        return ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f) + 0.36787945f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (this.f39501c == f39496b) {
            float f2 = 1.0f - f;
            return 1.0f - (f2 * f2);
        }
        float b = f39499f * m33308b(f);
        return b > 0.0f ? b + f39500g : b;
    }
}
