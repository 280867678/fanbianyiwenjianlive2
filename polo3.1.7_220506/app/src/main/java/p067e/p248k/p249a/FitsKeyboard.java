package p067e.p248k.p249a;

import android.graphics.Rect;
import android.os.Build;
import android.support.p001v4.app.Fragment;
import android.support.p001v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import com.gyf.immersionbar.BarHide;

/* renamed from: e.k.a.f */
/* loaded from: classes.dex */
public class FitsKeyboard implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: b */
    public ImmersionBar f17086b;

    /* renamed from: c */
    public Window f17087c;

    /* renamed from: d */
    public View f17088d;

    /* renamed from: e */
    public View f17089e;

    /* renamed from: f */
    public View f17090f;

    /* renamed from: g */
    public int f17091g;

    /* renamed from: h */
    public int f17092h;

    /* renamed from: i */
    public int f17093i;

    /* renamed from: j */
    public int f17094j;

    /* renamed from: k */
    public int f17095k;

    /* renamed from: l */
    public boolean f17096l;

    public FitsKeyboard(ImmersionBar gVar) {
        this.f17091g = 0;
        this.f17092h = 0;
        this.f17093i = 0;
        this.f17094j = 0;
        this.f17086b = gVar;
        this.f17087c = gVar.m5046v();
        this.f17088d = this.f17087c.getDecorView();
        FrameLayout frameLayout = (FrameLayout) this.f17088d.findViewById(16908290);
        if (gVar.m5042z()) {
            Fragment u = gVar.m5047u();
            if (u != null) {
                this.f17090f = u.getView();
            } else {
                android.app.Fragment p = gVar.m5052p();
                if (p != null) {
                    this.f17090f = p.getView();
                }
            }
        } else {
            this.f17090f = frameLayout.getChildAt(0);
            View view = this.f17090f;
            if (view != null && (view instanceof DrawerLayout)) {
                this.f17090f = ((DrawerLayout) view).getChildAt(0);
            }
        }
        View view2 = this.f17090f;
        if (view2 != null) {
            this.f17091g = view2.getPaddingLeft();
            this.f17092h = this.f17090f.getPaddingTop();
            this.f17093i = this.f17090f.getPaddingRight();
            this.f17094j = this.f17090f.getPaddingBottom();
        }
        View view3 = this.f17090f;
        this.f17089e = view3 == null ? frameLayout : view3;
    }

    /* renamed from: a */
    public void m5110a(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f17087c.setSoftInputMode(i);
            if (!this.f17096l) {
                this.f17088d.getViewTreeObserver().addOnGlobalLayoutListener(this);
                this.f17096l = true;
            }
        }
    }

    /* renamed from: b */
    public void m5109b() {
        if (Build.VERSION.SDK_INT >= 19 && this.f17096l) {
            if (this.f17090f != null) {
                this.f17089e.setPadding(this.f17091g, this.f17092h, this.f17093i, this.f17094j);
            } else {
                this.f17089e.setPadding(this.f17086b.m5050r(), this.f17086b.m5048t(), this.f17086b.m5049s(), this.f17086b.m5051q());
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i;
        ImmersionBar gVar = this.f17086b;
        if (gVar != null && gVar.m5053o() != null && this.f17086b.m5053o().f17046G) {
            BarConfig n = this.f17086b.m5054n();
            int b = n.m5127f() ? n.m5134b() : n.m5131c();
            Rect rect = new Rect();
            this.f17088d.getWindowVisibleDisplayFrame(rect);
            int height = this.f17089e.getHeight() - rect.bottom;
            if (height != this.f17095k) {
                this.f17095k = height;
                boolean z = true;
                if (ImmersionBar.m5087a(this.f17087c.getDecorView().findViewById(16908290))) {
                    height -= b;
                    if (height <= b) {
                        z = false;
                    }
                } else if (this.f17090f != null) {
                    if (this.f17086b.m5053o().f17045F) {
                        height += this.f17086b.m5056l() + n.m5129d();
                    }
                    if (this.f17086b.m5053o().f17079z) {
                        height += n.m5129d();
                    }
                    if (height > b) {
                        i = this.f17094j + height;
                    } else {
                        i = 0;
                        z = false;
                    }
                    this.f17089e.setPadding(this.f17091g, this.f17092h, this.f17093i, i);
                } else {
                    int q = this.f17086b.m5051q();
                    height -= b;
                    if (height > b) {
                        q = height + b;
                    } else {
                        z = false;
                    }
                    this.f17089e.setPadding(this.f17086b.m5050r(), this.f17086b.m5048t(), this.f17086b.m5049s(), q);
                }
                if (height < 0) {
                    height = 0;
                }
                if (this.f17086b.m5053o().f17052M != null) {
                    this.f17086b.m5053o().f17052M.m5007a(z, height);
                }
                if (!z && this.f17086b.m5053o().f17064k != BarHide.FLAG_SHOW_BAR) {
                    this.f17086b.m5104E();
                }
            }
        }
    }

    /* renamed from: a */
    public void m5111a() {
        if (Build.VERSION.SDK_INT >= 19 && this.f17096l) {
            this.f17088d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.f17096l = false;
        }
    }
}
