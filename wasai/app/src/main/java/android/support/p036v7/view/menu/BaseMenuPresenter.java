package android.support.p036v7.view.menu;

import android.content.Context;
import android.support.p036v7.view.menu.MenuPresenter;
import android.support.p036v7.view.menu.MenuView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* renamed from: android.support.v7.view.menu.b */
/* loaded from: classes.dex */
public abstract class BaseMenuPresenter implements MenuPresenter {

    /* renamed from: a */
    protected Context f3162a;

    /* renamed from: b */
    protected Context f3163b;

    /* renamed from: c */
    protected MenuBuilder f3164c;

    /* renamed from: d */
    protected LayoutInflater f3165d;

    /* renamed from: e */
    protected LayoutInflater f3166e;

    /* renamed from: f */
    protected MenuView f3167f;

    /* renamed from: g */
    private MenuPresenter.AbstractC0614a f3168g;

    /* renamed from: h */
    private int f3169h;

    /* renamed from: i */
    private int f3170i;

    /* renamed from: j */
    private int f3171j;

    /* renamed from: a */
    public abstract void mo21884a(MenuItemImpl jVar, MenuView.AbstractC0615a aVar);

    /* renamed from: a */
    public boolean mo21889a(int i, MenuItemImpl jVar) {
        return true;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo22436a(MenuBuilder hVar, MenuItemImpl jVar) {
        return false;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo21875b() {
        return false;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo22434b(MenuBuilder hVar, MenuItemImpl jVar) {
        return false;
    }

    public BaseMenuPresenter(Context context, int i, int i2) {
        this.f3162a = context;
        this.f3165d = LayoutInflater.from(context);
        this.f3169h = i;
        this.f3170i = i2;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo21888a(Context context, MenuBuilder hVar) {
        this.f3163b = context;
        this.f3166e = LayoutInflater.from(this.f3163b);
        this.f3164c = hVar;
    }

    /* renamed from: a */
    public MenuView mo21878a(ViewGroup viewGroup) {
        if (this.f3167f == null) {
            this.f3167f = (MenuView) this.f3165d.inflate(this.f3169h, viewGroup, false);
            this.f3167f.mo22855a(this.f3164c);
            mo21873b(true);
        }
        return this.f3167f;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public void mo21873b(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.f3167f;
        if (viewGroup != null) {
            MenuBuilder hVar = this.f3164c;
            int i = 0;
            if (hVar != null) {
                hVar.m22979k();
                ArrayList<MenuItemImpl> j = this.f3164c.m22980j();
                int size = j.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItemImpl jVar = j.get(i3);
                    if (mo21889a(i2, jVar)) {
                        View childAt = viewGroup.getChildAt(i2);
                        MenuItemImpl itemData = childAt instanceof MenuView.AbstractC0615a ? ((MenuView.AbstractC0615a) childAt).getItemData() : null;
                        View a = mo21883a(jVar, childAt, viewGroup);
                        if (jVar != itemData) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            m23041a(a, i2);
                        }
                        i2++;
                    }
                }
                i = i2;
            }
            while (i < viewGroup.getChildCount()) {
                if (!mo21877a(viewGroup, i)) {
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    protected void m23041a(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f3167f).addView(view, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo21877a(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo22435a(MenuPresenter.AbstractC0614a aVar) {
        this.f3168g = aVar;
    }

    /* renamed from: a */
    public MenuPresenter.AbstractC0614a m23043a() {
        return this.f3168g;
    }

    /* renamed from: b */
    public MenuView.AbstractC0615a m23040b(ViewGroup viewGroup) {
        return (MenuView.AbstractC0615a) this.f3165d.inflate(this.f3170i, viewGroup, false);
    }

    /* renamed from: a */
    public View mo21883a(MenuItemImpl jVar, View view, ViewGroup viewGroup) {
        MenuView.AbstractC0615a aVar;
        if (view instanceof MenuView.AbstractC0615a) {
            aVar = (MenuView.AbstractC0615a) view;
        } else {
            aVar = m23040b(viewGroup);
        }
        mo21884a(jVar, aVar);
        return (View) aVar;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo21885a(MenuBuilder hVar, boolean z) {
        MenuPresenter.AbstractC0614a aVar = this.f3168g;
        if (aVar != null) {
            aVar.mo21853a(hVar, z);
        }
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo21882a(SubMenuBuilder uVar) {
        MenuPresenter.AbstractC0614a aVar = this.f3168g;
        if (aVar != null) {
            return aVar.mo21854a(uVar);
        }
        return false;
    }

    /* renamed from: a */
    public void m23042a(int i) {
        this.f3171j = i;
    }
}
