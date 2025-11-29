package android.support.p036v7.app;

import android.content.Context;
import android.content.res.Configuration;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.app.ActionBar;
import android.support.p036v7.view.WindowCallbackWrapper;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.view.menu.MenuPresenter;
import android.support.p036v7.widget.DecorToolbar;
import android.support.p036v7.widget.Toolbar;
import android.support.p036v7.widget.ToolbarWidgetWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;

/* renamed from: android.support.v7.app.i */
/* loaded from: classes.dex */
class ToolbarActionBar extends ActionBar {

    /* renamed from: a */
    DecorToolbar f2878a;

    /* renamed from: b */
    boolean f2879b;

    /* renamed from: c */
    Window.Callback f2880c;

    /* renamed from: d */
    private boolean f2881d;

    /* renamed from: e */
    private boolean f2882e;

    /* renamed from: f */
    private ArrayList<ActionBar.AbstractC0538b> f2883f = new ArrayList<>();

    /* renamed from: g */
    private final Runnable f2884g = new Runnable() { // from class: android.support.v7.app.i.1
        @Override // java.lang.Runnable
        public void run() {
            ToolbarActionBar.this.m23232i();
        }
    };

    /* renamed from: h */
    private final Toolbar.AbstractC0714c f2885h = new Toolbar.AbstractC0714c() { // from class: android.support.v7.app.i.2
        @Override // android.support.p036v7.widget.Toolbar.AbstractC0714c
        /* renamed from: a */
        public boolean mo22432a(MenuItem menuItem) {
            return ToolbarActionBar.this.f2880c.onMenuItemSelected(0, menuItem);
        }
    };

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: c */
    public void mo23208c(boolean z) {
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: e */
    public void mo23206e(boolean z) {
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: f */
    public void mo23204f(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ToolbarActionBar(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        this.f2878a = new ToolbarWidgetWrapper(toolbar, false);
        this.f2880c = new C0565c(callback);
        this.f2878a.mo21984a(this.f2880c);
        toolbar.setOnMenuItemClickListener(this.f2885h);
        this.f2878a.mo21983a(charSequence);
    }

    /* renamed from: h */
    public Window.Callback m23233h() {
        return this.f2880c;
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public void mo23221a(float f) {
        ViewCompat.m23700a(this.f2878a.mo21992a(), f);
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: b */
    public Context mo23211b() {
        return this.f2878a.mo21981b();
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public void mo23220a(int i) {
        this.f2878a.mo21971d(i);
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public void mo23217a(Configuration configuration) {
        super.mo23217a(configuration);
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public void mo23214a(CharSequence charSequence) {
        this.f2878a.mo21983a(charSequence);
    }

    /* renamed from: a */
    public void m23239a(int i, int i2) {
        this.f2878a.mo21975c((i & i2) | ((~i2) & this.f2878a.mo21956o()));
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public void mo23213a(boolean z) {
        m23239a(z ? 4 : 0, 4);
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: b */
    public void mo23209b(boolean z) {
        m23239a(z ? 8 : 0, 8);
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public int mo23222a() {
        return this.f2878a.mo21956o();
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: c */
    public boolean mo23237c() {
        return this.f2878a.mo21960k();
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: d */
    public boolean mo23236d() {
        return this.f2878a.mo21959l();
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: e */
    public boolean mo23235e() {
        this.f2878a.mo21992a().removeCallbacks(this.f2884g);
        ViewCompat.m23686a(this.f2878a.mo21992a(), this.f2884g);
        return true;
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: f */
    public boolean mo23205f() {
        if (!this.f2878a.mo21976c()) {
            return false;
        }
        this.f2878a.mo21972d();
        return true;
    }

    /* renamed from: i */
    void m23232i() {
        Menu j = m23231j();
        MenuBuilder hVar = j instanceof MenuBuilder ? (MenuBuilder) j : null;
        if (hVar != null) {
            hVar.m22982h();
        }
        try {
            j.clear();
            if (!this.f2880c.onCreatePanelMenu(0, j) || !this.f2880c.onPreparePanel(0, null, j)) {
                j.clear();
            }
        } finally {
            if (hVar != null) {
                hVar.m22981i();
            }
        }
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public boolean mo23238a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo23237c();
        }
        return true;
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: a */
    public boolean mo23218a(int i, KeyEvent keyEvent) {
        Menu j = m23231j();
        if (j == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        j.setQwertyMode(z);
        return j.performShortcut(i, keyEvent, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: g */
    public void mo23234g() {
        this.f2878a.mo21992a().removeCallbacks(this.f2884g);
    }

    @Override // android.support.p036v7.app.ActionBar
    /* renamed from: g */
    public void mo23203g(boolean z) {
        if (z != this.f2882e) {
            this.f2882e = z;
            int size = this.f2883f.size();
            for (int i = 0; i < size; i++) {
                this.f2883f.get(i).m23358a(z);
            }
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: android.support.v7.app.i$c */
    /* loaded from: classes.dex */
    private class C0565c extends WindowCallbackWrapper {
        public C0565c(Window.Callback callback) {
            super(callback);
        }

        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (onPreparePanel && !ToolbarActionBar.this.f2879b) {
                ToolbarActionBar.this.f2878a.mo21958m();
                ToolbarActionBar.this.f2879b = true;
            }
            return onPreparePanel;
        }

        @Override // android.support.p036v7.view.WindowCallbackWrapper, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            if (i == 0) {
                return new View(ToolbarActionBar.this.f2878a.mo21981b());
            }
            return super.onCreatePanelView(i);
        }
    }

    /* renamed from: j */
    private Menu m23231j() {
        if (!this.f2881d) {
            this.f2878a.mo21988a(new C0563a(), new C0564b());
            this.f2881d = true;
        }
        return this.f2878a.mo21954q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarActionBar.java */
    /* renamed from: android.support.v7.app.i$a */
    /* loaded from: classes.dex */
    public final class C0563a implements MenuPresenter.AbstractC0614a {

        /* renamed from: b */
        private boolean f2889b;

        C0563a() {
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
        /* renamed from: a */
        public boolean mo21854a(MenuBuilder hVar) {
            if (ToolbarActionBar.this.f2880c == null) {
                return false;
            }
            ToolbarActionBar.this.f2880c.onMenuOpened(108, hVar);
            return true;
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
        /* renamed from: a */
        public void mo21853a(MenuBuilder hVar, boolean z) {
            if (!this.f2889b) {
                this.f2889b = true;
                ToolbarActionBar.this.f2878a.mo21957n();
                if (ToolbarActionBar.this.f2880c != null) {
                    ToolbarActionBar.this.f2880c.onPanelClosed(108, hVar);
                }
                this.f2889b = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarActionBar.java */
    /* renamed from: android.support.v7.app.i$b */
    /* loaded from: classes.dex */
    public final class C0564b implements MenuBuilder.AbstractC0605a {
        @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0605a
        /* renamed from: a */
        public boolean mo22839a(MenuBuilder hVar, MenuItem menuItem) {
            return false;
        }

        C0564b() {
        }

        @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0605a
        /* renamed from: a */
        public void mo22840a(MenuBuilder hVar) {
            if (ToolbarActionBar.this.f2880c == null) {
                return;
            }
            if (ToolbarActionBar.this.f2878a.mo21962i()) {
                ToolbarActionBar.this.f2880c.onPanelClosed(108, hVar);
            } else if (ToolbarActionBar.this.f2880c.onPreparePanel(0, null, hVar)) {
                ToolbarActionBar.this.f2880c.onMenuOpened(108, hVar);
            }
        }
    }
}
