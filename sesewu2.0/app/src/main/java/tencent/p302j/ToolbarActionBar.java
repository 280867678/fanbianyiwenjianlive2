package tencent.p302j;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p302j.ActionBar;
import tencent.p426n.WindowCallbackWrapper;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuPresenter;
import tencent.p458o0.ViewCompat;
import tencent.p488p.C4239m0;
import tencent.p488p.DecorToolbar;

/* renamed from: tencent.j.q */
/* loaded from: classes.dex */
public class ToolbarActionBar extends ActionBar {

    /* renamed from: a */
    public DecorToolbar f11094a;

    /* renamed from: b */
    public boolean f11095b;

    /* renamed from: c */
    public Window.Callback f11096c;

    /* renamed from: d */
    public boolean f11097d;

    /* renamed from: e */
    public boolean f11098e;

    /* renamed from: f */
    public ArrayList<ActionBar.AbstractC2497b> f11099f = new ArrayList<>();

    /* renamed from: g */
    public final Runnable f11100g = new RunnableC2521a();

    /* renamed from: h */
    public final Toolbar.AbstractC0083f f11101h;

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: tencent.j.q$a */
    /* loaded from: classes.dex */
    public class RunnableC2521a implements Runnable {
        public RunnableC2521a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ToolbarActionBar qVar = ToolbarActionBar.this;
            Menu s = qVar.m7977s();
            MenuBuilder gVar = s instanceof MenuBuilder ? (MenuBuilder) s : null;
            if (gVar != null) {
                gVar.m6673B();
            }
            try {
                s.clear();
                if (!qVar.f11096c.onCreatePanelMenu(0, s) || !qVar.f11096c.onPreparePanel(0, null, s)) {
                    s.clear();
                }
            } finally {
                if (gVar != null) {
                    gVar.m6674A();
                }
            }
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: tencent.j.q$b */
    /* loaded from: classes.dex */
    public class C2522b implements Toolbar.AbstractC0083f {
        public C2522b() {
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: tencent.j.q$c */
    /* loaded from: classes.dex */
    public final class C2523c implements MenuPresenter.AbstractC3581a {

        /* renamed from: a */
        public boolean f11102a;

        public C2523c() {
        }

        @Override // tencent.p457o.MenuPresenter.AbstractC3581a
        /* renamed from: a */
        public void mo5216a(MenuBuilder gVar, boolean z) {
            if (!this.f11102a) {
                this.f11102a = true;
                ToolbarActionBar.this.f11094a.mo5099i();
                Window.Callback callback = ToolbarActionBar.this.f11096c;
                if (callback != null) {
                    callback.onPanelClosed(108, gVar);
                }
                this.f11102a = false;
            }
        }

        @Override // tencent.p457o.MenuPresenter.AbstractC3581a
        /* renamed from: b */
        public boolean mo5215b(MenuBuilder gVar) {
            Window.Callback callback = ToolbarActionBar.this.f11096c;
            if (callback == null) {
                return false;
            }
            callback.onMenuOpened(108, gVar);
            return true;
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: tencent.j.q$d */
    /* loaded from: classes.dex */
    public final class C2524d implements MenuBuilder.AbstractC3572a {
        public C2524d() {
        }

        @Override // tencent.p457o.MenuBuilder.AbstractC3572a
        /* renamed from: a */
        public boolean mo6654a(MenuBuilder gVar, MenuItem menuItem) {
            return false;
        }

        @Override // tencent.p457o.MenuBuilder.AbstractC3572a
        /* renamed from: b */
        public void mo6653b(MenuBuilder gVar) {
            ToolbarActionBar qVar = ToolbarActionBar.this;
            if (qVar.f11096c == null) {
                return;
            }
            if (qVar.f11094a.mo5106b()) {
                ToolbarActionBar.this.f11096c.onPanelClosed(108, gVar);
            } else if (ToolbarActionBar.this.f11096c.onPreparePanel(0, null, gVar)) {
                ToolbarActionBar.this.f11096c.onMenuOpened(108, gVar);
            }
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: tencent.j.q$e */
    /* loaded from: classes.dex */
    public class C2525e extends WindowCallbackWrapper {
        public C2525e(Window.Callback callback) {
            super(callback);
        }

        @Override // tencent.p426n.WindowCallbackWrapper, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            if (i == 0) {
                return new View(ToolbarActionBar.this.f11094a.mo5105c());
            }
            return this.f14142a.onCreatePanelView(i);
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean onPreparePanel = this.f14142a.onPreparePanel(i, view, menu);
            if (onPreparePanel) {
                ToolbarActionBar qVar = ToolbarActionBar.this;
                if (!qVar.f11095b) {
                    qVar.f11094a.mo5104d();
                    ToolbarActionBar.this.f11095b = true;
                }
            }
            return onPreparePanel;
        }
    }

    public ToolbarActionBar(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        C2522b bVar = new C2522b();
        this.f11101h = bVar;
        this.f11094a = new C4239m0(toolbar, false);
        C2525e eVar = new C2525e(callback);
        this.f11096c = eVar;
        this.f11094a.setWindowCallback(eVar);
        toolbar.setOnMenuItemClickListener(bVar);
        this.f11094a.setWindowTitle(charSequence);
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: a */
    public boolean mo7982a() {
        return this.f11094a.mo5102f();
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: b */
    public boolean mo7974b() {
        if (!this.f11094a.mo5093o()) {
            return false;
        }
        this.f11094a.collapseActionView();
        return true;
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: c */
    public void mo7973c(boolean z) {
        if (z != this.f11098e) {
            this.f11098e = z;
            int size = this.f11099f.size();
            for (int i = 0; i < size; i++) {
                this.f11099f.get(i).m8065a(z);
            }
        }
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: d */
    public int mo7972d() {
        return this.f11094a.mo5091q();
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: e */
    public Context mo7971e() {
        return this.f11094a.mo5105c();
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: f */
    public void mo7970f() {
        this.f11094a.mo5097k(8);
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: g */
    public boolean mo7981g() {
        this.f11094a.mo5095m().removeCallbacks(this.f11100g);
        ViewGroup m = this.f11094a.mo5095m();
        Runnable runnable = this.f11100g;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        m.postOnAnimation(runnable);
        return true;
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: h */
    public void mo7969h(Configuration configuration) {
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: i */
    public void mo7980i() {
        this.f11094a.mo5095m().removeCallbacks(this.f11100g);
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: j */
    public boolean mo7968j(int i, KeyEvent keyEvent) {
        Menu s = m7977s();
        if (s == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        s.setQwertyMode(z);
        return s.performShortcut(i, keyEvent, 0);
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: k */
    public boolean mo7979k(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            this.f11094a.mo5101g();
        }
        return true;
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: l */
    public boolean mo7978l() {
        return this.f11094a.mo5101g();
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: m */
    public void mo7967m(boolean z) {
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: n */
    public void mo7966n(boolean z) {
        this.f11094a.mo5092p(((z ? 4 : 0) & 4) | ((-5) & this.f11094a.mo5091q()));
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: o */
    public void mo7965o(boolean z) {
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: p */
    public void mo7964p(CharSequence charSequence) {
        this.f11094a.setWindowTitle(charSequence);
    }

    @Override // tencent.p302j.ActionBar
    /* renamed from: q */
    public void mo7963q() {
        this.f11094a.mo5097k(0);
    }

    /* renamed from: s */
    public final Menu m7977s() {
        if (!this.f11097d) {
            this.f11094a.mo5098j(new C2523c(), new C2524d());
            this.f11097d = true;
        }
        return this.f11094a.mo5090r();
    }
}
