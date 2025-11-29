package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

/* compiled from: MenuAdapter.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class e extends BaseAdapter {
    f o0;
    private int p0 = -1;
    private boolean q0;
    private final boolean r0;
    private final LayoutInflater s0;
    private final int t0;

    public e(f fVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.r0 = z;
        this.s0 = layoutInflater;
        this.o0 = fVar;
        this.t0 = i;
        a();
    }

    public void a(boolean z) {
        this.q0 = z;
    }

    public f b() {
        return this.o0;
    }

    public boolean c() {
        return this.q0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<i> k = this.r0 ? this.o0.k() : this.o0.o();
        if (this.p0 < 0) {
            return k.size();
        }
        return k.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.s0.inflate(this.t0, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.o0.p() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        n.a aVar = (n.a) view;
        if (this.q0) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.a(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }

    void a() {
        i g = this.o0.g();
        if (g != null) {
            ArrayList<i> k = this.o0.k();
            int size = k.size();
            for (int i = 0; i < size; i++) {
                if (k.get(i) == g) {
                    this.p0 = i;
                    return;
                }
            }
        }
        this.p0 = -1;
    }

    @Override // android.widget.Adapter
    public i getItem(int i) {
        ArrayList<i> k = this.r0 ? this.o0.k() : this.o0.o();
        int i2 = this.p0;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return k.get(i);
    }
}
