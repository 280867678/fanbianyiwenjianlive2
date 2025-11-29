package android.support.p036v7.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.support.p025v4.view.GravityCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.menu.MenuPresenter;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* renamed from: android.support.v7.view.menu.n */
/* loaded from: classes.dex */
public class MenuPopupHelper {

    /* renamed from: a */
    private final Context f3302a;

    /* renamed from: b */
    private final MenuBuilder f3303b;

    /* renamed from: c */
    private final boolean f3304c;

    /* renamed from: d */
    private final int f3305d;

    /* renamed from: e */
    private final int f3306e;

    /* renamed from: f */
    private View f3307f;

    /* renamed from: g */
    private int f3308g;

    /* renamed from: h */
    private boolean f3309h;

    /* renamed from: i */
    private MenuPresenter.AbstractC0614a f3310i;

    /* renamed from: j */
    private MenuPopup f3311j;

    /* renamed from: k */
    private PopupWindow.OnDismissListener f3312k;

    /* renamed from: l */
    private final PopupWindow.OnDismissListener f3313l;

    public MenuPopupHelper(Context context, MenuBuilder hVar, View view, boolean z, int i) {
        this(context, hVar, view, z, i, 0);
    }

    public MenuPopupHelper(Context context, MenuBuilder hVar, View view, boolean z, int i, int i2) {
        this.f3308g = 8388611;
        this.f3313l = new PopupWindow.OnDismissListener() { // from class: android.support.v7.view.menu.n.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                MenuPopupHelper.this.mo21855e();
            }
        };
        this.f3302a = context;
        this.f3303b = hVar;
        this.f3307f = view;
        this.f3304c = z;
        this.f3305d = i;
        this.f3306e = i2;
    }

    /* renamed from: a */
    public void m22915a(PopupWindow.OnDismissListener onDismissListener) {
        this.f3312k = onDismissListener;
    }

    /* renamed from: a */
    public void m22916a(View view) {
        this.f3307f = view;
    }

    /* renamed from: a */
    public void m22914a(boolean z) {
        this.f3309h = z;
        MenuPopup mVar = this.f3311j;
        if (mVar != null) {
            mVar.mo22899a(z);
        }
    }

    /* renamed from: a */
    public void m22920a(int i) {
        this.f3308g = i;
    }

    /* renamed from: a */
    public void m22921a() {
        if (!m22912c()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* renamed from: b */
    public MenuPopup m22913b() {
        if (this.f3311j == null) {
            this.f3311j = m22909g();
        }
        return this.f3311j;
    }

    /* renamed from: c */
    public boolean m22912c() {
        if (m22910f()) {
            return true;
        }
        if (this.f3307f == null) {
            return false;
        }
        m22918a(0, 0, false, false);
        return true;
    }

    /* renamed from: a */
    public boolean m22919a(int i, int i2) {
        if (m22910f()) {
            return true;
        }
        if (this.f3307f == null) {
            return false;
        }
        m22918a(i, i2, true, true);
        return true;
    }

    /* renamed from: g */
    private MenuPopup m22909g() {
        MenuPopup mVar;
        Display defaultDisplay = ((WindowManager) this.f3302a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        if (Math.min(point.x, point.y) >= this.f3302a.getResources().getDimensionPixelSize(C0512a.C0516d.abc_cascading_menus_min_smallest_width)) {
            mVar = new CascadingMenuPopup(this.f3302a, this.f3307f, this.f3305d, this.f3306e, this.f3304c);
        } else {
            mVar = new StandardMenuPopup(this.f3302a, this.f3303b, this.f3307f, this.f3305d, this.f3306e, this.f3304c);
        }
        mVar.mo22902a(this.f3303b);
        mVar.mo22900a(this.f3313l);
        mVar.mo22901a(this.f3307f);
        mVar.mo22435a(this.f3310i);
        mVar.mo22899a(this.f3309h);
        mVar.mo22903a(this.f3308g);
        return mVar;
    }

    /* renamed from: a */
    private void m22918a(int i, int i2, boolean z, boolean z2) {
        MenuPopup b = m22913b();
        b.mo22896c(z2);
        if (z) {
            if ((GravityCompat.m23753a(this.f3308g, ViewCompat.m23671f(this.f3307f)) & 7) == 5) {
                i -= this.f3307f.getWidth();
            }
            b.mo22898b(i);
            b.mo22897c(i2);
            int i3 = (int) ((this.f3302a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            b.m22927a(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        b.mo21720a();
    }

    /* renamed from: d */
    public void m22911d() {
        if (m22910f()) {
            this.f3311j.mo22192c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void mo21855e() {
        this.f3311j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f3312k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: f */
    public boolean m22910f() {
        MenuPopup mVar = this.f3311j;
        return mVar != null && mVar.mo22188d();
    }

    /* renamed from: a */
    public void m22917a(MenuPresenter.AbstractC0614a aVar) {
        this.f3310i = aVar;
        MenuPopup mVar = this.f3311j;
        if (mVar != null) {
            mVar.mo22435a(aVar);
        }
    }
}
