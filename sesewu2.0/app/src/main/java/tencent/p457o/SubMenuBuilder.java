package tencent.p457o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: tencent.o.r */
/* loaded from: classes.dex */
public class SubMenuBuilder extends MenuBuilder implements SubMenu {

    /* renamed from: A */
    public MenuItemImpl f15224A;

    /* renamed from: z */
    public MenuBuilder f15225z;

    public SubMenuBuilder(Context context, MenuBuilder gVar, MenuItemImpl iVar) {
        super(context);
        this.f15225z = gVar;
        this.f15224A = iVar;
    }

    @Override // tencent.p457o.MenuBuilder
    /* renamed from: d */
    public boolean mo6614d(MenuItemImpl iVar) {
        return this.f15225z.mo6614d(iVar);
    }

    @Override // tencent.p457o.MenuBuilder
    /* renamed from: e */
    public boolean mo6613e(MenuBuilder gVar, MenuItem menuItem) {
        return super.mo6613e(gVar, menuItem) || this.f15225z.mo6613e(gVar, menuItem);
    }

    @Override // tencent.p457o.MenuBuilder
    /* renamed from: f */
    public boolean mo6612f(MenuItemImpl iVar) {
        return this.f15225z.mo6612f(iVar);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f15224A;
    }

    @Override // tencent.p457o.MenuBuilder
    /* renamed from: j */
    public String mo6611j() {
        MenuItemImpl iVar = this.f15224A;
        int i = iVar != null ? iVar.f15157a : 0;
        if (i == 0) {
            return null;
        }
        return "android:menu:actionviewstates:" + i;
    }

    @Override // tencent.p457o.MenuBuilder
    /* renamed from: k */
    public MenuBuilder mo6610k() {
        return this.f15225z.mo6610k();
    }

    @Override // tencent.p457o.MenuBuilder
    /* renamed from: m */
    public boolean mo6609m() {
        return this.f15225z.mo6609m();
    }

    @Override // tencent.p457o.MenuBuilder
    /* renamed from: n */
    public boolean mo6608n() {
        return this.f15225z.mo6608n();
    }

    @Override // tencent.p457o.MenuBuilder
    /* renamed from: o */
    public boolean mo6607o() {
        return this.f15225z.mo6607o();
    }

    @Override // tencent.p457o.MenuBuilder, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f15225z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        m6655z(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        m6655z(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        m6655z(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f15224A.setIcon(drawable);
        return this;
    }

    @Override // tencent.p457o.MenuBuilder, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f15225z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        m6655z(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        m6655z(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f15224A.setIcon(i);
        return this;
    }
}
