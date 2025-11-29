package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.b */
/* loaded from: classes.dex */
public abstract class BaseMenuPresenter implements MenuPresenter {

    /* renamed from: a */
    protected Context f736a;

    /* renamed from: b */
    protected Context f737b;

    /* renamed from: c */
    protected MenuBuilder f738c;

    /* renamed from: d */
    protected LayoutInflater f739d;

    /* renamed from: e */
    protected LayoutInflater f740e;

    /* renamed from: f */
    protected MenuView f741f;

    /* renamed from: g */
    private MenuPresenter.AbstractC0163a f742g;

    /* renamed from: h */
    private int f743h;

    /* renamed from: i */
    private int f744i;

    /* renamed from: j */
    private int f745j;

    /* renamed from: a */
    public abstract void mo43074a(MenuItemImpl iVar, MenuView.AbstractC0164a aVar);

    /* renamed from: a */
    public boolean mo43081a(int i, MenuItemImpl iVar) {
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo17271a(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo17264b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo17260b(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    public BaseMenuPresenter(Context context, int i, int i2) {
        this.f736a = context;
        this.f739d = LayoutInflater.from(context);
        this.f743h = i;
        this.f744i = i2;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17277a(Context context, MenuBuilder fVar) {
        this.f737b = context;
        this.f740e = LayoutInflater.from(this.f737b);
        this.f738c = fVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public MenuView mo17272a(ViewGroup viewGroup) {
        if (this.f741f == null) {
            this.f741f = (MenuView) this.f739d.inflate(this.f743h, viewGroup, false);
            this.f741f.mo17346a(this.f738c);
            mo17265a(true);
        }
        return this.f741f;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17265a(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.f741f;
        if (viewGroup != null) {
            MenuBuilder fVar = this.f738c;
            int i = 0;
            if (fVar != null) {
                fVar.m43190l();
                ArrayList<MenuItemImpl> k = this.f738c.m43191k();
                int size = k.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItemImpl iVar = k.get(i3);
                    if (mo43081a(i2, iVar)) {
                        View childAt = viewGroup.getChildAt(i2);
                        MenuItemImpl itemData = childAt instanceof MenuView.AbstractC0164a ? ((MenuView.AbstractC0164a) childAt).getItemData() : null;
                        View a = mo43075a(iVar, childAt, viewGroup);
                        if (iVar != itemData) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            m43255a(a, i2);
                        }
                        i2++;
                    }
                }
                i = i2;
            }
            while (i < viewGroup.getChildCount()) {
                if (!mo43076a(viewGroup, i)) {
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    protected void m43255a(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f741f).addView(view, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo43076a(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17268a(MenuPresenter.AbstractC0163a aVar) {
        this.f742g = aVar;
    }

    /* renamed from: a */
    public MenuPresenter.AbstractC0163a m43257a() {
        return this.f742g;
    }

    /* renamed from: b */
    public MenuView.AbstractC0164a m43254b(ViewGroup viewGroup) {
        return (MenuView.AbstractC0164a) this.f739d.inflate(this.f744i, viewGroup, false);
    }

    /* renamed from: a */
    public View mo43075a(MenuItemImpl iVar, View view, ViewGroup viewGroup) {
        MenuView.AbstractC0164a aVar;
        if (view instanceof MenuView.AbstractC0164a) {
            aVar = (MenuView.AbstractC0164a) view;
        } else {
            aVar = m43254b(viewGroup);
        }
        mo43074a(iVar, aVar);
        return (View) aVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17270a(MenuBuilder fVar, boolean z) {
        MenuPresenter.AbstractC0163a aVar = this.f742g;
        if (aVar != null) {
            aVar.mo43031a(fVar, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.f] */
    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo17267a(SubMenuBuilder rVar) {
        MenuPresenter.AbstractC0163a aVar = this.f742g;
        SubMenuBuilder rVar2 = rVar;
        if (aVar == null) {
            return false;
        }
        if (rVar == null) {
            rVar2 = this.f738c;
        }
        return aVar.mo43032a(rVar2);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: c */
    public int mo17258c() {
        return this.f745j;
    }

    /* renamed from: a */
    public void m43256a(int i) {
        this.f745j = i;
    }
}
