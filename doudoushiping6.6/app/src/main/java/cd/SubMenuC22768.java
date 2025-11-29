package cd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.annotation.RestrictTo;
import android.support.p019v4.internal.view.SupportSubMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC22935(14)
@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̙̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class SubMenuC22768 extends MenuC22760 implements SubMenu {
    /* JADX INFO: Access modifiers changed from: package-private */
    public SubMenuC22768(Context context, SupportSubMenu supportSubMenu) {
        super(context, supportSubMenu);
    }

    /* renamed from: ̗̙̖̖̖̙  reason: not valid java name and contains not printable characters */
    public SupportSubMenu mo73169() {
        return (SupportSubMenu) this.f68983;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        mo73169().setHeaderTitle(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        mo73169().setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        mo73169().setHeaderIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        mo73169().setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        mo73169().setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        mo73169().clearHeader();
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        mo73169().setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        mo73169().setIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return m69099(mo73169().getItem());
    }
}
