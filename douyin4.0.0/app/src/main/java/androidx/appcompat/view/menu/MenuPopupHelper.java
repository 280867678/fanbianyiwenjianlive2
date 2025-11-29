package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.l */
/* loaded from: classes.dex */
public class MenuPopupHelper implements MenuHelper {

    /* renamed from: a */
    private static final int f858a = 48;

    /* renamed from: b */
    private final Context f859b;

    /* renamed from: c */
    private final MenuBuilder f860c;

    /* renamed from: d */
    private final boolean f861d;

    /* renamed from: e */
    private final int f862e;

    /* renamed from: f */
    private final int f863f;

    /* renamed from: g */
    private View f864g;

    /* renamed from: h */
    private int f865h;

    /* renamed from: i */
    private boolean f866i;

    /* renamed from: j */
    private MenuPresenter.AbstractC0163a f867j;

    /* renamed from: k */
    private MenuPopup f868k;

    /* renamed from: l */
    private PopupWindow.OnDismissListener f869l;

    /* renamed from: m */
    private final PopupWindow.OnDismissListener f870m;

    public MenuPopupHelper(@NonNull Context context, @NonNull MenuBuilder fVar) {
        this(context, fVar, null, false, C0060R.attr.popupMenuStyle, 0);
    }

    public MenuPopupHelper(@NonNull Context context, @NonNull MenuBuilder fVar, @NonNull View view) {
        this(context, fVar, view, false, C0060R.attr.popupMenuStyle, 0);
    }

    public MenuPopupHelper(@NonNull Context context, @NonNull MenuBuilder fVar, @NonNull View view, boolean z, @AttrRes int i) {
        this(context, fVar, view, z, i, 0);
    }

    public MenuPopupHelper(@NonNull Context context, @NonNull MenuBuilder fVar, @NonNull View view, boolean z, @AttrRes int i, @StyleRes int i2) {
        this.f865h = GravityCompat.f5497b;
        this.f870m = new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.view.menu.l.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                MenuPopupHelper.this.mo43051f();
            }
        };
        this.f859b = context;
        this.f860c = fVar;
        this.f864g = view;
        this.f861d = z;
        this.f862e = i;
        this.f863f = i2;
    }

    /* renamed from: a */
    public void m43139a(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.f869l = onDismissListener;
    }

    /* renamed from: a */
    public void m43140a(@NonNull View view) {
        this.f864g = view;
    }

    /* renamed from: a */
    public void m43137a(boolean z) {
        this.f866i = z;
        MenuPopup kVar = this.f868k;
        if (kVar != null) {
            kVar.mo43123b(z);
        }
    }

    /* renamed from: a */
    public void m43143a(int i) {
        this.f865h = i;
    }

    /* renamed from: b */
    public int m43136b() {
        return this.f865h;
    }

    /* renamed from: c */
    public void m43134c() {
        if (!m43132e()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* renamed from: a */
    public void m43142a(int i, int i2) {
        if (!m43135b(i, i2)) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    @NonNull
    /* renamed from: d */
    public MenuPopup m43133d() {
        if (this.f868k == null) {
            this.f868k = m43129i();
        }
        return this.f868k;
    }

    /* renamed from: e */
    public boolean m43132e() {
        if (m43131g()) {
            return true;
        }
        if (this.f864g == null) {
            return false;
        }
        m43141a(0, 0, false, false);
        return true;
    }

    /* renamed from: b */
    public boolean m43135b(int i, int i2) {
        if (m43131g()) {
            return true;
        }
        if (this.f864g == null) {
            return false;
        }
        m43141a(i, i2, true, true);
        return true;
    }

    @NonNull
    /* renamed from: i */
    private MenuPopup m43129i() {
        MenuPopup kVar;
        Display defaultDisplay = ((WindowManager) this.f859b.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        if (Math.min(point.x, point.y) >= this.f859b.getResources().getDimensionPixelSize(C0060R.dimen.abc_cascading_menus_min_smallest_width)) {
            kVar = new CascadingMenuPopup(this.f859b, this.f864g, this.f862e, this.f863f, this.f861d);
        } else {
            kVar = new StandardMenuPopup(this.f859b, this.f860c, this.f864g, this.f862e, this.f863f, this.f861d);
        }
        kVar.mo43125a(this.f860c);
        kVar.mo43126a(this.f870m);
        kVar.mo43127a(this.f864g);
        kVar.mo17268a(this.f867j);
        kVar.mo43123b(this.f866i);
        kVar.mo43128a(this.f865h);
        return kVar;
    }

    /* renamed from: a */
    private void m43141a(int i, int i2, boolean z, boolean z2) {
        MenuPopup d = m43133d();
        d.mo43121c(z2);
        if (z) {
            if ((GravityCompat.m38406a(this.f865h, ViewCompat.m38953p(this.f864g)) & 7) == 5) {
                i -= this.f864g.getWidth();
            }
            d.mo43124b(i);
            d.mo43122c(i2);
            int i3 = (int) ((this.f859b.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            d.m43150a(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        d.mo42948a_();
    }

    @Override // androidx.appcompat.view.menu.MenuHelper
    /* renamed from: a */
    public void mo43144a() {
        if (m43131g()) {
            this.f868k.mo42935d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void mo43051f() {
        this.f868k = null;
        PopupWindow.OnDismissListener onDismissListener = this.f869l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: g */
    public boolean m43131g() {
        MenuPopup kVar = this.f868k;
        return kVar != null && kVar.mo42931e();
    }

    @Override // androidx.appcompat.view.menu.MenuHelper
    /* renamed from: a */
    public void mo43138a(@Nullable MenuPresenter.AbstractC0163a aVar) {
        this.f867j = aVar;
        MenuPopup kVar = this.f868k;
        if (kVar != null) {
            kVar.mo17268a(aVar);
        }
    }

    /* renamed from: h */
    public ListView m43130h() {
        return m43133d().mo42941b_();
    }
}
