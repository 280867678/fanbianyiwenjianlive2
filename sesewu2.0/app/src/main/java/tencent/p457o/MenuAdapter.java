package tencent.p457o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
import tencent.p457o.MenuView;

/* renamed from: tencent.o.f */
/* loaded from: classes.dex */
public class MenuAdapter extends BaseAdapter {

    /* renamed from: a */
    public MenuBuilder f15119a;

    /* renamed from: b */
    public int f15120b = -1;

    /* renamed from: c */
    public boolean f15121c;

    /* renamed from: d */
    public final boolean f15122d;

    /* renamed from: e */
    public final LayoutInflater f15123e;

    /* renamed from: f */
    public final int f15124f;

    public MenuAdapter(MenuBuilder gVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.f15122d = z;
        this.f15123e = layoutInflater;
        this.f15119a = gVar;
        this.f15124f = i;
        m6676a();
    }

    /* renamed from: a */
    public void m6676a() {
        MenuBuilder gVar = this.f15119a;
        MenuItemImpl iVar = gVar.f15147v;
        if (iVar != null) {
            gVar.m6667i();
            ArrayList<MenuItemImpl> arrayList = gVar.f15135j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (arrayList.get(i) == iVar) {
                    this.f15120b = i;
                    return;
                }
            }
        }
        this.f15120b = -1;
    }

    /* renamed from: b */
    public MenuItemImpl getItem(int i) {
        ArrayList<MenuItemImpl> arrayList;
        if (this.f15122d) {
            MenuBuilder gVar = this.f15119a;
            gVar.m6667i();
            arrayList = gVar.f15135j;
        } else {
            arrayList = this.f15119a.m6666l();
        }
        int i2 = this.f15120b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<MenuItemImpl> arrayList;
        if (this.f15122d) {
            MenuBuilder gVar = this.f15119a;
            gVar.m6667i();
            arrayList = gVar.f15135j;
        } else {
            arrayList = this.f15119a.m6666l();
        }
        if (this.f15120b < 0) {
            return arrayList.size();
        }
        return arrayList.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f15123e.inflate(this.f15124f, viewGroup, false);
        }
        int i2 = getItem(i).f15158b;
        int i3 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f15119a.mo6609m() && i2 != (i3 >= 0 ? getItem(i3).f15158b : i2));
        MenuView.AbstractC3582a aVar = (MenuView.AbstractC3582a) view;
        if (this.f15121c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.mo6624d(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m6676a();
        super.notifyDataSetChanged();
    }
}
