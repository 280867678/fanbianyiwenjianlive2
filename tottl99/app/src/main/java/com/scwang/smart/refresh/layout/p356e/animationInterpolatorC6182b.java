package com.scwang.smart.refresh.layout.p356e;

import android.content.res.Resources;
import android.graphics.PointF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smart.refresh.layout.p352a.AbstractC6158a;
import com.scwang.smart.refresh.layout.p354c.C6167a;
import p006b.p028g.p038l.AbstractC1120k;
import p006b.p028g.p038l.AbstractC1124o;
import p006b.p028g.p038l.AbstractC1129t;

/* renamed from: com.scwang.smart.refresh.layout.e.b */
/* loaded from: classes.dex */
public class animationInterpolatorC6182b implements Interpolator {

    /* renamed from: a */
    public static int f22959a = 0;

    /* renamed from: b */
    public static int f22960b = 1;

    /* renamed from: c */
    private static float f22961c = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: d */
    private static final float f22962d;

    /* renamed from: e */
    private static final float f22963e;

    /* renamed from: f */
    private int f22964f;

    static {
        float m26911k = 1.0f / m26911k(1.0f);
        f22962d = m26911k;
        f22963e = 1.0f - (m26911k * m26911k(1.0f));
    }

    public animationInterpolatorC6182b(int i) {
        this.f22964f = i;
    }

    /* renamed from: a */
    public static boolean m26901a(View view, PointF pointF, boolean z) {
        if (!view.canScrollVertically(1) || view.getVisibility() != 0) {
            if ((view instanceof ViewGroup) && pointF != null && !m26906f(view)) {
                ViewGroup viewGroup = (ViewGroup) view;
                PointF pointF2 = new PointF();
                for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount - 1);
                    if (m26907g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                        Object tag = childAt.getTag(C6167a.f22915a);
                        if ("fixed".equals(tag) || "fixed-top".equals(tag)) {
                            return false;
                        }
                        pointF.offset(pointF2.x, pointF2.y);
                        boolean m26901a = m26901a(childAt, pointF, z);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return m26901a;
                    }
                }
            }
            return z || view.canScrollVertically(-1);
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m26902b(View view, PointF pointF) {
        if (!view.canScrollVertically(-1) || view.getVisibility() != 0) {
            if (!(view instanceof ViewGroup) || pointF == null) {
                return true;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (m26907g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    Object tag = childAt.getTag(C6167a.f22915a);
                    if ("fixed".equals(tag) || "fixed-bottom".equals(tag)) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean m26902b = m26902b(childAt, pointF);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return m26902b;
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public static int m26903c(float f) {
        return (int) ((f * f22961c) + 0.5f);
    }

    /* renamed from: d */
    public static void m26904d(View view, int i) {
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i);
        } else if (view instanceof AbsListView) {
            if (Build.VERSION.SDK_INT < 21) {
                return;
            }
            ((AbsListView) view).fling(i);
        } else if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).mo2811s(i);
        } else if (!(view instanceof RecyclerView)) {
        } else {
            ((RecyclerView) view).mo3800d0(0, i);
        }
    }

    /* renamed from: e */
    public static boolean m26905e(View view) {
        if (view instanceof AbstractC6158a) {
            return false;
        }
        return m26906f(view) || (view instanceof ViewPager) || (view instanceof AbstractC1124o);
    }

    /* renamed from: f */
    public static boolean m26906f(View view) {
        if (view instanceof AbstractC6158a) {
            return false;
        }
        return (view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof AbstractC1129t) || (view instanceof WebView) || (view instanceof AbstractC1120k);
    }

    /* renamed from: g */
    public static boolean m26907g(View view, View view2, float f, float f2, PointF pointF) {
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

    /* renamed from: h */
    public static int m26908h(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i = layoutParams.height;
        view.measure(childMeasureSpec, i > 0 ? View.MeasureSpec.makeMeasureSpec(i, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    /* renamed from: i */
    public static float m26909i(int i) {
        return i / f22961c;
    }

    /* renamed from: j */
    public static void m26910j(AbsListView absListView, int i) {
        View childAt;
        if (Build.VERSION.SDK_INT >= 19) {
            absListView.scrollListBy(i);
        } else if (!(absListView instanceof ListView)) {
            absListView.smoothScrollBy(i, 0);
        } else {
            int firstVisiblePosition = absListView.getFirstVisiblePosition();
            if (firstVisiblePosition == -1 || (childAt = absListView.getChildAt(0)) == null) {
                return;
            }
            ((ListView) absListView).setSelectionFromTop(firstVisiblePosition, childAt.getTop() - i);
        }
    }

    /* renamed from: k */
    private static float m26911k(float f) {
        float f2 = f * 8.0f;
        return f2 < 1.0f ? f2 - (1.0f - ((float) Math.exp(-f2))) : ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f) + 0.36787945f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (this.f22964f == f22960b) {
            float f2 = 1.0f - f;
            return 1.0f - (f2 * f2);
        }
        float m26911k = f22962d * m26911k(f);
        return m26911k > 0.0f ? m26911k + f22963e : m26911k;
    }
}
