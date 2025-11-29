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
import p006b.p007a.C0874d;
import p006b.p007a.C0877g;
import p006b.p028g.p038l.C1158w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.q */
/* loaded from: classes.dex */
public final class View$OnKeyListenerC0147q extends AbstractC0138k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, AbstractC0141m, View.OnKeyListener {

    /* renamed from: b */
    private static final int f626b = C0877g.f4371o;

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
            if (!View$OnKeyListenerC0147q.this.mo26535a() || View$OnKeyListenerC0147q.this.f634j.m26551A()) {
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
        this.f631g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0874d.f4254d));
        this.f638n = view;
        this.f634j = new MenuPopupWindow(context, null, i, i2);
        c0126g.m27205c(this, context);
    }

    /* renamed from: B */
    private boolean m27130B() {
        View view;
        if (mo26535a()) {
            return true;
        }
        if (this.f642r || (view = this.f638n) == null) {
            return false;
        }
        this.f639o = view;
        this.f634j.m26542J(this);
        this.f634j.m26541K(this);
        this.f634j.m26543I(true);
        View view2 = this.f639o;
        boolean z = this.f641q == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f641q = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f635k);
        }
        view2.addOnAttachStateChangeListener(this.f636l);
        this.f634j.m26549C(view2);
        this.f634j.m26546F(this.f645u);
        if (!this.f643s) {
            this.f644t = AbstractC0138k.m27146q(this.f629e, null, this.f627c, this.f631g);
            this.f643s = true;
        }
        this.f634j.m26547E(this.f644t);
        this.f634j.m26544H(2);
        this.f634j.m26545G(m27147p());
        this.f634j.show();
        ListView mo26529k = this.f634j.mo26529k();
        mo26529k.setOnKeyListener(this);
        if (this.f646v && this.f628d.m27180z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f627c).inflate(C0877g.f4370n, (ViewGroup) mo26529k, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f628d.m27180z());
            }
            frameLayout.setEnabled(false);
            mo26529k.addHeaderView(frameLayout, null, false);
        }
        this.f634j.mo26527o(this.f629e);
        this.f634j.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    /* renamed from: a */
    public boolean mo26535a() {
        return !this.f642r && this.f634j.mo26535a();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: b */
    public void mo10294b(C0126g c0126g, boolean z) {
        if (c0126g != this.f628d) {
            return;
        }
        dismiss();
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f640p;
        if (abstractC0142a == null) {
            return;
        }
        abstractC0142a.mo26798b(c0126g, z);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: c */
    public void mo10293c(boolean z) {
        this.f643s = false;
        C0125f c0125f = this.f629e;
        if (c0125f != null) {
            c0125f.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    public void dismiss() {
        if (mo26535a()) {
            this.f634j.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: e */
    public boolean mo10291e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: h */
    public void mo27129h(AbstractC0141m.AbstractC0142a abstractC0142a) {
        this.f640p = abstractC0142a;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: j */
    public void mo10287j(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    /* renamed from: k */
    public ListView mo26529k() {
        return this.f634j.mo26529k();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: l */
    public boolean mo10285l(SubMenuC0150r subMenuC0150r) {
        if (subMenuC0150r.hasVisibleItems()) {
            C0139l c0139l = new C0139l(this.f627c, subMenuC0150r, this.f639o, this.f630f, this.f632h, this.f633i);
            c0139l.m27135j(this.f640p);
            c0139l.m27138g(AbstractC0138k.m27144z(subMenuC0150r));
            c0139l.m27136i(this.f637m);
            this.f637m = null;
            this.f628d.m27201e(false);
            int m26533c = this.f634j.m26533c();
            int m26528n = this.f634j.m26528n();
            if ((Gravity.getAbsoluteGravity(this.f645u, C1158w.m22644B(this.f638n)) & 7) == 5) {
                m26533c += this.f638n.getWidth();
            }
            if (c0139l.m27131n(m26533c, m26528n)) {
                AbstractC0141m.AbstractC0142a abstractC0142a = this.f640p;
                if (abstractC0142a == null) {
                    return true;
                }
                abstractC0142a.mo26797c(subMenuC0150r);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: m */
    public Parcelable mo10284m() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: n */
    public void mo27128n(C0126g c0126g) {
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
    public void mo27127r(View view) {
        this.f638n = view;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    public void show() {
        if (m27130B()) {
            return;
        }
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: t */
    public void mo27126t(boolean z) {
        this.f629e.m27229d(z);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: u */
    public void mo27125u(int i) {
        this.f645u = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: v */
    public void mo27124v(int i) {
        this.f634j.m26532e(i);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: w */
    public void mo27123w(PopupWindow.OnDismissListener onDismissListener) {
        this.f637m = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: x */
    public void mo27122x(boolean z) {
        this.f646v = z;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: y */
    public void mo27121y(int i) {
        this.f634j.m26530j(i);
    }
}
