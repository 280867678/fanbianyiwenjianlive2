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
public abstract class AbstractC0128k implements AbstractC0136p, AbstractC0131m, AdapterView.OnItemClickListener {

    /* renamed from: a */
    private Rect f611a;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: A */
    public static C0115f m683A(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (C0115f) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C0115f) listAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public static int m684q(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i) {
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
    public static boolean m685z(C0116g c0116g) {
        int size = c0116g.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = c0116g.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: d */
    public int mo538d() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: f */
    public boolean mo539f(C0116g c0116g, C0120i c0120i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: g */
    public boolean mo540g(C0116g c0116g, C0120i c0120i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: i */
    public void mo542i(Context context, C0116g c0116g) {
    }

    /* renamed from: n */
    public abstract void mo564n(C0116g c0116g);

    /* renamed from: o */
    protected boolean mo565o() {
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m683A(listAdapter).f531a.mo617O((MenuItem) listAdapter.getItem(i), this, mo565o() ? 0 : 4);
    }

    /* renamed from: p */
    public Rect mo815p() {
        return this.f611a;
    }

    /* renamed from: r */
    public abstract void mo568r(View view);

    /* renamed from: s */
    public void mo816s(Rect rect) {
        this.f611a = rect;
    }

    /* renamed from: t */
    public abstract void mo570t(boolean z);

    /* renamed from: u */
    public abstract void mo571u(int i);

    /* renamed from: v */
    public abstract void mo572v(int i);

    /* renamed from: w */
    public abstract void mo573w(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: x */
    public abstract void mo574x(boolean z);

    /* renamed from: y */
    public abstract void mo575y(int i);
}
