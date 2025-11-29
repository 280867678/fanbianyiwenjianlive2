package a.r.c;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class p extends y {

    /* renamed from: d  reason: collision with root package name */
    public t f1348d;

    /* renamed from: e  reason: collision with root package name */
    public t f1349e;

    @Override // a.r.c.y
    public int[] a(RecyclerView.l lVar, View view) {
        int[] iArr = new int[2];
        if (lVar.e()) {
            iArr[0] = d(view, g(lVar));
        } else {
            iArr[0] = 0;
        }
        if (lVar.f()) {
            iArr[1] = d(view, h(lVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // a.r.c.y
    public View b(RecyclerView.l lVar) {
        t tVar;
        if (lVar.f()) {
            tVar = h(lVar);
        } else if (!lVar.e()) {
            return null;
        } else {
            tVar = g(lVar);
        }
        return f(lVar, tVar);
    }

    public final int d(View view, t tVar) {
        return ((tVar.c(view) / 2) + tVar.e(view)) - ((tVar.l() / 2) + tVar.k());
    }

    public final int e(RecyclerView.l lVar, t tVar, int i, int i2) {
        int max;
        this.f1362b.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        int[] iArr = {this.f1362b.getFinalX(), this.f1362b.getFinalY()};
        int y = lVar.y();
        float f2 = 1.0f;
        if (y != 0) {
            View view = null;
            View view2 = null;
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MIN_VALUE;
            for (int i5 = 0; i5 < y; i5++) {
                View x = lVar.x(i5);
                int Q = lVar.Q(x);
                if (Q != -1) {
                    if (Q < i3) {
                        view = x;
                        i3 = Q;
                    }
                    if (Q > i4) {
                        view2 = x;
                        i4 = Q;
                    }
                }
            }
            if (!(view == null || view2 == null || (max = Math.max(tVar.b(view), tVar.b(view2)) - Math.min(tVar.e(view), tVar.e(view2))) == 0)) {
                f2 = (max * 1.0f) / ((i4 - i3) + 1);
            }
        }
        if (f2 <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArr[0]) > Math.abs(iArr[1]) ? iArr[0] : iArr[1]) / f2);
    }

    public final View f(RecyclerView.l lVar, t tVar) {
        int y = lVar.y();
        View view = null;
        if (y == 0) {
            return null;
        }
        int l = (tVar.l() / 2) + tVar.k();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < y; i2++) {
            View x = lVar.x(i2);
            int abs = Math.abs(((tVar.c(x) / 2) + tVar.e(x)) - l);
            if (abs < i) {
                view = x;
                i = abs;
            }
        }
        return view;
    }

    public final t g(RecyclerView.l lVar) {
        t tVar = this.f1349e;
        if (tVar == null || tVar.f1351a != lVar) {
            this.f1349e = new r(lVar);
        }
        return this.f1349e;
    }

    public final t h(RecyclerView.l lVar) {
        t tVar = this.f1348d;
        if (tVar == null || tVar.f1351a != lVar) {
            this.f1348d = new s(lVar);
        }
        return this.f1348d;
    }
}
