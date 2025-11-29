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
import androidx.annotation.NonNull;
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

/* renamed from: androidx.appcompat.app.j */
/* loaded from: classes.dex */
class ToolbarActionBar extends ActionBar {

    /* renamed from: i */
    DecorToolbar f359i;

    /* renamed from: j */
    boolean f360j;

    /* renamed from: k */
    Window.Callback f361k;

    /* renamed from: l */
    private boolean f362l;

    /* renamed from: m */
    private boolean f363m;

    /* renamed from: n */
    private ArrayList<ActionBar.AbstractC0065a> f364n = new ArrayList<>();

    /* renamed from: o */
    private final Runnable f365o = new Runnable() { // from class: androidx.appcompat.app.j.1
        @Override // java.lang.Runnable
        public void run() {
            ToolbarActionBar.this.m43573B();
        }
    };

    /* renamed from: p */
    private final Toolbar.AbstractC0238b f366p = new Toolbar.AbstractC0238b() { // from class: androidx.appcompat.app.j.2
        @Override // androidx.appcompat.widget.Toolbar.AbstractC0238b
        /* renamed from: a */
        public boolean mo42753a(MenuItem menuItem) {
            return ToolbarActionBar.this.f361k.onMenuItemSelected(0, menuItem);
        }
    };

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public int mo43549a() {
        return -1;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public int mo43530b() {
        return 0;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo43512d(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo43507e(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public int mo43505f() {
        return 0;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo43502f(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public void mo43496h(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo43493i(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public int mo43489k() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ToolbarActionBar(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        this.f359i = new ToolbarWidgetWrapper(toolbar, false);
        this.f361k = new C0119c(callback);
        this.f359i.mo42483a(this.f361k);
        toolbar.setOnMenuItemClickListener(this.f366p);
        this.f359i.mo42479a(charSequence);
    }

    /* renamed from: A */
    public Window.Callback m43574A() {
        return this.f361k;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43542a(View view) {
        mo43541a(view, new ActionBar.LayoutParams(-2, -2));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43541a(View view, ActionBar.LayoutParams layoutParams) {
        if (view != null) {
            view.setLayoutParams(layoutParams);
        }
        this.f359i.mo42484a(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43547a(int i) {
        mo43542a(LayoutInflater.from(this.f359i.mo42477b()).inflate(i, this.f359i.mo42490a(), false));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43529b(int i) {
        this.f359i.mo42489a(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43543a(Drawable drawable) {
        this.f359i.mo42487a(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo43520c(int i) {
        this.f359i.mo42476b(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43528b(Drawable drawable) {
        this.f359i.mo42475b(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43548a(float f) {
        ViewCompat.m38961m(this.f359i.mo42490a(), f);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: t */
    public float mo43472t() {
        return ViewCompat.m39102P(this.f359i.mo42490a());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: p */
    public Context mo43477p() {
        return this.f359i.mo42477b();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: q */
    public boolean mo43475q() {
        return super.mo43475q();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo43503f(Drawable drawable) {
        this.f359i.mo42469c(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public void mo43488k(int i) {
        this.f359i.mo42457g(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo43516c(CharSequence charSequence) {
        this.f359i.mo42464d(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: l */
    public void mo43486l(int i) {
        this.f359i.mo42455h(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43544a(Configuration configuration) {
        super.mo43544a(configuration);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43540a(SpinnerAdapter spinnerAdapter, ActionBar.AbstractC0066b bVar) {
        this.f359i.mo42482a(spinnerAdapter, new NavItemSelectedListener(bVar));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo43513d(int i) {
        if (this.f359i.mo42440u() == 1) {
            this.f359i.mo42462e(i);
            return;
        }
        throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43533a(CharSequence charSequence) {
        this.f359i.mo42473b(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo43508e(int i) {
        DecorToolbar oVar = this.f359i;
        oVar.mo42473b(i != 0 ? oVar.mo42477b().getText(i) : null);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo43511d(CharSequence charSequence) {
        this.f359i.mo42479a(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: y */
    public boolean mo43470y() {
        ViewGroup a = this.f359i.mo42490a();
        if (a == null || a.hasFocus()) {
            return false;
        }
        a.requestFocus();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43523b(CharSequence charSequence) {
        this.f359i.mo42468c(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public void mo43504f(int i) {
        DecorToolbar oVar = this.f359i;
        oVar.mo42468c(i != 0 ? oVar.mo42477b().getText(i) : null);
    }

    @Override // androidx.appcompat.app.ActionBar
    @SuppressLint({"WrongConstant"})
    /* renamed from: g */
    public void mo43500g(int i) {
        mo43546a(i, -1);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43546a(int i, int i2) {
        this.f359i.mo42470c((i & i2) | ((~i2) & this.f359i.mo42443r()));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43532a(boolean z) {
        mo43546a(z ? 1 : 0, 1);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43522b(boolean z) {
        mo43546a(z ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo43515c(boolean z) {
        mo43546a(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public void mo43510d(boolean z) {
        mo43546a(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public void mo43506e(boolean z) {
        mo43546a(z ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo43519c(@Nullable Drawable drawable) {
        this.f359i.mo42461e(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public View mo43521c() {
        return this.f359i.mo42437x();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: d */
    public CharSequence mo43514d() {
        return this.f359i.mo42463e();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: e */
    public CharSequence mo43509e() {
        return this.f359i.mo42460f();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public void mo43497h(int i) {
        if (i != 2) {
            this.f359i.mo42466d(i);
            return;
        }
        throw new IllegalArgumentException("Tabs not supported in this configuration");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public int mo43501g() {
        return this.f359i.mo42443r();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public ActionBar.AbstractC0067c mo43498h() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43538a(ActionBar.AbstractC0067c cVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43535a(ActionBar.AbstractC0067c cVar, boolean z) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43537a(ActionBar.AbstractC0067c cVar, int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43536a(ActionBar.AbstractC0067c cVar, int i, boolean z) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43525b(ActionBar.AbstractC0067c cVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo43494i(int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo43495i() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: c */
    public void mo43517c(ActionBar.AbstractC0067c cVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public ActionBar.AbstractC0067c mo43492j() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public ActionBar.AbstractC0067c mo43491j(int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: l */
    public int mo43487l() {
        return this.f359i.mo42436y();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: m */
    public void mo43484m() {
        this.f359i.mo42451j(0);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: n */
    public void mo43481n() {
        this.f359i.mo42451j(8);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: o */
    public boolean mo43479o() {
        return this.f359i.mo42435z() == 0;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: u */
    public boolean mo43570u() {
        return this.f359i.mo42447n();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: v */
    public boolean mo43569v() {
        return this.f359i.mo42446o();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: w */
    public boolean mo43568w() {
        this.f359i.mo42490a().removeCallbacks(this.f365o);
        ViewCompat.m39051a(this.f359i.mo42490a(), this.f365o);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: x */
    public boolean mo43471x() {
        if (!this.f359i.mo42471c()) {
            return false;
        }
        this.f359i.mo42467d();
        return true;
    }

    /* renamed from: B */
    void m43573B() {
        Menu C = m43572C();
        MenuBuilder fVar = C instanceof MenuBuilder ? (MenuBuilder) C : null;
        if (fVar != null) {
            fVar.m43193i();
        }
        try {
            C.clear();
            if (!this.f361k.onCreatePanelMenu(0, C) || !this.f361k.onPreparePanel(0, null, C)) {
                C.clear();
            }
        } finally {
            if (fVar != null) {
                fVar.m43192j();
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public boolean mo43571a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo43570u();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public boolean mo43545a(int i, KeyEvent keyEvent) {
        Menu C = m43572C();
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
    public void mo43567z() {
        this.f359i.mo42490a().removeCallbacks(this.f365o);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: a */
    public void mo43539a(ActionBar.AbstractC0065a aVar) {
        this.f364n.add(aVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: b */
    public void mo43526b(ActionBar.AbstractC0065a aVar) {
        this.f364n.remove(aVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public void mo43490j(boolean z) {
        if (z != this.f363m) {
            this.f363m = z;
            int size = this.f364n.size();
            for (int i = 0; i < size; i++) {
                this.f364n.get(i).m43830a(z);
            }
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: androidx.appcompat.app.j$c */
    /* loaded from: classes.dex */
    private class C0119c extends WindowCallbackWrapper {
        public C0119c(Window.Callback callback) {
            super(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean onPreparePanel = super.onPreparePanel(i, view, menu);
            if (onPreparePanel && !ToolbarActionBar.this.f360j) {
                ToolbarActionBar.this.f359i.mo42445p();
                ToolbarActionBar.this.f360j = true;
            }
            return onPreparePanel;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            if (i == 0) {
                return new View(ToolbarActionBar.this.f359i.mo42477b());
            }
            return super.onCreatePanelView(i);
        }
    }

    /* renamed from: C */
    private Menu m43572C() {
        if (!this.f362l) {
            this.f359i.mo42481a(new C0117a(), new C0118b());
            this.f362l = true;
        }
        return this.f359i.mo42491A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarActionBar.java */
    /* renamed from: androidx.appcompat.app.j$a */
    /* loaded from: classes.dex */
    public final class C0117a implements MenuPresenter.AbstractC0163a {

        /* renamed from: b */
        private boolean f370b;

        C0117a() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
        /* renamed from: a */
        public boolean mo43032a(@NonNull MenuBuilder fVar) {
            if (ToolbarActionBar.this.f361k == null) {
                return false;
            }
            ToolbarActionBar.this.f361k.onMenuOpened(108, fVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
        /* renamed from: a */
        public void mo43031a(@NonNull MenuBuilder fVar, boolean z) {
            if (!this.f370b) {
                this.f370b = true;
                ToolbarActionBar.this.f359i.mo42444q();
                if (ToolbarActionBar.this.f361k != null) {
                    ToolbarActionBar.this.f361k.onPanelClosed(108, fVar);
                }
                this.f370b = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarActionBar.java */
    /* renamed from: androidx.appcompat.app.j$b */
    /* loaded from: classes.dex */
    public final class C0118b implements MenuBuilder.AbstractC0154a {
        @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
        /* renamed from: a */
        public boolean mo17201a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
            return false;
        }

        C0118b() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
        /* renamed from: a */
        public void mo17202a(@NonNull MenuBuilder fVar) {
            if (ToolbarActionBar.this.f361k == null) {
                return;
            }
            if (ToolbarActionBar.this.f359i.mo42449l()) {
                ToolbarActionBar.this.f361k.onPanelClosed(108, fVar);
            } else if (ToolbarActionBar.this.f361k.onPreparePanel(0, null, fVar)) {
                ToolbarActionBar.this.f361k.onMenuOpened(108, fVar);
            }
        }
    }
}
