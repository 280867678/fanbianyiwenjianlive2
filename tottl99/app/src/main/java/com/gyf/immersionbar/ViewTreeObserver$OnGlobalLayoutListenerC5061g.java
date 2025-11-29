package com.gyf.immersionbar;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.immersionbar.g */
/* loaded from: classes.dex */
public class ViewTreeObserver$OnGlobalLayoutListenerC5061g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a */
    private C5062h f19708a;

    /* renamed from: b */
    private Window f19709b;

    /* renamed from: c */
    private View f19710c;

    /* renamed from: d */
    private View f19711d;

    /* renamed from: e */
    private View f19712e;

    /* renamed from: f */
    private int f19713f;

    /* renamed from: g */
    private int f19714g;

    /* renamed from: h */
    private int f19715h;

    /* renamed from: i */
    private int f19716i;

    /* renamed from: j */
    private int f19717j;

    /* renamed from: k */
    private boolean f19718k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View] */
    public ViewTreeObserver$OnGlobalLayoutListenerC5061g(C5062h c5062h) {
        View childAt;
        this.f19713f = 0;
        this.f19714g = 0;
        this.f19715h = 0;
        this.f19716i = 0;
        this.f19708a = c5062h;
        Window mo18430B = c5062h.mo18430B();
        this.f19709b = mo18430B;
        View decorView = mo18430B.getDecorView();
        this.f19710c = decorView;
        FrameLayout frameLayout = (FrameLayout) decorView.findViewById(16908290);
        if (c5062h.mo18434J()) {
            Fragment mo18429A = c5062h.mo18429A();
            if (mo18429A != null) {
                childAt = mo18429A.getView();
            } else {
                android.app.Fragment mo18459s = c5062h.mo18459s();
                if (mo18459s != null) {
                    childAt = mo18459s.getView();
                }
            }
            this.f19712e = childAt;
        } else {
            View childAt2 = frameLayout.getChildAt(0);
            this.f19712e = childAt2;
            if (childAt2 != null && (childAt2 instanceof DrawerLayout)) {
                childAt = ((DrawerLayout) childAt2).getChildAt(0);
                this.f19712e = childAt;
            }
        }
        View view = this.f19712e;
        if (view != null) {
            this.f19713f = view.getPaddingLeft();
            this.f19714g = this.f19712e.getPaddingTop();
            this.f19715h = this.f19712e.getPaddingRight();
            this.f19716i = this.f19712e.getPaddingBottom();
        }
        ?? r4 = this.f19712e;
        this.f19711d = r4 != 0 ? r4 : frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo18425a() {
        if (Build.VERSION.SDK_INT < 19 || !this.f19718k) {
            return;
        }
        this.f19710c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f19718k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo18426b() {
        View view;
        int mo18461u;
        int mo18463w;
        int mo18462v;
        int mo18460t;
        if (Build.VERSION.SDK_INT < 19 || !this.f19718k) {
            return;
        }
        if (this.f19712e != null) {
            view = this.f19711d;
            mo18461u = this.f19713f;
            mo18463w = this.f19714g;
            mo18462v = this.f19715h;
            mo18460t = this.f19716i;
        } else {
            view = this.f19711d;
            mo18461u = this.f19708a.mo18461u();
            mo18463w = this.f19708a.mo18463w();
            mo18462v = this.f19708a.mo18462v();
            mo18460t = this.f19708a.mo18460t();
        }
        view.setPadding(mo18461u, mo18463w, mo18462v, mo18460t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo18427c(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f19709b.setSoftInputMode(i);
            if (this.f19718k) {
                return;
            }
            this.f19710c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f19718k = true;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int mo18460t;
        View view;
        int mo18461u;
        int mo18463w;
        int mo18462v;
        C5062h c5062h = this.f19708a;
        if (c5062h == null || c5062h.mo18457r() == null || !this.f19708a.mo18457r().f19657H) {
            return;
        }
        C5053a mo18456q = this.f19708a.mo18456q();
        int mo18402d = mo18456q.mo18406l() ? mo18456q.mo18402d() : mo18456q.mo18403f();
        Rect rect = new Rect();
        this.f19710c.getWindowVisibleDisplayFrame(rect);
        int height = this.f19711d.getHeight() - rect.bottom;
        if (height == this.f19717j) {
            return;
        }
        this.f19717j = height;
        boolean z = true;
        int i = 0;
        if (!C5062h.m22669d(this.f19709b.getDecorView().findViewById(16908290))) {
            if (this.f19712e != null) {
                if (this.f19708a.mo18457r().f19656G) {
                    height += this.f19708a.mo18454o() + mo18456q.mo18404i();
                }
                if (this.f19708a.mo18457r().f19690y) {
                    height += mo18456q.mo18404i();
                }
                if (height > mo18402d) {
                    mo18460t = this.f19716i + height;
                } else {
                    mo18460t = 0;
                    z = false;
                }
                view = this.f19711d;
                mo18461u = this.f19713f;
                mo18463w = this.f19714g;
                mo18462v = this.f19715h;
            } else {
                mo18460t = this.f19708a.mo18460t();
                height -= mo18402d;
                if (height > mo18402d) {
                    mo18460t = height + mo18402d;
                } else {
                    z = false;
                }
                view = this.f19711d;
                mo18461u = this.f19708a.mo18461u();
                mo18463w = this.f19708a.mo18463w();
                mo18462v = this.f19708a.mo18462v();
            }
            view.setPadding(mo18461u, mo18463w, mo18462v, mo18460t);
        } else {
            height -= mo18402d;
            if (height <= mo18402d) {
                z = false;
            }
        }
        if (height >= 0) {
            i = height;
        }
        if (this.f19708a.mo18457r().f19663N != null) {
            this.f19708a.mo18457r().f19663N.mo18475a(z, i);
        }
        if (z || this.f19708a.mo18457r().f19675j == EnumC5054b.FLAG_SHOW_BAR) {
            return;
        }
        this.f19708a.mo18444W();
    }
}
