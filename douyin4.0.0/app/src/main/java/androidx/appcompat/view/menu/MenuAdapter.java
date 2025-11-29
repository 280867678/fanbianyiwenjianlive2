package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuView;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.e */
/* loaded from: classes.dex */
public class MenuAdapter extends BaseAdapter {

    /* renamed from: a */
    MenuBuilder f763a;

    /* renamed from: b */
    private int f764b = -1;

    /* renamed from: c */
    private boolean f765c;

    /* renamed from: d */
    private final boolean f766d;

    /* renamed from: e */
    private final LayoutInflater f767e;

    /* renamed from: f */
    private final int f768f;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public MenuAdapter(MenuBuilder fVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.f766d = z;
        this.f767e = layoutInflater;
        this.f763a = fVar;
        this.f768f = i;
        m43236c();
    }

    /* renamed from: a */
    public boolean m43240a() {
        return this.f765c;
    }

    /* renamed from: a */
    public void m43238a(boolean z) {
        this.f765c = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<MenuItemImpl> n = this.f766d ? this.f763a.m43188n() : this.f763a.m43191k();
        if (this.f764b < 0) {
            return n.size();
        }
        return n.size() - 1;
    }

    /* renamed from: b */
    public MenuBuilder m43237b() {
        return this.f763a;
    }

    /* renamed from: a */
    public MenuItemImpl getItem(int i) {
        ArrayList<MenuItemImpl> n = this.f766d ? this.f763a.m43188n() : this.f763a.m43191k();
        int i2 = this.f764b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return n.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f767e.inflate(this.f768f, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f763a.mo43115b() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        MenuView.AbstractC0164a aVar = (MenuView.AbstractC0164a) view;
        if (this.f765c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.mo17353a(getItem(i), 0);
        return view;
    }

    /* renamed from: c */
    void m43236c() {
        MenuItemImpl t = this.f763a.m43183t();
        if (t != null) {
            ArrayList<MenuItemImpl> n = this.f763a.m43188n();
            int size = n.size();
            for (int i = 0; i < size; i++) {
                if (n.get(i) == t) {
                    this.f764b = i;
                    return;
                }
            }
        }
        this.f764b = -1;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m43236c();
        super.notifyDataSetChanged();
    }
}
