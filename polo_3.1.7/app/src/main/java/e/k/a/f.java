package e.k.a;

import android.graphics.Rect;
import android.os.Build;
import android.support.v4.app.Fragment;
import android.support.v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import com.gyf.immersionbar.BarHide;

/* compiled from: FitsKeyboard.java */
/* loaded from: classes.dex */
public class f implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: b  reason: collision with root package name */
    public g f11410b;

    /* renamed from: c  reason: collision with root package name */
    public Window f11411c;

    /* renamed from: d  reason: collision with root package name */
    public View f11412d;

    /* renamed from: e  reason: collision with root package name */
    public View f11413e;

    /* renamed from: f  reason: collision with root package name */
    public View f11414f;

    /* renamed from: g  reason: collision with root package name */
    public int f11415g;

    /* renamed from: h  reason: collision with root package name */
    public int f11416h;

    /* renamed from: i  reason: collision with root package name */
    public int f11417i;
    public int j;
    public int k;
    public boolean l;

    public f(g gVar) {
        this.f11415g = 0;
        this.f11416h = 0;
        this.f11417i = 0;
        this.j = 0;
        this.f11410b = gVar;
        this.f11411c = gVar.v();
        this.f11412d = this.f11411c.getDecorView();
        FrameLayout frameLayout = (FrameLayout) this.f11412d.findViewById(16908290);
        if (gVar.z()) {
            Fragment u = gVar.u();
            if (u != null) {
                this.f11414f = u.getView();
            } else {
                android.app.Fragment p = gVar.p();
                if (p != null) {
                    this.f11414f = p.getView();
                }
            }
        } else {
            this.f11414f = frameLayout.getChildAt(0);
            View view = this.f11414f;
            if (view != null && (view instanceof DrawerLayout)) {
                this.f11414f = ((DrawerLayout) view).getChildAt(0);
            }
        }
        View view2 = this.f11414f;
        if (view2 != null) {
            this.f11415g = view2.getPaddingLeft();
            this.f11416h = this.f11414f.getPaddingTop();
            this.f11417i = this.f11414f.getPaddingRight();
            this.j = this.f11414f.getPaddingBottom();
        }
        View view3 = this.f11414f;
        this.f11413e = view3 == null ? frameLayout : view3;
    }

    public void a(int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f11411c.setSoftInputMode(i2);
            if (!this.l) {
                this.f11412d.getViewTreeObserver().addOnGlobalLayoutListener(this);
                this.l = true;
            }
        }
    }

    public void b() {
        if (Build.VERSION.SDK_INT >= 19 && this.l) {
            if (this.f11414f != null) {
                this.f11413e.setPadding(this.f11415g, this.f11416h, this.f11417i, this.j);
            } else {
                this.f11413e.setPadding(this.f11410b.r(), this.f11410b.t(), this.f11410b.s(), this.f11410b.q());
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i2;
        g gVar = this.f11410b;
        if (gVar != null && gVar.o() != null && this.f11410b.o().G) {
            a n = this.f11410b.n();
            int b2 = n.f() ? n.b() : n.c();
            Rect rect = new Rect();
            this.f11412d.getWindowVisibleDisplayFrame(rect);
            int height = this.f11413e.getHeight() - rect.bottom;
            if (height != this.k) {
                this.k = height;
                boolean z = true;
                if (g.a(this.f11411c.getDecorView().findViewById(16908290))) {
                    height -= b2;
                    if (height <= b2) {
                        z = false;
                    }
                } else if (this.f11414f != null) {
                    if (this.f11410b.o().F) {
                        height += this.f11410b.l() + n.d();
                    }
                    if (this.f11410b.o().z) {
                        height += n.d();
                    }
                    if (height > b2) {
                        i2 = this.j + height;
                    } else {
                        i2 = 0;
                        z = false;
                    }
                    this.f11413e.setPadding(this.f11415g, this.f11416h, this.f11417i, i2);
                } else {
                    int q = this.f11410b.q();
                    height -= b2;
                    if (height > b2) {
                        q = height + b2;
                    } else {
                        z = false;
                    }
                    this.f11413e.setPadding(this.f11410b.r(), this.f11410b.t(), this.f11410b.s(), q);
                }
                if (height < 0) {
                    height = 0;
                }
                if (this.f11410b.o().M != null) {
                    this.f11410b.o().M.a(z, height);
                }
                if (!z && this.f11410b.o().k != BarHide.FLAG_SHOW_BAR) {
                    this.f11410b.E();
                }
            }
        }
    }

    public void a() {
        if (Build.VERSION.SDK_INT >= 19 && this.l) {
            this.f11412d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.l = false;
        }
    }
}
