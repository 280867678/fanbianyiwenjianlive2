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
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.widget.MenuPopupWindow;
import p006b.p007a.C0866d;
import p006b.p007a.C0869g;
import p006b.p028g.p038l.C1150w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.q */
/* loaded from: classes.dex */
public final class View$OnKeyListenerC0147q extends AbstractC0138k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, AbstractC0141m, View.OnKeyListener {

    /* renamed from: b */
    private static final int f626b = C0869g.f4386o;

    /* renamed from: c */
    private final Context f627c;

    /* renamed from: d */
    private final C0126g f628d;

    /* renamed from: e */
    private final C0125f f629e;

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
    private AbstractC0141m.AbstractC0142a f640p;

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
    final ViewTreeObserver.OnGlobalLayoutListener f635k = new ViewTreeObserver$OnGlobalLayoutListenerC0148a();

    /* renamed from: l */
    private final View.OnAttachStateChangeListener f636l = new View$OnAttachStateChangeListenerC0149b();

    /* renamed from: u */
    private int f645u = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.view.menu.q$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC0148a implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC0148a() {
            View$OnKeyListenerC0147q.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!View$OnKeyListenerC0147q.this.mo25500a() || View$OnKeyListenerC0147q.this.f634j.m25516A()) {
                return;
            }
            View view = View$OnKeyListenerC0147q.this.f639o;
            if (view == null || !view.isShown()) {
                View$OnKeyListenerC0147q.this.dismiss();
            } else {
                View$OnKeyListenerC0147q.this.f634j.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.view.menu.q$b */
    /* loaded from: classes.dex */
    public class View$OnAttachStateChangeListenerC0149b implements View.OnAttachStateChangeListener {
        View$OnAttachStateChangeListenerC0149b() {
            View$OnKeyListenerC0147q.this = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = View$OnKeyListenerC0147q.this.f641q;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    View$OnKeyListenerC0147q.this.f641q = view.getViewTreeObserver();
                }
                View$OnKeyListenerC0147q view$OnKeyListenerC0147q = View$OnKeyListenerC0147q.this;
                view$OnKeyListenerC0147q.f641q.removeGlobalOnLayoutListener(view$OnKeyListenerC0147q.f635k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public View$OnKeyListenerC0147q(Context context, C0126g c0126g, View view, int i, int i2, boolean z) {
        this.f627c = context;
        this.f628d = c0126g;
        this.f630f = z;
        this.f629e = new C0125f(c0126g, LayoutInflater.from(context), z, f626b);
        this.f632h = i;
        this.f633i = i2;
        Resources resources = context.getResources();
        this.f631g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0866d.f4269d));
        this.f638n = view;
        this.f634j = new MenuPopupWindow(context, null, i, i2);
        c0126g.m26170c(this, context);
    }

    /* renamed from: B */
    private boolean m26095B() {
        View view;
        if (mo25500a()) {
            return true;
        }
        if (this.f642r || (view = this.f638n) == null) {
            return false;
        }
        this.f639o = view;
        this.f634j.m25507J(this);
        this.f634j.m25506K(this);
        this.f634j.m25508I(true);
        View view2 = this.f639o;
        boolean z = this.f641q == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f641q = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f635k);
        }
        view2.addOnAttachStateChangeListener(this.f636l);
        this.f634j.m25514C(view2);
        this.f634j.m25511F(this.f645u);
        if (!this.f643s) {
            this.f644t = AbstractC0138k.m26111q(this.f629e, null, this.f627c, this.f631g);
            this.f643s = true;
        }
        this.f634j.m25512E(this.f644t);
        this.f634j.m25509H(2);
        this.f634j.m25510G(m26112p());
        this.f634j.show();
        ListView mo25494k = this.f634j.mo25494k();
        mo25494k.setOnKeyListener(this);
        if (this.f646v && this.f628d.m26145z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f627c).inflate(C0869g.f4385n, (ViewGroup) mo25494k, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f628d.m26145z());
            }
            frameLayout.setEnabled(false);
            mo25494k.addHeaderView(frameLayout, null, false);
        }
        this.f634j.mo25492o(this.f629e);
        this.f634j.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    /* renamed from: a */
    public boolean mo25500a() {
        return !this.f642r && this.f634j.mo25500a();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: b */
    public void mo9384b(C0126g c0126g, boolean z) {
        if (c0126g != this.f628d) {
            return;
        }
        dismiss();
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f640p;
        if (abstractC0142a == null) {
            return;
        }
        abstractC0142a.mo25763b(c0126g, z);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: c */
    public void mo9383c(boolean z) {
        this.f643s = false;
        C0125f c0125f = this.f629e;
        if (c0125f != null) {
            c0125f.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    public void dismiss() {
        if (mo25500a()) {
            this.f634j.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: e */
    public boolean mo9381e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: h */
    public void mo26094h(AbstractC0141m.AbstractC0142a abstractC0142a) {
        this.f640p = abstractC0142a;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: j */
    public void mo9377j(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    /* renamed from: k */
    public ListView mo25494k() {
        return this.f634j.mo25494k();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: l */
    public boolean mo9375l(SubMenuC0150r subMenuC0150r) {
        if (subMenuC0150r.hasVisibleItems()) {
            C0139l c0139l = new C0139l(this.f627c, subMenuC0150r, this.f639o, this.f630f, this.f632h, this.f633i);
            c0139l.m26100j(this.f640p);
            c0139l.m26103g(AbstractC0138k.m26109z(subMenuC0150r));
            c0139l.m26101i(this.f637m);
            this.f637m = null;
            this.f628d.m26166e(false);
            int m25498c = this.f634j.m25498c();
            int m25493n = this.f634j.m25493n();
            if ((Gravity.getAbsoluteGravity(this.f645u, C1150w.m21599B(this.f638n)) & 7) == 5) {
                m25498c += this.f638n.getWidth();
            }
            if (c0139l.m26096n(m25498c, m25493n)) {
                AbstractC0141m.AbstractC0142a abstractC0142a = this.f640p;
                if (abstractC0142a == null) {
                    return true;
                }
                abstractC0142a.mo25762c(subMenuC0150r);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: m */
    public Parcelable mo9374m() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: n */
    public void mo26093n(C0126g c0126g) {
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

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: r */
    public void mo26092r(View view) {
        this.f638n = view;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    public void show() {
        if (m26095B()) {
            return;
        }
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: t */
    public void mo26091t(boolean z) {
        this.f629e.m26194d(z);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: u */
    public void mo26090u(int i) {
        this.f645u = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: v */
    public void mo26089v(int i) {
        this.f634j.m25497e(i);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: w */
    public void mo26088w(PopupWindow.OnDismissListener onDismissListener) {
        this.f637m = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: x */
    public void mo26087x(boolean z) {
        this.f646v = z;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: y */
    public void mo26086y(int i) {
        this.f634j.m25495j(i);
    }
}
