package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.AbstractC0131m;
import androidx.appcompat.widget.AbstractC0274w;
import androidx.appcompat.widget.MenuPopupWindow;
import java.util.ArrayList;
import java.util.List;
import p006b.p007a.C0848d;
import p006b.p007a.C0851g;
import p006b.p028g.p038l.C1083e;
import p006b.p028g.p038l.C1132w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.d */
/* loaded from: classes.dex */
public final class View$OnKeyListenerC0107d extends AbstractC0128k implements AbstractC0131m, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: b */
    private static final int f482b = C0851g.f4372g;

    /* renamed from: A */
    private PopupWindow.OnDismissListener f483A;

    /* renamed from: B */
    boolean f484B;

    /* renamed from: c */
    private final Context f485c;

    /* renamed from: d */
    private final int f486d;

    /* renamed from: e */
    private final int f487e;

    /* renamed from: f */
    private final int f488f;

    /* renamed from: g */
    private final boolean f489g;

    /* renamed from: p */
    private View f498p;

    /* renamed from: q */
    View f499q;

    /* renamed from: s */
    private boolean f501s;

    /* renamed from: t */
    private boolean f502t;

    /* renamed from: u */
    private int f503u;

    /* renamed from: v */
    private int f504v;

    /* renamed from: x */
    private boolean f506x;

    /* renamed from: y */
    private AbstractC0131m.AbstractC0132a f507y;

    /* renamed from: z */
    ViewTreeObserver f508z;

    /* renamed from: i */
    private final List<C0116g> f491i = new ArrayList();

    /* renamed from: j */
    final List<C0112d> f492j = new ArrayList();

    /* renamed from: k */
    final ViewTreeObserver.OnGlobalLayoutListener f493k = new ViewTreeObserver$OnGlobalLayoutListenerC0108a();

    /* renamed from: l */
    private final View.OnAttachStateChangeListener f494l = new View$OnAttachStateChangeListenerC0109b();

    /* renamed from: m */
    private final AbstractC0274w f495m = new C0110c();

    /* renamed from: n */
    private int f496n = 0;

    /* renamed from: o */
    private int f497o = 0;

    /* renamed from: w */
    private boolean f505w = false;

    /* renamed from: r */
    private int f500r = m531F();

    /* renamed from: h */
    final Handler f490h = new Handler();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.view.menu.d$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC0108a implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC0108a() {
            View$OnKeyListenerC0107d.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!View$OnKeyListenerC0107d.this.mo558a() || View$OnKeyListenerC0107d.this.f492j.size() <= 0 || View$OnKeyListenerC0107d.this.f492j.get(0).f516a.mo1851A()) {
                return;
            }
            View view = View$OnKeyListenerC0107d.this.f499q;
            if (view == null || !view.isShown()) {
                View$OnKeyListenerC0107d.this.dismiss();
                return;
            }
            for (C0112d c0112d : View$OnKeyListenerC0107d.this.f492j) {
                c0112d.f516a.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.view.menu.d$b */
    /* loaded from: classes.dex */
    public class View$OnAttachStateChangeListenerC0109b implements View.OnAttachStateChangeListener {
        View$OnAttachStateChangeListenerC0109b() {
            View$OnKeyListenerC0107d.this = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = View$OnKeyListenerC0107d.this.f508z;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    View$OnKeyListenerC0107d.this.f508z = view.getViewTreeObserver();
                }
                View$OnKeyListenerC0107d view$OnKeyListenerC0107d = View$OnKeyListenerC0107d.this;
                view$OnKeyListenerC0107d.f508z.removeGlobalOnLayoutListener(view$OnKeyListenerC0107d.f493k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.view.menu.d$c */
    /* loaded from: classes.dex */
    public class C0110c implements AbstractC0274w {

        /* renamed from: androidx.appcompat.view.menu.d$c$a */
        /* loaded from: classes.dex */
        class RunnableC0111a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0112d f512a;

            /* renamed from: b */
            final /* synthetic */ MenuItem f513b;

            /* renamed from: c */
            final /* synthetic */ C0116g f514c;

            RunnableC0111a(C0112d c0112d, MenuItem menuItem, C0116g c0116g) {
                C0110c.this = r1;
                this.f512a = c0112d;
                this.f513b = menuItem;
                this.f514c = c0116g;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0112d c0112d = this.f512a;
                if (c0112d != null) {
                    View$OnKeyListenerC0107d.this.f484B = true;
                    c0112d.f517b.mo647e(false);
                    View$OnKeyListenerC0107d.this.f484B = false;
                }
                if (!this.f513b.isEnabled() || !this.f513b.hasSubMenu()) {
                    return;
                }
                this.f514c.mo616N(this.f513b, 4);
            }
        }

        C0110c() {
            View$OnKeyListenerC0107d.this = r1;
        }

        @Override // androidx.appcompat.widget.AbstractC0274w
        /* renamed from: d */
        public void mo579d(C0116g c0116g, MenuItem menuItem) {
            C0112d c0112d = null;
            View$OnKeyListenerC0107d.this.f490h.removeCallbacksAndMessages(null);
            int size = View$OnKeyListenerC0107d.this.f492j.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (c0116g == View$OnKeyListenerC0107d.this.f492j.get(i).f517b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            if (i2 < View$OnKeyListenerC0107d.this.f492j.size()) {
                c0112d = View$OnKeyListenerC0107d.this.f492j.get(i2);
            }
            View$OnKeyListenerC0107d.this.f490h.postAtTime(new RunnableC0111a(c0112d, menuItem, c0116g), c0116g, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.AbstractC0274w
        /* renamed from: g */
        public void mo580g(C0116g c0116g, MenuItem menuItem) {
            View$OnKeyListenerC0107d.this.f490h.removeCallbacksAndMessages(c0116g);
        }
    }

    /* renamed from: androidx.appcompat.view.menu.d$d */
    /* loaded from: classes.dex */
    public static class C0112d {

        /* renamed from: a */
        public final MenuPopupWindow f516a;

        /* renamed from: b */
        public final C0116g f517b;

        /* renamed from: c */
        public final int f518c;

        public C0112d(MenuPopupWindow menuPopupWindow, C0116g c0116g, int i) {
            this.f516a = menuPopupWindow;
            this.f517b = c0116g;
            this.f518c = i;
        }

        /* renamed from: a */
        public ListView mo582a() {
            return this.f516a.mo562k();
        }
    }

    public View$OnKeyListenerC0107d(Context context, View view, int i, int i2, boolean z) {
        this.f485c = context;
        this.f498p = view;
        this.f487e = i;
        this.f488f = i2;
        this.f489g = z;
        Resources resources = context.getResources();
        this.f486d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0848d.f4263d));
    }

    /* renamed from: B */
    private MenuPopupWindow m527B() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f485c, null, this.f487e, this.f488f);
        menuPopupWindow.mo1319S(this.f495m);
        menuPopupWindow.mo1860K(this);
        menuPopupWindow.mo1859J(this);
        menuPopupWindow.mo1852C(this.f498p);
        menuPopupWindow.mo1855F(this.f497o);
        menuPopupWindow.mo1858I(true);
        menuPopupWindow.mo1857H(2);
        return menuPopupWindow;
    }

    /* renamed from: C */
    private int m528C(C0116g c0116g) {
        int size = this.f492j.size();
        for (int i = 0; i < size; i++) {
            if (c0116g == this.f492j.get(i).f517b) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: D */
    private MenuItem m529D(C0116g c0116g, C0116g c0116g2) {
        int size = c0116g.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = c0116g.getItem(i);
            if (item.hasSubMenu() && c0116g2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* renamed from: E */
    private View m530E(C0112d c0112d, C0116g c0116g) {
        C0115f c0115f;
        int i;
        int firstVisiblePosition;
        MenuItem m529D = m529D(c0112d.f517b, c0116g);
        if (m529D == null) {
            return null;
        }
        ListView mo582a = c0112d.mo582a();
        ListAdapter adapter = mo582a.getAdapter();
        int i2 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i = headerViewListAdapter.getHeadersCount();
            c0115f = (C0115f) headerViewListAdapter.getWrappedAdapter();
        } else {
            c0115f = (C0115f) adapter;
            i = 0;
        }
        int count = c0115f.getCount();
        while (true) {
            if (i2 >= count) {
                i2 = -1;
                break;
            } else if (m529D == c0115f.getItem(i2)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1 || (firstVisiblePosition = (i2 + i) - mo582a.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= mo582a.getChildCount()) {
            return null;
        }
        return mo582a.getChildAt(firstVisiblePosition);
    }

    /* renamed from: F */
    private int m531F() {
        return C1132w.m6249B(this.f498p) == 1 ? 0 : 1;
    }

    /* renamed from: G */
    private int m532G(int i) {
        List<C0112d> list = this.f492j;
        ListView mo582a = list.get(list.size() - 1).mo582a();
        int[] iArr = new int[2];
        mo582a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f499q.getWindowVisibleDisplayFrame(rect);
        return this.f500r == 1 ? (iArr[0] + mo582a.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    /* renamed from: H */
    private void m533H(C0116g c0116g) {
        C0112d c0112d;
        View view;
        int i;
        int i2;
        int i3;
        LayoutInflater from = LayoutInflater.from(this.f485c);
        C0115f c0115f = new C0115f(c0116g, from, this.f489g, f482b);
        if (!mo558a() && this.f505w) {
            c0115f.mo598d(true);
        } else if (mo558a()) {
            c0115f.mo598d(AbstractC0128k.m685z(c0116g));
        }
        int m684q = AbstractC0128k.m684q(c0115f, null, this.f485c, this.f486d);
        MenuPopupWindow m527B = m527B();
        m527B.mo1195o(c0115f);
        m527B.mo1854E(m684q);
        m527B.mo1855F(this.f497o);
        if (this.f492j.size() > 0) {
            List<C0112d> list = this.f492j;
            c0112d = list.get(list.size() - 1);
            view = m530E(c0112d, c0116g);
        } else {
            c0112d = null;
            view = null;
        }
        if (view != null) {
            m527B.mo1320T(false);
            m527B.mo1317Q(null);
            int m532G = m532G(m684q);
            boolean z = m532G == 1;
            this.f500r = m532G;
            if (Build.VERSION.SDK_INT >= 26) {
                m527B.mo1852C(view);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.f498p.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f497o & 7) == 5) {
                    iArr[0] = iArr[0] + this.f498p.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.f497o & 5) == 5) {
                if (!z) {
                    m684q = view.getWidth();
                    i3 = i - m684q;
                }
                i3 = i + m684q;
            } else {
                if (z) {
                    m684q = view.getWidth();
                    i3 = i + m684q;
                }
                i3 = i - m684q;
            }
            m527B.mo1867e(i3);
            m527B.mo1861L(true);
            m527B.mo1869j(i2);
        } else {
            if (this.f501s) {
                m527B.mo1867e(this.f503u);
            }
            if (this.f502t) {
                m527B.mo1869j(this.f504v);
            }
            m527B.mo1856G(mo815p());
        }
        this.f492j.add(new C0112d(m527B, c0116g, this.f500r));
        m527B.show();
        ListView mo562k = m527B.mo562k();
        mo562k.setOnKeyListener(this);
        if (c0112d != null || !this.f506x || c0116g.mo679z() == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) from.inflate(C0851g.f4379n, (ViewGroup) mo562k, false);
        frameLayout.setEnabled(false);
        ((TextView) frameLayout.findViewById(16908310)).setText(c0116g.mo679z());
        mo562k.addHeaderView(frameLayout, null, false);
        m527B.show();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    /* renamed from: a */
    public boolean mo558a() {
        return this.f492j.size() > 0 && this.f492j.get(0).f516a.mo558a();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: b */
    public void mo536b(C0116g c0116g, boolean z) {
        int m528C = m528C(c0116g);
        if (m528C < 0) {
            return;
        }
        int i = m528C + 1;
        if (i < this.f492j.size()) {
            this.f492j.get(i).f517b.mo647e(false);
        }
        C0112d remove = this.f492j.remove(m528C);
        remove.f517b.mo618Q(this);
        if (this.f484B) {
            remove.f516a.mo1318R(null);
            remove.f516a.mo1853D(0);
        }
        remove.f516a.dismiss();
        int size = this.f492j.size();
        this.f500r = size > 0 ? this.f492j.get(size - 1).f518c : m531F();
        if (size != 0) {
            if (!z) {
                return;
            }
            this.f492j.get(0).f517b.mo647e(false);
            return;
        }
        dismiss();
        AbstractC0131m.AbstractC0132a abstractC0132a = this.f507y;
        if (abstractC0132a != null) {
            abstractC0132a.mo339b(c0116g, true);
        }
        ViewTreeObserver viewTreeObserver = this.f508z;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f508z.removeGlobalOnLayoutListener(this.f493k);
            }
            this.f508z = null;
        }
        this.f499q.removeOnAttachStateChangeListener(this.f494l);
        this.f483A.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: c */
    public void mo537c(boolean z) {
        for (C0112d c0112d : this.f492j) {
            AbstractC0128k.m683A(c0112d.mo582a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    public void dismiss() {
        int size = this.f492j.size();
        if (size > 0) {
            C0112d[] c0112dArr = (C0112d[]) this.f492j.toArray(new C0112d[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0112d c0112d = c0112dArr[i];
                if (c0112d.f516a.mo558a()) {
                    c0112d.f516a.dismiss();
                }
            }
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
        this.f507y = abstractC0132a;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: j */
    public void mo561j(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    /* renamed from: k */
    public ListView mo562k() {
        if (this.f492j.isEmpty()) {
            return null;
        }
        List<C0112d> list = this.f492j;
        return list.get(list.size() - 1).mo582a();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: l */
    public boolean mo544l(SubMenuC0140r subMenuC0140r) {
        for (C0112d c0112d : this.f492j) {
            if (subMenuC0140r == c0112d.f517b) {
                c0112d.mo582a().requestFocus();
                return true;
            }
        }
        if (subMenuC0140r.hasVisibleItems()) {
            mo564n(subMenuC0140r);
            AbstractC0131m.AbstractC0132a abstractC0132a = this.f507y;
            if (abstractC0132a != null) {
                abstractC0132a.mo340c(subMenuC0140r);
            }
            return true;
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
        c0116g.mo640c(this, this.f485c);
        if (mo558a()) {
            m533H(c0116g);
        } else {
            this.f491i.add(c0116g);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: o */
    protected boolean mo565o() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0112d c0112d;
        int size = this.f492j.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c0112d = null;
                break;
            }
            c0112d = this.f492j.get(i);
            if (!c0112d.f516a.mo558a()) {
                break;
            }
            i++;
        }
        if (c0112d != null) {
            c0112d.f517b.mo647e(false);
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
        if (this.f498p != view) {
            this.f498p = view;
            this.f497o = C1083e.m6030b(this.f496n, C1132w.m6249B(view));
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0136p
    public void show() {
        if (mo558a()) {
            return;
        }
        for (C0116g c0116g : this.f491i) {
            m533H(c0116g);
        }
        this.f491i.clear();
        View view = this.f498p;
        this.f499q = view;
        if (view == null) {
            return;
        }
        boolean z = this.f508z == null;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        this.f508z = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f493k);
        }
        this.f499q.addOnAttachStateChangeListener(this.f494l);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: t */
    public void mo570t(boolean z) {
        this.f505w = z;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: u */
    public void mo571u(int i) {
        if (this.f496n != i) {
            this.f496n = i;
            this.f497o = C1083e.m6030b(i, C1132w.m6249B(this.f498p));
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: v */
    public void mo572v(int i) {
        this.f501s = true;
        this.f503u = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: w */
    public void mo573w(PopupWindow.OnDismissListener onDismissListener) {
        this.f483A = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: x */
    public void mo574x(boolean z) {
        this.f506x = z;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0128k
    /* renamed from: y */
    public void mo575y(int i) {
        this.f502t = true;
        this.f504v = i;
    }
}
