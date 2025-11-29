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
    public C0126g mo27120F() {
        return this.f649B.mo27120F();
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: H */
    public boolean mo27119H() {
        return this.f649B.mo27119H();
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: I */
    public boolean mo27118I() {
        return this.f649B.mo27118I();
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: J */
    public boolean mo27117J() {
        return this.f649B.mo27117J();
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: V */
    public void mo27116V(C0126g.AbstractC0127a abstractC0127a) {
        this.f649B.mo27116V(abstractC0127a);
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: f */
    public boolean mo27115f(C0130i c0130i) {
        return this.f649B.mo27115f(c0130i);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f650C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: h */
    public boolean mo27114h(C0126g c0126g, MenuItem menuItem) {
        return super.mo27114h(c0126g, menuItem) || this.f649B.mo27114h(c0126g, menuItem);
    }

    /* renamed from: i0 */
    public Menu m27113i0() {
        return this.f649B;
    }

    @Override // androidx.appcompat.view.menu.C0126g
    /* renamed from: m */
    public boolean mo27112m(C0130i c0130i) {
        return this.f649B.mo27112m(c0130i);
    }

    @Override // androidx.appcompat.view.menu.C0126g, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f649B.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.m27210Y(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m27209Z(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.m27206b0(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m27204c0(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m27202d0(view);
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
    public String mo27111v() {
        C0130i c0130i = this.f650C;
        int itemId = c0130i != null ? c0130i.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo27111v() + ":" + itemId;
    }
}
