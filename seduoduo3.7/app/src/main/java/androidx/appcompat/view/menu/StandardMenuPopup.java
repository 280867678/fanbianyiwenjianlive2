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
import androidx.appcompat.C0072R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public final class StandardMenuPopup extends MenuPopup implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, MenuPresenter, View.OnKeyListener {

    /* renamed from: b */
    public static final int f763b = C0072R.C0078layout.abc_popup_menu_item_layout;

    /* renamed from: c */
    public final Context f764c;

    /* renamed from: d */
    public final MenuBuilder f765d;

    /* renamed from: e */
    public final MenuAdapter f766e;

    /* renamed from: f */
    public final boolean f767f;

    /* renamed from: g */
    public final int f768g;

    /* renamed from: h */
    public final int f769h;

    /* renamed from: i */
    public final int f770i;

    /* renamed from: j */
    public final MenuPopupWindow f771j;

    /* renamed from: m */
    public PopupWindow.OnDismissListener f774m;

    /* renamed from: n */
    public View f775n;

    /* renamed from: o */
    public View f776o;

    /* renamed from: p */
    public MenuPresenter.Callback f777p;

    /* renamed from: q */
    public ViewTreeObserver f778q;

    /* renamed from: r */
    public boolean f779r;

    /* renamed from: s */
    public boolean f780s;

    /* renamed from: t */
    public int f781t;

    /* renamed from: v */
    public boolean f783v;

    /* renamed from: k */
    public final ViewTreeObserver.OnGlobalLayoutListener f772k = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.StandardMenuPopup.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (StandardMenuPopup.this.isShowing() && !StandardMenuPopup.this.f771j.m41843o()) {
                View view = StandardMenuPopup.this.f776o;
                if (view == null || !view.isShown()) {
                    StandardMenuPopup.this.dismiss();
                } else {
                    StandardMenuPopup.this.f771j.show();
                }
            }
        }
    };

    /* renamed from: l */
    public final View.OnAttachStateChangeListener f773l = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.StandardMenuPopup.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = StandardMenuPopup.this.f778q;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    StandardMenuPopup.this.f778q = view.getViewTreeObserver();
                }
                StandardMenuPopup standardMenuPopup = StandardMenuPopup.this;
                standardMenuPopup.f778q.removeGlobalOnLayoutListener(standardMenuPopup.f772k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* renamed from: u */
    public int f782u = 0;

    public StandardMenuPopup(Context context, MenuBuilder menuBuilder, View view, int i, int i2, boolean z) {
        this.f764c = context;
        this.f765d = menuBuilder;
        this.f767f = z;
        this.f766e = new MenuAdapter(menuBuilder, LayoutInflater.from(context), this.f767f, f763b);
        this.f769h = i;
        this.f770i = i2;
        Resources resources = context.getResources();
        this.f768g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0072R.dimen.abc_config_prefDialogWidth));
        this.f775n = view;
        this.f771j = new MenuPopupWindow(this.f764c, null, this.f769h, this.f770i);
        menuBuilder.m42295a(this, context);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public Parcelable mo20439a() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo42214a(int i) {
        this.f782u = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20436a(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo42211a(MenuBuilder menuBuilder) {
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo42208b(boolean z) {
        this.f766e.m42311a(z);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo20430b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo42207c(int i) {
        this.f771j.m41865b(i);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        if (isShowing()) {
            this.f771j.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: e */
    public ListView mo41859e() {
        return this.f771j.mo41859e();
    }

    /* renamed from: f */
    public final boolean m42205f() {
        View view;
        if (isShowing()) {
            return true;
        }
        if (this.f779r || (view = this.f775n) == null) {
            return false;
        }
        this.f776o = view;
        this.f771j.m41867a((PopupWindow.OnDismissListener) this);
        this.f771j.m41869a((AdapterView.OnItemClickListener) this);
        this.f771j.m41866a(true);
        View view2 = this.f776o;
        boolean z = this.f778q == null;
        this.f778q = view2.getViewTreeObserver();
        if (z) {
            this.f778q.addOnGlobalLayoutListener(this.f772k);
        }
        view2.addOnAttachStateChangeListener(this.f773l);
        this.f771j.m41871a(view2);
        this.f771j.m41856f(this.f782u);
        if (!this.f780s) {
            this.f781t = MenuPopup.m42231a(this.f766e, null, this.f764c, this.f768g);
            this.f780s = true;
        }
        this.f771j.m41858e(this.f781t);
        this.f771j.m41854g(2);
        this.f771j.m41873a(m42228d());
        this.f771j.show();
        ListView e = this.f771j.mo41859e();
        e.setOnKeyListener(this);
        if (this.f783v && this.f765d.m42268h() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f764c).inflate(C0072R.C0078layout.abc_popup_menu_header_item_layout, (ViewGroup) e, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f765d.m42268h());
            }
            frameLayout.setEnabled(false);
            e.addHeaderView(frameLayout, null, false);
        }
        this.f771j.mo41868a((ListAdapter) this.f766e);
        this.f771j.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public boolean isShowing() {
        return !this.f779r && this.f771j.isShowing();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f779r = true;
        this.f765d.close();
        ViewTreeObserver viewTreeObserver = this.f778q;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f778q = this.f776o.getViewTreeObserver();
            }
            this.f778q.removeGlobalOnLayoutListener(this.f772k);
            this.f778q = null;
        }
        this.f776o.removeOnAttachStateChangeListener(this.f773l);
        PopupWindow.OnDismissListener onDismissListener = this.f774m;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void show() {
        if (!m42205f()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20431a(boolean z) {
        this.f780s = false;
        MenuAdapter menuAdapter = this.f766e;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo42209b(int i) {
        this.f771j.m41874a(i);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo42206c(boolean z) {
        this.f783v = z;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo42210a(MenuPresenter.Callback callback) {
        this.f777p = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo20433a(SubMenuBuilder subMenuBuilder) {
        if (subMenuBuilder.hasVisibleItems()) {
            MenuPopupHelper menuPopupHelper = new MenuPopupHelper(this.f764c, subMenuBuilder, this.f776o, this.f767f, this.f769h, this.f770i);
            menuPopupHelper.m42221a(this.f777p);
            menuPopupHelper.m42220a(MenuPopup.m42230b(subMenuBuilder));
            menuPopupHelper.m42222a(this.f774m);
            this.f774m = null;
            this.f765d.m42290a(false);
            int a = this.f771j.m41875a();
            int d = this.f771j.m41861d();
            if ((Gravity.getAbsoluteGravity(this.f782u, ViewCompat.m39591r(this.f775n)) & 7) == 5) {
                a += this.f775n.getWidth();
            }
            if (menuPopupHelper.m42225a(a, d)) {
                MenuPresenter.Callback callback = this.f777p;
                if (callback == null) {
                    return true;
                }
                callback.mo42120a(subMenuBuilder);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20434a(MenuBuilder menuBuilder, boolean z) {
        if (menuBuilder == this.f765d) {
            dismiss();
            MenuPresenter.Callback callback = this.f777p;
            if (callback != null) {
                callback.mo42119a(menuBuilder, z);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo42213a(View view) {
        this.f775n = view;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo42212a(PopupWindow.OnDismissListener onDismissListener) {
        this.f774m = onDismissListener;
    }
}
