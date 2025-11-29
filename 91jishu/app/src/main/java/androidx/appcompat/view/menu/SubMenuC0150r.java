package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C0126g;

/* renamed from: androidx.appcompat.view.menu.r */
/* loaded from: classes.dex */
public class SubMenuC0150r extends C0126g implements SubMenu {

    /* renamed from: B */
    private C0126g f649B;

    /* renamed from: C */
    private C0130i f650C;

    public SubMenuC0150r(Context context, C0126g c0126g, C0130i c0130i) {
        super(context);
        this.f649B = c0126g;
        this.f650C = c0130i;
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: F */
    public C0126g mo26085F() {
        return this.f649B.mo26085F();
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: H */
    public boolean mo26084H() {
        return this.f649B.mo26084H();
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: I */
    public boolean mo26083I() {
        return this.f649B.mo26083I();
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: J */
    public boolean mo26082J() {
        return this.f649B.mo26082J();
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: V */
    public void mo26081V(C0126g.AbstractC0127a abstractC0127a) {
        this.f649B.mo26081V(abstractC0127a);
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: f */
    public boolean mo26080f(C0130i c0130i) {
        return this.f649B.mo26080f(c0130i);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f650C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: h */
    public boolean mo26079h(C0126g c0126g, MenuItem menuItem) {
        return super.mo26079h(c0126g, menuItem) || this.f649B.mo26079h(c0126g, menuItem);
    }

    /* renamed from: i0 */
    public Menu m26078i0() {
        return this.f649B;
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: m */
    public boolean mo26077m(C0130i c0130i) {
        return this.f649B.mo26077m(c0130i);
    }

    @Override // androidx.appcompat.view.menu.C0126g, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f649B.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.m26175Y(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m26174Z(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.m26171b0(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m26169c0(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m26167d0(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f650C.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f650C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.C0126g, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f649B.setQwertyMode(z);
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: v */
    public String mo26076v() {
        C0130i c0130i = this.f650C;
        int itemId = c0130i != null ? c0130i.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo26076v() + ":" + itemId;
    }
}
