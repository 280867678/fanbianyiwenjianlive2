package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.x */
/* loaded from: classes.dex */
public class PagerSnapHelper extends SnapHelper {

    /* renamed from: c */
    private static final int f6803c = 100;
    @Nullable

    /* renamed from: d */
    private OrientationHelper f6804d;
    @Nullable

    /* renamed from: e */
    private OrientationHelper f6805e;

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    /* renamed from: a */
    public int[] mo6193a(@NonNull RecyclerView.AbstractC0811g gVar, @NonNull View view) {
        int[] iArr = new int[2];
        if (gVar.mo11857h()) {
            iArr[0] = m31963a(gVar, view, m31958e(gVar));
        } else {
            iArr[0] = 0;
        }
        if (gVar.mo7841i()) {
            iArr[1] = m31963a(gVar, view, m31959d(gVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    /* renamed from: a */
    public View mo23811a(RecyclerView.AbstractC0811g gVar) {
        if (gVar.mo7841i()) {
            return m31962a(gVar, m31959d(gVar));
        }
        if (gVar.mo11857h()) {
            return m31962a(gVar, m31958e(gVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: a */
    public int mo8091a(RecyclerView.AbstractC0811g gVar, int i, int i2) {
        int e;
        PointF d;
        int U = gVar.mo28462U();
        if (U == 0) {
            return -1;
        }
        View view = null;
        if (gVar.mo7841i()) {
            view = m31960b(gVar, m31959d(gVar));
        } else if (gVar.mo11857h()) {
            view = m31960b(gVar, m31958e(gVar));
        }
        if (view == null || (e = gVar.m32746e(view)) == -1) {
            return -1;
        }
        boolean z = false;
        boolean z2 = gVar.mo11857h() ? i > 0 : i2 > 0;
        if ((gVar instanceof RecyclerView.AbstractC0826q.AbstractC0828b) && (d = ((RecyclerView.AbstractC0826q.AbstractC0828b) gVar).mo32513d(U - 1)) != null && (d.x < 0.0f || d.y < 0.0f)) {
            z = true;
        }
        return z ? z2 ? e - 1 : e : z2 ? e + 1 : e;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: b */
    protected LinearSmoothScroller mo31961b(RecyclerView.AbstractC0811g gVar) {
        if (!(gVar instanceof RecyclerView.AbstractC0826q.AbstractC0828b)) {
            return null;
        }
        return new LinearSmoothScroller(this.f6374b.getContext()) { // from class: androidx.recyclerview.widget.x.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.AbstractC0826q
            /* renamed from: a */
            public void mo28100a(View view, RecyclerView.C0829r rVar, RecyclerView.AbstractC0826q.C0827a aVar) {
                PagerSnapHelper xVar = PagerSnapHelper.this;
                int[] a = xVar.mo6193a(xVar.f6374b.getLayoutManager(), view);
                int i = a[0];
                int i2 = a[1];
                int a2 = m32033a(Math.max(Math.abs(i), Math.abs(i2)));
                if (a2 > 0) {
                    aVar.m32637a(i, i2, a2, this.f6756e);
                }
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            /* renamed from: a */
            protected float mo24075a(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            /* renamed from: b */
            public int mo24096b(int i) {
                return Math.min(100, super.mo24096b(i));
            }
        };
    }

    /* renamed from: a */
    private int m31963a(@NonNull RecyclerView.AbstractC0811g gVar, @NonNull View view, OrientationHelper wVar) {
        int i;
        int a = wVar.mo31977a(view) + (wVar.mo31970e(view) / 2);
        if (gVar.m32830B()) {
            i = wVar.mo31973d() + (wVar.mo31967g() / 2);
        } else {
            i = wVar.mo31969f() / 2;
        }
        return a - i;
    }

    @Nullable
    /* renamed from: a */
    private View m31962a(RecyclerView.AbstractC0811g gVar, OrientationHelper wVar) {
        int i;
        int G = gVar.m32825G();
        View view = null;
        if (G == 0) {
            return null;
        }
        if (gVar.m32830B()) {
            i = wVar.mo31973d() + (wVar.mo31967g() / 2);
        } else {
            i = wVar.mo31969f() / 2;
        }
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < G; i3++) {
            View j = gVar.m32732j(i3);
            int abs = Math.abs((wVar.mo31977a(j) + (wVar.mo31970e(j) / 2)) - i);
            if (abs < i2) {
                view = j;
                i2 = abs;
            }
        }
        return view;
    }

    @Nullable
    /* renamed from: b */
    private View m31960b(RecyclerView.AbstractC0811g gVar, OrientationHelper wVar) {
        int G = gVar.m32825G();
        View view = null;
        if (G == 0) {
            return null;
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < G; i2++) {
            View j = gVar.m32732j(i2);
            int a = wVar.mo31977a(j);
            if (a < i) {
                view = j;
                i = a;
            }
        }
        return view;
    }

    @NonNull
    /* renamed from: d */
    private OrientationHelper m31959d(@NonNull RecyclerView.AbstractC0811g gVar) {
        OrientationHelper wVar = this.f6804d;
        if (wVar == null || wVar.f6800a != gVar) {
            this.f6804d = OrientationHelper.m31980b(gVar);
        }
        return this.f6804d;
    }

    @NonNull
    /* renamed from: e */
    private OrientationHelper m31958e(@NonNull RecyclerView.AbstractC0811g gVar) {
        OrientationHelper wVar = this.f6805e;
        if (wVar == null || wVar.f6800a != gVar) {
            this.f6805e = OrientationHelper.m31983a(gVar);
        }
        return this.f6805e;
    }
}
