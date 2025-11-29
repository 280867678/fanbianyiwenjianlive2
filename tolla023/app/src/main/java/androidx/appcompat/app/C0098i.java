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
import p006b.p007a.p014o.Window$CallbackC0914i;
import p006b.p028g.p038l.C1158w;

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
            C0098i.this.m27317A();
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
        public void mo26798b(C0126g c0126g, boolean z) {
            if (this.f359a) {
                return;
            }
            this.f359a = true;
            C0098i.this.f349a.mo26596i();
            Window.Callback callback = C0098i.this.f351c;
            if (callback != null) {
                callback.onPanelClosed(108, c0126g);
            }
            this.f359a = false;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
        /* renamed from: c */
        public boolean mo26797c(C0126g c0126g) {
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
        public boolean mo10181a(C0126g c0126g, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: b */
        public void mo10180b(C0126g c0126g) {
            C0098i c0098i = C0098i.this;
            if (c0098i.f351c != null) {
                if (c0098i.f349a.mo26603b()) {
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
    private class C0103e extends Window$CallbackC0914i {
        public C0103e(Window.Callback callback) {
            super(callback);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return i == 0 ? new View(C0098i.this.f349a.mo26600e()) : super.onCreatePanelView(i);
        }

        @Override // p006b.p007a.p014o.Window$CallbackC0914i, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (onPreparePanel) {
                C0098i c0098i = C0098i.this;
                if (!c0098i.f350b) {
                    c0098i.f349a.mo26602c();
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
    private Menu m27310y() {
        if (!this.f352d) {
            this.f349a.mo26588q(new C0101c(), new C0102d());
            this.f352d = true;
        }
        return this.f349a.mo26592m();
    }

    /* renamed from: A */
    void m27317A() {
        Menu m27310y = m27310y();
        C0126g c0126g = m27310y instanceof C0126g ? (C0126g) m27310y : null;
        if (c0126g != null) {
            c0126g.m27196h0();
        }
        try {
            m27310y.clear();
            if (!this.f351c.onCreatePanelMenu(0, m27310y) || !this.f351c.onPreparePanel(0, null, m27310y)) {
                m27310y.clear();
            }
        } finally {
            if (c0126g != null) {
                c0126g.m27197g0();
            }
        }
    }

    /* renamed from: B */
    public void m27316B(int i, int i2) {
        this.f349a.mo26593l((i & i2) | ((~i2) & this.f349a.mo26584u()));
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: g */
    public boolean mo27315g() {
        return this.f349a.mo26598g();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: h */
    public boolean mo27284h() {
        if (this.f349a.mo26594k()) {
            this.f349a.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: i */
    public void mo27283i(boolean z) {
        if (z == this.f353e) {
            return;
        }
        this.f353e = z;
        int size = this.f354f.size();
        for (int i = 0; i < size; i++) {
            this.f354f.get(i).m27473a(z);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: j */
    public int mo27282j() {
        return this.f349a.mo26584u();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: k */
    public Context mo27281k() {
        return this.f349a.mo26600e();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: l */
    public void mo27280l() {
        this.f349a.mo26587r(8);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: m */
    public boolean mo27314m() {
        this.f349a.mo26586s().removeCallbacks(this.f355g);
        C1158w.m22590f0(this.f349a.mo26586s(), this.f355g);
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: n */
    public void mo27279n(Configuration configuration) {
        super.mo27279n(configuration);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: o */
    public void mo27313o() {
        this.f349a.mo26586s().removeCallbacks(this.f355g);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: p */
    public boolean mo27278p(int i, KeyEvent keyEvent) {
        Menu m27310y = m27310y();
        if (m27310y != null) {
            boolean z = true;
            if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
                z = false;
            }
            m27310y.setQwertyMode(z);
            return m27310y.performShortcut(i, keyEvent, 0);
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: q */
    public boolean mo27312q(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo27311r();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: r */
    public boolean mo27311r() {
        return this.f349a.mo26597h();
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: s */
    public void mo27277s(boolean z) {
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: t */
    public void mo27276t(boolean z) {
        m27316B(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: u */
    public void mo27275u(boolean z) {
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: v */
    public void mo27274v(CharSequence charSequence) {
        this.f349a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0061a
    /* renamed from: w */
    public void mo27273w() {
        this.f349a.mo26587r(0);
    }

    /* renamed from: z */
    public Window.Callback m27309z() {
        return this.f351c;
    }
}
