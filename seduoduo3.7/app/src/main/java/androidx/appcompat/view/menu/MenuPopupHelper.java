package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0072R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class MenuPopupHelper implements MenuHelper {

    /* renamed from: a */
    public final Context f750a;

    /* renamed from: b */
    public final MenuBuilder f751b;

    /* renamed from: c */
    public final boolean f752c;

    /* renamed from: d */
    public final int f753d;

    /* renamed from: e */
    public final int f754e;

    /* renamed from: f */
    public View f755f;

    /* renamed from: g */
    public int f756g;

    /* renamed from: h */
    public boolean f757h;

    /* renamed from: i */
    public MenuPresenter.Callback f758i;

    /* renamed from: j */
    public MenuPopup f759j;

    /* renamed from: k */
    public PopupWindow.OnDismissListener f760k;

    /* renamed from: l */
    public final PopupWindow.OnDismissListener f761l;

    public MenuPopupHelper(@NonNull Context context, @NonNull MenuBuilder menuBuilder, @NonNull View view, boolean z, @AttrRes int i) {
        this(context, menuBuilder, view, z, i, 0);
    }

    /* renamed from: a */
    public void m42222a(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.f760k = onDismissListener;
    }

    /* renamed from: b */
    public void m42219b() {
        if (m42217d()) {
            this.f759j.dismiss();
        }
    }

    @NonNull
    /* renamed from: c */
    public MenuPopup m42218c() {
        if (this.f759j == null) {
            this.f759j = m42227a();
        }
        return this.f759j;
    }

    /* renamed from: d */
    public boolean m42217d() {
        MenuPopup menuPopup = this.f759j;
        return menuPopup != null && menuPopup.isShowing();
    }

    /* renamed from: e */
    public void mo42136e() {
        this.f759j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f760k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: f */
    public void m42216f() {
        if (!m42215g()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* renamed from: g */
    public boolean m42215g() {
        if (m42217d()) {
            return true;
        }
        if (this.f755f == null) {
            return false;
        }
        m42224a(0, 0, false, false);
        return true;
    }

    public MenuPopupHelper(@NonNull Context context, @NonNull MenuBuilder menuBuilder, @NonNull View view, boolean z, @AttrRes int i, @StyleRes int i2) {
        this.f756g = 8388611;
        this.f761l = new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.view.menu.MenuPopupHelper.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                MenuPopupHelper.this.mo42136e();
            }
        };
        this.f750a = context;
        this.f751b = menuBuilder;
        this.f755f = view;
        this.f752c = z;
        this.f753d = i;
        this.f754e = i2;
    }

    /* renamed from: a */
    public void m42223a(@NonNull View view) {
        this.f755f = view;
    }

    /* renamed from: a */
    public void m42220a(boolean z) {
        this.f757h = z;
        MenuPopup menuPopup = this.f759j;
        if (menuPopup != null) {
            menuPopup.mo42208b(z);
        }
    }

    /* renamed from: a */
    public void m42226a(int i) {
        this.f756g = i;
    }

    /* renamed from: a */
    public boolean m42225a(int i, int i2) {
        if (m42217d()) {
            return true;
        }
        if (this.f755f == null) {
            return false;
        }
        m42224a(i, i2, true, true);
        return true;
    }

    @NonNull
    /* renamed from: a */
    public final MenuPopup m42227a() {
        MenuPopup menuPopup;
        Display defaultDisplay = ((WindowManager) this.f750a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        if (Math.min(point.x, point.y) >= this.f750a.getResources().getDimensionPixelSize(C0072R.dimen.abc_cascading_menus_min_smallest_width)) {
            menuPopup = new CascadingMenuPopup(this.f750a, this.f755f, this.f753d, this.f754e, this.f752c);
        } else {
            menuPopup = new StandardMenuPopup(this.f750a, this.f751b, this.f755f, this.f753d, this.f754e, this.f752c);
        }
        menuPopup.mo42211a(this.f751b);
        menuPopup.mo42212a(this.f761l);
        menuPopup.mo42213a(this.f755f);
        menuPopup.mo42210a(this.f758i);
        menuPopup.mo42208b(this.f757h);
        menuPopup.mo42214a(this.f756g);
        return menuPopup;
    }

    /* renamed from: a */
    public final void m42224a(int i, int i2, boolean z, boolean z2) {
        MenuPopup c = m42218c();
        c.mo42206c(z2);
        if (z) {
            if ((GravityCompat.m39734a(this.f756g, ViewCompat.m39591r(this.f755f)) & 7) == 5) {
                i -= this.f755f.getWidth();
            }
            c.mo42209b(i);
            c.mo42207c(i2);
            int i3 = (int) ((this.f750a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            c.m42233a(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        c.show();
    }

    /* renamed from: a */
    public void m42221a(@Nullable MenuPresenter.Callback callback) {
        this.f758i = callback;
        MenuPopup menuPopup = this.f759j;
        if (menuPopup != null) {
            menuPopup.mo42210a(callback);
        }
    }
}
