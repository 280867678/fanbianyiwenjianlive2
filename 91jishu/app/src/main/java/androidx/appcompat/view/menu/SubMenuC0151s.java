package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p006b.p028g.p030e.p031a.AbstractSubMenuC1035c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.s */
/* loaded from: classes.dex */
public class SubMenuC0151s extends MenuC0145o implements SubMenu {

    /* renamed from: e */
    private final AbstractSubMenuC1035c f651e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SubMenuC0151s(Context context, AbstractSubMenuC1035c abstractSubMenuC1035c) {
        super(context, abstractSubMenuC1035c);
        this.f651e = abstractSubMenuC1035c;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.f651e.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return m26216c(this.f651e.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        this.f651e.setHeaderIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f651e.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        this.f651e.setHeaderTitle(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f651e.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        this.f651e.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f651e.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f651e.setIcon(drawable);
        return this;
    }
}
