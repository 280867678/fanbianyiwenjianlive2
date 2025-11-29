package e.t.a.i.j0;

import android.graphics.Rect;
import android.os.Build;
import android.support.v4.app.Fragment;
import android.support.v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import com.slzhibo.library.utils.immersionbar.BarHide;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;

/* compiled from: FitsKeyboard.java */
/* loaded from: classes2.dex */
public class f implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: b  reason: collision with root package name */
    public ImmersionBar f13919b;

    /* renamed from: c  reason: collision with root package name */
    public Window f13920c;

    /* renamed from: d  reason: collision with root package name */
    public View f13921d;

    /* renamed from: e  reason: collision with root package name */
    public View f13922e;

    /* renamed from: f  reason: collision with root package name */
    public View f13923f;

    /* renamed from: g  reason: collision with root package name */
    public int f13924g;

    /* renamed from: h  reason: collision with root package name */
    public int f13925h;

    /* renamed from: i  reason: collision with root package name */
    public int f13926i;
    public int j;
    public int k;
    public boolean l;

    public f(ImmersionBar immersionBar) {
        this.f13924g = 0;
        this.f13925h = 0;
        this.f13926i = 0;
        this.j = 0;
        this.f13919b = immersionBar;
        this.f13920c = immersionBar.getWindow();
        this.f13921d = this.f13920c.getDecorView();
        FrameLayout frameLayout = (FrameLayout) this.f13921d.findViewById(16908290);
        if (immersionBar.isDialogFragment()) {
            Fragment supportFragment = immersionBar.getSupportFragment();
            if (supportFragment != null) {
                this.f13923f = supportFragment.getView();
            } else {
                android.app.Fragment fragment = immersionBar.getFragment();
                if (fragment != null) {
                    this.f13923f = fragment.getView();
                }
            }
        } else {
            this.f13923f = frameLayout.getChildAt(0);
            View view = this.f13923f;
            if (view != null && (view instanceof DrawerLayout)) {
                this.f13923f = ((DrawerLayout) view).getChildAt(0);
            }
        }
        View view2 = this.f13923f;
        if (view2 != null) {
            this.f13924g = view2.getPaddingLeft();
            this.f13925h = this.f13923f.getPaddingTop();
            this.f13926i = this.f13923f.getPaddingRight();
            this.j = this.f13923f.getPaddingBottom();
        }
        View view3 = this.f13923f;
        this.f13922e = view3 == null ? frameLayout : view3;
    }

    public void a(int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f13920c.setSoftInputMode(i2);
            if (!this.l) {
                this.f13921d.getViewTreeObserver().addOnGlobalLayoutListener(this);
                this.l = true;
            }
        }
    }

    public void b() {
        if (Build.VERSION.SDK_INT >= 19 && this.l) {
            if (this.f13923f != null) {
                this.f13922e.setPadding(this.f13924g, this.f13925h, this.f13926i, this.j);
            } else {
                this.f13922e.setPadding(this.f13919b.getPaddingLeft(), this.f13919b.getPaddingTop(), this.f13919b.getPaddingRight(), this.f13919b.getPaddingBottom());
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i2;
        ImmersionBar immersionBar = this.f13919b;
        if (immersionBar != null && immersionBar.getBarParams() != null && this.f13919b.getBarParams().G) {
            a barConfig = this.f13919b.getBarConfig();
            int b2 = barConfig.f() ? barConfig.b() : barConfig.c();
            Rect rect = new Rect();
            this.f13921d.getWindowVisibleDisplayFrame(rect);
            int height = this.f13922e.getHeight() - rect.bottom;
            if (height != this.k) {
                this.k = height;
                boolean z = true;
                if (ImmersionBar.checkFitsSystemWindows(this.f13920c.getDecorView().findViewById(16908290))) {
                    height -= b2;
                    if (height <= b2) {
                        z = false;
                    }
                } else if (this.f13923f != null) {
                    if (this.f13919b.getBarParams().F) {
                        height += this.f13919b.getActionBarHeight() + barConfig.d();
                    }
                    if (this.f13919b.getBarParams().z) {
                        height += barConfig.d();
                    }
                    if (height > b2) {
                        i2 = this.j + height;
                    } else {
                        i2 = 0;
                        z = false;
                    }
                    this.f13922e.setPadding(this.f13924g, this.f13925h, this.f13926i, i2);
                } else {
                    int paddingBottom = this.f13919b.getPaddingBottom();
                    height -= b2;
                    if (height > b2) {
                        paddingBottom = height + b2;
                    } else {
                        z = false;
                    }
                    this.f13922e.setPadding(this.f13919b.getPaddingLeft(), this.f13919b.getPaddingTop(), this.f13919b.getPaddingRight(), paddingBottom);
                }
                if (height < 0) {
                    height = 0;
                }
                if (this.f13919b.getBarParams().M != null) {
                    this.f13919b.getBarParams().M.a(z, height);
                }
                if (!z && this.f13919b.getBarParams().k != BarHide.FLAG_SHOW_BAR) {
                    this.f13919b.setBar();
                }
            }
        }
    }

    public void a() {
        if (Build.VERSION.SDK_INT >= 19 && this.l) {
            this.f13921d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.l = false;
        }
    }
}
