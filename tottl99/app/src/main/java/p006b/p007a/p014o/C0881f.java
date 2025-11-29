package p006b.p007a.p014o;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuC0135o;
import androidx.appcompat.view.menu.MenuItemC0122j;
import java.util.ArrayList;
import p006b.p007a.p014o.AbstractC0876b;
import p006b.p020d.C0921g;
import p006b.p028g.p030e.p031a.AbstractMenuC1015a;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1016b;

/* renamed from: b.a.o.f */
/* loaded from: classes.dex */
public class C0881f extends ActionMode {

    /* renamed from: a */
    final Context f4780a;

    /* renamed from: b */
    final AbstractC0876b f4781b;

    /* renamed from: b.a.o.f$a */
    /* loaded from: classes.dex */
    public static class C0882a implements AbstractC0876b.AbstractC0877a {

        /* renamed from: a */
        final ActionMode.Callback f4782a;

        /* renamed from: b */
        final Context f4783b;

        /* renamed from: c */
        final ArrayList<C0881f> f4784c = new ArrayList<>();

        /* renamed from: d */
        final C0921g<Menu, Menu> f4785d = new C0921g<>();

        public C0882a(Context context, ActionMode.Callback callback) {
            this.f4783b = context;
            this.f4782a = callback;
        }

        /* renamed from: f */
        private Menu m4997f(Menu menu) {
            Menu menu2 = this.f4785d.get(menu);
            if (menu2 == null) {
                MenuC0135o menuC0135o = new MenuC0135o(this.f4783b, (AbstractMenuC1015a) menu);
                this.f4785d.put(menu, menuC0135o);
                return menuC0135o;
            }
            return menu2;
        }

        @Override // p006b.p007a.p014o.AbstractC0876b.AbstractC0877a
        /* renamed from: a */
        public void mo341a(AbstractC0876b abstractC0876b) {
            this.f4782a.onDestroyActionMode(mo5185e(abstractC0876b));
        }

        @Override // p006b.p007a.p014o.AbstractC0876b.AbstractC0877a
        /* renamed from: b */
        public boolean mo342b(AbstractC0876b abstractC0876b, Menu menu) {
            return this.f4782a.onCreateActionMode(mo5185e(abstractC0876b), m4997f(menu));
        }

        @Override // p006b.p007a.p014o.AbstractC0876b.AbstractC0877a
        /* renamed from: c */
        public boolean mo343c(AbstractC0876b abstractC0876b, Menu menu) {
            return this.f4782a.onPrepareActionMode(mo5185e(abstractC0876b), m4997f(menu));
        }

        @Override // p006b.p007a.p014o.AbstractC0876b.AbstractC0877a
        /* renamed from: d */
        public boolean mo344d(AbstractC0876b abstractC0876b, MenuItem menuItem) {
            return this.f4782a.onActionItemClicked(mo5185e(abstractC0876b), new MenuItemC0122j(this.f4783b, (AbstractMenuItemC1016b) menuItem));
        }

        /* renamed from: e */
        public ActionMode mo5185e(AbstractC0876b abstractC0876b) {
            int size = this.f4784c.size();
            for (int i = 0; i < size; i++) {
                C0881f c0881f = this.f4784c.get(i);
                if (c0881f != null && c0881f.f4781b == abstractC0876b) {
                    return c0881f;
                }
            }
            C0881f c0881f2 = new C0881f(this.f4783b, abstractC0876b);
            this.f4784c.add(c0881f2);
            return c0881f2;
        }
    }

    public C0881f(Context context, AbstractC0876b abstractC0876b) {
        this.f4780a = context;
        this.f4781b = abstractC0876b;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f4781b.mo425c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f4781b.mo426d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC0135o(this.f4780a, (AbstractMenuC1015a) this.f4781b.mo427e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f4781b.mo428f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f4781b.mo429g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f4781b.mo5156h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f4781b.mo430i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f4781b.mo5157j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f4781b.mo431k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f4781b.mo432l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f4781b.mo433m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f4781b.mo434n(i);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f4781b.mo435o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f4781b.mo5158p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f4781b.mo436q(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f4781b.mo437r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f4781b.mo438s(z);
    }
}
