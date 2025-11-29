package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class LinearSnapHelper extends SnapHelper {
    @Nullable

    /* renamed from: d */
    public OrientationHelper f5232d;
    @Nullable

    /* renamed from: e */
    public OrientationHelper f5233e;

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: a */
    public int[] mo37151a(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        int[] iArr = new int[2];
        if (layoutManager.mo37128a()) {
            iArr[0] = m37644a(layoutManager, view, m37640d(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.mo37097b()) {
            iArr[1] = m37644a(layoutManager, view, m37639e(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Nullable
    /* renamed from: b */
    public final View m37641b(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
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

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: c */
    public View mo36119c(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.mo37097b()) {
            return m37641b(layoutManager, m37639e(layoutManager));
        }
        if (layoutManager.mo37128a()) {
            return m37641b(layoutManager, m37640d(layoutManager));
        }
        return null;
    }

    @NonNull
    /* renamed from: d */
    public final OrientationHelper m37640d(@NonNull RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.f5233e;
        if (orientationHelper == null || orientationHelper.f5256a != layoutManager) {
            this.f5233e = OrientationHelper.m37616a(layoutManager);
        }
        return this.f5233e;
    }

    @NonNull
    /* renamed from: e */
    public final OrientationHelper m37639e(@NonNull RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.f5232d;
        if (orientationHelper == null || orientationHelper.f5256a != layoutManager) {
            this.f5232d = OrientationHelper.m37614b(layoutManager);
        }
        return this.f5232d;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: a */
    public int mo37152a(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int j;
        View c;
        int l;
        int i3;
        PointF a;
        int i4;
        int i5;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (j = layoutManager.m37311j()) == 0 || (c = mo36119c(layoutManager)) == null || (l = layoutManager.m37306l(c)) == -1 || (a = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).mo37127a(j - 1)) == null) {
            return -1;
        }
        if (layoutManager.mo37128a()) {
            i4 = m37642a(layoutManager, m37640d(layoutManager), i, 0);
            if (a.x < 0.0f) {
                i4 = -i4;
            }
        } else {
            i4 = 0;
        }
        if (layoutManager.mo37097b()) {
            i5 = m37642a(layoutManager, m37639e(layoutManager), 0, i2);
            if (a.y < 0.0f) {
                i5 = -i5;
            }
        } else {
            i5 = 0;
        }
        if (layoutManager.mo37097b()) {
            i4 = i5;
        }
        if (i4 == 0) {
            return -1;
        }
        int i6 = l + i4;
        if (i6 < 0) {
            i6 = 0;
        }
        return i6 >= j ? i3 : i6;
    }

    /* renamed from: a */
    public final int m37644a(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view, OrientationHelper orientationHelper) {
        return (orientationHelper.mo37603d(view) + (orientationHelper.mo37607b(view) / 2)) - (orientationHelper.mo37600f() + (orientationHelper.mo37598g() / 2));
    }

    /* renamed from: a */
    public final int m37642a(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i, int i2) {
        int[] b = m37148b(i, i2);
        float a = m37643a(layoutManager, orientationHelper);
        if (a <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(b[0]) > Math.abs(b[1]) ? b[0] : b[1]) / a);
    }

    /* renamed from: a */
    public final float m37643a(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int e = layoutManager.m37324e();
        if (e == 0) {
            return 1.0f;
        }
        View view = null;
        View view2 = null;
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < e; i3++) {
            View d = layoutManager.m37330d(i3);
            int l = layoutManager.m37306l(d);
            if (l != -1) {
                if (l < i) {
                    view = d;
                    i = l;
                }
                if (l > i2) {
                    view2 = d;
                    i2 = l;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int max = Math.max(orientationHelper.mo37609a(view), orientationHelper.mo37609a(view2)) - Math.min(orientationHelper.mo37603d(view), orientationHelper.mo37603d(view2));
        if (max == 0) {
            return 1.0f;
        }
        return (max * 1.0f) / ((i2 - i) + 1);
    }
}
