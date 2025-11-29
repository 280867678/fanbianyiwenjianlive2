package tencent.p457o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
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
import androidx.appcompat.widget.MenuPopupWindow;
import com.qq.ssw6.R;
import java.util.Objects;

import tencent.p488p.DropDownListView;

/* renamed from: tencent.o.q */
/* loaded from: classes.dex */
public final class StandardMenuPopup extends MenuPopup implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, MenuPresenter, View.OnKeyListener {

    /* renamed from: b */
    public final Context f15204b;

    /* renamed from: c */
    public final MenuBuilder f15205c;

    /* renamed from: d */
    public final MenuAdapter f15206d;

    /* renamed from: e */
    public final boolean f15207e;

    /* renamed from: f */
    public final int f15208f;

    /* renamed from: g */
    public final int f15209g;

    /* renamed from: h */
    public final int f15210h;

    /* renamed from: i */
    public final MenuPopupWindow f15211i;

    /* renamed from: l */
    public PopupWindow.OnDismissListener f15214l;

    /* renamed from: m */
    public View f15215m;

    /* renamed from: n */
    public View f15216n;

    /* renamed from: o */
    public MenuPresenter.AbstractC3581a f15217o;

    /* renamed from: p */
    public ViewTreeObserver f15218p;

    /* renamed from: q */
    public boolean f15219q;

    /* renamed from: r */
    public boolean f15220r;

    /* renamed from: s */
    public int f15221s;

    /* renamed from: u */
    public boolean f15223u;

    /* renamed from: j */
    public final ViewTreeObserver.OnGlobalLayoutListener f15212j = new ViewTreeObserver$OnGlobalLayoutListenerC3583a();

    /* renamed from: k */
    public final View.OnAttachStateChangeListener f15213k = new View$OnAttachStateChangeListenerC3584b();

    /* renamed from: t */
    public int f15222t = 0;

    /* compiled from: StandardMenuPopup.java */
    /* renamed from: tencent.o.q$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC3583a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserver$OnGlobalLayoutListenerC3583a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (StandardMenuPopup.this.isShowing()) {
                StandardMenuPopup qVar = StandardMenuPopup.this;
                if (!qVar.f15211i.f16849y) {
                    View view = qVar.f15216n;
                    if (view == null || !view.isShown()) {
                        StandardMenuPopup.this.dismiss();
                    } else {
                        StandardMenuPopup.this.f15211i.show();
                    }
                }
            }
        }
    }

    /* compiled from: StandardMenuPopup.java */
    /* renamed from: tencent.o.q$b */
    /* loaded from: classes.dex */
    public class View$OnAttachStateChangeListenerC3584b implements View.OnAttachStateChangeListener {
        public View$OnAttachStateChangeListenerC3584b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = StandardMenuPopup.this.f15218p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    StandardMenuPopup.this.f15218p = view.getViewTreeObserver();
                }
                StandardMenuPopup qVar = StandardMenuPopup.this;
                qVar.f15218p.removeGlobalOnLayoutListener(qVar.f15212j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public StandardMenuPopup(Context context, MenuBuilder gVar, View view, int i, int i2, boolean z) {
        this.f15204b = context;
        this.f15205c = gVar;
        this.f15207e = z;
        this.f15206d = new MenuAdapter(gVar, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.f15209g = i;
        this.f15210h = i2;
        Resources resources = context.getResources();
        this.f15208f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f15215m = view;
        this.f15211i = new MenuPopupWindow(context, null, i, i2);
        gVar.m6671b(this, context);
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: a */
    public void mo5232a(MenuBuilder gVar, boolean z) {
        if (gVar == this.f15205c) {
            dismiss();
            MenuPresenter.AbstractC3581a aVar = this.f15217o;
            if (aVar != null) {
                aVar.mo5216a(gVar, z);
            }
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: c */
    public void mo5230c(Parcelable parcelable) {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    @Override // tencent.p457o.MenuPresenter
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo5229d(tencent.p457o.SubMenuBuilder r10) {
        /*
            r9 = this;
            boolean r0 = r10.hasVisibleItems()
            r1 = 0
            if (r0 == 0) goto L78
            tencent.o.l r0 = new tencent.o.l
            android.content.Context r3 = r9.f15204b
            android.view.View r5 = r9.f15216n
            boolean r6 = r9.f15207e
            int r7 = r9.f15209g
            int r8 = r9.f15210h
            r2 = r0
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            tencent.o.m$a r2 = r9.f15217o
            r0.m6630d(r2)
            boolean r2 = tencent.p457o.MenuPopup.m6633v(r10)
            r0.f15198h = r2
            tencent.o.k r3 = r0.f15200j
            if (r3 == 0) goto L2a
            r3.mo6620p(r2)
        L2a:
            android.widget.PopupWindow$OnDismissListener r2 = r9.f15214l
            r0.f15201k = r2
            r2 = 0
            r9.f15214l = r2
            tencent.o.g r2 = r9.f15205c
            r2.m6670c(r1)
            androidx.appcompat.widget.MenuPopupWindow r2 = r9.f15211i
            int r3 = r2.f16830f
            boolean r4 = r2.f16833i
            if (r4 != 0) goto L40
            r2 = r1
            goto L42
        L40:
            int r2 = r2.f16831g
        L42:
            int r4 = r9.f15222t
            android.view.View r5 = r9.f15215m
            java.util.concurrent.atomic.AtomicInteger r6 = tencent.p458o0.ViewCompat.f15283a
            int r5 = r5.getLayoutDirection()
            int r4 = android.view.Gravity.getAbsoluteGravity(r4, r5)
            r4 = r4 & 7
            r5 = 5
            if (r4 != r5) goto L5c
            android.view.View r4 = r9.f15215m
            int r4 = r4.getWidth()
            int r3 = r3 + r4
        L5c:
            boolean r4 = r0.m6631b()
            r5 = 1
            if (r4 == 0) goto L64
            goto L6d
        L64:
            android.view.View r4 = r0.f15196f
            if (r4 != 0) goto L6a
            r0 = r1
            goto L6e
        L6a:
            r0.m6629e(r3, r2, r5, r5)
        L6d:
            r0 = r5
        L6e:
            if (r0 == 0) goto L78
            tencent.o.m$a r0 = r9.f15217o
            if (r0 == 0) goto L77
            r0.mo5215b(r10)
        L77:
            return r5
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p457o.StandardMenuPopup.mo5229d(tencent.o.r):boolean");
    }

    @Override // tencent.p457o.ShowableListMenu
    public void dismiss() {
        if (isShowing()) {
            this.f15211i.dismiss();
        }
    }

    @Override // tencent.p457o.ShowableListMenu
    /* renamed from: e */
    public ListView mo5070e() {
        return this.f15211i.f16827c;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: f */
    public void mo5227f(boolean z) {
        this.f15220r = false;
        MenuAdapter fVar = this.f15206d;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: g */
    public boolean mo5226g() {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: h */
    public Parcelable mo5225h() {
        return null;
    }

    @Override // tencent.p457o.ShowableListMenu
    public boolean isShowing() {
        return !this.f15219q && this.f15211i.isShowing();
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: k */
    public void mo6623k(MenuPresenter.AbstractC3581a aVar) {
        this.f15217o = aVar;
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: l */
    public void mo6622l(MenuBuilder gVar) {
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: o */
    public void mo6621o(View view) {
        this.f15215m = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f15219q = true;
        this.f15205c.m6670c(true);
        ViewTreeObserver viewTreeObserver = this.f15218p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f15218p = this.f15216n.getViewTreeObserver();
            }
            this.f15218p.removeGlobalOnLayoutListener(this.f15212j);
            this.f15218p = null;
        }
        this.f15216n.removeOnAttachStateChangeListener(this.f15213k);
        PopupWindow.OnDismissListener onDismissListener = this.f15214l;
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

    @Override // tencent.p457o.MenuPopup
    /* renamed from: p */
    public void mo6620p(boolean z) {
        this.f15206d.f15121c = z;
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: q */
    public void mo6619q(int i) {
        this.f15222t = i;
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: r */
    public void mo6618r(int i) {
        this.f15211i.f16830f = i;
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: s */
    public void mo6617s(PopupWindow.OnDismissListener onDismissListener) {
        this.f15214l = onDismissListener;
    }

    @Override // tencent.p457o.ShowableListMenu
    public void show() {
        View view;
        boolean z = true;
        if (!isShowing()) {
            if (this.f15219q || (view = this.f15215m) == null) {
                z = false;
            } else {
                this.f15216n = view;
                this.f15211i.f16850z.setOnDismissListener(this);
                MenuPopupWindow menuPopupWindow = this.f15211i;
                menuPopupWindow.f16841q = this;
                menuPopupWindow.m5062q(true);
                View view2 = this.f15216n;
                boolean z2 = this.f15218p == null;
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                this.f15218p = viewTreeObserver;
                if (z2) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f15212j);
                }
                view2.addOnAttachStateChangeListener(this.f15213k);
                MenuPopupWindow menuPopupWindow2 = this.f15211i;
                menuPopupWindow2.f16840p = view2;
                menuPopupWindow2.f16836l = this.f15222t;
                if (!this.f15220r) {
                    this.f15221s = MenuPopup.m6634n(this.f15206d, null, this.f15204b, this.f15208f);
                    this.f15220r = true;
                }
                this.f15211i.m5063p(this.f15221s);
                this.f15211i.f16850z.setInputMethodMode(2);
                MenuPopupWindow menuPopupWindow3 = this.f15211i;
                Rect rect = this.f15190a;
                Objects.requireNonNull(menuPopupWindow3);
                menuPopupWindow3.f16848x = rect != null ? new Rect(rect) : null;
                this.f15211i.show();
                DropDownListView uVar = this.f15211i.f16827c;
                uVar.setOnKeyListener(this);
                if (this.f15223u && this.f15205c.f15138m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f15204b).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) uVar, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(this.f15205c.f15138m);
                    }
                    frameLayout.setEnabled(false);
                    uVar.addHeaderView(frameLayout, null, false);
                }
                this.f15211i.mo5065n(this.f15206d);
                this.f15211i.show();
            }
        }
        if (!z) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: t */
    public void mo6616t(boolean z) {
        this.f15223u = z;
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: u */
    public void mo6615u(int i) {
        MenuPopupWindow menuPopupWindow = this.f15211i;
        menuPopupWindow.f16831g = i;
        menuPopupWindow.f16833i = true;
    }
}
