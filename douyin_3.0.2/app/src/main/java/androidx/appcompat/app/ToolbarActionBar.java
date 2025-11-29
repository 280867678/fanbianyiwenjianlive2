package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.SpinnerAdapter;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ToolbarWidgetWrapper;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.app.i */
/* loaded from: classes.dex */
class ToolbarActionBar extends ActionBar {

    /* renamed from: i */
    DecorToolbar f358i;

    /* renamed from: j */
    boolean f359j;

    /* renamed from: k */
    Window.Callback f360k;

    /* renamed from: l */
    private boolean f361l;

    /* renamed from: m */
    private boolean f362m;

    /* renamed from: n */
    private ArrayList<ActionBar.AbstractC0065a> f363n = new ArrayList<>();

    /* renamed from: o */
    private final Runnable f364o = new Runnable() { // from class: androidx.appcompat.app.i.1
        @Override // java.lang.Runnable
        public void run() {
            ToolbarActionBar.this.m38649B();
        }
    };

    /* renamed from: p */
    private final Toolbar.AbstractC0234b f365p = new Toolbar.AbstractC0234b() { // from class: androidx.appcompat.app.i.2
        @Override // androidx.appcompat.widget.Toolbar.AbstractC0234b
        /* renamed from: a */
        public boolean mo37831a(MenuItem menuItem) {
            return ToolbarActionBar.this.f360k.onMenuItemSelected(0, menuItem);
        }
    };

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public int mo38625a() {
        return -1;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public int mo38606b() {
        return 0;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo38588d(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo38583e(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public int mo38581f() {
        return 0;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo38578f(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public void mo38572h(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo38569i(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public int mo38565k() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ToolbarActionBar(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        this.f358i = new ToolbarWidgetWrapper(toolbar, false);
        this.f360k = new C0115c(callback);
        this.f358i.mo37563a(this.f360k);
        toolbar.setOnMenuItemClickListener(this.f365p);
        this.f358i.mo37559a(charSequence);
    }

    /* renamed from: A */
    public Window.Callback m38650A() {
        return this.f360k;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38618a(View view) {
        mo38617a(view, new ActionBar.LayoutParams(-2, -2));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38617a(View view, ActionBar.LayoutParams layoutParams) {
        if (view != null) {
            view.setLayoutParams(layoutParams);
        }
        this.f358i.mo37564a(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38623a(int i) {
        mo38618a(LayoutInflater.from(this.f358i.mo37557b()).inflate(i, this.f358i.mo37570a(), false));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38605b(int i) {
        this.f358i.mo37569a(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38619a(Drawable drawable) {
        this.f358i.mo37567a(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo38596c(int i) {
        this.f358i.mo37556b(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38604b(Drawable drawable) {
        this.f358i.mo37555b(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38624a(float f) {
        ViewCompat.m35199m(this.f358i.mo37570a(), f);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: t */
    public float mo38548t() {
        return ViewCompat.m35334P(this.f358i.mo37570a());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: p */
    public Context mo38553p() {
        return this.f358i.mo37557b();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: q */
    public boolean mo38551q() {
        return super.mo38551q();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo38579f(Drawable drawable) {
        this.f358i.mo37549c(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public void mo38564k(int i) {
        this.f358i.mo37537g(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo38592c(CharSequence charSequence) {
        this.f358i.mo37544d(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: l */
    public void mo38562l(int i) {
        this.f358i.mo37535h(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38620a(Configuration configuration) {
        super.mo38620a(configuration);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38616a(SpinnerAdapter spinnerAdapter, ActionBar.AbstractC0066b bVar) {
        this.f358i.mo37562a(spinnerAdapter, new NavItemSelectedListener(bVar));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo38589d(int i) {
        if (this.f358i.mo37520u() == 1) {
            this.f358i.mo37542e(i);
            return;
        }
        throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38609a(CharSequence charSequence) {
        this.f358i.mo37553b(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo38584e(int i) {
        DecorToolbar oVar = this.f358i;
        oVar.mo37553b(i != 0 ? oVar.mo37557b().getText(i) : null);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo38587d(CharSequence charSequence) {
        this.f358i.mo37559a(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: y */
    public boolean mo38546y() {
        ViewGroup a = this.f358i.mo37570a();
        if (a == null || a.hasFocus()) {
            return false;
        }
        a.requestFocus();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38599b(CharSequence charSequence) {
        this.f358i.mo37548c(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo38580f(int i) {
        DecorToolbar oVar = this.f358i;
        oVar.mo37548c(i != 0 ? oVar.mo37557b().getText(i) : null);
    }

    @Override // androidx.appcompat.app.ActionBar
    @SuppressLint({"WrongConstant"})
    /* renamed from: g */
    public void mo38576g(int i) {
        mo38622a(i, -1);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38622a(int i, int i2) {
        this.f358i.mo37550c((i & i2) | ((~i2) & this.f358i.mo37523r()));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38608a(boolean z) {
        mo38622a(z ? 1 : 0, 1);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38598b(boolean z) {
        mo38622a(z ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo38591c(boolean z) {
        mo38622a(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo38586d(boolean z) {
        mo38622a(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo38582e(boolean z) {
        mo38622a(z ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo38595c(@Nullable Drawable drawable) {
        this.f358i.mo37541e(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public View mo38597c() {
        return this.f358i.mo37517x();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public CharSequence mo38590d() {
        return this.f358i.mo37543e();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public CharSequence mo38585e() {
        return this.f358i.mo37540f();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public void mo38573h(int i) {
        if (i != 2) {
            this.f358i.mo37546d(i);
            return;
        }
        throw new IllegalArgumentException("Tabs not supported in this configuration");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public int mo38577g() {
        return this.f358i.mo37523r();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public ActionBar.AbstractC0067c mo38574h() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38614a(ActionBar.AbstractC0067c cVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38611a(ActionBar.AbstractC0067c cVar, boolean z) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38613a(ActionBar.AbstractC0067c cVar, int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38612a(ActionBar.AbstractC0067c cVar, int i, boolean z) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38601b(ActionBar.AbstractC0067c cVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo38570i(int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo38571i() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo38593c(ActionBar.AbstractC0067c cVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public ActionBar.AbstractC0067c mo38568j() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public ActionBar.AbstractC0067c mo38567j(int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: l */
    public int mo38563l() {
        return this.f358i.mo37516y();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: m */
    public void mo38560m() {
        this.f358i.mo37531j(0);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: n */
    public void mo38557n() {
        this.f358i.mo37531j(8);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: o */
    public boolean mo38555o() {
        return this.f358i.mo37515z() == 0;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: u */
    public boolean mo38646u() {
        return this.f358i.mo37527n();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: v */
    public boolean mo38645v() {
        return this.f358i.mo37526o();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: w */
    public boolean mo38644w() {
        this.f358i.mo37570a().removeCallbacks(this.f364o);
        ViewCompat.m35285a(this.f358i.mo37570a(), this.f364o);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: x */
    public boolean mo38547x() {
        if (!this.f358i.mo37551c()) {
            return false;
        }
        this.f358i.mo37547d();
        return true;
    }

    /* renamed from: B */
    void m38649B() {
        Menu C = m38648C();
        MenuBuilder fVar = C instanceof MenuBuilder ? (MenuBuilder) C : null;
        if (fVar != null) {
            fVar.m38269i();
        }
        try {
            C.clear();
            if (!this.f360k.onCreatePanelMenu(0, C) || !this.f360k.onPreparePanel(0, null, C)) {
                C.clear();
            }
        } finally {
            if (fVar != null) {
                fVar.m38268j();
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public boolean mo38647a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo38646u();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public boolean mo38621a(int i, KeyEvent keyEvent) {
        Menu C = m38648C();
        if (C == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        C.setQwertyMode(z);
        return C.performShortcut(i, keyEvent, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: z */
    public void mo38643z() {
        this.f358i.mo37570a().removeCallbacks(this.f364o);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo38615a(ActionBar.AbstractC0065a aVar) {
        this.f363n.add(aVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo38602b(ActionBar.AbstractC0065a aVar) {
        this.f363n.remove(aVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public void mo38566j(boolean z) {
        if (z != this.f362m) {
            this.f362m = z;
            int size = this.f363n.size();
            for (int i = 0; i < size; i++) {
                this.f363n.get(i).m38897a(z);
            }
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: androidx.appcompat.app.i$c */
    /* loaded from: classes.dex */
    private class C0115c extends WindowCallbackWrapper {
        public C0115c(Window.Callback callback) {
            super(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (onPreparePanel && !ToolbarActionBar.this.f359j) {
                ToolbarActionBar.this.f358i.mo37525p();
                ToolbarActionBar.this.f359j = true;
            }
            return onPreparePanel;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            if (i == 0) {
                return new View(ToolbarActionBar.this.f358i.mo37557b());
            }
            return super.onCreatePanelView(i);
        }
    }

    /* renamed from: C */
    private Menu m38648C() {
        if (!this.f361l) {
            this.f358i.mo37561a(new C0113a(), new C0114b());
            this.f361l = true;
        }
        return this.f358i.mo37571A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarActionBar.java */
    /* renamed from: androidx.appcompat.app.i$a */
    /* loaded from: classes.dex */
    public final class C0113a implements MenuPresenter.AbstractC0159a {

        /* renamed from: b */
        private boolean f369b;

        C0113a() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0159a
        /* renamed from: a */
        public boolean mo38109a(MenuBuilder fVar) {
            if (ToolbarActionBar.this.f360k == null) {
                return false;
            }
            ToolbarActionBar.this.f360k.onMenuOpened(108, fVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0159a
        /* renamed from: a */
        public void mo38108a(MenuBuilder fVar, boolean z) {
            if (!this.f369b) {
                this.f369b = true;
                ToolbarActionBar.this.f358i.mo37524q();
                if (ToolbarActionBar.this.f360k != null) {
                    ToolbarActionBar.this.f360k.onPanelClosed(108, fVar);
                }
                this.f369b = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarActionBar.java */
    /* renamed from: androidx.appcompat.app.i$b */
    /* loaded from: classes.dex */
    public final class C0114b implements MenuBuilder.AbstractC0150a {
        @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
        /* renamed from: a */
        public boolean mo14616a(MenuBuilder fVar, MenuItem menuItem) {
            return false;
        }

        C0114b() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
        /* renamed from: a */
        public void mo14617a(MenuBuilder fVar) {
            if (ToolbarActionBar.this.f360k == null) {
                return;
            }
            if (ToolbarActionBar.this.f358i.mo37529l()) {
                ToolbarActionBar.this.f360k.onPanelClosed(108, fVar);
            } else if (ToolbarActionBar.this.f360k.onPreparePanel(0, null, fVar)) {
                ToolbarActionBar.this.f360k.onMenuOpened(108, fVar);
            }
        }
    }
}
