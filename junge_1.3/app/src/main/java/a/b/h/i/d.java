package a.b.h.i;

import a.b.h.i.m;
import a.b.i.l0;
import a.b.i.m0;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.junge.algorithmAide.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class d extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {
    public PopupWindow.OnDismissListener A;
    public boolean B;

    /* renamed from: c  reason: collision with root package name */
    public final Context f214c;

    /* renamed from: d  reason: collision with root package name */
    public final int f215d;

    /* renamed from: e  reason: collision with root package name */
    public final int f216e;

    /* renamed from: f  reason: collision with root package name */
    public final int f217f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f218g;
    public final Handler h;
    public View p;
    public View q;
    public int r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public boolean x;
    public m.a y;
    public ViewTreeObserver z;
    public final List<g> i = new ArrayList();
    public final List<C0006d> j = new ArrayList();
    public final ViewTreeObserver.OnGlobalLayoutListener k = new a();
    public final View.OnAttachStateChangeListener l = new b();
    public final l0 m = new c();
    public int n = 0;
    public int o = 0;
    public boolean w = false;

    /* loaded from: classes.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (d.this.b() && d.this.j.size() > 0 && !d.this.j.get(0).f226a.z) {
                View view = d.this.q;
                if (view == null || !view.isShown()) {
                    d.this.dismiss();
                    return;
                }
                for (C0006d dVar : d.this.j) {
                    dVar.f226a.f();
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
            ViewTreeObserver viewTreeObserver = d.this.z;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.z = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.z.removeGlobalOnLayoutListener(dVar.k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* loaded from: classes.dex */
    public class c implements l0 {

        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ C0006d f222b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ MenuItem f223c;

            /* renamed from: d  reason: collision with root package name */
            public final /* synthetic */ g f224d;

            public a(C0006d dVar, MenuItem menuItem, g gVar) {
                this.f222b = dVar;
                this.f223c = menuItem;
                this.f224d = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0006d dVar = this.f222b;
                if (dVar != null) {
                    d.this.B = true;
                    dVar.f227b.c(false);
                    d.this.B = false;
                }
                if (this.f223c.isEnabled() && this.f223c.hasSubMenu()) {
                    this.f224d.r(this.f223c, 4);
                }
            }
        }

        public c() {
        }

        @Override // a.b.i.l0
        public void e(g gVar, MenuItem menuItem) {
            C0006d dVar = null;
            d.this.h.removeCallbacksAndMessages(null);
            int size = d.this.j.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (gVar == d.this.j.get(i).f227b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                int i2 = i + 1;
                if (i2 < d.this.j.size()) {
                    dVar = d.this.j.get(i2);
                }
                d.this.h.postAtTime(new a(dVar, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
            }
        }

        @Override // a.b.i.l0
        public void h(g gVar, MenuItem menuItem) {
            d.this.h.removeCallbacksAndMessages(gVar);
        }
    }

    /* renamed from: a.b.h.i.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0006d {

        /* renamed from: a  reason: collision with root package name */
        public final m0 f226a;

        /* renamed from: b  reason: collision with root package name */
        public final g f227b;

        /* renamed from: c  reason: collision with root package name */
        public final int f228c;

        public C0006d(m0 m0Var, g gVar, int i) {
            this.f226a = m0Var;
            this.f227b = gVar;
            this.f228c = i;
        }
    }

    public d(Context context, View view, int i, int i2, boolean z) {
        int i3 = 0;
        this.f214c = context;
        this.p = view;
        this.f216e = i;
        this.f217f = i2;
        this.f218g = z;
        WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
        this.r = view.getLayoutDirection() != 1 ? 1 : i3;
        Resources resources = context.getResources();
        this.f215d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.h = new Handler();
    }

    @Override // a.b.h.i.m
    public void a(g gVar, boolean z) {
        int i;
        int size = this.j.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (gVar == this.j.get(i2).f227b) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            int i3 = i2 + 1;
            if (i3 < this.j.size()) {
                this.j.get(i3).f227b.c(false);
            }
            C0006d remove = this.j.remove(i2);
            remove.f227b.u(this);
            if (this.B) {
                m0 m0Var = remove.f226a;
                m0Var.getClass();
                if (Build.VERSION.SDK_INT >= 23) {
                    m0Var.A.setExitTransition(null);
                }
                remove.f226a.A.setAnimationStyle(0);
            }
            remove.f226a.dismiss();
            int size2 = this.j.size();
            if (size2 > 0) {
                i = this.j.get(size2 - 1).f228c;
            } else {
                View view = this.p;
                WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
                i = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            this.r = i;
            if (size2 == 0) {
                dismiss();
                m.a aVar = this.y;
                if (aVar != null) {
                    aVar.a(gVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.z;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.z.removeGlobalOnLayoutListener(this.k);
                    }
                    this.z = null;
                }
                this.q.removeOnAttachStateChangeListener(this.l);
                this.A.onDismiss();
            } else if (z) {
                this.j.get(0).f227b.c(false);
            }
        }
    }

    @Override // a.b.h.i.p
    public boolean b() {
        return this.j.size() > 0 && this.j.get(0).f226a.b();
    }

    @Override // a.b.h.i.m
    public boolean d() {
        return false;
    }

    @Override // a.b.h.i.p
    public void dismiss() {
        int size = this.j.size();
        if (size > 0) {
            C0006d[] dVarArr = (C0006d[]) this.j.toArray(new C0006d[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0006d dVar = dVarArr[i];
                if (dVar.f226a.b()) {
                    dVar.f226a.dismiss();
                }
            }
        }
    }

    @Override // a.b.h.i.m
    public Parcelable e() {
        return null;
    }

    @Override // a.b.h.i.p
    public void f() {
        if (!b()) {
            for (g gVar : this.i) {
                z(gVar);
            }
            this.i.clear();
            View view = this.p;
            this.q = view;
            if (view != null) {
                boolean z = this.z == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.z = viewTreeObserver;
                if (z) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.k);
                }
                this.q.addOnAttachStateChangeListener(this.l);
            }
        }
    }

    @Override // a.b.h.i.m
    public void h(Parcelable parcelable) {
    }

    @Override // a.b.h.i.p
    public ListView k() {
        if (this.j.isEmpty()) {
            return null;
        }
        List<C0006d> list = this.j;
        return list.get(list.size() - 1).f226a.f395d;
    }

    @Override // a.b.h.i.m
    public void l(m.a aVar) {
        this.y = aVar;
    }

    @Override // a.b.h.i.m
    public boolean m(r rVar) {
        for (C0006d dVar : this.j) {
            if (rVar == dVar.f227b) {
                dVar.f226a.f395d.requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        rVar.b(this, this.f214c);
        if (b()) {
            z(rVar);
        } else {
            this.i.add(rVar);
        }
        m.a aVar = this.y;
        if (aVar != null) {
            aVar.b(rVar);
        }
        return true;
    }

    @Override // a.b.h.i.m
    public void n(boolean z) {
        for (C0006d dVar : this.j) {
            ListAdapter adapter = dVar.f226a.f395d.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((f) adapter).notifyDataSetChanged();
        }
    }

    @Override // a.b.h.i.k
    public void o(g gVar) {
        gVar.b(this, this.f214c);
        if (b()) {
            z(gVar);
        } else {
            this.i.add(gVar);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0006d dVar;
        int size = this.j.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                dVar = null;
                break;
            }
            dVar = this.j.get(i);
            if (!dVar.f226a.b()) {
                break;
            }
            i++;
        }
        if (dVar != null) {
            dVar.f227b.c(false);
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
    public boolean p() {
        return false;
    }

    @Override // a.b.h.i.k
    public void r(View view) {
        if (this.p != view) {
            this.p = view;
            int i = this.n;
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            this.o = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // a.b.h.i.k
    public void s(boolean z) {
        this.w = z;
    }

    @Override // a.b.h.i.k
    public void t(int i) {
        if (this.n != i) {
            this.n = i;
            View view = this.p;
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            this.o = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // a.b.h.i.k
    public void u(int i) {
        this.s = true;
        this.u = i;
    }

    @Override // a.b.h.i.k
    public void v(PopupWindow.OnDismissListener onDismissListener) {
        this.A = onDismissListener;
    }

    @Override // a.b.h.i.k
    public void w(boolean z) {
        this.x = z;
    }

    @Override // a.b.h.i.k
    public void x(int i) {
        this.t = true;
        this.v = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(a.b.h.i.g r17) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.h.i.d.z(a.b.h.i.g):void");
    }
}
