package a.r.c;

import a.r.c.a;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class v implements a.AbstractC0027a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1355a;

    public v(RecyclerView recyclerView) {
        this.f1355a = recyclerView;
    }

    public void a(a.b bVar) {
        int i = bVar.f1253a;
        if (i == 1) {
            RecyclerView recyclerView = this.f1355a;
            recyclerView.m.n0(recyclerView, bVar.f1254b, bVar.f1256d);
        } else if (i == 2) {
            RecyclerView recyclerView2 = this.f1355a;
            recyclerView2.m.q0(recyclerView2, bVar.f1254b, bVar.f1256d);
        } else if (i == 4) {
            RecyclerView recyclerView3 = this.f1355a;
            recyclerView3.m.s0(recyclerView3, bVar.f1254b, bVar.f1256d, bVar.f1255c);
        } else if (i == 8) {
            RecyclerView recyclerView4 = this.f1355a;
            recyclerView4.m.p0(recyclerView4, bVar.f1254b, bVar.f1256d, 1);
        }
    }

    public RecyclerView.z b(int i) {
        RecyclerView recyclerView = this.f1355a;
        int h = recyclerView.f1830f.h();
        int i2 = 0;
        RecyclerView.z zVar = null;
        while (true) {
            if (i2 >= h) {
                break;
            }
            RecyclerView.z K = RecyclerView.K(recyclerView.f1830f.g(i2));
            if (K != null && !K.l() && K.f1906c == i) {
                if (!recyclerView.f1830f.k(K.f1904a)) {
                    zVar = K;
                    break;
                }
                zVar = K;
            }
            i2++;
        }
        if (zVar != null && !this.f1355a.f1830f.k(zVar.f1904a)) {
            return zVar;
        }
        return null;
    }

    public void c(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.f1355a;
        int h = recyclerView.f1830f.h();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < h; i6++) {
            View g2 = recyclerView.f1830f.g(i6);
            RecyclerView.z K = RecyclerView.K(g2);
            if (K != null && !K.t() && (i4 = K.f1906c) >= i && i4 < i5) {
                K.b(2);
                K.a(obj);
                ((RecyclerView.m) g2.getLayoutParams()).f1860c = true;
            }
        }
        RecyclerView.r rVar = recyclerView.f1827c;
        int size = rVar.f1870c.size();
        while (true) {
            size--;
            if (size >= 0) {
                RecyclerView.z zVar = rVar.f1870c.get(size);
                if (zVar != null && (i3 = zVar.f1906c) >= i && i3 < i5) {
                    zVar.b(2);
                    rVar.g(size);
                }
            } else {
                this.f1355a.j0 = true;
                return;
            }
        }
    }

    public void d(int i, int i2) {
        RecyclerView recyclerView = this.f1355a;
        int h = recyclerView.f1830f.h();
        for (int i3 = 0; i3 < h; i3++) {
            RecyclerView.z K = RecyclerView.K(recyclerView.f1830f.g(i3));
            if (K != null && !K.t() && K.f1906c >= i) {
                K.p(i2, false);
                recyclerView.f0.f1896f = true;
            }
        }
        RecyclerView.r rVar = recyclerView.f1827c;
        int size = rVar.f1870c.size();
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView.z zVar = rVar.f1870c.get(i4);
            if (zVar != null && zVar.f1906c >= i) {
                zVar.p(i2, true);
            }
        }
        recyclerView.requestLayout();
        this.f1355a.i0 = true;
    }

    public void e(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = this.f1355a;
        int h = recyclerView.f1830f.h();
        int i10 = -1;
        if (i < i2) {
            i5 = i;
            i4 = i2;
            i3 = -1;
        } else {
            i4 = i;
            i5 = i2;
            i3 = 1;
        }
        for (int i11 = 0; i11 < h; i11++) {
            RecyclerView.z K = RecyclerView.K(recyclerView.f1830f.g(i11));
            if (K != null && (i9 = K.f1906c) >= i5 && i9 <= i4) {
                if (i9 == i) {
                    K.p(i2 - i, false);
                } else {
                    K.p(i3, false);
                }
                recyclerView.f0.f1896f = true;
            }
        }
        RecyclerView.r rVar = recyclerView.f1827c;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = rVar.f1870c.size();
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.z zVar = rVar.f1870c.get(i12);
            if (zVar != null && (i8 = zVar.f1906c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    zVar.p(i2 - i, false);
                } else {
                    zVar.p(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        this.f1355a.i0 = true;
    }
}
