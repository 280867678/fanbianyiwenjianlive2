package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.MenuItemHoverListener;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
final class CascadingMenuPopup extends MenuPopup implements View.OnKeyListener, PopupWindow.OnDismissListener, MenuPresenter {

    /* renamed from: a */
    static final int f650a = 0;

    /* renamed from: b */
    static final int f651b = 1;

    /* renamed from: c */
    static final int f652c = 200;

    /* renamed from: j */
    private static final int f653j = C0060R.C0063layout.abc_cascading_menu_item_layout;

    /* renamed from: B */
    private boolean f655B;

    /* renamed from: C */
    private MenuPresenter.AbstractC0163a f656C;

    /* renamed from: D */
    private PopupWindow.OnDismissListener f657D;

    /* renamed from: g */
    View f661g;

    /* renamed from: h */
    ViewTreeObserver f662h;

    /* renamed from: i */
    boolean f663i;

    /* renamed from: k */
    private final Context f664k;

    /* renamed from: l */
    private final int f665l;

    /* renamed from: m */
    private final int f666m;

    /* renamed from: n */
    private final int f667n;

    /* renamed from: o */
    private final boolean f668o;

    /* renamed from: u */
    private View f674u;

    /* renamed from: w */
    private boolean f676w;

    /* renamed from: x */
    private boolean f677x;

    /* renamed from: y */
    private int f678y;

    /* renamed from: z */
    private int f679z;

    /* renamed from: p */
    private final List<MenuBuilder> f669p = new ArrayList();

    /* renamed from: e */
    final List<C0152a> f659e = new ArrayList();

    /* renamed from: f */
    final ViewTreeObserver.OnGlobalLayoutListener f660f = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (CascadingMenuPopup.this.mo42931e() && CascadingMenuPopup.this.f659e.size() > 0 && !CascadingMenuPopup.this.f659e.get(0).f687a.m42921j()) {
                View view = CascadingMenuPopup.this.f661g;
                if (view == null || !view.isShown()) {
                    CascadingMenuPopup.this.mo42935d();
                    return;
                }
                for (C0152a aVar : CascadingMenuPopup.this.f659e) {
                    aVar.f687a.mo42948a_();
                }
            }
        }
    };

    /* renamed from: q */
    private final View.OnAttachStateChangeListener f670q = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (CascadingMenuPopup.this.f662h != null) {
                if (!CascadingMenuPopup.this.f662h.isAlive()) {
                    CascadingMenuPopup.this.f662h = view.getViewTreeObserver();
                }
                CascadingMenuPopup.this.f662h.removeGlobalOnLayoutListener(CascadingMenuPopup.this.f660f);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* renamed from: r */
    private final MenuItemHoverListener f671r = new MenuItemHoverListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3
        @Override // androidx.appcompat.widget.MenuItemHoverListener
        /* renamed from: a */
        public void mo42406a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
            CascadingMenuPopup.this.f658d.removeCallbacksAndMessages(fVar);
        }

        @Override // androidx.appcompat.widget.MenuItemHoverListener
        /* renamed from: b */
        public void mo42405b(@NonNull final MenuBuilder fVar, @NonNull final MenuItem menuItem) {
            final C0152a aVar = null;
            CascadingMenuPopup.this.f658d.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.f659e.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (fVar == CascadingMenuPopup.this.f659e.get(i).f688b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                int i2 = i + 1;
                if (i2 < CascadingMenuPopup.this.f659e.size()) {
                    aVar = CascadingMenuPopup.this.f659e.get(i2);
                }
                CascadingMenuPopup.this.f658d.postAtTime(new Runnable() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (aVar != null) {
                            CascadingMenuPopup.this.f663i = true;
                            aVar.f688b.m43211b(false);
                            CascadingMenuPopup.this.f663i = false;
                        }
                        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                            fVar.m43225a(menuItem, 4);
                        }
                    }
                }, fVar, SystemClock.uptimeMillis() + 200);
            }
        }
    };

    /* renamed from: s */
    private int f672s = 0;

    /* renamed from: t */
    private int f673t = 0;

    /* renamed from: A */
    private boolean f654A = false;

    /* renamed from: v */
    private int f675v = m43270k();

    /* renamed from: d */
    final Handler f658d = new Handler();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface HorizPosition {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17274a(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo17264b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: f */
    public Parcelable mo17252f() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: h */
    protected boolean mo43146h() {
        return false;
    }

    public CascadingMenuPopup(@NonNull Context context, @NonNull View view, @AttrRes int i, @StyleRes int i2, boolean z) {
        this.f664k = context;
        this.f674u = view;
        this.f666m = i;
        this.f667n = i2;
        this.f668o = z;
        Resources resources = context.getResources();
        this.f665l = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0060R.dimen.abc_config_prefDialogWidth));
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo43123b(boolean z) {
        this.f654A = z;
    }

    /* renamed from: j */
    private MenuPopupWindow m43271j() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f664k, null, this.f666m, this.f667n);
        menuPopupWindow.m42896a(this.f671r);
        menuPopupWindow.m42953a((AdapterView.OnItemClickListener) this);
        menuPopupWindow.m42950a((PopupWindow.OnDismissListener) this);
        menuPopupWindow.m42943b(this.f674u);
        menuPopupWindow.m42926g(this.f673t);
        menuPopupWindow.m42949a(true);
        menuPopupWindow.m42916l(2);
        return menuPopupWindow;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: a_ */
    public void mo42948a_() {
        if (!mo42931e()) {
            for (MenuBuilder fVar : this.f669p) {
                m43274c(fVar);
            }
            this.f669p.clear();
            this.f661g = this.f674u;
            if (this.f661g != null) {
                boolean z = this.f662h == null;
                this.f662h = this.f661g.getViewTreeObserver();
                if (z) {
                    this.f662h.addOnGlobalLayoutListener(this.f660f);
                }
                this.f661g.addOnAttachStateChangeListener(this.f670q);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: d */
    public void mo42935d() {
        int size = this.f659e.size();
        if (size > 0) {
            C0152a[] aVarArr = (C0152a[]) this.f659e.toArray(new C0152a[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0152a aVar = aVarArr[i];
                if (aVar.f687a.mo42931e()) {
                    aVar.f687a.mo42935d();
                }
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        mo42935d();
        return true;
    }

    /* renamed from: k */
    private int m43270k() {
        return ViewCompat.m38953p(this.f674u) == 1 ? 0 : 1;
    }

    /* renamed from: d */
    private int m43273d(int i) {
        List<C0152a> list = this.f659e;
        ListView a = list.get(list.size() - 1).m43269a();
        int[] iArr = new int[2];
        a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f661g.getWindowVisibleDisplayFrame(rect);
        return this.f675v == 1 ? (iArr[0] + a.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo43125a(MenuBuilder fVar) {
        fVar.m43220a(this, this.f664k);
        if (mo42931e()) {
            m43274c(fVar);
        } else {
            this.f669p.add(fVar);
        }
    }

    /* renamed from: c */
    private void m43274c(@NonNull MenuBuilder fVar) {
        View view;
        C0152a aVar;
        int i;
        int i2;
        int i3;
        LayoutInflater from = LayoutInflater.from(this.f664k);
        MenuAdapter eVar = new MenuAdapter(fVar, from, this.f668o, f653j);
        if (!mo42931e() && this.f654A) {
            eVar.m43238a(true);
        } else if (mo42931e()) {
            eVar.m43238a(MenuPopup.m43147b(fVar));
        }
        int a = m43148a(eVar, null, this.f664k, this.f665l);
        MenuPopupWindow j = m43271j();
        j.mo42951a((ListAdapter) eVar);
        j.m42922i(a);
        j.m42926g(this.f673t);
        if (this.f659e.size() > 0) {
            List<C0152a> list = this.f659e;
            aVar = list.get(list.size() - 1);
            view = m43276a(aVar, fVar);
        } else {
            aVar = null;
            view = null;
        }
        if (view != null) {
            j.m42893e(false);
            j.m42895a((Object) null);
            int d = m43273d(a);
            boolean z = d == 1;
            this.f675v = d;
            if (Build.VERSION.SDK_INT >= 26) {
                j.m42943b(view);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.f674u.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f673t & 7) == 5) {
                    iArr[0] = iArr[0] + this.f674u.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.f673t & 5) == 5) {
                i3 = z ? i + a : i - view.getWidth();
            } else {
                i3 = z ? i + view.getWidth() : i - a;
            }
            j.m42946b(i3);
            j.m42932d(true);
            j.m42958a(i2);
        } else {
            if (this.f676w) {
                j.m42946b(this.f678y);
            }
            if (this.f677x) {
                j.m42958a(this.f679z);
            }
            j.m42956a(m43145i());
        }
        this.f659e.add(new C0152a(j, fVar, this.f675v));
        j.mo42948a_();
        ListView b_ = j.mo42941b_();
        b_.setOnKeyListener(this);
        if (aVar == null && this.f655B && fVar.m43187o() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(C0060R.C0063layout.abc_popup_menu_header_item_layout, (ViewGroup) b_, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(fVar.m43187o());
            b_.addHeaderView(frameLayout, null, false);
            j.mo42948a_();
        }
    }

    /* renamed from: a */
    private MenuItem m43275a(@NonNull MenuBuilder fVar, @NonNull MenuBuilder fVar2) {
        int size = fVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = fVar.getItem(i);
            if (item.hasSubMenu() && fVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    private View m43276a(@NonNull C0152a aVar, @NonNull MenuBuilder fVar) {
        int i;
        MenuAdapter eVar;
        int firstVisiblePosition;
        MenuItem a = m43275a(aVar.f688b, fVar);
        if (a == null) {
            return null;
        }
        ListView a2 = aVar.m43269a();
        ListAdapter adapter = a2.getAdapter();
        int i2 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i = headerViewListAdapter.getHeadersCount();
            eVar = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
        } else {
            eVar = (MenuAdapter) adapter;
            i = 0;
        }
        int count = eVar.getCount();
        while (true) {
            if (i2 >= count) {
                i2 = -1;
                break;
            } else if (a == eVar.getItem(i2)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1 && (firstVisiblePosition = (i2 + i) - a2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a2.getChildCount()) {
            return a2.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: e */
    public boolean mo42931e() {
        return this.f659e.size() > 0 && this.f659e.get(0).f687a.mo42931e();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0152a aVar;
        int size = this.f659e.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = this.f659e.get(i);
            if (!aVar.f687a.mo42931e()) {
                break;
            }
            i++;
        }
        if (aVar != null) {
            aVar.f688b.m43211b(false);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17265a(boolean z) {
        for (C0152a aVar : this.f659e) {
            m43149a(aVar.m43269a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17268a(MenuPresenter.AbstractC0163a aVar) {
        this.f656C = aVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo17267a(SubMenuBuilder rVar) {
        for (C0152a aVar : this.f659e) {
            if (rVar == aVar.f688b) {
                aVar.m43269a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        mo43125a((MenuBuilder) rVar);
        MenuPresenter.AbstractC0163a aVar2 = this.f656C;
        if (aVar2 != null) {
            aVar2.mo43032a(rVar);
        }
        return true;
    }

    /* renamed from: d */
    private int m43272d(@NonNull MenuBuilder fVar) {
        int size = this.f659e.size();
        for (int i = 0; i < size; i++) {
            if (fVar == this.f659e.get(i).f688b) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17270a(MenuBuilder fVar, boolean z) {
        int d = m43272d(fVar);
        if (d >= 0) {
            int i = d + 1;
            if (i < this.f659e.size()) {
                this.f659e.get(i).f688b.m43211b(false);
            }
            C0152a remove = this.f659e.remove(d);
            remove.f688b.m43212b(this);
            if (this.f663i) {
                remove.f687a.m42894b((Object) null);
                remove.f687a.m42927f(0);
            }
            remove.f687a.mo42935d();
            int size = this.f659e.size();
            if (size > 0) {
                this.f675v = this.f659e.get(size - 1).f689c;
            } else {
                this.f675v = m43270k();
            }
            if (size == 0) {
                mo42935d();
                MenuPresenter.AbstractC0163a aVar = this.f656C;
                if (aVar != null) {
                    aVar.mo43031a(fVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.f662h;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f662h.removeGlobalOnLayoutListener(this.f660f);
                    }
                    this.f662h = null;
                }
                this.f661g.removeOnAttachStateChangeListener(this.f670q);
                this.f657D.onDismiss();
            } else if (z) {
                this.f659e.get(0).f688b.m43211b(false);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo43128a(int i) {
        if (this.f672s != i) {
            this.f672s = i;
            this.f673t = GravityCompat.m38406a(i, ViewCompat.m38953p(this.f674u));
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo43127a(@NonNull View view) {
        if (this.f674u != view) {
            this.f674u = view;
            this.f673t = GravityCompat.m38406a(this.f672s, ViewCompat.m38953p(this.f674u));
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo43126a(PopupWindow.OnDismissListener onDismissListener) {
        this.f657D = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: b_ */
    public ListView mo42941b_() {
        if (this.f659e.isEmpty()) {
            return null;
        }
        List<C0152a> list = this.f659e;
        return list.get(list.size() - 1).m43269a();
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo43124b(int i) {
        this.f676w = true;
        this.f678y = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo43122c(int i) {
        this.f677x = true;
        this.f679z = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo43121c(boolean z) {
        this.f655B = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.view.menu.CascadingMenuPopup$a */
    /* loaded from: classes.dex */
    public static class C0152a {

        /* renamed from: a */
        public final MenuPopupWindow f687a;

        /* renamed from: b */
        public final MenuBuilder f688b;

        /* renamed from: c */
        public final int f689c;

        public C0152a(@NonNull MenuPopupWindow menuPopupWindow, @NonNull MenuBuilder fVar, int i) {
            this.f687a = menuPopupWindow;
            this.f688b = fVar;
            this.f689c = i;
        }

        /* renamed from: a */
        public ListView m43269a() {
            return this.f687a.mo42941b_();
        }
    }
}
