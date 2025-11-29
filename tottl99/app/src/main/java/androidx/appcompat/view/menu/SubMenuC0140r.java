package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C0116g;

/* renamed from: androidx.appcompat.view.menu.r */
/* loaded from: classes.dex */
public class SubMenuC0140r extends C0116g implements SubMenu {

    /* renamed from: B */
    private C0116g f649B;

    /* renamed from: C */
    private C0120i f650C;

    public SubMenuC0140r(Context context, C0116g c0116g, C0120i c0120i) {
        super(context);
        this.f649B = c0116g;
        this.f650C = c0120i;
    }

    @Override // androidx.appcompat.view.menu.C0116g
    /* renamed from: F */
    public C0116g mo608F() {
        return this.f649B.mo608F();
    }

    @Override // androidx.appcompat.view.menu.C0116g
    /* renamed from: H */
    public boolean mo610H() {
        return this.f649B.mo610H();
    }

    @Override // androidx.appcompat.view.menu.C0116g
    /* renamed from: I */
    public boolean mo611I() {
        return this.f649B.mo611I();
    }

    @Override // androidx.appcompat.view.menu.C0116g
    /* renamed from: J */
    public boolean mo612J() {
        return this.f649B.mo612J();
    }

    @Override // androidx.appcompat.view.menu.C0116g
    /* renamed from: V */
    public void mo623V(C0116g.AbstractC0117a abstractC0117a) {
        this.f649B.mo623V(abstractC0117a);
    }

    @Override // androidx.appcompat.view.menu.C0116g
    /* renamed from: f */
    public boolean mo649f(C0120i c0120i) {
        return this.f649B.mo649f(c0120i);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f650C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.view.menu.C0116g
    /* renamed from: h */
    public boolean mo653h(C0116g c0116g, MenuItem menuItem) {
        return super.mo653h(c0116g, menuItem) || this.f649B.mo653h(c0116g, menuItem);
    }

    /* renamed from: i0 */
    public Menu mo860i0() {
        return this.f649B;
    }

    @Override // androidx.appcompat.view.menu.C0116g
    /* renamed from: m */
    public boolean mo657m(C0120i c0120i) {
        return this.f649B.mo657m(c0120i);
    }

    @Override // androidx.appcompat.view.menu.C0116g, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f649B.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.mo626Y(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.mo627Z(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.mo639b0(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.mo641c0(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.mo646d0(view);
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

    @Override // androidx.appcompat.view.menu.C0116g, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f649B.setQwertyMode(z);
    }

    @Override // androidx.appcompat.view.menu.C0116g
    /* renamed from: v */
    public String mo675v() {
        C0120i c0120i = this.f650C;
        int itemId = c0120i != null ? c0120i.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo675v() + ":" + itemId;
    }
}
