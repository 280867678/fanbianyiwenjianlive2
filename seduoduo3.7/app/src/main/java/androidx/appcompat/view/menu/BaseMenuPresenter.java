package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class BaseMenuPresenter implements MenuPresenter {

    /* renamed from: a */
    public Context f597a;

    /* renamed from: b */
    public Context f598b;

    /* renamed from: c */
    public MenuBuilder f599c;

    /* renamed from: d */
    public LayoutInflater f600d;

    /* renamed from: e */
    public LayoutInflater f601e;

    /* renamed from: f */
    public MenuPresenter.Callback f602f;

    /* renamed from: g */
    public int f603g;

    /* renamed from: h */
    public int f604h;

    /* renamed from: i */
    public MenuView f605i;

    /* renamed from: j */
    public int f606j;

    public BaseMenuPresenter(Context context, int i, int i2) {
        this.f597a = context;
        this.f600d = LayoutInflater.from(context);
        this.f603g = i;
        this.f604h = i2;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20437a(Context context, MenuBuilder menuBuilder) {
        this.f598b = context;
        this.f601e = LayoutInflater.from(this.f598b);
        this.f599c = menuBuilder;
    }

    /* renamed from: a */
    public abstract void mo42156a(MenuItemImpl menuItemImpl, MenuView.ItemView itemView);

    /* renamed from: a */
    public boolean mo42162a(int i, MenuItemImpl menuItemImpl) {
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo20435a(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    /* renamed from: b */
    public MenuView mo42153b(ViewGroup viewGroup) {
        if (this.f605i == null) {
            this.f605i = (MenuView) this.f600d.inflate(this.f603g, viewGroup, false);
            this.f605i.mo20446a(this.f599c);
            mo20431a(true);
        }
        return this.f605i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo20430b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo20429b(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    /* renamed from: c */
    public MenuPresenter.Callback m42337c() {
        return this.f602f;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.f606j;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20431a(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.f605i;
        if (viewGroup != null) {
            MenuBuilder menuBuilder = this.f599c;
            int i = 0;
            if (menuBuilder != null) {
                menuBuilder.m42289b();
                ArrayList<MenuItemImpl> n = this.f599c.m42263n();
                int size = n.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItemImpl menuItemImpl = n.get(i3);
                    if (mo42162a(i2, menuItemImpl)) {
                        View childAt = viewGroup.getChildAt(i2);
                        MenuItemImpl itemData = childAt instanceof MenuView.ItemView ? ((MenuView.ItemView) childAt).getItemData() : null;
                        View a = mo42157a(menuItemImpl, childAt, viewGroup);
                        if (menuItemImpl != itemData) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            m42339a(a, i2);
                        }
                        i2++;
                    }
                }
                i = i2;
            }
            while (i < viewGroup.getChildCount()) {
                if (!mo42158a(viewGroup, i)) {
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    public void m42339a(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f605i).addView(view, i);
    }

    /* renamed from: a */
    public boolean mo42158a(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo42210a(MenuPresenter.Callback callback) {
        this.f602f = callback;
    }

    /* renamed from: a */
    public MenuView.ItemView m42338a(ViewGroup viewGroup) {
        return (MenuView.ItemView) this.f600d.inflate(this.f604h, viewGroup, false);
    }

    /* renamed from: a */
    public View mo42157a(MenuItemImpl menuItemImpl, View view, ViewGroup viewGroup) {
        MenuView.ItemView itemView;
        if (view instanceof MenuView.ItemView) {
            itemView = (MenuView.ItemView) view;
        } else {
            itemView = m42338a(viewGroup);
        }
        mo42156a(menuItemImpl, itemView);
        return (View) itemView;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20434a(MenuBuilder menuBuilder, boolean z) {
        MenuPresenter.Callback callback = this.f602f;
        if (callback != null) {
            callback.mo42119a(menuBuilder, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.MenuBuilder] */
    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo20433a(SubMenuBuilder subMenuBuilder) {
        MenuPresenter.Callback callback = this.f602f;
        SubMenuBuilder subMenuBuilder2 = subMenuBuilder;
        if (callback == null) {
            return false;
        }
        if (subMenuBuilder == null) {
            subMenuBuilder2 = this.f599c;
        }
        return callback.mo42120a(subMenuBuilder2);
    }

    /* renamed from: a */
    public void m42340a(int i) {
        this.f606j = i;
    }
}
