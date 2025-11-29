package d.e.d.h1;

import android.support.v4.app.FragmentActivity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import com.duoduo.data.model.c;
import java.util.List;

/* compiled from: MapExpandableAdapter.java */
/* loaded from: classes.dex */
public abstract class p<T> extends BaseExpandableListAdapter {

    /* renamed from: a  reason: collision with root package name */
    protected FragmentActivity f8706a;

    /* renamed from: b  reason: collision with root package name */
    private List<c> f8707b;

    /* renamed from: c  reason: collision with root package name */
    private SparseArray<List<T>> f8708c = new SparseArray<>();

    public p(FragmentActivity fragmentActivity) {
        this.f8706a = fragmentActivity;
    }

    public void a(List<c> list, SparseArray<List<T>> sparseArray) {
        this.f8707b = list;
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f8708c.put(i2, sparseArray.get(i2));
        }
        b();
    }

    public void b(int i2, List<T> list) {
        if (list != null) {
            this.f8708c.put(i2, list);
            b();
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public T getChild(int i2, int i3) {
        return this.f8708c.get(i2).get(i3);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i2, int i3) {
        return i3;
    }

    @Override // android.widget.ExpandableListAdapter
    public abstract View getChildView(int i2, int i3, boolean z, View view, ViewGroup viewGroup);

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i2) {
        if (this.f8708c.get(i2) != null) {
            return this.f8708c.get(i2).size();
        }
        return 0;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        List<c> list = this.f8707b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public abstract View getGroupView(int i2, boolean z, View view, ViewGroup viewGroup);

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i2, int i3) {
        return true;
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public boolean isEmpty() {
        return false;
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupCollapsed(int i2) {
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupExpanded(int i2) {
    }

    @Override // android.widget.ExpandableListAdapter
    public c getGroup(int i2) {
        return this.f8707b.get(i2);
    }

    public void b() {
        notifyDataSetChanged();
    }

    public void a() {
        List<c> list = this.f8707b;
        if (list != null) {
            list.clear();
        }
        SparseArray<List<T>> sparseArray = this.f8708c;
        if (sparseArray != null) {
            sparseArray.clear();
        }
        b();
    }

    public void a(int i2, List<T> list) {
        if (list != null) {
            List<T> list2 = this.f8708c.get(i2);
            if (list2 != null) {
                list2.addAll(list);
            }
            b();
        }
    }
}
