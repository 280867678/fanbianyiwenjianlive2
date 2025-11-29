package a.b.w.h;

import a.b.a.o0;
import a.b.w.h.b;
import android.content.Context;
import android.support.v7.view.menu.r;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* compiled from: SupportActionModeWrapper.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class f extends ActionMode {

    /* renamed from: a  reason: collision with root package name */
    final Context f864a;

    /* renamed from: b  reason: collision with root package name */
    final b f865b;

    public f(Context context, b bVar) {
        this.f864a = context;
        this.f865b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f865b.a();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f865b.b();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return r.a(this.f864a, (a.b.v.f.a.a) this.f865b.c());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f865b.d();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f865b.e();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f865b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f865b.g();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f865b.h();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f865b.i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f865b.j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f865b.a(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f865b.a(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f865b.a(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f865b.b(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f865b.a(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i2) {
        this.f865b.a(i2);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i2) {
        this.f865b.b(i2);
    }

    /* compiled from: SupportActionModeWrapper.java */
    @o0({o0.a.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final ActionMode.Callback f866a;

        /* renamed from: b  reason: collision with root package name */
        final Context f867b;

        /* renamed from: c  reason: collision with root package name */
        final ArrayList<f> f868c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        final a.b.v.l.r<Menu, Menu> f869d = new a.b.v.l.r<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f867b = context;
            this.f866a = callback;
        }

        @Override // a.b.w.h.b.a
        public boolean a(b bVar, Menu menu) {
            return this.f866a.onCreateActionMode(b(bVar), a(menu));
        }

        @Override // a.b.w.h.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f866a.onPrepareActionMode(b(bVar), a(menu));
        }

        @Override // a.b.w.h.b.a
        public boolean a(b bVar, MenuItem menuItem) {
            return this.f866a.onActionItemClicked(b(bVar), r.a(this.f867b, (a.b.v.f.a.b) menuItem));
        }

        public ActionMode b(b bVar) {
            int size = this.f868c.size();
            for (int i2 = 0; i2 < size; i2++) {
                f fVar = this.f868c.get(i2);
                if (fVar != null && fVar.f865b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f867b, bVar);
            this.f868c.add(fVar2);
            return fVar2;
        }

        @Override // a.b.w.h.b.a
        public void a(b bVar) {
            this.f866a.onDestroyActionMode(b(bVar));
        }

        private Menu a(Menu menu) {
            Menu menu2 = this.f869d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            Menu a2 = r.a(this.f867b, (a.b.v.f.a.a) menu);
            this.f869d.put(menu, a2);
            return a2;
        }
    }
}
