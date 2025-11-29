package android.support.p036v7.view.menu;

import android.support.p036v7.view.menu.MenuView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* renamed from: android.support.v7.view.menu.g */
/* loaded from: classes.dex */
public class MenuAdapter extends BaseAdapter {

    /* renamed from: a */
    MenuBuilder f3224a;

    /* renamed from: b */
    private int f3225b = -1;

    /* renamed from: c */
    private boolean f3226c;

    /* renamed from: d */
    private final boolean f3227d;

    /* renamed from: e */
    private final LayoutInflater f3228e;

    /* renamed from: f */
    private final int f3229f;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public MenuAdapter(MenuBuilder hVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.f3227d = z;
        this.f3228e = layoutInflater;
        this.f3224a = hVar;
        this.f3229f = i;
        m23019b();
    }

    /* renamed from: a */
    public void m23020a(boolean z) {
        this.f3226c = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<MenuItemImpl> m = this.f3227d ? this.f3224a.m22977m() : this.f3224a.m22980j();
        if (this.f3225b < 0) {
            return m.size();
        }
        return m.size() - 1;
    }

    /* renamed from: a */
    public MenuBuilder m23022a() {
        return this.f3224a;
    }

    /* renamed from: a */
    public MenuItemImpl getItem(int i) {
        ArrayList<MenuItemImpl> m = this.f3227d ? this.f3224a.m22977m() : this.f3224a.m22980j();
        int i2 = this.f3225b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return m.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f3228e.inflate(this.f3229f, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f3224a.mo22891b() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        MenuView.AbstractC0615a aVar = (MenuView.AbstractC0615a) view;
        if (this.f3226c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.mo22907a(getItem(i), 0);
        return view;
    }

    /* renamed from: b */
    void m23019b() {
        MenuItemImpl s = this.f3224a.m22972s();
        if (s != null) {
            ArrayList<MenuItemImpl> m = this.f3224a.m22977m();
            int size = m.size();
            for (int i = 0; i < size; i++) {
                if (m.get(i) == s) {
                    this.f3225b = i;
                    return;
                }
            }
        }
        this.f3225b = -1;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m23019b();
        super.notifyDataSetChanged();
    }
}
