package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.k */
/* loaded from: classes.dex */
public abstract class AbstractC0138k implements AbstractC0146p, AbstractC0141m, AdapterView.OnItemClickListener {

    /* renamed from: a */
    private Rect f611a;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: A */
    public static C0125f m27149A(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (C0125f) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C0125f) listAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public static int m27146q(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        View view = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i4, view, viewGroup);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: z */
    public static boolean m27144z(C0126g c0126g) {
        int size = c0126g.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = c0126g.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: d */
    public int mo10292d() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: f */
    public boolean mo10290f(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: g */
    public boolean mo10289g(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: i */
    public void mo10288i(Context context, C0126g c0126g) {
    }

    /* renamed from: n */
    public abstract void mo27128n(C0126g c0126g);

    /* renamed from: o */
    protected boolean mo27148o() {
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m27149A(listAdapter).f531a.m27219O((MenuItem) listAdapter.getItem(i), this, mo27148o() ? 0 : 4);
    }

    /* renamed from: p */
    public Rect m27147p() {
        return this.f611a;
    }

    /* renamed from: r */
    public abstract void mo27127r(View view);

    /* renamed from: s */
    public void m27145s(Rect rect) {
        this.f611a = rect;
    }

    /* renamed from: t */
    public abstract void mo27126t(boolean z);

    /* renamed from: u */
    public abstract void mo27125u(int i);

    /* renamed from: v */
    public abstract void mo27124v(int i);

    /* renamed from: w */
    public abstract void mo27123w(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: x */
    public abstract void mo27122x(boolean z);

    /* renamed from: y */
    public abstract void mo27121y(int i);
}
