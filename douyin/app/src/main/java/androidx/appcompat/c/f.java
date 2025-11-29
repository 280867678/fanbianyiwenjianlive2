package androidx.appcompat.c;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.appcompat.c.b;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.o;
import b.b.i;
import java.util.ArrayList;

/* compiled from: SupportActionModeWrapper.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class f extends ActionMode {

    /* renamed from: a  reason: collision with root package name */
    final Context f125a;

    /* renamed from: b  reason: collision with root package name */
    final b f126b;

    public f(Context context, b bVar) {
        this.f125a = context;
        this.f126b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f126b.a();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f126b.b();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f125a, (androidx.core.d.b.a) this.f126b.c());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f126b.d();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f126b.e();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f126b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f126b.g();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f126b.h();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f126b.i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f126b.j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f126b.a(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f126b.a(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f126b.a(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f126b.b(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f126b.a(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f126b.a(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f126b.b(i);
    }

    /* compiled from: SupportActionModeWrapper.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final ActionMode.Callback f127a;

        /* renamed from: b  reason: collision with root package name */
        final Context f128b;

        /* renamed from: c  reason: collision with root package name */
        final ArrayList<f> f129c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        final i<Menu, Menu> f130d = new i<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f128b = context;
            this.f127a = callback;
        }

        @Override // androidx.appcompat.c.b.a
        public boolean a(b bVar, Menu menu) {
            return this.f127a.onCreateActionMode(b(bVar), a(menu));
        }

        @Override // androidx.appcompat.c.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f127a.onPrepareActionMode(b(bVar), a(menu));
        }

        @Override // androidx.appcompat.c.b.a
        public boolean a(b bVar, MenuItem menuItem) {
            return this.f127a.onActionItemClicked(b(bVar), new j(this.f128b, (androidx.core.d.b.b) menuItem));
        }

        public ActionMode b(b bVar) {
            int size = this.f129c.size();
            for (int i = 0; i < size; i++) {
                f fVar = this.f129c.get(i);
                if (fVar != null && fVar.f126b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f128b, bVar);
            this.f129c.add(fVar2);
            return fVar2;
        }

        @Override // androidx.appcompat.c.b.a
        public void a(b bVar) {
            this.f127a.onDestroyActionMode(b(bVar));
        }

        private Menu a(Menu menu) {
            Menu menu2 = this.f130d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f128b, (androidx.core.d.b.a) menu);
            this.f130d.put(menu, oVar);
            return oVar;
        }
    }
}
