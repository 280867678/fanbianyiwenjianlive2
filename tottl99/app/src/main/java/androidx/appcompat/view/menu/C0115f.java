package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.AbstractC0133n;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.view.menu.f */
/* loaded from: classes.dex */
public class C0115f extends BaseAdapter {

    /* renamed from: a */
    C0116g f531a;

    /* renamed from: b */
    private int f532b = -1;

    /* renamed from: c */
    private boolean f533c;

    /* renamed from: d */
    private final boolean f534d;

    /* renamed from: e */
    private final LayoutInflater f535e;

    /* renamed from: f */
    private final int f536f;

    public C0115f(C0116g c0116g, LayoutInflater layoutInflater, boolean z, int i) {
        this.f534d = z;
        this.f535e = layoutInflater;
        this.f531a = c0116g;
        this.f536f = i;
        mo595a();
    }

    /* renamed from: a */
    void mo595a() {
        C0120i mo677x = this.f531a.mo677x();
        if (mo677x != null) {
            ArrayList<C0120i> mo605B = this.f531a.mo605B();
            int size = mo605B.size();
            for (int i = 0; i < size; i++) {
                if (mo605B.get(i) == mo677x) {
                    this.f532b = i;
                    return;
                }
            }
        }
        this.f532b = -1;
    }

    /* renamed from: b */
    public C0116g mo596b() {
        return this.f531a;
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public C0120i getItem(int i) {
        ArrayList<C0120i> mo605B = this.f534d ? this.f531a.mo605B() : this.f531a.mo609G();
        int i2 = this.f532b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return mo605B.get(i);
    }

    /* renamed from: d */
    public void mo598d(boolean z) {
        this.f533c = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<C0120i> mo605B = this.f534d ? this.f531a.mo605B() : this.f531a.mo609G();
        int i = this.f532b;
        int size = mo605B.size();
        return i < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f535e.inflate(this.f536f, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f531a.mo610H() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        AbstractC0133n.AbstractC0134a abstractC0134a = (AbstractC0133n.AbstractC0134a) view;
        if (this.f533c) {
            listMenuItemView.setForceShowIcon(true);
        }
        abstractC0134a.mo443e(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        mo595a();
        super.notifyDataSetChanged();
    }
}
