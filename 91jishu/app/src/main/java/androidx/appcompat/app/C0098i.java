package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AbstractC0061a;
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.widget.AbstractC0267q;
import androidx.appcompat.widget.C0244h0;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import p006b.p007a.p014o.Window$CallbackC0906i;
import p006b.p028g.p038l.C1150w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.app.i */
/* loaded from: classes.dex */
public class C0098i extends AbstractC0061a {

    /* renamed from: a */
    AbstractC0267q f349a;

    /* renamed from: b */
    boolean f350b;

    /* renamed from: c */
    Window.Callback f351c;

    /* renamed from: d */
    private boolean f352d;

    /* renamed from: e */
    private boolean f353e;

    /* renamed from: f */
    private ArrayList<AbstractC0061a.AbstractC0063b> f354f = new ArrayList<>();

    /* renamed from: g */
    private final Runnable f355g = new RunnableC0099a();

    /* renamed from: h */
    private final Toolbar.AbstractC0213f f356h;

    /* renamed from: androidx.appcompat.app.i$a */
    /* loaded from: classes.dex */
    class RunnableC0099a implements Runnable {
        RunnableC0099a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0098i.this.m26282A();
        }
    }

    /* renamed from: androidx.appcompat.app.i$b */
    /* loaded from: classes.dex */
    class C0100b implements Toolbar.AbstractC0213f {
        C0100b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.AbstractC0213f
        public boolean onMenuItemClick(MenuItem menuItem) {
            return C0098i.this.f351c.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.i$c */
    /* loaded from: classes.dex */
    public final class C0101c implements AbstractC0141m.AbstractC0142a {

        /* renamed from: a */
        private boolean f359a;

        C0101c() {
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
        /* renamed from: b */
        public void mo25763b(C0126g c0126g, boolean z) {
            if (this.f359a) {
                return;
            }
            this.f359a = true;
            C0098i.this.f349a.mo25561i();
            Window.Callback callback = C0098i.this.f351c;
            if (callback != null) {
                callback.onPanelClosed(108, c0126g);
            }
            this.f359a = false;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
        /* renamed from: c */
        public boolean mo25762c(C0126g c0126g) {
            Window.Callback callback = C0098i.this.f351c;
            if (callback != null) {
                callback.onMenuOpened(108, c0126g);
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.i$d */
    /* loaded from: classes.dex */
    public final class C0102d implements C0126g.AbstractC0127a {
        C0102d() {
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: a */
        public boolean mo9271a(C0126g c0126g, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: b */
        public void mo9270b(C0126g c0126g) {
            C0098i c0098i = C0098i.this;
            if (c0098i.f351c != null) {
                if (c0098i.f349a.mo25568b()) {
                    C0098i.this.f351c.onPanelClosed(108, c0126g);
                } else if (!C0098i.this.f351c.onPreparePanel(0, null, c0126g)) {
                } else {
                    C0098i.this.f351c.onMenuOpened(108, c0126g);
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.app.i$e */
    /* loaded from: classes.dex */
    private class C0103e extends Window$CallbackC0906i {
        public C0103e(Window.Callback callback) {
            super(callback);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0906i, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return i == 0 ? new View(C0098i.this.f349a.mo25565e()) : super.onCreatePanelView(i);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0906i, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (onPreparePanel) {
                C0098i c0098i = C0098i.this;
                if (!c0098i.f350b) {
                    c0098i.f349a.mo25567c();
                    C0098i.this.f350b = true;
                }
            }
            return onPreparePanel;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0098i(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        C0100b c0100b = new C0100b();
        this.f356h = c0100b;
        this.f349a = new C0244h0(toolbar, false);
        C0103e c0103e = new C0103e(callback);
        this.f351c = c0103e;
        this.f349a.setWindowCallback(c0103e);
        toolbar.setOnMenuItemClickListener(c0100b);
        this.f349a.setWindowTitle(charSequence);
    }

    /* renamed from: y */
    private Menu m26275y() {
        if (!this.f352d) {
            this.f349a.mo25553q(new C0101c(), new C0102d());
            this.f352d = true;
        }
        return this.f349a.mo25557m();
    }

    /* renamed from: A */
    void m26282A() {
        Menu m26275y = m26275y();
        C0126g c0126g = m26275y instanceof C0126g ? (C0126g) m26275y : null;
        if (c0126g != null) {
            c0126g.m26161h0();
        }
        try {
            m26275y.clear();
            if (!this.f351c.onCreatePanelMenu(0, m26275y) || !this.f351c.onPreparePanel(0, null, m26275y)) {
                m26275y.clear();
            }
        } finally {
            if (c0126g != null) {
                c0126g.m26162g0();
            }
        }
    }

    /* renamed from: B */
    public void m26281B(int i, int i2) {
        this.f349a.mo25558l((i & i2) | ((~i2) & this.f349a.mo25549u()));
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: g */
    public boolean mo26280g() {
        return this.f349a.mo25563g();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: h */
    public boolean mo26249h() {
        if (this.f349a.mo25559k()) {
            this.f349a.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: i */
    public void mo26248i(boolean z) {
        if (z == this.f353e) {
            return;
        }
        this.f353e = z;
        int size = this.f354f.size();
        for (int i = 0; i < size; i++) {
            this.f354f.get(i).m26438a(z);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: j */
    public int mo26247j() {
        return this.f349a.mo25549u();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: k */
    public Context mo26246k() {
        return this.f349a.mo25565e();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: l */
    public void mo26245l() {
        this.f349a.mo25552r(8);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: m */
    public boolean mo26279m() {
        this.f349a.mo25551s().removeCallbacks(this.f355g);
        C1150w.m21545f0(this.f349a.mo25551s(), this.f355g);
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: n */
    public void mo26244n(Configuration configuration) {
        super.mo26244n(configuration);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: o */
    public void mo26278o() {
        this.f349a.mo25551s().removeCallbacks(this.f355g);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: p */
    public boolean mo26243p(int i, KeyEvent keyEvent) {
        Menu m26275y = m26275y();
        if (m26275y != null) {
            boolean z = true;
            if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
                z = false;
            }
            m26275y.setQwertyMode(z);
            return m26275y.performShortcut(i, keyEvent, 0);
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: q */
    public boolean mo26277q(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo26276r();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: r */
    public boolean mo26276r() {
        return this.f349a.mo25562h();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: s */
    public void mo26242s(boolean z) {
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: t */
    public void mo26241t(boolean z) {
        m26281B(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: u */
    public void mo26240u(boolean z) {
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: v */
    public void mo26239v(CharSequence charSequence) {
        this.f349a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: w */
    public void mo26238w() {
        this.f349a.mo25552r(0);
    }

    /* renamed from: z */
    public Window.Callback m26274z() {
        return this.f351c;
    }
}
