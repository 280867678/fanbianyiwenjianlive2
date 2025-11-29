package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;

/* compiled from: SubMenuBuilder.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class r extends f implements SubMenu {
    private f Q;
    private i R;

    public r(Context context, f fVar, i iVar) {
        super(context);
        this.Q = fVar;
        this.R = iVar;
    }

    @Override // androidx.appcompat.view.menu.f
    public void a(f.a aVar) {
        this.Q.a(aVar);
    }

    @Override // androidx.appcompat.view.menu.f
    public boolean b(i iVar) {
        return this.Q.b(iVar);
    }

    @Override // androidx.appcompat.view.menu.f
    public void e(boolean z) {
        this.Q.e(z);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.R;
    }

    @Override // androidx.appcompat.view.menu.f
    public f n() {
        return this.Q.n();
    }

    @Override // androidx.appcompat.view.menu.f
    public boolean p() {
        return this.Q.p();
    }

    @Override // androidx.appcompat.view.menu.f
    public boolean q() {
        return this.Q.q();
    }

    @Override // androidx.appcompat.view.menu.f
    public boolean r() {
        return this.Q.r();
    }

    @Override // androidx.appcompat.view.menu.f, androidx.core.d.b.a, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.Q.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.a(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.a(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.a(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.R.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.Q.setQwertyMode(z);
    }

    public Menu u() {
        return this.Q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.view.menu.f
    public boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
        return super.a(fVar, menuItem) || this.Q.a(fVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f
    public String e() {
        i iVar = this.R;
        int itemId = iVar != null ? iVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.e() + ":" + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.e(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.f(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.R.setIcon(i);
        return this;
    }

    @Override // androidx.appcompat.view.menu.f
    public boolean a(i iVar) {
        return this.Q.a(iVar);
    }
}
