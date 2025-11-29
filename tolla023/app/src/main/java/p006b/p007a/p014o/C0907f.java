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
import p006b.p007a.p014o.AbstractC0902b;
import p006b.p020d.C0947g;
import p006b.p028g.p030e.p031a.AbstractMenuC1041a;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1042b;

/* renamed from: b.a.o.f */
/* loaded from: classes.dex */
public class C0907f extends ActionMode {

    /* renamed from: a */
    final Context f4771a;

    /* renamed from: b */
    final AbstractC0902b f4772b;

    /* renamed from: b.a.o.f$a */
    /* loaded from: classes.dex */
    public static class C0908a implements AbstractC0902b.AbstractC0903a {

        /* renamed from: a */
        final ActionMode.Callback f4773a;

        /* renamed from: b */
        final Context f4774b;

        /* renamed from: c */
        final ArrayList<C0907f> f4775c = new ArrayList<>();

        /* renamed from: d */
        final C0947g<Menu, Menu> f4776d = new C0947g<>();

        public C0908a(Context context, ActionMode.Callback callback) {
            this.f4774b = context;
            this.f4773a = callback;
        }

        /* renamed from: f */
        private Menu m23679f(Menu menu) {
            Menu menu2 = this.f4776d.get(menu);
            if (menu2 == null) {
                MenuC0145o menuC0145o = new MenuC0145o(this.f4774b, (AbstractMenuC1041a) menu);
                this.f4776d.put(menu, menuC0145o);
                return menuC0145o;
            }
            return menu2;
        }

        @Override // p006b.p007a.p014o.AbstractC0902b.AbstractC0903a
        /* renamed from: a */
        public void mo23684a(AbstractC0902b abstractC0902b) {
            this.f4773a.onDestroyActionMode(m23680e(abstractC0902b));
        }

        @Override // p006b.p007a.p014o.AbstractC0902b.AbstractC0903a
        /* renamed from: b */
        public boolean mo23683b(AbstractC0902b abstractC0902b, Menu menu) {
            return this.f4773a.onCreateActionMode(m23680e(abstractC0902b), m23679f(menu));
        }

        @Override // p006b.p007a.p014o.AbstractC0902b.AbstractC0903a
        /* renamed from: c */
        public boolean mo23682c(AbstractC0902b abstractC0902b, Menu menu) {
            return this.f4773a.onPrepareActionMode(m23680e(abstractC0902b), m23679f(menu));
        }

        @Override // p006b.p007a.p014o.AbstractC0902b.AbstractC0903a
        /* renamed from: d */
        public boolean mo23681d(AbstractC0902b abstractC0902b, MenuItem menuItem) {
            return this.f4773a.onActionItemClicked(m23680e(abstractC0902b), new MenuItemC0132j(this.f4774b, (AbstractMenuItemC1042b) menuItem));
        }

        /* renamed from: e */
        public ActionMode m23680e(AbstractC0902b abstractC0902b) {
            int size = this.f4775c.size();
            for (int i = 0; i < size; i++) {
                C0907f c0907f = this.f4775c.get(i);
                if (c0907f != null && c0907f.f4772b == abstractC0902b) {
                    return c0907f;
                }
            }
            C0907f c0907f2 = new C0907f(this.f4774b, abstractC0902b);
            this.f4775c.add(c0907f2);
            return c0907f2;
        }
    }

    public C0907f(Context context, AbstractC0902b abstractC0902b) {
        this.f4771a = context;
        this.f4772b = abstractC0902b;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f4772b.mo23698c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f4772b.mo23697d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC0145o(this.f4771a, (AbstractMenuC1041a) this.f4772b.mo23696e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f4772b.mo23695f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f4772b.mo23694g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f4772b.m23708h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f4772b.mo23693i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f4772b.m23707j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f4772b.mo23692k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f4772b.mo23691l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f4772b.mo23690m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f4772b.mo23689n(i);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f4772b.mo23688o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f4772b.m23706p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f4772b.mo23687q(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f4772b.mo23686r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f4772b.mo23685s(z);
    }
}
