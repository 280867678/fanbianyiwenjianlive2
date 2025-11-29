package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ToolbarWidgetWrapper;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ToolbarActionBar extends ActionBar {

    /* renamed from: a */
    public DecorToolbar f345a;

    /* renamed from: b */
    public boolean f346b;

    /* renamed from: c */
    public Window.Callback f347c;

    /* renamed from: d */
    public boolean f348d;

    /* renamed from: e */
    public boolean f349e;

    /* renamed from: f */
    public ArrayList<ActionBar.OnMenuVisibilityListener> f350f = new ArrayList<>();

    /* renamed from: g */
    public final Runnable f351g = new Runnable() { // from class: androidx.appcompat.app.ToolbarActionBar.1
        @Override // java.lang.Runnable
        public void run() {
            ToolbarActionBar.this.m42528p();
        }
    };

    /* renamed from: h */
    public final Toolbar.OnMenuItemClickListener f352h = new Toolbar.OnMenuItemClickListener() { // from class: androidx.appcompat.app.ToolbarActionBar.2
        @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return ToolbarActionBar.this.f347c.onMenuItemSelected(0, menuItem);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class MenuBuilderCallback implements MenuBuilder.Callback {
        public MenuBuilderCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* renamed from: a */
        public void mo20410a(@NonNull MenuBuilder menuBuilder) {
            ToolbarActionBar toolbarActionBar = ToolbarActionBar.this;
            if (toolbarActionBar.f347c == null) {
                return;
            }
            if (toolbarActionBar.f345a.mo41604e()) {
                ToolbarActionBar.this.f347c.onPanelClosed(108, menuBuilder);
            } else if (ToolbarActionBar.this.f347c.onPreparePanel(0, null, menuBuilder)) {
                ToolbarActionBar.this.f347c.onMenuOpened(108, menuBuilder);
            }
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* renamed from: a */
        public boolean mo20409a(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    private class ToolbarCallbackWrapper extends WindowCallbackWrapper {
        public ToolbarCallbackWrapper(Window.Callback callback) {
            super(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            if (i == 0) {
                return new View(ToolbarActionBar.this.f345a.mo41610c());
            }
            return super.onCreatePanelView(i);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (onPreparePanel) {
                ToolbarActionBar toolbarActionBar = ToolbarActionBar.this;
                if (!toolbarActionBar.f346b) {
                    toolbarActionBar.f345a.mo41603f();
                    ToolbarActionBar.this.f346b = true;
                }
            }
            return onPreparePanel;
        }
    }

    public ToolbarActionBar(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        this.f345a = new ToolbarWidgetWrapper(toolbar, false);
        this.f347c = new ToolbarCallbackWrapper(callback);
        this.f345a.setWindowCallback(this.f347c);
        toolbar.setOnMenuItemClickListener(this.f352h);
        this.f345a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo42516a(Configuration configuration) {
        super.mo42516a(configuration);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo42510b(int i) {
        this.f345a.mo41614b(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo42507c(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo42506d(boolean z) {
        m42536a(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo42505e(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public boolean mo42534e() {
        return this.f345a.mo41615b();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public boolean mo42504f() {
        if (!this.f345a.mo41601h()) {
            return false;
        }
        this.f345a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public int mo42502g() {
        return this.f345a.mo41595n();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public Context mo42500h() {
        return this.f345a.mo41610c();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo42498i() {
        this.f345a.setVisibility(8);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public boolean mo42533j() {
        this.f345a.mo41598k().removeCallbacks(this.f351g);
        ViewCompat.m39631a(this.f345a.mo41598k(), this.f351g);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public void mo42532k() {
        this.f345a.mo41598k().removeCallbacks(this.f351g);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: l */
    public boolean mo42531l() {
        return this.f345a.mo41607d();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: m */
    public void mo42493m() {
        this.f345a.setVisibility(0);
    }

    /* renamed from: n */
    public final Menu m42530n() {
        if (!this.f348d) {
            this.f345a.mo41619a(new ActionMenuPresenterCallback(), new MenuBuilderCallback());
            this.f348d = true;
        }
        return this.f345a.mo41600i();
    }

    /* renamed from: o */
    public Window.Callback m42529o() {
        return this.f347c;
    }

    /* renamed from: p */
    public void m42528p() {
        Menu n = m42530n();
        MenuBuilder menuBuilder = n instanceof MenuBuilder ? (MenuBuilder) n : null;
        if (menuBuilder != null) {
            menuBuilder.m42261s();
        }
        try {
            n.clear();
            if (!this.f347c.onCreatePanelMenu(0, n) || !this.f347c.onPreparePanel(0, null, n)) {
                n.clear();
            }
        } finally {
            if (menuBuilder != null) {
                menuBuilder.m42262r();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class ActionMenuPresenterCallback implements MenuPresenter.Callback {

        /* renamed from: a */
        public boolean f353a;

        public ActionMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* renamed from: a */
        public boolean mo42120a(@NonNull MenuBuilder menuBuilder) {
            Window.Callback callback = ToolbarActionBar.this.f347c;
            if (callback == null) {
                return false;
            }
            callback.onMenuOpened(108, menuBuilder);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* renamed from: a */
        public void mo42119a(@NonNull MenuBuilder menuBuilder, boolean z) {
            if (!this.f353a) {
                this.f353a = true;
                ToolbarActionBar.this.f345a.mo41596m();
                Window.Callback callback = ToolbarActionBar.this.f347c;
                if (callback != null) {
                    callback.onPanelClosed(108, menuBuilder);
                }
                this.f353a = false;
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo42512a(CharSequence charSequence) {
        this.f345a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo42508b(boolean z) {
        if (z != this.f349e) {
            this.f349e = z;
            int size = this.f350f.size();
            for (int i = 0; i < size; i++) {
                this.f350f.get(i).onMenuVisibilityChanged(z);
            }
        }
    }

    /* renamed from: a */
    public void m42536a(int i, int i2) {
        this.f345a.mo41624a((i & i2) | ((~i2) & this.f345a.mo41595n()));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public boolean mo42535a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo42531l();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public boolean mo42517a(int i, KeyEvent keyEvent) {
        Menu n = m42530n();
        if (n == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        n.setQwertyMode(z);
        return n.performShortcut(i, keyEvent, 0);
    }
}
