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
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.AbstractC0131m;
import androidx.appcompat.widget.MenuPopupWindow;
import p006b.p007a.C0848d;
import p006b.p007a.C0851g;
import p006b.p028g.p038l.C1132w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.q */
/* loaded from: classes.dex */
public final class View$OnKeyListenerC0137q extends AbstractC0128k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, AbstractC0131m, View.OnKeyListener {

    /* renamed from: b */
    private static final int f626b = C0851g.f4380o;

    /* renamed from: c */
    private final Context f627c;

    /* renamed from: d */
    private final C0116g f628d;

    /* renamed from: e */
    private final C0115f f629e;

    /* renamed from: f */
    private final boolean f630f;

    /* renamed from: g */
    private final int f631g;

    /* renamed from: h */
    private final int f632h;

    /* renamed from: i */
    private final int f633i;

    /* renamed from: j */
    final MenuPopupWindow f634j;

    /* renamed from: m */
    private PopupWindow.OnDismissListener f637m;

    /* renamed from: n */
    private View f638n;

    /* renamed from: o */
    View f639o;

    /* renamed from: p */
    private AbstractC0131m.AbstractC0132a f640p;

    /* renamed from: q */
    ViewTreeObserver f641q;

    /* renamed from: r */
    private boolean f642r;

    /* renamed from: s */
    private boolean f643s;

    /* renamed from: t */
    private int f644t;

    /* renamed from: v */
    private boolean f646v;

    /* renamed from: k */
    final ViewTreeObserver.OnGlobalLayoutListener f635k = new ViewTreeObserver$OnGlobalLayoutListenerC0138a();

    /* renamed from: l */
    private final View.OnAttachStateChangeListener f636l = new View$OnAttachStateChangeListenerC0139b();

    /* renamed from: u */
    private int f645u = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.view.menu.q$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC0138a implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC0138a() {
            View$OnKeyListenerC0137q.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!View$OnKeyListenerC0137q.this.mo558a() || View$OnKeyListenerC0137q.this.f634j.mo1851A()) {
                return;
            }
            View view = View$OnKeyListenerC0137q.this.f639o;
            if (view == null || !view.isShown()) {
                View$OnKeyListenerC0137q.this.dismiss();
            } else {
                View$OnKeyListenerC0137q.this.f634j.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.view.menu.q$b */
    /* loaded from: classes.dex */
    public class View$OnAttachStateChangeListenerC0139b implements View.OnAttachStateChangeListener {
        View$OnAttachStateChangeListenerC0139b() {
            View$OnKeyListenerC0137q.this = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = View$OnKeyListenerC0137q.this.f641q;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    View$OnKeyListenerC0137q.this.f641q = view.getViewTreeObserver();
                }
                View$OnKeyListenerC0137q view$OnKeyListenerC0137q = View$OnKeyListenerC0137q.this;
                view$OnKeyListenerC0137q.f641q.removeGlobalOnLayoutListener(view$OnKeyListenerC0137q.f635k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public View$OnKeyListenerC0137q(Context context, C0116g c0116g, View view, int i, int i2, boolean z) {
        this.f627c = context;
        this.f628d = c0116g;
        this.f630f = z;
        this.f629e = new C0115f(c0116g, LayoutInflater.from(context), z, f626b);
        this.f632h = i;
        this.f633i = i2;
        Resources resources = context.getResources();
        this.f631g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0848d.f4263d));
        this.f638n = view;
        this.f634j = new MenuPopupWindow(context, null, i, i2);
        c0116g.mo640c(this, context);
    }

    /* renamed from: B */
    private boolean m733B() {
        View view;
        if (mo558a()) {
            return true;
        }
        if (this.f642r || (view = this.f638n) == null) {
            return false;
        }
        this.f639o = view;
        this.f634j.mo1859J(this);
        this.f634j.mo1860K(this);
        this.f634j.mo1858I(true);
        View view2 = this.f639o;
        boolean z = this.f641q == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f641q = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f635k);
        }
        view2.addOnAttachStateChangeListener(this.f636l);
        this.f634j.mo1852C(view2);
        this.f634j.mo1855F(this.f645u);
        if (!this.f643s) {
            this.f644t = AbstractC0128k.m684q(this.f629e, null, this.f627c, this.f631g);
            this.f643s = true;
        }
        this.f634j.mo1854E(this.f644t);
        this.f634j.mo1857H(2);
        this.f634j.mo1856G(mo815p());
        this.f634j.show();
        ListView mo562k = this.f634j.mo562k();
        mo562k.setOnKeyListener(this);
        if (this.f646v && this.f628d.mo679z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f627c).inflate(C0851g.f4379n, (ViewGroup) mo562k, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f628d.mo679z());
            }
            frameLayout.setEnabled(false);
            mo562k.addHeaderView(frameLayout, null, false);
        }
        this.f634j.mo1195o(this.f629e);
        this.f634j.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    /* renamed from: a */
    public boolean mo558a() {
        return !this.f642r && this.f634j.mo558a();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: b */
    public void mo536b(C0116g c0116g, boolean z) {
        if (c0116g != this.f628d) {
            return;
        }
        dismiss();
        AbstractC0131m.AbstractC0132a abstractC0132a = this.f640p;
        if (abstractC0132a == null) {
            return;
        }
        abstractC0132a.mo339b(c0116g, z);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: c */
    public void mo537c(boolean z) {
        this.f643s = false;
        C0115f c0115f = this.f629e;
        if (c0115f != null) {
            c0115f.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    public void dismiss() {
        if (mo558a()) {
            this.f634j.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: e */
    public boolean mo560e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: h */
    public void mo541h(AbstractC0131m.AbstractC0132a abstractC0132a) {
        this.f640p = abstractC0132a;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: j */
    public void mo561j(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    /* renamed from: k */
    public ListView mo562k() {
        return this.f634j.mo562k();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: l */
    public boolean mo544l(SubMenuC0140r subMenuC0140r) {
        if (subMenuC0140r.hasVisibleItems()) {
            C0129l c0129l = new C0129l(this.f627c, subMenuC0140r, this.f639o, this.f630f, this.f632h, this.f633i);
            c0129l.mo825j(this.f640p);
            c0129l.mo822g(AbstractC0128k.m685z(subMenuC0140r));
            c0129l.mo824i(this.f637m);
            this.f637m = null;
            this.f628d.mo647e(false);
            int mo1866c = this.f634j.mo1866c();
            int mo1870n = this.f634j.mo1870n();
            if ((Gravity.getAbsoluteGravity(this.f645u, C1132w.m6249B(this.f638n)) & 7) == 5) {
                mo1866c += this.f638n.getWidth();
            }
            if (c0129l.mo828n(mo1866c, mo1870n)) {
                AbstractC0131m.AbstractC0132a abstractC0132a = this.f640p;
                if (abstractC0132a == null) {
                    return true;
                }
                abstractC0132a.mo340c(subMenuC0140r);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: m */
    public Parcelable mo563m() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: n */
    public void mo564n(C0116g c0116g) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f642r = true;
        this.f628d.close();
        ViewTreeObserver viewTreeObserver = this.f641q;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f641q = this.f639o.getViewTreeObserver();
            }
            this.f641q.removeGlobalOnLayoutListener(this.f635k);
            this.f641q = null;
        }
        this.f639o.removeOnAttachStateChangeListener(this.f636l);
        PopupWindow.OnDismissListener onDismissListener = this.f637m;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: r */
    public void mo568r(View view) {
        this.f638n = view;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    public void show() {
        if (m733B()) {
            return;
        }
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: t */
    public void mo570t(boolean z) {
        this.f629e.mo598d(z);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: u */
    public void mo571u(int i) {
        this.f645u = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: v */
    public void mo572v(int i) {
        this.f634j.mo1867e(i);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: w */
    public void mo573w(PopupWindow.OnDismissListener onDismissListener) {
        this.f637m = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: x */
    public void mo574x(boolean z) {
        this.f646v = z;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: y */
    public void mo575y(int i) {
        this.f634j.mo1869j(i);
    }
}
