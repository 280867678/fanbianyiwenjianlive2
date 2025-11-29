package cd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.annotation.RestrictTo;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̙̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class SubMenuC22769 extends C22807 implements SubMenu {

    /* renamed from: ̗̖̙̗̗̖̗  reason: not valid java name and contains not printable characters */
    private C22817 f68902;

    /* renamed from: ̗̙̖̗̗̗̗  reason: not valid java name and contains not printable characters */
    private C22807 f68903;

    public SubMenuC22769(Context context, C22807 r2, C22817 r3) {
        super(context);
        this.f68903 = r2;
        this.f68902 = r3;
    }

    @Override // cd.C22807, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f68903.setQwertyMode(z);
    }

    @Override // cd.C22807
    /* renamed from: ̖̗̗̖̖  reason: not valid java name and contains not printable characters */
    public boolean mo73170() {
        return this.f68903.mo73170();
    }

    @Override // cd.C22807
    /* renamed from: ̙̗̖  reason: not valid java name and contains not printable characters */
    public void mo73173(boolean z) {
        this.f68903.mo73173(z);
    }

    @Override // cd.C22807
    /* renamed from: ̙̗̗̖̗  reason: not valid java name and contains not printable characters */
    public boolean mo73174() {
        return this.f68903.mo73174();
    }

    /* renamed from: ̗̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    public Menu m73172() {
        return this.f68903;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f68902;
    }

    @Override // cd.C22807
    /* renamed from: ̗ */
    public void mo69059(AbstractC22814 r2) {
        this.f68903.mo69059(r2);
    }

    @Override // cd.C22807
    /* renamed from: ̙̗̗̗̙  reason: not valid java name and contains not printable characters */
    public C22807 mo73175() {
        return this.f68903.mo73175();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // cd.C22807
    /* renamed from: ̗̗ */
    public boolean mo69052(C22807 r2, MenuItem menuItem) {
        return super.mo69052(r2, menuItem) || this.f68903.mo69052(r2, menuItem);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f68902.setIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f68902.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m69070(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.m73215(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m69047(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.m73224(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m69071(view);
    }

    @Override // cd.C22807
    /* renamed from: ̗̗ */
    public boolean mo69051(C22817 r2) {
        return this.f68903.mo69051(r2);
    }

    @Override // cd.C22807
    /* renamed from: ̗̖ */
    public boolean mo69056(C22817 r2) {
        return this.f68903.mo69056(r2);
    }

    @Override // cd.C22807
    /* renamed from: ̖̗̗̗̖  reason: not valid java name and contains not printable characters */
    public String mo73171() {
        C22817 r0 = this.f68902;
        int itemId = r0 != null ? r0.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo73171() + CryptoBox.decrypt("20A8FE156CD69E38") + itemId;
    }
}
