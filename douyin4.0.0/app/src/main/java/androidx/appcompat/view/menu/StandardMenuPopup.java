package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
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
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.ViewCompat;

/* renamed from: androidx.appcompat.view.menu.q */
/* loaded from: classes.dex */
final class StandardMenuPopup extends MenuPopup implements View.OnKeyListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener, MenuPresenter {

    /* renamed from: e */
    private static final int f873e = C0060R.C0063layout.abc_popup_menu_item_layout;

    /* renamed from: a */
    final MenuPopupWindow f874a;

    /* renamed from: c */
    View f876c;

    /* renamed from: d */
    ViewTreeObserver f877d;

    /* renamed from: f */
    private final Context f878f;

    /* renamed from: g */
    private final MenuBuilder f879g;

    /* renamed from: h */
    private final MenuAdapter f880h;

    /* renamed from: i */
    private final boolean f881i;

    /* renamed from: j */
    private final int f882j;

    /* renamed from: k */
    private final int f883k;

    /* renamed from: l */
    private final int f884l;

    /* renamed from: n */
    private PopupWindow.OnDismissListener f886n;

    /* renamed from: o */
    private View f887o;

    /* renamed from: p */
    private MenuPresenter.AbstractC0163a f888p;

    /* renamed from: q */
    private boolean f889q;

    /* renamed from: r */
    private boolean f890r;

    /* renamed from: s */
    private int f891s;

    /* renamed from: u */
    private boolean f893u;

    /* renamed from: b */
    final ViewTreeObserver.OnGlobalLayoutListener f875b = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.q.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (StandardMenuPopup.this.mo42931e() && !StandardMenuPopup.this.f874a.m42921j()) {
                View view = StandardMenuPopup.this.f876c;
                if (view == null || !view.isShown()) {
                    StandardMenuPopup.this.mo42935d();
                } else {
                    StandardMenuPopup.this.f874a.mo42948a_();
                }
            }
        }
    };

    /* renamed from: m */
    private final View.OnAttachStateChangeListener f885m = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.q.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (StandardMenuPopup.this.f877d != null) {
                if (!StandardMenuPopup.this.f877d.isAlive()) {
                    StandardMenuPopup.this.f877d = view.getViewTreeObserver();
                }
                StandardMenuPopup.this.f877d.removeGlobalOnLayoutListener(StandardMenuPopup.this.f875b);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* renamed from: t */
    private int f892t = 0;

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17274a(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo43125a(MenuBuilder fVar) {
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

    public StandardMenuPopup(Context context, MenuBuilder fVar, View view, int i, int i2, boolean z) {
        this.f878f = context;
        this.f879g = fVar;
        this.f881i = z;
        this.f880h = new MenuAdapter(fVar, LayoutInflater.from(context), this.f881i, f873e);
        this.f883k = i;
        this.f884l = i2;
        Resources resources = context.getResources();
        this.f882j = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0060R.dimen.abc_config_prefDialogWidth));
        this.f887o = view;
        this.f874a = new MenuPopupWindow(this.f878f, null, this.f883k, this.f884l);
        fVar.m43220a(this, context);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo43123b(boolean z) {
        this.f880h.m43238a(z);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo43128a(int i) {
        this.f892t = i;
    }

    /* renamed from: j */
    private boolean m43120j() {
        View view;
        if (mo42931e()) {
            return true;
        }
        if (this.f889q || (view = this.f887o) == null) {
            return false;
        }
        this.f876c = view;
        this.f874a.m42950a((PopupWindow.OnDismissListener) this);
        this.f874a.m42953a((AdapterView.OnItemClickListener) this);
        this.f874a.m42949a(true);
        View view2 = this.f876c;
        boolean z = this.f877d == null;
        this.f877d = view2.getViewTreeObserver();
        if (z) {
            this.f877d.addOnGlobalLayoutListener(this.f875b);
        }
        view2.addOnAttachStateChangeListener(this.f885m);
        this.f874a.m42943b(view2);
        this.f874a.m42926g(this.f892t);
        if (!this.f890r) {
            this.f891s = m43148a(this.f880h, null, this.f878f, this.f882j);
            this.f890r = true;
        }
        this.f874a.m42922i(this.f891s);
        this.f874a.m42916l(2);
        this.f874a.m42956a(m43145i());
        this.f874a.mo42948a_();
        ListView b_ = this.f874a.mo42941b_();
        b_.setOnKeyListener(this);
        if (this.f893u && this.f879g.m43187o() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f878f).inflate(C0060R.C0063layout.abc_popup_menu_header_item_layout, (ViewGroup) b_, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f879g.m43187o());
            }
            frameLayout.setEnabled(false);
            b_.addHeaderView(frameLayout, null, false);
        }
        this.f874a.mo42951a((ListAdapter) this.f880h);
        this.f874a.mo42948a_();
        return true;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: a_ */
    public void mo42948a_() {
        if (!m43120j()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: d */
    public void mo42935d() {
        if (mo42931e()) {
            this.f874a.mo42935d();
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: e */
    public boolean mo42931e() {
        return !this.f889q && this.f874a.mo42931e();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f889q = true;
        this.f879g.close();
        ViewTreeObserver viewTreeObserver = this.f877d;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f877d = this.f876c.getViewTreeObserver();
            }
            this.f877d.removeGlobalOnLayoutListener(this.f875b);
            this.f877d = null;
        }
        this.f876c.removeOnAttachStateChangeListener(this.f885m);
        PopupWindow.OnDismissListener onDismissListener = this.f886n;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17265a(boolean z) {
        this.f890r = false;
        MenuAdapter eVar = this.f880h;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17268a(MenuPresenter.AbstractC0163a aVar) {
        this.f888p = aVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo17267a(SubMenuBuilder rVar) {
        if (rVar.hasVisibleItems()) {
            MenuPopupHelper lVar = new MenuPopupHelper(this.f878f, rVar, this.f876c, this.f881i, this.f883k, this.f884l);
            lVar.mo43138a(this.f888p);
            lVar.m43137a(MenuPopup.m43147b(rVar));
            lVar.m43139a(this.f886n);
            this.f886n = null;
            this.f879g.m43211b(false);
            int f = this.f874a.m42928f();
            int c = this.f874a.m42940c();
            if ((Gravity.getAbsoluteGravity(this.f892t, ViewCompat.m38953p(this.f887o)) & 7) == 5) {
                f += this.f887o.getWidth();
            }
            if (lVar.m43135b(f, c)) {
                MenuPresenter.AbstractC0163a aVar = this.f888p;
                if (aVar == null) {
                    return true;
                }
                aVar.mo43032a(rVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17270a(MenuBuilder fVar, boolean z) {
        if (fVar == this.f879g) {
            mo42935d();
            MenuPresenter.AbstractC0163a aVar = this.f888p;
            if (aVar != null) {
                aVar.mo43031a(fVar, z);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo43127a(View view) {
        this.f887o = view;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        mo42935d();
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo43126a(PopupWindow.OnDismissListener onDismissListener) {
        this.f886n = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: b_ */
    public ListView mo42941b_() {
        return this.f874a.mo42941b_();
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo43124b(int i) {
        this.f874a.m42946b(i);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo43122c(int i) {
        this.f874a.m42958a(i);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo43121c(boolean z) {
        this.f893u = z;
    }
}
