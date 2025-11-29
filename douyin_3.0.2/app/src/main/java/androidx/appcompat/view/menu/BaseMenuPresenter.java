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
    protected Context f742a;

    /* renamed from: b */
    protected Context f743b;

    /* renamed from: c */
    protected MenuBuilder f744c;

    /* renamed from: d */
    protected LayoutInflater f745d;

    /* renamed from: e */
    protected LayoutInflater f746e;

    /* renamed from: f */
    protected MenuView f747f;

    /* renamed from: g */
    private MenuPresenter.AbstractC0159a f748g;

    /* renamed from: h */
    private int f749h;

    /* renamed from: i */
    private int f750i;

    /* renamed from: j */
    private int f751j;

    /* renamed from: a */
    public abstract void mo38150a(MenuItemImpl iVar, MenuView.AbstractC0160a aVar);

    /* renamed from: a */
    public boolean mo38157a(int i, MenuItemImpl iVar) {
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo14686a(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo14679b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo14675b(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    public BaseMenuPresenter(Context context, int i, int i2) {
        this.f742a = context;
        this.f745d = LayoutInflater.from(context);
        this.f749h = i;
        this.f750i = i2;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14692a(Context context, MenuBuilder fVar) {
        this.f743b = context;
        this.f746e = LayoutInflater.from(this.f743b);
        this.f744c = fVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public MenuView mo14687a(ViewGroup viewGroup) {
        if (this.f747f == null) {
            this.f747f = (MenuView) this.f745d.inflate(this.f749h, viewGroup, false);
            this.f747f.mo14761a(this.f744c);
            mo14680a(true);
        }
        return this.f747f;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14680a(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.f747f;
        if (viewGroup != null) {
            MenuBuilder fVar = this.f744c;
            int i = 0;
            if (fVar != null) {
                fVar.m38266l();
                ArrayList<MenuItemImpl> k = this.f744c.m38267k();
                int size = k.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItemImpl iVar = k.get(i3);
                    if (mo38157a(i2, iVar)) {
                        View childAt = viewGroup.getChildAt(i2);
                        MenuItemImpl itemData = childAt instanceof MenuView.AbstractC0160a ? ((MenuView.AbstractC0160a) childAt).getItemData() : null;
                        View a = mo38151a(iVar, childAt, viewGroup);
                        if (iVar != itemData) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            m38331a(a, i2);
                        }
                        i2++;
                    }
                }
                i = i2;
            }
            while (i < viewGroup.getChildCount()) {
                if (!mo38152a(viewGroup, i)) {
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    protected void m38331a(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f747f).addView(view, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo38152a(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14683a(MenuPresenter.AbstractC0159a aVar) {
        this.f748g = aVar;
    }

    /* renamed from: a */
    public MenuPresenter.AbstractC0159a m38333a() {
        return this.f748g;
    }

    /* renamed from: b */
    public MenuView.AbstractC0160a m38330b(ViewGroup viewGroup) {
        return (MenuView.AbstractC0160a) this.f745d.inflate(this.f750i, viewGroup, false);
    }

    /* renamed from: a */
    public View mo38151a(MenuItemImpl iVar, View view, ViewGroup viewGroup) {
        MenuView.AbstractC0160a aVar;
        if (view instanceof MenuView.AbstractC0160a) {
            aVar = (MenuView.AbstractC0160a) view;
        } else {
            aVar = m38330b(viewGroup);
        }
        mo38150a(iVar, aVar);
        return (View) aVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14685a(MenuBuilder fVar, boolean z) {
        MenuPresenter.AbstractC0159a aVar = this.f748g;
        if (aVar != null) {
            aVar.mo38108a(fVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo14682a(SubMenuBuilder rVar) {
        MenuPresenter.AbstractC0159a aVar = this.f748g;
        if (aVar != null) {
            return aVar.mo38109a(rVar);
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: c */
    public int mo14673c() {
        return this.f751j;
    }

    /* renamed from: a */
    public void m38332a(int i) {
        this.f751j = i;
    }
}
