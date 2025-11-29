package p067e.slzhibo.library.utils.immersionbar;

import android.graphics.Rect;
import android.os.Build;
import android.support.p001v4.app.Fragment;
import android.support.p001v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import com.slzhibo.library.utils.immersionbar.BarHide;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;

/* compiled from: FitsKeyboard.java */
/* renamed from: e.t.a.i.j0.f */
/* loaded from: classes2.dex */
public class ViewTreeObserver$OnGlobalLayoutListenerC5999f implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: b */
    public ImmersionBar f20153b;

    /* renamed from: c */
    public Window f20154c;

    /* renamed from: d */
    public View f20155d;

    /* renamed from: e */
    public View f20156e;

    /* renamed from: f */
    public View f20157f;

    /* renamed from: g */
    public int f20158g;

    /* renamed from: h */
    public int f20159h;

    /* renamed from: i */
    public int f20160i;

    /* renamed from: j */
    public int f20161j;

    /* renamed from: k */
    public int f20162k;

    /* renamed from: l */
    public boolean f20163l;

    public ViewTreeObserver$OnGlobalLayoutListenerC5999f(ImmersionBar immersionBar) {
        this.f20158g = 0;
        this.f20159h = 0;
        this.f20160i = 0;
        this.f20161j = 0;
        this.f20153b = immersionBar;
        this.f20154c = immersionBar.getWindow();
        this.f20155d = this.f20154c.getDecorView();
        FrameLayout frameLayout = (FrameLayout) this.f20155d.findViewById(16908290);
        if (immersionBar.isDialogFragment()) {
            Fragment supportFragment = immersionBar.getSupportFragment();
            if (supportFragment != null) {
                this.f20157f = supportFragment.getView();
            } else {
                android.app.Fragment fragment = immersionBar.getFragment();
                if (fragment != null) {
                    this.f20157f = fragment.getView();
                }
            }
        } else {
            this.f20157f = frameLayout.getChildAt(0);
            View view = this.f20157f;
            if (view != null && (view instanceof DrawerLayout)) {
                this.f20157f = ((DrawerLayout) view).getChildAt(0);
            }
        }
        View view2 = this.f20157f;
        if (view2 != null) {
            this.f20158g = view2.getPaddingLeft();
            this.f20159h = this.f20157f.getPaddingTop();
            this.f20160i = this.f20157f.getPaddingRight();
            this.f20161j = this.f20157f.getPaddingBottom();
        }
        View view3 = this.f20157f;
        this.f20156e = view3 == null ? frameLayout : view3;
    }

    /* renamed from: a */
    public void m1440a(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f20154c.setSoftInputMode(i);
            if (!this.f20163l) {
                this.f20155d.getViewTreeObserver().addOnGlobalLayoutListener(this);
                this.f20163l = true;
            }
        }
    }

    /* renamed from: b */
    public void m1439b() {
        if (Build.VERSION.SDK_INT >= 19 && this.f20163l) {
            if (this.f20157f != null) {
                this.f20156e.setPadding(this.f20158g, this.f20159h, this.f20160i, this.f20161j);
            } else {
                this.f20156e.setPadding(this.f20153b.getPaddingLeft(), this.f20153b.getPaddingTop(), this.f20153b.getPaddingRight(), this.f20153b.getPaddingBottom());
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i;
        ImmersionBar immersionBar = this.f20153b;
        if (immersionBar != null && immersionBar.getBarParams() != null && this.f20153b.getBarParams().f20113G) {
            C5992a barConfig = this.f20153b.getBarConfig();
            int b = barConfig.m1457f() ? barConfig.m1464b() : barConfig.m1461c();
            Rect rect = new Rect();
            this.f20155d.getWindowVisibleDisplayFrame(rect);
            int height = this.f20156e.getHeight() - rect.bottom;
            if (height != this.f20162k) {
                this.f20162k = height;
                boolean z = true;
                if (ImmersionBar.checkFitsSystemWindows(this.f20154c.getDecorView().findViewById(16908290))) {
                    height -= b;
                    if (height <= b) {
                        z = false;
                    }
                } else if (this.f20157f != null) {
                    if (this.f20153b.getBarParams().f20112F) {
                        height += this.f20153b.getActionBarHeight() + barConfig.m1459d();
                    }
                    if (this.f20153b.getBarParams().f20146z) {
                        height += barConfig.m1459d();
                    }
                    if (height > b) {
                        i = this.f20161j + height;
                    } else {
                        i = 0;
                        z = false;
                    }
                    this.f20156e.setPadding(this.f20158g, this.f20159h, this.f20160i, i);
                } else {
                    int paddingBottom = this.f20153b.getPaddingBottom();
                    height -= b;
                    if (height > b) {
                        paddingBottom = height + b;
                    } else {
                        z = false;
                    }
                    this.f20156e.setPadding(this.f20153b.getPaddingLeft(), this.f20153b.getPaddingTop(), this.f20153b.getPaddingRight(), paddingBottom);
                }
                if (height < 0) {
                    height = 0;
                }
                if (this.f20153b.getBarParams().f20119M != null) {
                    this.f20153b.getBarParams().f20119M.m1401a(z, height);
                }
                if (!z && this.f20153b.getBarParams().f20131k != BarHide.FLAG_SHOW_BAR) {
                    this.f20153b.setBar();
                }
            }
        }
    }

    /* renamed from: a */
    public void m1441a() {
        if (Build.VERSION.SDK_INT >= 19 && this.f20163l) {
            this.f20155d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.f20163l = false;
        }
    }
}
