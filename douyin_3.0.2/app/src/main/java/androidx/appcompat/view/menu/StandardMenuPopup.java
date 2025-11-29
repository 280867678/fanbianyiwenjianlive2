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
    private static final int f880e = C0060R.C0063layout.abc_popup_menu_item_layout;

    /* renamed from: a */
    final MenuPopupWindow f881a;

    /* renamed from: c */
    View f883c;

    /* renamed from: d */
    ViewTreeObserver f884d;

    /* renamed from: f */
    private final Context f885f;

    /* renamed from: g */
    private final MenuBuilder f886g;

    /* renamed from: h */
    private final MenuAdapter f887h;

    /* renamed from: i */
    private final boolean f888i;

    /* renamed from: j */
    private final int f889j;

    /* renamed from: k */
    private final int f890k;

    /* renamed from: l */
    private final int f891l;

    /* renamed from: n */
    private PopupWindow.OnDismissListener f893n;

    /* renamed from: o */
    private View f894o;

    /* renamed from: p */
    private MenuPresenter.AbstractC0159a f895p;

    /* renamed from: q */
    private boolean f896q;

    /* renamed from: r */
    private boolean f897r;

    /* renamed from: s */
    private int f898s;

    /* renamed from: u */
    private boolean f900u;

    /* renamed from: b */
    final ViewTreeObserver.OnGlobalLayoutListener f882b = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.q.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (StandardMenuPopup.this.mo38008e() && !StandardMenuPopup.this.f881a.m37998j()) {
                View view = StandardMenuPopup.this.f883c;
                if (view == null || !view.isShown()) {
                    StandardMenuPopup.this.mo38012d();
                } else {
                    StandardMenuPopup.this.f881a.mo38025a_();
                }
            }
        }
    };

    /* renamed from: m */
    private final View.OnAttachStateChangeListener f892m = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.q.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (StandardMenuPopup.this.f884d != null) {
                if (!StandardMenuPopup.this.f884d.isAlive()) {
                    StandardMenuPopup.this.f884d = view.getViewTreeObserver();
                }
                StandardMenuPopup.this.f884d.removeGlobalOnLayoutListener(StandardMenuPopup.this.f882b);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* renamed from: t */
    private int f899t = 0;

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14689a(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo38201a(MenuBuilder fVar) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo14679b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: f */
    public Parcelable mo14667f() {
        return null;
    }

    public StandardMenuPopup(Context context, MenuBuilder fVar, View view, int i, int i2, boolean z) {
        this.f885f = context;
        this.f886g = fVar;
        this.f888i = z;
        this.f887h = new MenuAdapter(fVar, LayoutInflater.from(context), this.f888i, f880e);
        this.f890k = i;
        this.f891l = i2;
        Resources resources = context.getResources();
        this.f889j = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0060R.dimen.abc_config_prefDialogWidth));
        this.f894o = view;
        this.f881a = new MenuPopupWindow(this.f885f, null, this.f890k, this.f891l);
        fVar.m38296a(this, context);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo38199b(boolean z) {
        this.f887h.m38314a(z);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo38204a(int i) {
        this.f899t = i;
    }

    /* renamed from: j */
    private boolean m38196j() {
        View view;
        if (mo38008e()) {
            return true;
        }
        if (this.f896q || (view = this.f894o) == null) {
            return false;
        }
        this.f883c = view;
        this.f881a.m38027a((PopupWindow.OnDismissListener) this);
        this.f881a.m38030a((AdapterView.OnItemClickListener) this);
        this.f881a.m38026a(true);
        View view2 = this.f883c;
        boolean z = this.f884d == null;
        this.f884d = view2.getViewTreeObserver();
        if (z) {
            this.f884d.addOnGlobalLayoutListener(this.f882b);
        }
        view2.addOnAttachStateChangeListener(this.f892m);
        this.f881a.m38020b(view2);
        this.f881a.m38003g(this.f899t);
        if (!this.f897r) {
            this.f898s = m38224a(this.f887h, null, this.f885f, this.f889j);
            this.f897r = true;
        }
        this.f881a.m37999i(this.f898s);
        this.f881a.m37993l(2);
        this.f881a.m38033a(m38221i());
        this.f881a.mo38025a_();
        ListView b_ = this.f881a.mo38018b_();
        b_.setOnKeyListener(this);
        if (this.f900u && this.f886g.m38263o() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f885f).inflate(C0060R.C0063layout.abc_popup_menu_header_item_layout, (ViewGroup) b_, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f886g.m38263o());
            }
            frameLayout.setEnabled(false);
            b_.addHeaderView(frameLayout, null, false);
        }
        this.f881a.mo38028a((ListAdapter) this.f887h);
        this.f881a.mo38025a_();
        return true;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: a_ */
    public void mo38025a_() {
        if (!m38196j()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: d */
    public void mo38012d() {
        if (mo38008e()) {
            this.f881a.mo38012d();
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: e */
    public boolean mo38008e() {
        return !this.f896q && this.f881a.mo38008e();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f896q = true;
        this.f886g.close();
        ViewTreeObserver viewTreeObserver = this.f884d;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f884d = this.f883c.getViewTreeObserver();
            }
            this.f884d.removeGlobalOnLayoutListener(this.f882b);
            this.f884d = null;
        }
        this.f883c.removeOnAttachStateChangeListener(this.f892m);
        PopupWindow.OnDismissListener onDismissListener = this.f893n;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14680a(boolean z) {
        this.f897r = false;
        MenuAdapter eVar = this.f887h;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14683a(MenuPresenter.AbstractC0159a aVar) {
        this.f895p = aVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo14682a(SubMenuBuilder rVar) {
        if (rVar.hasVisibleItems()) {
            MenuPopupHelper lVar = new MenuPopupHelper(this.f885f, rVar, this.f883c, this.f888i, this.f890k, this.f891l);
            lVar.mo38214a(this.f895p);
            lVar.m38213a(MenuPopup.m38223b(rVar));
            lVar.m38215a(this.f893n);
            this.f893n = null;
            this.f886g.m38287b(false);
            int f = this.f881a.m38005f();
            int c = this.f881a.m38017c();
            if ((Gravity.getAbsoluteGravity(this.f899t, ViewCompat.m35191p(this.f894o)) & 7) == 5) {
                f += this.f894o.getWidth();
            }
            if (lVar.m38211b(f, c)) {
                MenuPresenter.AbstractC0159a aVar = this.f895p;
                if (aVar == null) {
                    return true;
                }
                aVar.mo38109a(rVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14685a(MenuBuilder fVar, boolean z) {
        if (fVar == this.f886g) {
            mo38012d();
            MenuPresenter.AbstractC0159a aVar = this.f895p;
            if (aVar != null) {
                aVar.mo38108a(fVar, z);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo38203a(View view) {
        this.f894o = view;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        mo38012d();
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: a */
    public void mo38202a(PopupWindow.OnDismissListener onDismissListener) {
        this.f893n = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* renamed from: b_ */
    public ListView mo38018b_() {
        return this.f881a.mo38018b_();
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: b */
    public void mo38200b(int i) {
        this.f881a.m38023b(i);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo38198c(int i) {
        this.f881a.m38035a(i);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* renamed from: c */
    public void mo38197c(boolean z) {
        this.f900u = z;
    }
}
