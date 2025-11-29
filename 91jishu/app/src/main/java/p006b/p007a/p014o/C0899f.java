package p006b.p007a.p014o;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuC0145o;
import androidx.appcompat.view.menu.MenuItemC0132j;
import java.util.ArrayList;
import p006b.p007a.p014o.AbstractC0894b;
import p006b.p020d.C0939g;
import p006b.p028g.p030e.p031a.AbstractMenuC1033a;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1034b;

/* renamed from: b.a.o.f */
/* loaded from: classes.dex */
public class C0899f extends ActionMode {

    /* renamed from: a */
    final Context f4786a;

    /* renamed from: b */
    final AbstractC0894b f4787b;

    /* renamed from: b.a.o.f$a */
    /* loaded from: classes.dex */
    public static class C0900a implements AbstractC0894b.AbstractC0895a {

        /* renamed from: a */
        final ActionMode.Callback f4788a;

        /* renamed from: b */
        final Context f4789b;

        /* renamed from: c */
        final ArrayList<C0899f> f4790c = new ArrayList<>();

        /* renamed from: d */
        final C0939g<Menu, Menu> f4791d = new C0939g<>();

        public C0900a(Context context, ActionMode.Callback callback) {
            this.f4789b = context;
            this.f4788a = callback;
        }

        /* renamed from: f */
        private Menu m22634f(Menu menu) {
            Menu menu2 = this.f4791d.get(menu);
            if (menu2 == null) {
                MenuC0145o menuC0145o = new MenuC0145o(this.f4789b, (AbstractMenuC1033a) menu);
                this.f4791d.put(menu, menuC0145o);
                return menuC0145o;
            }
            return menu2;
        }

        @Override // p006b.p007a.p014o.AbstractC0894b.AbstractC0895a
        /* renamed from: a */
        public void mo22639a(AbstractC0894b abstractC0894b) {
            this.f4788a.onDestroyActionMode(m22635e(abstractC0894b));
        }

        @Override // p006b.p007a.p014o.AbstractC0894b.AbstractC0895a
        /* renamed from: b */
        public boolean mo22638b(AbstractC0894b abstractC0894b, Menu menu) {
            return this.f4788a.onCreateActionMode(m22635e(abstractC0894b), m22634f(menu));
        }

        @Override // p006b.p007a.p014o.AbstractC0894b.AbstractC0895a
        /* renamed from: c */
        public boolean mo22637c(AbstractC0894b abstractC0894b, Menu menu) {
            return this.f4788a.onPrepareActionMode(m22635e(abstractC0894b), m22634f(menu));
        }

        @Override // p006b.p007a.p014o.AbstractC0894b.AbstractC0895a
        /* renamed from: d */
        public boolean mo22636d(AbstractC0894b abstractC0894b, MenuItem menuItem) {
            return this.f4788a.onActionItemClicked(m22635e(abstractC0894b), new MenuItemC0132j(this.f4789b, (AbstractMenuItemC1034b) menuItem));
        }

        /* renamed from: e */
        public ActionMode m22635e(AbstractC0894b abstractC0894b) {
            int size = this.f4790c.size();
            for (int i = 0; i < size; i++) {
                C0899f c0899f = this.f4790c.get(i);
                if (c0899f != null && c0899f.f4787b == abstractC0894b) {
                    return c0899f;
                }
            }
            C0899f c0899f2 = new C0899f(this.f4789b, abstractC0894b);
            this.f4790c.add(c0899f2);
            return c0899f2;
        }
    }

    public C0899f(Context context, AbstractC0894b abstractC0894b) {
        this.f4786a = context;
        this.f4787b = abstractC0894b;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f4787b.mo22653c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f4787b.mo22652d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC0145o(this.f4786a, (AbstractMenuC1033a) this.f4787b.mo22651e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f4787b.mo22650f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f4787b.mo22649g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f4787b.m22663h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f4787b.mo22648i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f4787b.m22662j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f4787b.mo22647k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f4787b.mo22646l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f4787b.mo22645m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f4787b.mo22644n(i);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f4787b.mo22643o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f4787b.m22661p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f4787b.mo22642q(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f4787b.mo22641r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f4787b.mo22640s(z);
    }
}
