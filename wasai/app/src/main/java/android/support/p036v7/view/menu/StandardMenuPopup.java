package android.support.p036v7.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.menu.MenuPresenter;
import android.support.p036v7.widget.MenuPopupWindow;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.view.menu.t */
/* loaded from: classes.dex */
public final class StandardMenuPopup extends MenuPopup implements MenuPresenter, View.OnKeyListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener {

    /* renamed from: e */
    private static final int f3315e = C0512a.C0519g.abc_popup_menu_item_layout;

    /* renamed from: a */
    final MenuPopupWindow f3316a;

    /* renamed from: c */
    View f3318c;

    /* renamed from: d */
    ViewTreeObserver f3319d;

    /* renamed from: f */
    private final Context f3320f;

    /* renamed from: g */
    private final MenuBuilder f3321g;

    /* renamed from: h */
    private final MenuAdapter f3322h;

    /* renamed from: i */
    private final boolean f3323i;

    /* renamed from: j */
    private final int f3324j;

    /* renamed from: k */
    private final int f3325k;

    /* renamed from: l */
    private final int f3326l;

    /* renamed from: n */
    private PopupWindow.OnDismissListener f3328n;

    /* renamed from: o */
    private View f3329o;

    /* renamed from: p */
    private MenuPresenter.AbstractC0614a f3330p;

    /* renamed from: q */
    private boolean f3331q;

    /* renamed from: r */
    private boolean f3332r;

    /* renamed from: s */
    private int f3333s;

    /* renamed from: u */
    private boolean f3335u;

    /* renamed from: b */
    final ViewTreeObserver.OnGlobalLayoutListener f3317b = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: android.support.v7.view.menu.t.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (StandardMenuPopup.this.mo22188d() && !StandardMenuPopup.this.f3316a.m22182g()) {
                View view = StandardMenuPopup.this.f3318c;
                if (view == null || !view.isShown()) {
                    StandardMenuPopup.this.mo22192c();
                } else {
                    StandardMenuPopup.this.f3316a.mo21720a();
                }
            }
        }
    };

    /* renamed from: m */
    private final View.OnAttachStateChangeListener f3327m = new View.OnAttachStateChangeListener() { // from class: android.support.v7.view.menu.t.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (StandardMenuPopup.this.f3319d != null) {
                if (!StandardMenuPopup.this.f3319d.isAlive()) {
                    StandardMenuPopup.this.f3319d = view.getViewTreeObserver();
                }
                StandardMenuPopup.this.f3319d.removeGlobalOnLayoutListener(StandardMenuPopup.this.f3317b);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* renamed from: t */
    private int f3334t = 0;

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: a */
    public void mo22902a(MenuBuilder hVar) {
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo21875b() {
        return false;
    }

    public StandardMenuPopup(Context context, MenuBuilder hVar, View view, int i, int i2, boolean z) {
        this.f3320f = context;
        this.f3321g = hVar;
        this.f3323i = z;
        this.f3322h = new MenuAdapter(hVar, LayoutInflater.from(context), this.f3323i, f3315e);
        this.f3325k = i;
        this.f3326l = i2;
        Resources resources = context.getResources();
        this.f3324j = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0512a.C0516d.abc_config_prefDialogWidth));
        this.f3329o = view;
        this.f3316a = new MenuPopupWindow(this.f3320f, null, this.f3325k, this.f3326l);
        hVar.m23007a(this, context);
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: a */
    public void mo22899a(boolean z) {
        this.f3322h.m23020a(z);
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: a */
    public void mo22903a(int i) {
        this.f3334t = i;
    }

    /* renamed from: h */
    private boolean m22895h() {
        View view;
        if (mo22188d()) {
            return true;
        }
        if (this.f3331q || (view = this.f3329o) == null) {
            return false;
        }
        this.f3318c = view;
        this.f3316a.m22198a((PopupWindow.OnDismissListener) this);
        this.f3316a.m22199a((AdapterView.OnItemClickListener) this);
        this.f3316a.m22197a(true);
        View view2 = this.f3318c;
        boolean z = this.f3319d == null;
        this.f3319d = view2.getViewTreeObserver();
        if (z) {
            this.f3319d.addOnGlobalLayoutListener(this.f3317b);
        }
        view2.addOnAttachStateChangeListener(this.f3327m);
        this.f3316a.m22194b(view2);
        this.f3316a.m22185e(this.f3334t);
        if (!this.f3332r) {
            this.f3333s = m22925a(this.f3322h, null, this.f3320f, this.f3324j);
            this.f3332r = true;
        }
        this.f3316a.m22181g(this.f3333s);
        this.f3316a.m22177i(2);
        this.f3316a.m22202a(m22922g());
        this.f3316a.mo21720a();
        ListView e = this.f3316a.mo22186e();
        e.setOnKeyListener(this);
        if (this.f3335u && this.f3321g.m22976n() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f3320f).inflate(C0512a.C0519g.abc_popup_menu_header_item_layout, (ViewGroup) e, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f3321g.m22976n());
            }
            frameLayout.setEnabled(false);
            e.addHeaderView(frameLayout, null, false);
        }
        this.f3316a.mo21717a((ListAdapter) this.f3322h);
        this.f3316a.mo21720a();
        return true;
    }

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: a */
    public void mo21720a() {
        if (!m22895h()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: c */
    public void mo22192c() {
        if (mo22188d()) {
            this.f3316a.mo22192c();
        }
    }

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: d */
    public boolean mo22188d() {
        return !this.f3331q && this.f3316a.mo22188d();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f3331q = true;
        this.f3321g.close();
        ViewTreeObserver viewTreeObserver = this.f3319d;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f3319d = this.f3318c.getViewTreeObserver();
            }
            this.f3319d.removeGlobalOnLayoutListener(this.f3317b);
            this.f3319d = null;
        }
        this.f3318c.removeOnAttachStateChangeListener(this.f3327m);
        PopupWindow.OnDismissListener onDismissListener = this.f3328n;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public void mo21873b(boolean z) {
        this.f3332r = false;
        MenuAdapter gVar = this.f3322h;
        if (gVar != null) {
            gVar.notifyDataSetChanged();
        }
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo22435a(MenuPresenter.AbstractC0614a aVar) {
        this.f3330p = aVar;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo21882a(SubMenuBuilder uVar) {
        if (uVar.hasVisibleItems()) {
            MenuPopupHelper nVar = new MenuPopupHelper(this.f3320f, uVar, this.f3318c, this.f3323i, this.f3325k, this.f3326l);
            nVar.m22917a(this.f3330p);
            nVar.m22914a(MenuPopup.m22924b(uVar));
            nVar.m22915a(this.f3328n);
            this.f3328n = null;
            this.f3321g.m22998a(false);
            int j = this.f3316a.m22176j();
            int k = this.f3316a.m22174k();
            if ((Gravity.getAbsoluteGravity(this.f3334t, ViewCompat.m23671f(this.f3329o)) & 7) == 5) {
                j += this.f3329o.getWidth();
            }
            if (nVar.m22919a(j, k)) {
                MenuPresenter.AbstractC0614a aVar = this.f3330p;
                if (aVar == null) {
                    return true;
                }
                aVar.mo21854a(uVar);
                return true;
            }
        }
        return false;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo21885a(MenuBuilder hVar, boolean z) {
        if (hVar == this.f3321g) {
            mo22192c();
            MenuPresenter.AbstractC0614a aVar = this.f3330p;
            if (aVar != null) {
                aVar.mo21853a(hVar, z);
            }
        }
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: a */
    public void mo22901a(View view) {
        this.f3329o = view;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        mo22192c();
        return true;
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: a */
    public void mo22900a(PopupWindow.OnDismissListener onDismissListener) {
        this.f3328n = onDismissListener;
    }

    @Override // android.support.p036v7.view.menu.ShowableListMenu
    /* renamed from: e */
    public ListView mo22186e() {
        return this.f3316a.mo22186e();
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: b */
    public void mo22898b(int i) {
        this.f3316a.m22191c(i);
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: c */
    public void mo22897c(int i) {
        this.f3316a.m22187d(i);
    }

    @Override // android.support.p036v7.view.menu.MenuPopup
    /* renamed from: c */
    public void mo22896c(boolean z) {
        this.f3335u = z;
    }
}
