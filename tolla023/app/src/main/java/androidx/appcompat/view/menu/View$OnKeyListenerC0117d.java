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
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.widget.AbstractC0285w;
import androidx.appcompat.widget.MenuPopupWindow;
import java.util.ArrayList;
import java.util.List;
import p006b.p007a.C0874d;
import p006b.p007a.C0877g;
import p006b.p028g.p038l.C1109e;
import p006b.p028g.p038l.C1158w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.d */
/* loaded from: classes.dex */
public final class View$OnKeyListenerC0117d extends AbstractC0138k implements AbstractC0141m, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: b */
    private static final int f482b = C0877g.f4363g;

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
    private AbstractC0141m.AbstractC0142a f507y;

    /* renamed from: z */
    ViewTreeObserver f508z;

    /* renamed from: i */
    private final List<C0126g> f491i = new ArrayList();

    /* renamed from: j */
    final List<C0122d> f492j = new ArrayList();

    /* renamed from: k */
    final ViewTreeObserver.OnGlobalLayoutListener f493k = new ViewTreeObserver$OnGlobalLayoutListenerC0118a();

    /* renamed from: l */
    private final View.OnAttachStateChangeListener f494l = new View$OnAttachStateChangeListenerC0119b();

    /* renamed from: m */
    private final AbstractC0285w f495m = new C0120c();

    /* renamed from: n */
    private int f496n = 0;

    /* renamed from: o */
    private int f497o = 0;

    /* renamed from: w */
    private boolean f505w = false;

    /* renamed from: r */
    private int f500r = m27242F();

    /* renamed from: h */
    final Handler f490h = new Handler();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.view.menu.d$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC0118a implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC0118a() {
            View$OnKeyListenerC0117d.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!View$OnKeyListenerC0117d.this.mo26535a() || View$OnKeyListenerC0117d.this.f492j.size() <= 0 || View$OnKeyListenerC0117d.this.f492j.get(0).f516a.m26551A()) {
                return;
            }
            View view = View$OnKeyListenerC0117d.this.f499q;
            if (view == null || !view.isShown()) {
                View$OnKeyListenerC0117d.this.dismiss();
                return;
            }
            for (C0122d c0122d : View$OnKeyListenerC0117d.this.f492j) {
                c0122d.f516a.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.view.menu.d$b */
    /* loaded from: classes.dex */
    public class View$OnAttachStateChangeListenerC0119b implements View.OnAttachStateChangeListener {
        View$OnAttachStateChangeListenerC0119b() {
            View$OnKeyListenerC0117d.this = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = View$OnKeyListenerC0117d.this.f508z;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    View$OnKeyListenerC0117d.this.f508z = view.getViewTreeObserver();
                }
                View$OnKeyListenerC0117d view$OnKeyListenerC0117d = View$OnKeyListenerC0117d.this;
                view$OnKeyListenerC0117d.f508z.removeGlobalOnLayoutListener(view$OnKeyListenerC0117d.f493k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.view.menu.d$c */
    /* loaded from: classes.dex */
    public class C0120c implements AbstractC0285w {

        /* renamed from: androidx.appcompat.view.menu.d$c$a */
        /* loaded from: classes.dex */
        class RunnableC0121a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0122d f512a;

            /* renamed from: b */
            final /* synthetic */ MenuItem f513b;

            /* renamed from: c */
            final /* synthetic */ C0126g f514c;

            RunnableC0121a(C0122d c0122d, MenuItem menuItem, C0126g c0126g) {
                C0120c.this = r1;
                this.f512a = c0122d;
                this.f513b = menuItem;
                this.f514c = c0126g;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0122d c0122d = this.f512a;
                if (c0122d != null) {
                    View$OnKeyListenerC0117d.this.f484B = true;
                    c0122d.f517b.m27201e(false);
                    View$OnKeyListenerC0117d.this.f484B = false;
                }
                if (!this.f513b.isEnabled() || !this.f513b.hasSubMenu()) {
                    return;
                }
                this.f514c.m27220N(this.f513b, 4);
            }
        }

        C0120c() {
            View$OnKeyListenerC0117d.this = r1;
        }

        @Override // androidx.appcompat.widget.AbstractC0285w
        /* renamed from: d */
        public void mo26515d(C0126g c0126g, MenuItem menuItem) {
            C0122d c0122d = null;
            View$OnKeyListenerC0117d.this.f490h.removeCallbacksAndMessages(null);
            int size = View$OnKeyListenerC0117d.this.f492j.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (c0126g == View$OnKeyListenerC0117d.this.f492j.get(i).f517b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            if (i2 < View$OnKeyListenerC0117d.this.f492j.size()) {
                c0122d = View$OnKeyListenerC0117d.this.f492j.get(i2);
            }
            View$OnKeyListenerC0117d.this.f490h.postAtTime(new RunnableC0121a(c0122d, menuItem, c0126g), c0126g, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.AbstractC0285w
        /* renamed from: g */
        public void mo26514g(C0126g c0126g, MenuItem menuItem) {
            View$OnKeyListenerC0117d.this.f490h.removeCallbacksAndMessages(c0126g);
        }
    }

    /* renamed from: androidx.appcompat.view.menu.d$d */
    /* loaded from: classes.dex */
    public static class C0122d {

        /* renamed from: a */
        public final MenuPopupWindow f516a;

        /* renamed from: b */
        public final C0126g f517b;

        /* renamed from: c */
        public final int f518c;

        public C0122d(MenuPopupWindow menuPopupWindow, C0126g c0126g, int i) {
            this.f516a = menuPopupWindow;
            this.f517b = c0126g;
            this.f518c = i;
        }

        /* renamed from: a */
        public ListView m27239a() {
            return this.f516a.mo26529k();
        }
    }

    public View$OnKeyListenerC0117d(Context context, View view, int i, int i2, boolean z) {
        this.f485c = context;
        this.f498p = view;
        this.f487e = i;
        this.f488f = i2;
        this.f489g = z;
        Resources resources = context.getResources();
        this.f486d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C0874d.f4254d));
    }

    /* renamed from: B */
    private MenuPopupWindow m27246B() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f485c, null, this.f487e, this.f488f);
        menuPopupWindow.m26990S(this.f495m);
        menuPopupWindow.m26541K(this);
        menuPopupWindow.m26542J(this);
        menuPopupWindow.m26549C(this.f498p);
        menuPopupWindow.m26546F(this.f497o);
        menuPopupWindow.m26543I(true);
        menuPopupWindow.m26544H(2);
        return menuPopupWindow;
    }

    /* renamed from: C */
    private int m27245C(C0126g c0126g) {
        int size = this.f492j.size();
        for (int i = 0; i < size; i++) {
            if (c0126g == this.f492j.get(i).f517b) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: D */
    private MenuItem m27244D(C0126g c0126g, C0126g c0126g2) {
        int size = c0126g.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = c0126g.getItem(i);
            if (item.hasSubMenu() && c0126g2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* renamed from: E */
    private View m27243E(C0122d c0122d, C0126g c0126g) {
        C0125f c0125f;
        int i;
        int firstVisiblePosition;
        MenuItem m27244D = m27244D(c0122d.f517b, c0126g);
        if (m27244D == null) {
            return null;
        }
        ListView m27239a = c0122d.m27239a();
        ListAdapter adapter = m27239a.getAdapter();
        int i2 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i = headerViewListAdapter.getHeadersCount();
            c0125f = (C0125f) headerViewListAdapter.getWrappedAdapter();
        } else {
            c0125f = (C0125f) adapter;
            i = 0;
        }
        int count = c0125f.getCount();
        while (true) {
            if (i2 >= count) {
                i2 = -1;
                break;
            } else if (m27244D == c0125f.getItem(i2)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1 || (firstVisiblePosition = (i2 + i) - m27239a.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= m27239a.getChildCount()) {
            return null;
        }
        return m27239a.getChildAt(firstVisiblePosition);
    }

    /* renamed from: F */
    private int m27242F() {
        return C1158w.m22644B(this.f498p) == 1 ? 0 : 1;
    }

    /* renamed from: G */
    private int m27241G(int i) {
        List<C0122d> list = this.f492j;
        ListView m27239a = list.get(list.size() - 1).m27239a();
        int[] iArr = new int[2];
        m27239a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f499q.getWindowVisibleDisplayFrame(rect);
        return this.f500r == 1 ? (iArr[0] + m27239a.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    /* renamed from: H */
    private void m27240H(C0126g c0126g) {
        C0122d c0122d;
        View view;
        int i;
        int i2;
        int i3;
        LayoutInflater from = LayoutInflater.from(this.f485c);
        C0125f c0125f = new C0125f(c0126g, from, this.f489g, f482b);
        if (!mo26535a() && this.f505w) {
            c0125f.m27229d(true);
        } else if (mo26535a()) {
            c0125f.m27229d(AbstractC0138k.m27144z(c0126g));
        }
        int m27146q = AbstractC0138k.m27146q(c0125f, null, this.f485c, this.f486d);
        MenuPopupWindow m27246B = m27246B();
        m27246B.mo26527o(c0125f);
        m27246B.m26547E(m27146q);
        m27246B.m26546F(this.f497o);
        if (this.f492j.size() > 0) {
            List<C0122d> list = this.f492j;
            c0122d = list.get(list.size() - 1);
            view = m27243E(c0122d, c0126g);
        } else {
            c0122d = null;
            view = null;
        }
        if (view != null) {
            m27246B.m26989T(false);
            m27246B.m26992Q(null);
            int m27241G = m27241G(m27146q);
            boolean z = m27241G == 1;
            this.f500r = m27241G;
            if (Build.VERSION.SDK_INT >= 26) {
                m27246B.m26549C(view);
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
                    m27146q = view.getWidth();
                    i3 = i - m27146q;
                }
                i3 = i + m27146q;
            } else {
                if (z) {
                    m27146q = view.getWidth();
                    i3 = i + m27146q;
                }
                i3 = i - m27146q;
            }
            m27246B.m26532e(i3);
            m27246B.m26540L(true);
            m27246B.m26530j(i2);
        } else {
            if (this.f501s) {
                m27246B.m26532e(this.f503u);
            }
            if (this.f502t) {
                m27246B.m26530j(this.f504v);
            }
            m27246B.m26545G(m27147p());
        }
        this.f492j.add(new C0122d(m27246B, c0126g, this.f500r));
        m27246B.show();
        ListView mo26529k = m27246B.mo26529k();
        mo26529k.setOnKeyListener(this);
        if (c0122d != null || !this.f506x || c0126g.m27180z() == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) from.inflate(C0877g.f4370n, (ViewGroup) mo26529k, false);
        frameLayout.setEnabled(false);
        ((TextView) frameLayout.findViewById(16908310)).setText(c0126g.m27180z());
        mo26529k.addHeaderView(frameLayout, null, false);
        m27246B.show();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    /* renamed from: a */
    public boolean mo26535a() {
        return this.f492j.size() > 0 && this.f492j.get(0).f516a.mo26535a();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: b */
    public void mo10294b(C0126g c0126g, boolean z) {
        int m27245C = m27245C(c0126g);
        if (m27245C < 0) {
            return;
        }
        int i = m27245C + 1;
        if (i < this.f492j.size()) {
            this.f492j.get(i).f517b.m27201e(false);
        }
        C0122d remove = this.f492j.remove(m27245C);
        remove.f517b.m27217Q(this);
        if (this.f484B) {
            remove.f516a.m26991R(null);
            remove.f516a.m26548D(0);
        }
        remove.f516a.dismiss();
        int size = this.f492j.size();
        this.f500r = size > 0 ? this.f492j.get(size - 1).f518c : m27242F();
        if (size != 0) {
            if (!z) {
                return;
            }
            this.f492j.get(0).f517b.m27201e(false);
            return;
        }
        dismiss();
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f507y;
        if (abstractC0142a != null) {
            abstractC0142a.mo26798b(c0126g, true);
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

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: c */
    public void mo10293c(boolean z) {
        for (C0122d c0122d : this.f492j) {
            AbstractC0138k.m27149A(c0122d.m27239a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    public void dismiss() {
        int size = this.f492j.size();
        if (size > 0) {
            C0122d[] c0122dArr = (C0122d[]) this.f492j.toArray(new C0122d[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0122d c0122d = c0122dArr[i];
                if (c0122d.f516a.mo26535a()) {
                    c0122d.f516a.dismiss();
                }
            }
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
        this.f507y = abstractC0142a;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: j */
    public void mo10287j(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    /* renamed from: k */
    public ListView mo26529k() {
        if (this.f492j.isEmpty()) {
            return null;
        }
        List<C0122d> list = this.f492j;
        return list.get(list.size() - 1).m27239a();
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: l */
    public boolean mo10285l(SubMenuC0150r subMenuC0150r) {
        for (C0122d c0122d : this.f492j) {
            if (subMenuC0150r == c0122d.f517b) {
                c0122d.m27239a().requestFocus();
                return true;
            }
        }
        if (subMenuC0150r.hasVisibleItems()) {
            mo27128n(subMenuC0150r);
            AbstractC0141m.AbstractC0142a abstractC0142a = this.f507y;
            if (abstractC0142a != null) {
                abstractC0142a.mo26797c(subMenuC0150r);
            }
            return true;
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
        c0126g.m27205c(this, this.f485c);
        if (mo26535a()) {
            m27240H(c0126g);
        } else {
            this.f491i.add(c0126g);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: o */
    protected boolean mo27148o() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0122d c0122d;
        int size = this.f492j.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c0122d = null;
                break;
            }
            c0122d = this.f492j.get(i);
            if (!c0122d.f516a.mo26535a()) {
                break;
            }
            i++;
        }
        if (c0122d != null) {
            c0122d.f517b.m27201e(false);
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
        if (this.f498p != view) {
            this.f498p = view;
            this.f497o = C1109e.m22842b(this.f496n, C1158w.m22644B(view));
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0146p
    public void show() {
        if (mo26535a()) {
            return;
        }
        for (C0126g c0126g : this.f491i) {
            m27240H(c0126g);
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

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: t */
    public void mo27126t(boolean z) {
        this.f505w = z;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: u */
    public void mo27125u(int i) {
        if (this.f496n != i) {
            this.f496n = i;
            this.f497o = C1109e.m22842b(i, C1158w.m22644B(this.f498p));
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: v */
    public void mo27124v(int i) {
        this.f501s = true;
        this.f503u = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: w */
    public void mo27123w(PopupWindow.OnDismissListener onDismissListener) {
        this.f483A = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: x */
    public void mo27122x(boolean z) {
        this.f506x = z;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0138k
    /* renamed from: y */
    public void mo27121y(int i) {
        this.f502t = true;
        this.f504v = i;
    }
}
