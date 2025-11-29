package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.r */
/* loaded from: classes.dex */
public class LinearSnapHelper extends SnapHelper {

    /* renamed from: c */
    private static final float f6761c = 1.0f;
    @Nullable

    /* renamed from: d */
    private OrientationHelper f6762d;
    @Nullable

    /* renamed from: e */
    private OrientationHelper f6763e;

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: a */
    public int[] mo6193a(@NonNull RecyclerView.AbstractC0811g gVar, @NonNull View view) {
        int[] iArr = new int[2];
        if (gVar.mo11857h()) {
            iArr[0] = m32025a(gVar, view, m32020e(gVar));
        } else {
            iArr[0] = 0;
        }
        if (gVar.mo7841i()) {
            iArr[1] = m32025a(gVar, view, m32021d(gVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: a */
    public int mo8091a(RecyclerView.AbstractC0811g gVar, int i, int i2) {
        int U;
        View a;
        int e;
        int i3;
        PointF d;
        int i4;
        if (!(gVar instanceof RecyclerView.AbstractC0826q.AbstractC0828b) || (U = gVar.mo28462U()) == 0 || (a = mo23811a(gVar)) == null || (e = gVar.m32746e(a)) == -1 || (d = ((RecyclerView.AbstractC0826q.AbstractC0828b) gVar).mo32513d(U - 1)) == null) {
            return -1;
        }
        if (gVar.mo11857h()) {
            i4 = m32023a(gVar, m32020e(gVar), i, 0);
            if (d.x < 0.0f) {
                i4 = -i4;
            }
        } else {
            i4 = 0;
        }
        if (gVar.mo7841i()) {
            i4 = m32023a(gVar, m32021d(gVar), 0, i2);
            if (d.y < 0.0f) {
                i4 = -i4;
            }
        } else {
            i4 = 0;
        }
        if (gVar.mo7841i()) {
        }
        if (i4 == 0) {
            return -1;
        }
        int i5 = e + i4;
        if (i5 < 0) {
            i5 = 0;
        }
        return i5 >= U ? i3 : i5;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: a */
    public View mo23811a(RecyclerView.AbstractC0811g gVar) {
        if (gVar.mo7841i()) {
            return m32024a(gVar, m32021d(gVar));
        }
        if (gVar.mo11857h()) {
            return m32024a(gVar, m32020e(gVar));
        }
        return null;
    }

    /* renamed from: a */
    private int m32025a(@NonNull RecyclerView.AbstractC0811g gVar, @NonNull View view, OrientationHelper wVar) {
        int i;
        int a = wVar.mo31977a(view) + (wVar.mo31970e(view) / 2);
        if (gVar.m32830B()) {
            i = wVar.mo31973d() + (wVar.mo31967g() / 2);
        } else {
            i = wVar.mo31969f() / 2;
        }
        return a - i;
    }

    /* renamed from: a */
    private int m32023a(RecyclerView.AbstractC0811g gVar, OrientationHelper wVar, int i, int i2) {
        int[] b = m32346b(i, i2);
        float b2 = m32022b(gVar, wVar);
        if (b2 <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(b[0]) > Math.abs(b[1]) ? b[0] : b[1]) / b2);
    }

    @Nullable
    /* renamed from: a */
    private View m32024a(RecyclerView.AbstractC0811g gVar, OrientationHelper wVar) {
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

    /* renamed from: b */
    private float m32022b(RecyclerView.AbstractC0811g gVar, OrientationHelper wVar) {
        int G = gVar.m32825G();
        if (G == 0) {
            return 1.0f;
        }
        View view = null;
        View view2 = null;
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < G; i3++) {
            View j = gVar.m32732j(i3);
            int e = gVar.m32746e(j);
            if (e != -1) {
                if (e < i) {
                    view = j;
                    i = e;
                }
                if (e > i2) {
                    view2 = j;
                    i2 = e;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int max = Math.max(wVar.mo31975b(view), wVar.mo31975b(view2)) - Math.min(wVar.mo31977a(view), wVar.mo31977a(view2));
        if (max == 0) {
            return 1.0f;
        }
        return (max * 1.0f) / ((i2 - i) + 1);
    }

    @NonNull
    /* renamed from: d */
    private OrientationHelper m32021d(@NonNull RecyclerView.AbstractC0811g gVar) {
        OrientationHelper wVar = this.f6762d;
        if (wVar == null || wVar.f6800a != gVar) {
            this.f6762d = OrientationHelper.m31980b(gVar);
        }
        return this.f6762d;
    }

    @NonNull
    /* renamed from: e */
    private OrientationHelper m32020e(@NonNull RecyclerView.AbstractC0811g gVar) {
        OrientationHelper wVar = this.f6763e;
        if (wVar == null || wVar.f6800a != gVar) {
            this.f6763e = OrientationHelper.m31983a(gVar);
        }
        return this.f6763e;
    }
}
