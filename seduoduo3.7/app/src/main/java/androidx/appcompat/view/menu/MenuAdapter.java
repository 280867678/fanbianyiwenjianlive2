package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.MenuView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class MenuAdapter extends BaseAdapter {

    /* renamed from: a */
    public MenuBuilder f674a;

    /* renamed from: b */
    public int f675b = -1;

    /* renamed from: c */
    public boolean f676c;

    /* renamed from: d */
    public final boolean f677d;

    /* renamed from: e */
    public final LayoutInflater f678e;

    /* renamed from: f */
    public final int f679f;

    public MenuAdapter(MenuBuilder menuBuilder, LayoutInflater layoutInflater, boolean z, int i) {
        this.f677d = z;
        this.f678e = layoutInflater;
        this.f674a = menuBuilder;
        this.f679f = i;
        m42312a();
    }

    /* renamed from: a */
    public void m42311a(boolean z) {
        this.f676c = z;
    }

    /* renamed from: b */
    public MenuBuilder m42310b() {
        return this.f674a;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<MenuItemImpl> j = this.f677d ? this.f674a.m42266j() : this.f674a.m42263n();
        if (this.f675b < 0) {
            return j.size();
        }
        return j.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f678e.inflate(this.f679f, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f674a.mo42198o() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        MenuView.ItemView itemView = (MenuView.ItemView) view;
        if (this.f676c) {
            listMenuItemView.setForceShowIcon(true);
        }
        itemView.mo20458a(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m42312a();
        super.notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m42312a() {
        MenuItemImpl f = this.f674a.m42272f();
        if (f != null) {
            ArrayList<MenuItemImpl> j = this.f674a.m42266j();
            int size = j.size();
            for (int i = 0; i < size; i++) {
                if (j.get(i) == f) {
                    this.f675b = i;
                    return;
                }
            }
        }
        this.f675b = -1;
    }

    @Override // android.widget.Adapter
    public MenuItemImpl getItem(int i) {
        ArrayList<MenuItemImpl> j = this.f677d ? this.f674a.m42266j() : this.f674a.m42263n();
        int i2 = this.f675b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return j.get(i);
    }
}
