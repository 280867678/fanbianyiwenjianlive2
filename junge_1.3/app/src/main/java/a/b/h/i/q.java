package a.b.h.i;

import a.b.h.i.m;
import a.b.i.m0;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public final class q extends k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, m, View.OnKeyListener {

    /* renamed from: c  reason: collision with root package name */
    public final Context f281c;

    /* renamed from: d  reason: collision with root package name */
    public final g f282d;

    /* renamed from: e  reason: collision with root package name */
    public final f f283e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f284f;

    /* renamed from: g  reason: collision with root package name */
    public final int f285g;
    public final int h;
    public final int i;
    public final m0 j;
    public PopupWindow.OnDismissListener m;
    public View n;
    public View o;
    public m.a p;
    public ViewTreeObserver q;
    public boolean r;
    public boolean s;
    public int t;
    public boolean v;
    public final ViewTreeObserver.OnGlobalLayoutListener k = new a();
    public final View.OnAttachStateChangeListener l = new b();
    public int u = 0;

    /* loaded from: classes.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (q.this.b()) {
                q qVar = q.this;
                if (!qVar.j.z) {
                    View view = qVar.o;
                    if (view == null || !view.isShown()) {
                        q.this.dismiss();
                    } else {
                        q.this.j.f();
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.q;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.q = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.q.removeGlobalOnLayoutListener(qVar.k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, g gVar, View view, int i, int i2, boolean z) {
        this.f281c = context;
        this.f282d = gVar;
        this.f284f = z;
        this.f283e = new f(gVar, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        this.i = i2;
        Resources resources = context.getResources();
        this.f285g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.n = view;
        this.j = new m0(context, null, i, i2);
        gVar.b(this, context);
    }

    @Override // a.b.h.i.m
    public void a(g gVar, boolean z) {
        if (gVar == this.f282d) {
            dismiss();
            m.a aVar = this.p;
            if (aVar != null) {
                aVar.a(gVar, z);
            }
        }
    }

    @Override // a.b.h.i.p
    public boolean b() {
        return !this.r && this.j.b();
    }

    @Override // a.b.h.i.m
    public boolean d() {
        return false;
    }

    @Override // a.b.h.i.p
    public void dismiss() {
        if (b()) {
            this.j.dismiss();
        }
    }

    @Override // a.b.h.i.m
    public Parcelable e() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
    @Override // a.b.h.i.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f() {
        /*
            r7 = this;
            boolean r0 = r7.b()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x000b
        L_0x0008:
            r1 = 1
            goto L_0x00c7
        L_0x000b:
            boolean r0 = r7.r
            if (r0 != 0) goto L_0x00c7
            android.view.View r0 = r7.n
            if (r0 != 0) goto L_0x0015
            goto L_0x00c7
        L_0x0015:
            r7.o = r0
            a.b.i.m0 r0 = r7.j
            android.widget.PopupWindow r0 = r0.A
            r0.setOnDismissListener(r7)
            a.b.i.m0 r0 = r7.j
            r0.r = r7
            r0.s(r2)
            android.view.View r0 = r7.o
            android.view.ViewTreeObserver r3 = r7.q
            if (r3 != 0) goto L_0x002d
            r3 = 1
            goto L_0x002e
        L_0x002d:
            r3 = 0
        L_0x002e:
            android.view.ViewTreeObserver r4 = r0.getViewTreeObserver()
            r7.q = r4
            if (r3 == 0) goto L_0x003b
            android.view.ViewTreeObserver$OnGlobalLayoutListener r3 = r7.k
            r4.addOnGlobalLayoutListener(r3)
        L_0x003b:
            android.view.View$OnAttachStateChangeListener r3 = r7.l
            r0.addOnAttachStateChangeListener(r3)
            a.b.i.m0 r3 = r7.j
            r3.q = r0
            int r0 = r7.u
            r3.m = r0
            boolean r0 = r7.s
            r3 = 0
            if (r0 != 0) goto L_0x005b
            a.b.h.i.f r0 = r7.f283e
            android.content.Context r4 = r7.f281c
            int r5 = r7.f285g
            int r0 = a.b.h.i.k.q(r0, r3, r4, r5)
            r7.t = r0
            r7.s = r2
        L_0x005b:
            a.b.i.m0 r0 = r7.j
            int r4 = r7.t
            r0.r(r4)
            a.b.i.m0 r0 = r7.j
            r4 = 2
            android.widget.PopupWindow r0 = r0.A
            r0.setInputMethodMode(r4)
            a.b.i.m0 r0 = r7.j
            android.graphics.Rect r4 = r7.f271b
            r0.getClass()
            if (r4 == 0) goto L_0x0079
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>(r4)
            goto L_0x007a
        L_0x0079:
            r5 = r3
        L_0x007a:
            r0.y = r5
            a.b.i.m0 r0 = r7.j
            r0.f()
            a.b.i.m0 r0 = r7.j
            a.b.i.f0 r0 = r0.f395d
            r0.setOnKeyListener(r7)
            boolean r4 = r7.v
            if (r4 == 0) goto L_0x00b9
            a.b.h.i.g r4 = r7.f282d
            java.lang.CharSequence r4 = r4.m
            if (r4 == 0) goto L_0x00b9
            android.content.Context r4 = r7.f281c
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            r5 = 2131492882(0x7f0c0012, float:1.8609228E38)
            android.view.View r4 = r4.inflate(r5, r0, r1)
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            r5 = 16908310(0x1020016, float:2.387729E-38)
            android.view.View r5 = r4.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x00b3
            a.b.h.i.g r6 = r7.f282d
            java.lang.CharSequence r6 = r6.m
            r5.setText(r6)
        L_0x00b3:
            r4.setEnabled(r1)
            r0.addHeaderView(r4, r3, r1)
        L_0x00b9:
            a.b.i.m0 r0 = r7.j
            a.b.h.i.f r1 = r7.f283e
            r0.o(r1)
            a.b.i.m0 r0 = r7.j
            r0.f()
            goto L_0x0008
        L_0x00c7:
            if (r1 == 0) goto L_0x00ca
            return
        L_0x00ca:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "StandardMenuPopup cannot be used without an anchor"
            r0.<init>(r1)
            goto L_0x00d3
        L_0x00d2:
            throw r0
        L_0x00d3:
            goto L_0x00d2
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.h.i.q.f():void");
    }

    @Override // a.b.h.i.m
    public void h(Parcelable parcelable) {
    }

    @Override // a.b.h.i.p
    public ListView k() {
        return this.j.f395d;
    }

    @Override // a.b.h.i.m
    public void l(m.a aVar) {
        this.p = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    @Override // a.b.h.i.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m(a.b.h.i.r r10) {
        /*
            r9 = this;
            boolean r0 = r10.hasVisibleItems()
            r1 = 0
            if (r0 == 0) goto L_0x0078
            a.b.h.i.l r0 = new a.b.h.i.l
            android.content.Context r3 = r9.f281c
            android.view.View r5 = r9.o
            boolean r6 = r9.f284f
            int r7 = r9.h
            int r8 = r9.i
            r2 = r0
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            a.b.h.i.m$a r2 = r9.p
            r0.d(r2)
            boolean r2 = a.b.h.i.k.y(r10)
            r0.h = r2
            a.b.h.i.k r3 = r0.j
            if (r3 == 0) goto L_0x002a
            r3.s(r2)
        L_0x002a:
            android.widget.PopupWindow$OnDismissListener r2 = r9.m
            r0.k = r2
            r2 = 0
            r9.m = r2
            a.b.h.i.g r2 = r9.f282d
            r2.c(r1)
            a.b.i.m0 r2 = r9.j
            int r3 = r2.f398g
            boolean r4 = r2.j
            if (r4 != 0) goto L_0x0040
            r2 = 0
            goto L_0x0042
        L_0x0040:
            int r2 = r2.h
        L_0x0042:
            int r4 = r9.u
            android.view.View r5 = r9.n
            java.util.WeakHashMap<android.view.View, java.lang.String> r6 = a.h.j.m.f910a
            int r5 = r5.getLayoutDirection()
            int r4 = android.view.Gravity.getAbsoluteGravity(r4, r5)
            r4 = r4 & 7
            r5 = 5
            if (r4 != r5) goto L_0x005c
            android.view.View r4 = r9.n
            int r4 = r4.getWidth()
            int r3 = r3 + r4
        L_0x005c:
            boolean r4 = r0.b()
            r5 = 1
            if (r4 == 0) goto L_0x0064
            goto L_0x006d
        L_0x0064:
            android.view.View r4 = r0.f277f
            if (r4 != 0) goto L_0x006a
            r0 = 0
            goto L_0x006e
        L_0x006a:
            r0.e(r3, r2, r5, r5)
        L_0x006d:
            r0 = 1
        L_0x006e:
            if (r0 == 0) goto L_0x0078
            a.b.h.i.m$a r0 = r9.p
            if (r0 == 0) goto L_0x0077
            r0.b(r10)
        L_0x0077:
            return r5
        L_0x0078:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.h.i.q.m(a.b.h.i.r):boolean");
    }

    @Override // a.b.h.i.m
    public void n(boolean z) {
        this.s = false;
        f fVar = this.f283e;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // a.b.h.i.k
    public void o(g gVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.r = true;
        this.f282d.c(true);
        ViewTreeObserver viewTreeObserver = this.q;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.q = this.o.getViewTreeObserver();
            }
            this.q.removeGlobalOnLayoutListener(this.k);
            this.q = null;
        }
        this.o.removeOnAttachStateChangeListener(this.l);
        PopupWindow.OnDismissListener onDismissListener = this.m;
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

    @Override // a.b.h.i.k
    public void r(View view) {
        this.n = view;
    }

    @Override // a.b.h.i.k
    public void s(boolean z) {
        this.f283e.f239d = z;
    }

    @Override // a.b.h.i.k
    public void t(int i) {
        this.u = i;
    }

    @Override // a.b.h.i.k
    public void u(int i) {
        this.j.f398g = i;
    }

    @Override // a.b.h.i.k
    public void v(PopupWindow.OnDismissListener onDismissListener) {
        this.m = onDismissListener;
    }

    @Override // a.b.h.i.k
    public void w(boolean z) {
        this.v = z;
    }

    @Override // a.b.h.i.k
    public void x(int i) {
        m0 m0Var = this.j;
        m0Var.h = i;
        m0Var.j = true;
    }
}
