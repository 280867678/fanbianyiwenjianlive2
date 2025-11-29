package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.AbstractC0143n;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.view.menu.f */
/* loaded from: classes.dex */
public class C0125f extends BaseAdapter {

    /* renamed from: a */
    C0126g f531a;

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

    public C0125f(C0126g c0126g, LayoutInflater layoutInflater, boolean z, int i) {
        this.f534d = z;
        this.f535e = layoutInflater;
        this.f531a = c0126g;
        this.f536f = i;
        m27232a();
    }

    /* renamed from: a */
    void m27232a() {
        C0130i m27182x = this.f531a.m27182x();
        if (m27182x != null) {
            ArrayList<C0130i> m27227B = this.f531a.m27227B();
            int size = m27227B.size();
            for (int i = 0; i < size; i++) {
                if (m27227B.get(i) == m27182x) {
                    this.f532b = i;
                    return;
                }
            }
        }
        this.f532b = -1;
    }

    /* renamed from: b */
    public C0126g m27231b() {
        return this.f531a;
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public C0130i getItem(int i) {
        ArrayList<C0130i> m27227B = this.f534d ? this.f531a.m27227B() : this.f531a.m27223G();
        int i2 = this.f532b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return m27227B.get(i);
    }

    /* renamed from: d */
    public void m27229d(boolean z) {
        this.f533c = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<C0130i> m27227B = this.f534d ? this.f531a.m27227B() : this.f531a.m27223G();
        int i = this.f532b;
        int size = m27227B.size();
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
        listMenuItemView.setGroupDividerEnabled(this.f531a.mo27119H() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        AbstractC0143n.AbstractC0144a abstractC0144a = (AbstractC0143n.AbstractC0144a) view;
        if (this.f533c) {
            listMenuItemView.setForceShowIcon(true);
        }
        abstractC0144a.mo10380e(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m27232a();
        super.notifyDataSetChanged();
    }
}
