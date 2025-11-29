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
    private static final int f865a = 48;

    /* renamed from: b */
    private final Context f866b;

    /* renamed from: c */
    private final MenuBuilder f867c;

    /* renamed from: d */
    private final boolean f868d;

    /* renamed from: e */
    private final int f869e;

    /* renamed from: f */
    private final int f870f;

    /* renamed from: g */
    private View f871g;

    /* renamed from: h */
    private int f872h;

    /* renamed from: i */
    private boolean f873i;

    /* renamed from: j */
    private MenuPresenter.AbstractC0159a f874j;

    /* renamed from: k */
    private MenuPopup f875k;

    /* renamed from: l */
    private PopupWindow.OnDismissListener f876l;

    /* renamed from: m */
    private final PopupWindow.OnDismissListener f877m;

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
        this.f872h = GravityCompat.f4069b;
        this.f877m = new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.view.menu.l.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                MenuPopupHelper.this.mo38128f();
            }
        };
        this.f866b = context;
        this.f867c = fVar;
        this.f871g = view;
        this.f868d = z;
        this.f869e = i;
        this.f870f = i2;
    }

    /* renamed from: a */
    public void m38215a(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.f876l = onDismissListener;
    }

    /* renamed from: a */
    public void m38216a(@NonNull View view) {
        this.f871g = view;
    }

    /* renamed from: a */
    public void m38213a(boolean z) {
        this.f873i = z;
        MenuPopup kVar = this.f875k;
        if (kVar != null) {
            kVar.mo38199b(z);
        }
    }

    /* renamed from: a */
    public void m38219a(int i) {
        this.f872h = i;
    }

    /* renamed from: b */
    public int m38212b() {
        return this.f872h;
    }

    /* renamed from: c */
    public void m38210c() {
        if (!m38208e()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* renamed from: a */
    public void m38218a(int i, int i2) {
        if (!m38211b(i, i2)) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    @NonNull
    /* renamed from: d */
    public MenuPopup m38209d() {
        if (this.f875k == null) {
            this.f875k = m38205i();
        }
        return this.f875k;
    }

    /* renamed from: e */
    public boolean m38208e() {
        if (m38207g()) {
            return true;
        }
        if (this.f871g == null) {
            return false;
        }
        m38217a(0, 0, false, false);
        return true;
    }

    /* renamed from: b */
    public boolean m38211b(int i, int i2) {
        if (m38207g()) {
            return true;
        }
        if (this.f871g == null) {
            return false;
        }
        m38217a(i, i2, true, true);
        return true;
    }

    @NonNull
    /* renamed from: i */
    private MenuPopup m38205i() {
        MenuPopup kVar;
        Display defaultDisplay = ((WindowManager) this.f866b.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        if (Math.min(point.x, point.y) >= this.f866b.getResources().getDimensionPixelSize(C0060R.dimen.abc_cascading_menus_min_smallest_width)) {
            kVar = new CascadingMenuPopup(this.f866b, this.f871g, this.f869e, this.f870f, this.f868d);
        } else {
            kVar = new StandardMenuPopup(this.f866b, this.f867c, this.f871g, this.f869e, this.f870f, this.f868d);
        }
        kVar.mo38201a(this.f867c);
        kVar.mo38202a(this.f877m);
        kVar.mo38203a(this.f871g);
        kVar.mo14683a(this.f874j);
        kVar.mo38199b(this.f873i);
        kVar.mo38204a(this.f872h);
        return kVar;
    }

    /* renamed from: a */
    private void m38217a(int i, int i2, boolean z, boolean z2) {
        MenuPopup d = m38209d();
        d.mo38197c(z2);
        if (z) {
            if ((GravityCompat.m34702a(this.f872h, ViewCompat.m35191p(this.f871g)) & 7) == 5) {
                i -= this.f871g.getWidth();
            }
            d.mo38200b(i);
            d.mo38198c(i2);
            int i3 = (int) ((this.f866b.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            d.m38226a(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        d.mo38025a_();
    }

    @Override // androidx.appcompat.view.menu.MenuHelper
    /* renamed from: a */
    public void mo38220a() {
        if (m38207g()) {
            this.f875k.mo38012d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void mo38128f() {
        this.f875k = null;
        PopupWindow.OnDismissListener onDismissListener = this.f876l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: g */
    public boolean m38207g() {
        MenuPopup kVar = this.f875k;
        return kVar != null && kVar.mo38008e();
    }

    @Override // androidx.appcompat.view.menu.MenuHelper
    /* renamed from: a */
    public void mo38214a(@Nullable MenuPresenter.AbstractC0159a aVar) {
        this.f874j = aVar;
        MenuPopup kVar = this.f875k;
        if (kVar != null) {
            kVar.mo14683a(aVar);
        }
    }

    /* renamed from: h */
    public ListView m38206h() {
        return m38209d().mo38018b_();
    }
}
