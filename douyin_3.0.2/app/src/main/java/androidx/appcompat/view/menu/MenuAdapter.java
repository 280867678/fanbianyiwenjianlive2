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
    MenuBuilder f769a;

    /* renamed from: b */
    private int f770b = -1;

    /* renamed from: c */
    private boolean f771c;

    /* renamed from: d */
    private final boolean f772d;

    /* renamed from: e */
    private final LayoutInflater f773e;

    /* renamed from: f */
    private final int f774f;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public MenuAdapter(MenuBuilder fVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.f772d = z;
        this.f773e = layoutInflater;
        this.f769a = fVar;
        this.f774f = i;
        m38312c();
    }

    /* renamed from: a */
    public boolean m38316a() {
        return this.f771c;
    }

    /* renamed from: a */
    public void m38314a(boolean z) {
        this.f771c = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<MenuItemImpl> n = this.f772d ? this.f769a.m38264n() : this.f769a.m38267k();
        if (this.f770b < 0) {
            return n.size();
        }
        return n.size() - 1;
    }

    /* renamed from: b */
    public MenuBuilder m38313b() {
        return this.f769a;
    }

    /* renamed from: a */
    public MenuItemImpl getItem(int i) {
        ArrayList<MenuItemImpl> n = this.f772d ? this.f769a.m38264n() : this.f769a.m38267k();
        int i2 = this.f770b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return n.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f773e.inflate(this.f774f, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f769a.mo38191b() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        MenuView.AbstractC0160a aVar = (MenuView.AbstractC0160a) view;
        if (this.f771c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.mo14768a(getItem(i), 0);
        return view;
    }

    /* renamed from: c */
    void m38312c() {
        MenuItemImpl t = this.f769a.m38259t();
        if (t != null) {
            ArrayList<MenuItemImpl> n = this.f769a.m38264n();
            int size = n.size();
            for (int i = 0; i < size; i++) {
                if (n.get(i) == t) {
                    this.f770b = i;
                    return;
                }
            }
        }
        this.f770b = -1;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m38312c();
        super.notifyDataSetChanged();
    }
}
