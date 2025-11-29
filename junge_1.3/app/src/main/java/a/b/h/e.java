package a.b.h;

import a.b.h.a;
import a.b.h.i.j;
import a.b.h.i.o;
import a.e.h;
import a.h.e.a.b;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class e extends ActionMode {

    /* renamed from: a  reason: collision with root package name */
    public final Context f166a;

    /* renamed from: b  reason: collision with root package name */
    public final a.b.h.a f167b;

    /* loaded from: classes.dex */
    public static class a implements a.AbstractC0005a {

        /* renamed from: a  reason: collision with root package name */
        public final ActionMode.Callback f168a;

        /* renamed from: b  reason: collision with root package name */
        public final Context f169b;

        /* renamed from: c  reason: collision with root package name */
        public final ArrayList<e> f170c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        public final h<Menu, Menu> f171d = new h<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f169b = context;
            this.f168a = callback;
        }

        @Override // a.b.h.a.AbstractC0005a
        public boolean a(a.b.h.a aVar, Menu menu) {
            return this.f168a.onPrepareActionMode(e(aVar), f(menu));
        }

        @Override // a.b.h.a.AbstractC0005a
        public boolean b(a.b.h.a aVar, MenuItem menuItem) {
            return this.f168a.onActionItemClicked(e(aVar), new j(this.f169b, (b) menuItem));
        }

        @Override // a.b.h.a.AbstractC0005a
        public boolean c(a.b.h.a aVar, Menu menu) {
            return this.f168a.onCreateActionMode(e(aVar), f(menu));
        }

        @Override // a.b.h.a.AbstractC0005a
        public void d(a.b.h.a aVar) {
            this.f168a.onDestroyActionMode(e(aVar));
        }

        public ActionMode e(a.b.h.a aVar) {
            int size = this.f170c.size();
            for (int i = 0; i < size; i++) {
                e eVar = this.f170c.get(i);
                if (eVar != null && eVar.f167b == aVar) {
                    return eVar;
                }
            }
            e eVar2 = new e(this.f169b, aVar);
            this.f170c.add(eVar2);
            return eVar2;
        }

        public final Menu f(Menu menu) {
            Menu orDefault = this.f171d.getOrDefault(menu, null);
            if (orDefault != null) {
                return orDefault;
            }
            o oVar = new o(this.f169b, (a.h.e.a.a) menu);
            this.f171d.put(menu, oVar);
            return oVar;
        }
    }

    public e(Context context, a.b.h.a aVar) {
        this.f166a = context;
        this.f167b = aVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f167b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f167b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f166a, (a.h.e.a.a) this.f167b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f167b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f167b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f167b.f156b;
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f167b.h();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f167b.f157c;
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f167b.i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f167b.j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f167b.k(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f167b.l(i);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f167b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f167b.f156b = obj;
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f167b.n(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f167b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f167b.p(z);
    }
}
