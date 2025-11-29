package android.support.p036v7.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.support.p025v4.view.GravityCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.menu.MenuPresenter;
import android.support.p036v7.widget.MenuItemHoverListener;
import android.support.p036v7.widget.MenuPopupWindow;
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
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.view.menu.e */
/* loaded from: classes.dex */
public final class CascadingMenuPopup extends MenuPopup implements MenuPresenter, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: g */
    private static final int f3176g = C0512a.C0519g.abc_cascading_menu_item_layout;

    /* renamed from: A */
    private PopupWindow.OnDismissListener f3177A;

    /* renamed from: d */
    View f3181d;

    /* renamed from: e */
    ViewTreeObserver f3182e;

    /* renamed from: f */
    boolean f3183f;

    /* renamed from: h */
    private final Context f3184h;

    /* renamed from: i */
    private final int f3185i;

    /* renamed from: j */
    private final int f3186j;

    /* renamed from: k */
    private final int f3187k;

    /* renamed from: l */
    private final boolean f3188l;

    /* renamed from: r */
    private View f3194r;

    /* renamed from: t */
    private boolean f3196t;

    /* renamed from: u */
    private boolean f3197u;

    /* renamed from: v */
    private int f3198v;

    /* renamed from: w */
    private int f3199w;

    /* renamed from: y */
    private boolean f3201y;

    /* renamed from: z */
    private MenuPresenter.AbstractC0614a f3202z;

    /* renamed from: m */
    private final List<MenuBuilder> f3189m = new ArrayList();

    /* renamed from: b */
    final List<C0603a> f3179b = new ArrayList();

    /* renamed from: c */
    final ViewTreeObserver.OnGlobalLayoutListener f3180c = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: android.support.v7.view.menu.e.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (CascadingMenuPopup.this.mo22188d() && CascadingMenuPopup.this.f3179b.size() > 0 && !CascadingMenuPopup.this.f3179b.get(0).f3210a.m22182g()) {
                View view = CascadingMenuPopup.this.f3181d;
                if (view == null || !view.isShown()) {
                    CascadingMenuPopup.this.mo22192c();
                    return;
                }
                for (C0603a aVar : CascadingMenuPopup.this.f3179b) {
                    aVar.f3210a.mo21720a();
                }
            }
        }
    };

    /* renamed from: n */
    private final View.OnAttachStateChangeListener f3190n = new View.OnAttachStateChangeListener() { // from class: android.support.v7.view.menu.e.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (CascadingMenuPopup.this.f3182e != null) {
                if (!CascadingMenuPopup.this.f3182e.isAlive()) {
                    CascadingMenuPopup.this.f3182e = view.getViewTreeObserver();
                }
                CascadingMenuPopup.this.f3182e.removeGlobalOnLayoutListener(CascadingMenuPopup.this.f3180c);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* renamed from: o */
    private final MenuItemHoverListener f3191o = new MenuItemHoverListener() { // from class: android.support.v7.view.menu.e.3
        @Override // android.support.p036v7.widget.MenuItemHoverListener
        /* renamed from: a */
        public void mo22168a(MenuBuilder hVar, MenuItem menuItem) {
            CascadingMenuPopup.this.f3178a.removeCallbacksAndMessages(hVar);
        }

        @Override // android.support.p036v7.widget.MenuItemHoverListener
        /* renamed from: b */
        public void mo22165b(final MenuBuilder hVar, final MenuItem menuItem) {
            final C0603a aVar = null;
            CascadingMenuPopup.this.f3178a.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.f3179b.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (hVar == CascadingMenuPopup.this.f3179b.get(i).f3211b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                int i2 = i + 1;
                if (i2 < CascadingMenuPopup.this.f3179b.size()) {
                    aVar = CascadingMenuPopup.this.f3179b.get(i2);
                }
                CascadingMenuPopup.this.f3178a.postAtTime(new Runnable() { // from class: android.support.v7.view.menu.e.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (aVar != null) {
                            CascadingMenuPopup.this.f3183f = true;
                            aVar.f3211b.m22998a(false);
                            CascadingMenuPopup.this.f3183f = false;
                        }
                        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                            hVar.m23004a(menuItem, 4);
                        }
                    }
                }, hVar, SystemClock.uptimeMillis() + 200);
            }
        }
    };

    /* renamed from: p */
    private int f3192p = 0;

    /* renamed from: q */
    private int f3193q = 0;

    /* renamed from: x */
    private boolean f3200x = false;

    /* renamed from: s */
    private int f3195s = m23028i();

    /* renamed from: a */
    final Handler f3178a = new Handler();

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo21875b() {
        return false;
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: f */
    protected boolean mo22923f() {
        return false;
    }

    public CascadingMenuPopup(Context context, View view, int i, int i2, boolean z) {
        this.f3184h = context;
        this.f3194r = view;
        this.f3186j = i;
        this.f3187k = i2;
        this.f3188l = z;
        Resources resources = context.getResources();
        this.f3185i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0512a.C0516d.abc_config_prefDialogWidth));
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: a */
    public void mo22899a(boolean z) {
        this.f3200x = z;
    }

    /* renamed from: h */
    private MenuPopupWindow m23029h() {
        MenuPopupWindow axVar = new MenuPopupWindow(this.f3184h, null, this.f3186j, this.f3187k);
        axVar.m22167a(this.f3191o);
        axVar.m22199a((AdapterView.OnItemClickListener) this);
        axVar.m22198a((PopupWindow.OnDismissListener) this);
        axVar.m22194b(this.f3194r);
        axVar.m22185e(this.f3193q);
        axVar.m22197a(true);
        axVar.m22177i(2);
        return axVar;
    }

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: a */
    public void mo21720a() {
        if (!mo22188d()) {
            for (MenuBuilder hVar : this.f3189m) {
                m23032c(hVar);
            }
            this.f3189m.clear();
            this.f3181d = this.f3194r;
            if (this.f3181d != null) {
                boolean z = this.f3182e == null;
                this.f3182e = this.f3181d.getViewTreeObserver();
                if (z) {
                    this.f3182e.addOnGlobalLayoutListener(this.f3180c);
                }
                this.f3181d.addOnAttachStateChangeListener(this.f3190n);
            }
        }
    }

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: c */
    public void mo22192c() {
        int size = this.f3179b.size();
        if (size > 0) {
            C0603a[] aVarArr = (C0603a[]) this.f3179b.toArray(new C0603a[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0603a aVar = aVarArr[i];
                if (aVar.f3210a.mo22188d()) {
                    aVar.f3210a.mo22192c();
                }
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        mo22192c();
        return true;
    }

    /* renamed from: i */
    private int m23028i() {
        return ViewCompat.m23671f(this.f3194r) == 1 ? 0 : 1;
    }

    /* renamed from: d */
    private int m23031d(int i) {
        List<C0603a> list = this.f3179b;
        ListView a = list.get(list.size() - 1).m23027a();
        int[] iArr = new int[2];
        a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f3181d.getWindowVisibleDisplayFrame(rect);
        return this.f3195s == 1 ? (iArr[0] + a.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: a */
    public void mo22902a(MenuBuilder hVar) {
        hVar.m23007a(this, this.f3184h);
        if (mo22188d()) {
            m23032c(hVar);
        } else {
            this.f3189m.add(hVar);
        }
    }

    /* renamed from: c */
    private void m23032c(MenuBuilder hVar) {
        View view;
        C0603a aVar;
        int i;
        int i2;
        int i3;
        LayoutInflater from = LayoutInflater.from(this.f3184h);
        MenuAdapter gVar = new MenuAdapter(hVar, from, this.f3188l, f3176g);
        if (!mo22188d() && this.f3200x) {
            gVar.m23020a(true);
        } else if (mo22188d()) {
            gVar.m23020a(MenuPopup.m22924b(hVar));
        }
        int a = m22925a(gVar, null, this.f3184h, this.f3185i);
        MenuPopupWindow h = m23029h();
        h.mo21717a((ListAdapter) gVar);
        h.m22181g(a);
        h.m22185e(this.f3193q);
        if (this.f3179b.size() > 0) {
            List<C0603a> list = this.f3179b;
            aVar = list.get(list.size() - 1);
            view = m23034a(aVar, hVar);
        } else {
            aVar = null;
            view = null;
        }
        if (view != null) {
            h.m22163c(false);
            h.m22166a((Object) null);
            int d = m23031d(a);
            boolean z = d == 1;
            this.f3195s = d;
            if (Build.VERSION.SDK_INT >= 26) {
                h.m22194b(view);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.f3194r.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f3193q & 7) == 5) {
                    iArr[0] = iArr[0] + this.f3194r.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.f3193q & 5) == 5) {
                i3 = z ? i + a : i - view.getWidth();
            } else {
                i3 = z ? i + view.getWidth() : i - a;
            }
            h.m22191c(i3);
            h.m22193b(true);
            h.m22187d(i2);
        } else {
            if (this.f3196t) {
                h.m22191c(this.f3198v);
            }
            if (this.f3197u) {
                h.m22187d(this.f3199w);
            }
            h.m22202a(m22922g());
        }
        this.f3179b.add(new C0603a(h, hVar, this.f3195s));
        h.mo21720a();
        ListView e = h.mo22186e();
        e.setOnKeyListener(this);
        if (aVar == null && this.f3201y && hVar.m22976n() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(C0512a.C0519g.abc_popup_menu_header_item_layout, (ViewGroup) e, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(hVar.m22976n());
            e.addHeaderView(frameLayout, null, false);
            h.mo21720a();
        }
    }

    /* renamed from: a */
    private MenuItem m23033a(MenuBuilder hVar, MenuBuilder hVar2) {
        int size = hVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = hVar.getItem(i);
            if (item.hasSubMenu() && hVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* renamed from: a */
    private View m23034a(C0603a aVar, MenuBuilder hVar) {
        int i;
        MenuAdapter gVar;
        int firstVisiblePosition;
        MenuItem a = m23033a(aVar.f3211b, hVar);
        if (a == null) {
            return null;
        }
        ListView a2 = aVar.m23027a();
        ListAdapter adapter = a2.getAdapter();
        int i2 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i = headerViewListAdapter.getHeadersCount();
            gVar = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
        } else {
            gVar = (MenuAdapter) adapter;
            i = 0;
        }
        int count = gVar.getCount();
        while (true) {
            if (i2 >= count) {
                i2 = -1;
                break;
            } else if (a == gVar.getItem(i2)) {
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

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: d */
    public boolean mo22188d() {
        return this.f3179b.size() > 0 && this.f3179b.get(0).f3210a.mo22188d();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0603a aVar;
        int size = this.f3179b.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = this.f3179b.get(i);
            if (!aVar.f3210a.mo22188d()) {
                break;
            }
            i++;
        }
        if (aVar != null) {
            aVar.f3211b.m22998a(false);
        }
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public void mo21873b(boolean z) {
        for (C0603a aVar : this.f3179b) {
            m22926a(aVar.m23027a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo22435a(MenuPresenter.AbstractC0614a aVar) {
        this.f3202z = aVar;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo21882a(SubMenuBuilder uVar) {
        for (C0603a aVar : this.f3179b) {
            if (uVar == aVar.f3211b) {
                aVar.m23027a().requestFocus();
                return true;
            }
        }
        if (!uVar.hasVisibleItems()) {
            return false;
        }
        mo22902a((MenuBuilder) uVar);
        MenuPresenter.AbstractC0614a aVar2 = this.f3202z;
        if (aVar2 != null) {
            aVar2.mo21854a(uVar);
        }
        return true;
    }

    /* renamed from: d */
    private int m23030d(MenuBuilder hVar) {
        int size = this.f3179b.size();
        for (int i = 0; i < size; i++) {
            if (hVar == this.f3179b.get(i).f3211b) {
                return i;
            }
        }
        return -1;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo21885a(MenuBuilder hVar, boolean z) {
        int d = m23030d(hVar);
        if (d >= 0) {
            int i = d + 1;
            if (i < this.f3179b.size()) {
                this.f3179b.get(i).f3211b.m22998a(false);
            }
            C0603a remove = this.f3179b.remove(d);
            remove.f3211b.m22994b(this);
            if (this.f3183f) {
                remove.f3210a.m22164b((Object) null);
                remove.f3210a.m22195b(0);
            }
            remove.f3210a.mo22192c();
            int size = this.f3179b.size();
            if (size > 0) {
                this.f3195s = this.f3179b.get(size - 1).f3212c;
            } else {
                this.f3195s = m23028i();
            }
            if (size == 0) {
                mo22192c();
                MenuPresenter.AbstractC0614a aVar = this.f3202z;
                if (aVar != null) {
                    aVar.mo21853a(hVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.f3182e;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f3182e.removeGlobalOnLayoutListener(this.f3180c);
                    }
                    this.f3182e = null;
                }
                this.f3181d.removeOnAttachStateChangeListener(this.f3190n);
                this.f3177A.onDismiss();
            } else if (z) {
                this.f3179b.get(0).f3211b.m22998a(false);
            }
        }
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: a */
    public void mo22903a(int i) {
        if (this.f3192p != i) {
            this.f3192p = i;
            this.f3193q = GravityCompat.m23753a(i, ViewCompat.m23671f(this.f3194r));
        }
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: a */
    public void mo22901a(View view) {
        if (this.f3194r != view) {
            this.f3194r = view;
            this.f3193q = GravityCompat.m23753a(this.f3192p, ViewCompat.m23671f(this.f3194r));
        }
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: a */
    public void mo22900a(PopupWindow.OnDismissListener onDismissListener) {
        this.f3177A = onDismissListener;
    }

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: e */
    public ListView mo22186e() {
        if (this.f3179b.isEmpty()) {
            return null;
        }
        List<C0603a> list = this.f3179b;
        return list.get(list.size() - 1).m23027a();
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: b */
    public void mo22898b(int i) {
        this.f3196t = true;
        this.f3198v = i;
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: c */
    public void mo22897c(int i) {
        this.f3197u = true;
        this.f3199w = i;
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: c */
    public void mo22896c(boolean z) {
        this.f3201y = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: android.support.v7.view.menu.e$a */
    /* loaded from: classes.dex */
    public static class C0603a {

        /* renamed from: a */
        public final MenuPopupWindow f3210a;

        /* renamed from: b */
        public final MenuBuilder f3211b;

        /* renamed from: c */
        public final int f3212c;

        public C0603a(MenuPopupWindow axVar, MenuBuilder hVar, int i) {
            this.f3210a = axVar;
            this.f3211b = hVar;
            this.f3212c = i;
        }

        /* renamed from: a */
        public ListView m23027a() {
            return this.f3210a.mo22186e();
        }
    }
}
