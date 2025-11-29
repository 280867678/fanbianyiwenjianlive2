package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class PagerSnapHelper extends SnapHelper {
    @Nullable

    /* renamed from: d */
    public OrientationHelper f5259d;
    @Nullable

    /* renamed from: e */
    public OrientationHelper f5260e;

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    /* renamed from: a */
    public int[] mo37151a(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        int[] iArr = new int[2];
        if (layoutManager.mo37128a()) {
            iArr[0] = m37597a(layoutManager, view, m37594d(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.mo37097b()) {
            iArr[1] = m37597a(layoutManager, view, m37592f(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: b */
    public LinearSmoothScroller mo37147b(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider)) {
            return null;
        }
        return new LinearSmoothScroller(this.f5439a.getContext()) { // from class: androidx.recyclerview.widget.PagerSnapHelper.1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            /* renamed from: a */
            public void mo37144a(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                PagerSnapHelper pagerSnapHelper = PagerSnapHelper.this;
                int[] a = pagerSnapHelper.mo37151a(pagerSnapHelper.f5439a.getLayoutManager(), view);
                int i = a[0];
                int i2 = a[1];
                int d = m37648d(Math.max(Math.abs(i), Math.abs(i2)));
                if (d > 0) {
                    action.m37209a(i, i2, d, this.f5225j);
                }
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            /* renamed from: e */
            public int mo37590e(int i) {
                return Math.min(100, super.mo37590e(i));
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            /* renamed from: a */
            public float mo20904a(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }
        };
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    /* renamed from: c */
    public View mo36119c(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.mo37097b()) {
            return m37596a(layoutManager, m37592f(layoutManager));
        }
        if (layoutManager.mo37128a()) {
            return m37596a(layoutManager, m37594d(layoutManager));
        }
        return null;
    }

    @NonNull
    /* renamed from: d */
    public final OrientationHelper m37594d(@NonNull RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.f5260e;
        if (orientationHelper == null || orientationHelper.f5256a != layoutManager) {
            this.f5260e = OrientationHelper.m37616a(layoutManager);
        }
        return this.f5260e;
    }

    @Nullable
    /* renamed from: e */
    public final OrientationHelper m37593e(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.mo37097b()) {
            return m37592f(layoutManager);
        }
        if (layoutManager.mo37128a()) {
            return m37594d(layoutManager);
        }
        return null;
    }

    @NonNull
    /* renamed from: f */
    public final OrientationHelper m37592f(@NonNull RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.f5259d;
        if (orientationHelper == null || orientationHelper.f5256a != layoutManager) {
            this.f5259d = OrientationHelper.m37614b(layoutManager);
        }
        return this.f5259d;
    }

    /* renamed from: g */
    public final boolean m37591g(RecyclerView.LayoutManager layoutManager) {
        PointF a;
        int j = layoutManager.m37311j();
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (a = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).mo37127a(j - 1)) == null) {
            return false;
        }
        return a.x < 0.0f || a.y < 0.0f;
    }

    /* renamed from: c */
    public final boolean m37595c(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        return layoutManager.mo37128a() ? i > 0 : i2 > 0;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: a */
    public int mo37152a(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        OrientationHelper e;
        int j = layoutManager.m37311j();
        if (j == 0 || (e = m37593e(layoutManager)) == null) {
            return -1;
        }
        int e2 = layoutManager.m37324e();
        View view = null;
        View view2 = null;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < e2; i5++) {
            View d = layoutManager.m37330d(i5);
            if (d != null) {
                int a = m37597a(layoutManager, d, e);
                if (a <= 0 && a > i3) {
                    view2 = d;
                    i3 = a;
                }
                if (a >= 0 && a < i4) {
                    view = d;
                    i4 = a;
                }
            }
        }
        boolean c = m37595c(layoutManager, i, i2);
        if (c && view != null) {
            return layoutManager.m37306l(view);
        }
        if (!(c || view2 == null)) {
            return layoutManager.m37306l(view2);
        }
        if (!c) {
            view2 = view;
        }
        if (view2 == null) {
            return -1;
        }
        int l = layoutManager.m37306l(view2) + (m37591g(layoutManager) == c ? -1 : 1);
        if (l < 0 || l >= j) {
            return -1;
        }
        return l;
    }

    /* renamed from: a */
    public final int m37597a(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view, OrientationHelper orientationHelper) {
        return (orientationHelper.mo37603d(view) + (orientationHelper.mo37607b(view) / 2)) - (orientationHelper.mo37600f() + (orientationHelper.mo37598g() / 2));
    }

    @Nullable
    /* renamed from: a */
    public final View m37596a(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int e = layoutManager.m37324e();
        View view = null;
        if (e == 0) {
            return null;
        }
        int f = orientationHelper.mo37600f() + (orientationHelper.mo37598g() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < e; i2++) {
            View d = layoutManager.m37330d(i2);
            int abs = Math.abs((orientationHelper.mo37603d(d) + (orientationHelper.mo37607b(d) / 2)) - f);
            if (abs < i) {
                view = d;
                i = abs;
            }
        }
        return view;
    }
}
