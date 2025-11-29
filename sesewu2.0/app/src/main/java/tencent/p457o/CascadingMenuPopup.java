package tencent.p457o;

import android.content.Context;
import android.content.res.Resources;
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
import androidx.appcompat.widget.MenuPopupWindow;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import tencent.p458o0.ViewCompat;
import tencent.p488p.MenuItemHoverListener;

/* renamed from: tencent.o.d */
/* loaded from: classes.dex */
public final class CascadingMenuPopup extends MenuPopup implements MenuPresenter, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: A */
    public boolean f15080A;

    /* renamed from: b */
    public final Context f15081b;

    /* renamed from: c */
    public final int f15082c;

    /* renamed from: d */
    public final int f15083d;

    /* renamed from: e */
    public final int f15084e;

    /* renamed from: f */
    public final boolean f15085f;

    /* renamed from: g */
    public final Handler f15086g;

    /* renamed from: o */
    public View f15094o;

    /* renamed from: p */
    public View f15095p;

    /* renamed from: q */
    public int f15096q;

    /* renamed from: r */
    public boolean f15097r;

    /* renamed from: s */
    public boolean f15098s;

    /* renamed from: t */
    public int f15099t;

    /* renamed from: u */
    public int f15100u;

    /* renamed from: w */
    public boolean f15102w;

    /* renamed from: x */
    public MenuPresenter.AbstractC3581a f15103x;

    /* renamed from: y */
    public ViewTreeObserver f15104y;

    /* renamed from: z */
    public PopupWindow.OnDismissListener f15105z;

    /* renamed from: h */
    public final List<MenuBuilder> f15087h = new ArrayList();

    /* renamed from: i */
    public final List<C3570d> f15088i = new ArrayList();

    /* renamed from: j */
    public final ViewTreeObserver.OnGlobalLayoutListener f15089j = new ViewTreeObserver$OnGlobalLayoutListenerC3566a();

    /* renamed from: k */
    public final View.OnAttachStateChangeListener f15090k = new View$OnAttachStateChangeListenerC3567b();

    /* renamed from: l */
    public final MenuItemHoverListener f15091l = new C3568c();

    /* renamed from: m */
    public int f15092m = 0;

    /* renamed from: n */
    public int f15093n = 0;

    /* renamed from: v */
    public boolean f15101v = false;

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: tencent.o.d$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC3566a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserver$OnGlobalLayoutListenerC3566a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (CascadingMenuPopup.this.isShowing() && CascadingMenuPopup.this.f15088i.size() > 0 && !CascadingMenuPopup.this.f15088i.get(0).f15109a.f16849y) {
                View view = CascadingMenuPopup.this.f15095p;
                if (view == null || !view.isShown()) {
                    CascadingMenuPopup.this.dismiss();
                    return;
                }
                for (C3570d dVar : CascadingMenuPopup.this.f15088i) {
                    dVar.f15109a.show();
                }
            }
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: tencent.o.d$b */
    /* loaded from: classes.dex */
    public class View$OnAttachStateChangeListenerC3567b implements View.OnAttachStateChangeListener {
        public View$OnAttachStateChangeListenerC3567b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = CascadingMenuPopup.this.f15104y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    CascadingMenuPopup.this.f15104y = view.getViewTreeObserver();
                }
                CascadingMenuPopup dVar = CascadingMenuPopup.this;
                dVar.f15104y.removeGlobalOnLayoutListener(dVar.f15089j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: tencent.o.d$c */
    /* loaded from: classes.dex */
    public class C3568c implements MenuItemHoverListener {

        /* compiled from: CascadingMenuPopup.java */
        /* renamed from: tencent.o.d$c$a */
        /* loaded from: classes.dex */
        public class RunnableC3569a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ C3570d f15106a;

            /* renamed from: b */
            public final /* synthetic */ MenuItem f15107b;

            /* renamed from: c */
            public final /* synthetic */ MenuBuilder f15108c;

            public RunnableC3569a(C3570d dVar, MenuItem menuItem, MenuBuilder gVar) {
                this.f15106a = dVar;
                this.f15107b = menuItem;
                this.f15108c = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3570d dVar = this.f15106a;
                if (dVar != null) {
                    CascadingMenuPopup.this.f15080A = true;
                    dVar.f15110b.m6670c(false);
                    CascadingMenuPopup.this.f15080A = false;
                }
                if (this.f15107b.isEnabled() && this.f15107b.hasSubMenu()) {
                    this.f15108c.m6663r(this.f15107b, 4);
                }
            }
        }

        public C3568c() {
        }

        @Override // tencent.p488p.MenuItemHoverListener
        /* renamed from: b */
        public void mo5061b(MenuBuilder gVar, MenuItem menuItem) {
            C3570d dVar = null;
            CascadingMenuPopup.this.f15086g.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.f15088i.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (gVar == CascadingMenuPopup.this.f15088i.get(i).f15110b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                int i2 = i + 1;
                if (i2 < CascadingMenuPopup.this.f15088i.size()) {
                    dVar = CascadingMenuPopup.this.f15088i.get(i2);
                }
                CascadingMenuPopup.this.f15086g.postAtTime(new RunnableC3569a(dVar, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
            }
        }

        @Override // tencent.p488p.MenuItemHoverListener
        /* renamed from: c */
        public void mo5060c(MenuBuilder gVar, MenuItem menuItem) {
            CascadingMenuPopup.this.f15086g.removeCallbacksAndMessages(gVar);
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: tencent.o.d$d */
    /* loaded from: classes.dex */
    public static class C3570d {

        /* renamed from: a */
        public final MenuPopupWindow f15109a;

        /* renamed from: b */
        public final MenuBuilder f15110b;

        /* renamed from: c */
        public final int f15111c;

        public C3570d(MenuPopupWindow menuPopupWindow, MenuBuilder gVar, int i) {
            this.f15109a = menuPopupWindow;
            this.f15110b = gVar;
            this.f15111c = i;
        }
    }

    public CascadingMenuPopup(Context context, View view, int i, int i2, boolean z) {
        int i3 = 0;
        this.f15081b = context;
        this.f15094o = view;
        this.f15083d = i;
        this.f15084e = i2;
        this.f15085f = z;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        this.f15096q = view.getLayoutDirection() != 1 ? 1 : i3;
        Resources resources = context.getResources();
        this.f15082c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f15086g = new Handler();
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: a */
    public void mo5232a(MenuBuilder gVar, boolean z) {
        int size = this.f15088i.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (gVar == this.f15088i.get(i).f15110b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < this.f15088i.size()) {
                this.f15088i.get(i2).f15110b.m6670c(false);
            }
            C3570d remove = this.f15088i.remove(i);
            remove.f15110b.m6660u(this);
            if (this.f15080A) {
                remove.f15109a.f16850z.setExitTransition(null);
                remove.f15109a.f16850z.setAnimationStyle(0);
            }
            remove.f15109a.dismiss();
            int size2 = this.f15088i.size();
            if (size2 > 0) {
                this.f15096q = this.f15088i.get(size2 - 1).f15111c;
            } else {
                View view = this.f15094o;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                this.f15096q = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 == 0) {
                dismiss();
                MenuPresenter.AbstractC3581a aVar = this.f15103x;
                if (aVar != null) {
                    aVar.mo5216a(gVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.f15104y;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f15104y.removeGlobalOnLayoutListener(this.f15089j);
                    }
                    this.f15104y = null;
                }
                this.f15095p.removeOnAttachStateChangeListener(this.f15090k);
                this.f15105z.onDismiss();
            } else if (z) {
                this.f15088i.get(0).f15110b.m6670c(false);
            }
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: c */
    public void mo5230c(Parcelable parcelable) {
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: d */
    public boolean mo5229d(SubMenuBuilder rVar) {
        for (C3570d dVar : this.f15088i) {
            if (rVar == dVar.f15110b) {
                dVar.f15109a.f16827c.requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        rVar.m6671b(this, this.f15081b);
        if (isShowing()) {
            m6680w(rVar);
        } else {
            this.f15087h.add(rVar);
        }
        MenuPresenter.AbstractC3581a aVar = this.f15103x;
        if (aVar != null) {
            aVar.mo5215b(rVar);
        }
        return true;
    }

    @Override // tencent.p457o.ShowableListMenu
    public void dismiss() {
        int size = this.f15088i.size();
        if (size > 0) {
            C3570d[] dVarArr = (C3570d[]) this.f15088i.toArray(new C3570d[size]);
            for (int i = size - 1; i >= 0; i--) {
                C3570d dVar = dVarArr[i];
                if (dVar.f15109a.isShowing()) {
                    dVar.f15109a.dismiss();
                }
            }
        }
    }

    @Override // tencent.p457o.ShowableListMenu
    /* renamed from: e */
    public ListView mo5070e() {
        if (this.f15088i.isEmpty()) {
            return null;
        }
        List<C3570d> list = this.f15088i;
        return list.get(list.size() - 1).f15109a.f16827c;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: f */
    public void mo5227f(boolean z) {
        for (C3570d dVar : this.f15088i) {
            ListAdapter adapter = dVar.f15109a.f16827c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((MenuAdapter) adapter).notifyDataSetChanged();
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
        return this.f15088i.size() > 0 && this.f15088i.get(0).f15109a.isShowing();
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: k */
    public void mo6623k(MenuPresenter.AbstractC3581a aVar) {
        this.f15103x = aVar;
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: l */
    public void mo6622l(MenuBuilder gVar) {
        gVar.m6671b(this, this.f15081b);
        if (isShowing()) {
            m6680w(gVar);
        } else {
            this.f15087h.add(gVar);
        }
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: m */
    public boolean mo6635m() {
        return false;
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: o */
    public void mo6621o(View view) {
        if (this.f15094o != view) {
            this.f15094o = view;
            int i = this.f15092m;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            this.f15093n = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C3570d dVar;
        int size = this.f15088i.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                dVar = null;
                break;
            }
            dVar = this.f15088i.get(i);
            if (!dVar.f15109a.isShowing()) {
                break;
            }
            i++;
        }
        if (dVar != null) {
            dVar.f15110b.m6670c(false);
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
        this.f15101v = z;
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: q */
    public void mo6619q(int i) {
        if (this.f15092m != i) {
            this.f15092m = i;
            View view = this.f15094o;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            this.f15093n = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: r */
    public void mo6618r(int i) {
        this.f15097r = true;
        this.f15099t = i;
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: s */
    public void mo6617s(PopupWindow.OnDismissListener onDismissListener) {
        this.f15105z = onDismissListener;
    }

    @Override // tencent.p457o.ShowableListMenu
    public void show() {
        if (!isShowing()) {
            for (MenuBuilder gVar : this.f15087h) {
                m6680w(gVar);
            }
            this.f15087h.clear();
            View view = this.f15094o;
            this.f15095p = view;
            if (view != null) {
                boolean z = this.f15104y == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f15104y = viewTreeObserver;
                if (z) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f15089j);
                }
                this.f15095p.addOnAttachStateChangeListener(this.f15090k);
            }
        }
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: t */
    public void mo6616t(boolean z) {
        this.f15102w = z;
    }

    @Override // tencent.p457o.MenuPopup
    /* renamed from: u */
    public void mo6615u(int i) {
        this.f15098s = true;
        this.f15100u = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0178  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6680w(tencent.p457o.MenuBuilder r17) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p457o.CascadingMenuPopup.m6680w(tencent.o.g):void");
    }
}
