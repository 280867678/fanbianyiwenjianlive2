package a.b.c;

import a.b.c.a;
import a.b.h.h;
import a.b.h.i.g;
import a.b.h.i.m;
import a.b.i.d0;
import a.b.i.z0;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class t extends a.b.c.a {

    /* renamed from: a  reason: collision with root package name */
    public d0 f80a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f81b;

    /* renamed from: c  reason: collision with root package name */
    public Window.Callback f82c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f83d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f84e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList<a.b> f85f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    public final Runnable f86g = new a();
    public final Toolbar.f h;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t tVar = t.this;
            Menu r = tVar.r();
            g gVar = r instanceof g ? (g) r : null;
            if (gVar != null) {
                gVar.z();
            }
            try {
                r.clear();
                if (!tVar.f82c.onCreatePanelMenu(0, r) || !tVar.f82c.onPreparePanel(0, null, r)) {
                    r.clear();
                }
            } finally {
                if (gVar != null) {
                    gVar.y();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements Toolbar.f {
        public b() {
        }
    }

    /* loaded from: classes.dex */
    public final class c implements m.a {

        /* renamed from: b  reason: collision with root package name */
        public boolean f89b;

        public c() {
        }

        @Override // a.b.h.i.m.a
        public void a(g gVar, boolean z) {
            if (!this.f89b) {
                this.f89b = true;
                t.this.f80a.h();
                Window.Callback callback = t.this.f82c;
                if (callback != null) {
                    callback.onPanelClosed(108, gVar);
                }
                this.f89b = false;
            }
        }

        @Override // a.b.h.i.m.a
        public boolean b(g gVar) {
            Window.Callback callback = t.this.f82c;
            if (callback == null) {
                return false;
            }
            callback.onMenuOpened(108, gVar);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public final class d implements g.a {
        public d() {
        }

        @Override // a.b.h.i.g.a
        public boolean a(g gVar, MenuItem menuItem) {
            return false;
        }

        @Override // a.b.h.i.g.a
        public void b(g gVar) {
            t tVar = t.this;
            if (tVar.f82c == null) {
                return;
            }
            if (tVar.f80a.c()) {
                t.this.f82c.onPanelClosed(108, gVar);
            } else if (t.this.f82c.onPreparePanel(0, null, gVar)) {
                t.this.f82c.onMenuOpened(108, gVar);
            }
        }
    }

    /* loaded from: classes.dex */
    public class e extends h {
        public e(Window.Callback callback) {
            super(callback);
        }

        @Override // a.b.h.h, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return i == 0 ? new View(t.this.f80a.r()) : this.f197b.onCreatePanelView(i);
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean onPreparePanel = this.f197b.onPreparePanel(i, view, menu);
            if (onPreparePanel) {
                t tVar = t.this;
                if (!tVar.f81b) {
                    tVar.f80a.f();
                    t.this.f81b = true;
                }
            }
            return onPreparePanel;
        }
    }

    public t(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.h = bVar;
        this.f80a = new z0(toolbar, false);
        e eVar = new e(callback);
        this.f82c = eVar;
        this.f80a.setWindowCallback(eVar);
        toolbar.setOnMenuItemClickListener(bVar);
        this.f80a.setWindowTitle(charSequence);
    }

    @Override // a.b.c.a
    public boolean a() {
        return this.f80a.d();
    }

    @Override // a.b.c.a
    public boolean b() {
        if (!this.f80a.v()) {
            return false;
        }
        this.f80a.collapseActionView();
        return true;
    }

    @Override // a.b.c.a
    public void c(boolean z) {
        if (z != this.f84e) {
            this.f84e = z;
            int size = this.f85f.size();
            for (int i = 0; i < size; i++) {
                this.f85f.get(i).a(z);
            }
        }
    }

    @Override // a.b.c.a
    public int d() {
        return this.f80a.j();
    }

    @Override // a.b.c.a
    public Context e() {
        return this.f80a.r();
    }

    @Override // a.b.c.a
    public boolean f() {
        this.f80a.o().removeCallbacks(this.f86g);
        ViewGroup o = this.f80a.o();
        Runnable runnable = this.f86g;
        WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
        o.postOnAnimation(runnable);
        return true;
    }

    @Override // a.b.c.a
    public void g(Configuration configuration) {
    }

    @Override // a.b.c.a
    public void h() {
        this.f80a.o().removeCallbacks(this.f86g);
    }

    @Override // a.b.c.a
    public boolean i(int i, KeyEvent keyEvent) {
        Menu r = r();
        if (r == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        r.setQwertyMode(z);
        return r.performShortcut(i, keyEvent, 0);
    }

    @Override // a.b.c.a
    public boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            this.f80a.e();
        }
        return true;
    }

    @Override // a.b.c.a
    public boolean k() {
        return this.f80a.e();
    }

    @Override // a.b.c.a
    public void l(boolean z) {
    }

    @Override // a.b.c.a
    public void m(int i) {
        this.f80a.p(i);
    }

    @Override // a.b.c.a
    public void n(Drawable drawable) {
        this.f80a.x(drawable);
    }

    @Override // a.b.c.a
    public void o(boolean z) {
    }

    @Override // a.b.c.a
    public void p(CharSequence charSequence) {
        this.f80a.setWindowTitle(charSequence);
    }

    public final Menu r() {
        if (!this.f83d) {
            this.f80a.i(new c(), new d());
            this.f83d = true;
        }
        return this.f80a.l();
    }
}
