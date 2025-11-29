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
import androidx.appcompat.R;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.ViewCompat;

/* compiled from: StandardMenuPopup.java */
/* loaded from: classes.dex */
final class q extends k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, m, View.OnKeyListener {
    private static final int J0 = R.layout.abc_popup_menu_item_layout;
    private View A0;
    View B0;
    private m.a C0;
    ViewTreeObserver D0;
    private boolean E0;
    private boolean F0;
    private int G0;
    private boolean I0;
    private final Context p0;
    private final f q0;
    private final e r0;
    private final boolean s0;
    private final int t0;
    private final int u0;
    private final int v0;
    final MenuPopupWindow w0;
    private PopupWindow.OnDismissListener z0;
    final ViewTreeObserver.OnGlobalLayoutListener x0 = new a();
    private final View.OnAttachStateChangeListener y0 = new b();
    private int H0 = 0;

    /* compiled from: StandardMenuPopup.java */
    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (q.this.e() && !q.this.w0.x()) {
                View view = q.this.B0;
                if (view == null || !view.isShown()) {
                    q.this.dismiss();
                } else {
                    q.this.w0.b();
                }
            }
        }
    }

    /* compiled from: StandardMenuPopup.java */
    /* loaded from: classes.dex */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.D0;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.D0 = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.D0.removeGlobalOnLayoutListener(qVar.x0);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, f fVar, View view, int i, int i2, boolean z) {
        this.p0 = context;
        this.q0 = fVar;
        this.s0 = z;
        this.r0 = new e(fVar, LayoutInflater.from(context), this.s0, J0);
        this.u0 = i;
        this.v0 = i2;
        Resources resources = context.getResources();
        this.t0 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.A0 = view;
        this.w0 = new MenuPopupWindow(this.p0, null, this.u0, this.v0);
        fVar.a(this, context);
    }

    private boolean i() {
        View view;
        if (e()) {
            return true;
        }
        if (this.E0 || (view = this.A0) == null) {
            return false;
        }
        this.B0 = view;
        this.w0.a((PopupWindow.OnDismissListener) this);
        this.w0.a((AdapterView.OnItemClickListener) this);
        this.w0.c(true);
        View view2 = this.B0;
        boolean z = this.D0 == null;
        this.D0 = view2.getViewTreeObserver();
        if (z) {
            this.D0.addOnGlobalLayoutListener(this.x0);
        }
        view2.addOnAttachStateChangeListener(this.y0);
        this.w0.b(view2);
        this.w0.g(this.H0);
        if (!this.F0) {
            this.G0 = k.a(this.r0, null, this.p0, this.t0);
            this.F0 = true;
        }
        this.w0.f(this.G0);
        this.w0.i(2);
        this.w0.a(h());
        this.w0.b();
        ListView f = this.w0.f();
        f.setOnKeyListener(this);
        if (this.I0 && this.q0.i() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.p0).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) f, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.q0.i());
            }
            frameLayout.setEnabled(false);
            f.addHeaderView(frameLayout, null, false);
        }
        this.w0.a((ListAdapter) this.r0);
        this.w0.b();
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(int i) {
        this.H0 = i;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(f fVar) {
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(boolean z) {
        this.r0.a(z);
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable c() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.k
    public void c(int i) {
        this.w0.b(i);
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        if (e()) {
            this.w0.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean e() {
        return !this.E0 && this.w0.e();
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView f() {
        return this.w0.f();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.E0 = true;
        this.q0.close();
        ViewTreeObserver viewTreeObserver = this.D0;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.D0 = this.B0.getViewTreeObserver();
            }
            this.D0.removeGlobalOnLayoutListener(this.x0);
            this.D0 = null;
        }
        this.B0.removeOnAttachStateChangeListener(this.y0);
        PopupWindow.OnDismissListener onDismissListener = this.z0;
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

    @Override // androidx.appcompat.view.menu.m
    public void a(boolean z) {
        this.F0 = false;
        e eVar = this.r0;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void b() {
        if (!i()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void c(boolean z) {
        this.I0 = z;
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(int i) {
        this.w0.a(i);
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(m.a aVar) {
        this.C0 = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(r rVar) {
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.p0, rVar, this.B0, this.s0, this.u0, this.v0);
            lVar.a(this.C0);
            lVar.a(k.b(rVar));
            lVar.a(this.z0);
            this.z0 = null;
            this.q0.a(false);
            int a2 = this.w0.a();
            int g = this.w0.g();
            if ((Gravity.getAbsoluteGravity(this.H0, ViewCompat.y(this.A0)) & 7) == 5) {
                a2 += this.A0.getWidth();
            }
            if (lVar.b(a2, g)) {
                m.a aVar = this.C0;
                if (aVar == null) {
                    return true;
                }
                aVar.a(rVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(f fVar, boolean z) {
        if (fVar == this.q0) {
            dismiss();
            m.a aVar = this.C0;
            if (aVar != null) {
                aVar.a(fVar, z);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(View view) {
        this.A0 = view;
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(PopupWindow.OnDismissListener onDismissListener) {
        this.z0 = onDismissListener;
    }
}
