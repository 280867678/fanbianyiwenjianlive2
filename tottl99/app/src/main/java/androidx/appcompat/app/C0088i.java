package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AbstractC0051a;
import androidx.appcompat.view.menu.AbstractC0131m;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.widget.AbstractC0256q;
import androidx.appcompat.widget.C0233h0;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import p006b.p007a.p014o.Window$CallbackC0888i;
import p006b.p028g.p038l.C1132w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.app.i */
/* loaded from: classes.dex */
public class C0088i extends AbstractC0051a {

    /* renamed from: a */
    AbstractC0256q f349a;

    /* renamed from: b */
    boolean f350b;

    /* renamed from: c */
    Window.Callback f351c;

    /* renamed from: d */
    private boolean f352d;

    /* renamed from: e */
    private boolean f353e;

    /* renamed from: f */
    private ArrayList<AbstractC0051a.AbstractC0053b> f354f = new ArrayList<>();

    /* renamed from: g */
    private final Runnable f355g = new RunnableC0089a();

    /* renamed from: h */
    private final Toolbar.AbstractC0202f f356h;

    /* renamed from: androidx.appcompat.app.i$a */
    /* loaded from: classes.dex */
    class RunnableC0089a implements Runnable {
        RunnableC0089a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0088i.this.mo400A();
        }
    }

    /* renamed from: androidx.appcompat.app.i$b */
    /* loaded from: classes.dex */
    class C0090b implements Toolbar.AbstractC0202f {
        C0090b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.AbstractC0202f
        public boolean onMenuItemClick(MenuItem menuItem) {
            return C0088i.this.f351c.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.i$c */
    /* loaded from: classes.dex */
    public final class C0091c implements AbstractC0131m.AbstractC0132a {

        /* renamed from: a */
        private boolean f359a;

        C0091c() {
        }

        @Override // androidx.appcompat.view.menu.AbstractC0131m.AbstractC0132a
        /* renamed from: b */
        public void mo339b(C0116g c0116g, boolean z) {
            if (this.f359a) {
                return;
            }
            this.f359a = true;
            C0088i.this.f349a.mo1737i();
            Window.Callback callback = C0088i.this.f351c;
            if (callback != null) {
                callback.onPanelClosed(108, c0116g);
            }
            this.f359a = false;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0131m.AbstractC0132a
        /* renamed from: c */
        public boolean mo340c(C0116g c0116g) {
            Window.Callback callback = C0088i.this.f351c;
            if (callback != null) {
                callback.onMenuOpened(108, c0116g);
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.i$d */
    /* loaded from: classes.dex */
    public final class C0092d implements C0116g.AbstractC0117a {
        C0092d() {
        }

        @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
        /* renamed from: a */
        public boolean mo312a(C0116g c0116g, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
        /* renamed from: b */
        public void mo313b(C0116g c0116g) {
            C0088i c0088i = C0088i.this;
            if (c0088i.f351c != null) {
                if (c0088i.f349a.mo1728b()) {
                    C0088i.this.f351c.onPanelClosed(108, c0116g);
                } else if (!C0088i.this.f351c.onPreparePanel(0, null, c0116g)) {
                } else {
                    C0088i.this.f351c.onMenuOpened(108, c0116g);
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.app.i$e */
    /* loaded from: classes.dex */
    private class C0093e extends Window$CallbackC0888i {
        public C0093e(Window.Callback callback) {
            super(callback);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return i == 0 ? new View(C0088i.this.f349a.mo1732e()) : super.onCreatePanelView(i);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0888i, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (onPreparePanel) {
                C0088i c0088i = C0088i.this;
                if (!c0088i.f350b) {
                    c0088i.f349a.mo1729c();
                    C0088i.this.f350b = true;
                }
            }
            return onPreparePanel;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0088i(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        C0090b c0090b = new C0090b();
        this.f356h = c0090b;
        this.f349a = new C0233h0(toolbar, false);
        C0093e c0093e = new C0093e(callback);
        this.f351c = c0093e;
        this.f349a.setWindowCallback(c0093e);
        toolbar.setOnMenuItemClickListener(c0090b);
        this.f349a.setWindowTitle(charSequence);
    }

    /* renamed from: y */
    private Menu m389y() {
        if (!this.f352d) {
            this.f349a.mo1745q(new C0091c(), new C0092d());
            this.f352d = true;
        }
        return this.f349a.mo1741m();
    }

    /* renamed from: A */
    void mo400A() {
        Menu m389y = m389y();
        C0116g c0116g = m389y instanceof C0116g ? (C0116g) m389y : null;
        if (c0116g != null) {
            c0116g.mo654h0();
        }
        try {
            m389y.clear();
            if (!this.f351c.onCreatePanelMenu(0, m389y) || !this.f351c.onPreparePanel(0, null, m389y)) {
                m389y.clear();
            }
        } finally {
            if (c0116g != null) {
                c0116g.mo651g0();
            }
        }
    }

    /* renamed from: B */
    public void mo401B(int i, int i2) {
        this.f349a.mo1740l((i & i2) | ((~i2) & this.f349a.mo1753u()));
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: g */
    public boolean mo225g() {
        return this.f349a.mo1734g();
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: h */
    public boolean mo226h() {
        if (this.f349a.mo1739k()) {
            this.f349a.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: i */
    public void mo227i(boolean z) {
        if (z == this.f353e) {
            return;
        }
        this.f353e = z;
        int size = this.f354f.size();
        for (int i = 0; i < size; i++) {
            this.f354f.get(i).mo243a(z);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: j */
    public int mo228j() {
        return this.f349a.mo1753u();
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: k */
    public Context mo229k() {
        return this.f349a.mo1732e();
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: l */
    public void mo230l() {
        this.f349a.mo1746r(8);
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: m */
    public boolean mo231m() {
        this.f349a.mo1747s().removeCallbacks(this.f355g);
        C1132w.m6303f0(this.f349a.mo1747s(), this.f355g);
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: n */
    public void mo232n(Configuration configuration) {
        super.mo232n(configuration);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: o */
    public void mo233o() {
        this.f349a.mo1747s().removeCallbacks(this.f355g);
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: p */
    public boolean mo234p(int i, KeyEvent keyEvent) {
        Menu m389y = m389y();
        if (m389y != null) {
            boolean z = true;
            if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
                z = false;
            }
            m389y.setQwertyMode(z);
            return m389y.performShortcut(i, keyEvent, 0);
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: q */
    public boolean mo235q(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo236r();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: r */
    public boolean mo236r() {
        return this.f349a.mo1736h();
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: s */
    public void mo237s(boolean z) {
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: t */
    public void mo238t(boolean z) {
        mo401B(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: u */
    public void mo239u(boolean z) {
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: v */
    public void mo240v(CharSequence charSequence) {
        this.f349a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0051a
    /* renamed from: w */
    public void mo241w() {
        this.f349a.mo1746r(0);
    }

    /* renamed from: z */
    public Window.Callback mo402z() {
        return this.f351c;
    }
}
