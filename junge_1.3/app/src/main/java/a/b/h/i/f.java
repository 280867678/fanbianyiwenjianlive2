package a.b.h.i;

import a.b.h.i.n;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f extends BaseAdapter {

    /* renamed from: b  reason: collision with root package name */
    public g f237b;

    /* renamed from: c  reason: collision with root package name */
    public int f238c = -1;

    /* renamed from: d  reason: collision with root package name */
    public boolean f239d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f240e;

    /* renamed from: f  reason: collision with root package name */
    public final LayoutInflater f241f;

    /* renamed from: g  reason: collision with root package name */
    public final int f242g;

    public f(g gVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.f240e = z;
        this.f241f = layoutInflater;
        this.f237b = gVar;
        this.f242g = i;
        a();
    }

    public void a() {
        g gVar = this.f237b;
        i iVar = gVar.v;
        if (iVar != null) {
            gVar.i();
            ArrayList<i> arrayList = gVar.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (arrayList.get(i) == iVar) {
                    this.f238c = i;
                    return;
                }
            }
        }
        this.f238c = -1;
    }

    /* renamed from: b */
    public i getItem(int i) {
        ArrayList<i> arrayList;
        if (this.f240e) {
            g gVar = this.f237b;
            gVar.i();
            arrayList = gVar.j;
        } else {
            arrayList = this.f237b.l();
        }
        int i2 = this.f238c;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<i> arrayList;
        if (this.f240e) {
            g gVar = this.f237b;
            gVar.i();
            arrayList = gVar.j;
        } else {
            arrayList = this.f237b.l();
        }
        int i = this.f238c;
        int size = arrayList.size();
        return i < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f241f.inflate(this.f242g, viewGroup, false);
        }
        int i2 = getItem(i).f254b;
        int i3 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f237b.m() && i2 != (i3 >= 0 ? getItem(i3).f254b : i2));
        n.a aVar = (n.a) view;
        if (this.f239d) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
