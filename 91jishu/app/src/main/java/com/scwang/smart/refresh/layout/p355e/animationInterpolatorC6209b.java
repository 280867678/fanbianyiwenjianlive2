package com.scwang.smart.refresh.layout.p355e;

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
import com.scwang.smart.refresh.layout.p351a.AbstractC6185a;
import com.scwang.smart.refresh.layout.p353c.C6194a;
import p006b.p028g.p038l.AbstractC1138k;
import p006b.p028g.p038l.AbstractC1142o;
import p006b.p028g.p038l.AbstractC1147t;

/* renamed from: com.scwang.smart.refresh.layout.e.b */
/* loaded from: classes.dex */
public class animationInterpolatorC6209b implements Interpolator {

    /* renamed from: a */
    public static int f25111a = 0;

    /* renamed from: b */
    public static int f25112b = 1;

    /* renamed from: c */
    private static float f25113c = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: d */
    private static final float f25114d;

    /* renamed from: e */
    private static final float f25115e;

    /* renamed from: f */
    private int f25116f;

    static {
        float m5076k = 1.0f / m5076k(1.0f);
        f25114d = m5076k;
        f25115e = 1.0f - (m5076k * m5076k(1.0f));
    }

    public animationInterpolatorC6209b(int i) {
        this.f25116f = i;
    }

    /* renamed from: a */
    public static boolean m5086a(View view, PointF pointF, boolean z) {
        if (!view.canScrollVertically(1) || view.getVisibility() != 0) {
            if ((view instanceof ViewGroup) && pointF != null && !m5081f(view)) {
                ViewGroup viewGroup = (ViewGroup) view;
                PointF pointF2 = new PointF();
                for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount - 1);
                    if (m5080g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                        Object tag = childAt.getTag(C6194a.f25067a);
                        if ("fixed".equals(tag) || "fixed-top".equals(tag)) {
                            return false;
                        }
                        pointF.offset(pointF2.x, pointF2.y);
                        boolean m5086a = m5086a(childAt, pointF, z);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return m5086a;
                    }
                }
            }
            return z || view.canScrollVertically(-1);
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m5085b(View view, PointF pointF) {
        if (!view.canScrollVertically(-1) || view.getVisibility() != 0) {
            if (!(view instanceof ViewGroup) || pointF == null) {
                return true;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (m5080g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    Object tag = childAt.getTag(C6194a.f25067a);
                    if ("fixed".equals(tag) || "fixed-bottom".equals(tag)) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean m5085b = m5085b(childAt, pointF);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return m5085b;
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public static int m5084c(float f) {
        return (int) ((f * f25113c) + 0.5f);
    }

    /* renamed from: d */
    public static void m5083d(View view, int i) {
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
            ((NestedScrollView) view).m24498s(i);
        } else if (!(view instanceof RecyclerView)) {
        } else {
            ((RecyclerView) view).m23744d0(0, i);
        }
    }

    /* renamed from: e */
    public static boolean m5082e(View view) {
        if (view instanceof AbstractC6185a) {
            return false;
        }
        return m5081f(view) || (view instanceof ViewPager) || (view instanceof AbstractC1142o);
    }

    /* renamed from: f */
    public static boolean m5081f(View view) {
        if (view instanceof AbstractC6185a) {
            return false;
        }
        return (view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof AbstractC1147t) || (view instanceof WebView) || (view instanceof AbstractC1138k);
    }

    /* renamed from: g */
    public static boolean m5080g(View view, View view2, float f, float f2, PointF pointF) {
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
    public static int m5079h(View view) {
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
    public static float m5078i(int i) {
        return i / f25113c;
    }

    /* renamed from: j */
    public static void m5077j(AbsListView absListView, int i) {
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
    private static float m5076k(float f) {
        float f2 = f * 8.0f;
        return f2 < 1.0f ? f2 - (1.0f - ((float) Math.exp(-f2))) : ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f) + 0.36787945f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (this.f25116f == f25112b) {
            float f2 = 1.0f - f;
            return 1.0f - (f2 * f2);
        }
        float m5076k = f25114d * m5076k(f);
        return m5076k > 0.0f ? m5076k + f25115e : m5076k;
    }
}
