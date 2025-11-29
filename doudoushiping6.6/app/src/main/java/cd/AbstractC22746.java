package cd;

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
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̖̙̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public abstract class AbstractC22746 implements AdapterView.OnItemClickListener, AbstractC22750, AbstractC22759 {

    /* renamed from: ̗̖̖̗̗̙̙  reason: not valid java name and contains not printable characters */
    private Rect f68857;

    @Override // cd.AbstractC22750
    public int getId() {
        return 0;
    }

    public abstract void setAnchorView(View view);

    public abstract void setForceShowIcon(boolean z);

    public abstract void setGravity(int i);

    public abstract void setHorizontalOffset(int i);

    public abstract void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener);

    public abstract void setVerticalOffset(int i);

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public boolean mo69080(C22807 r1, C22817 r2) {
        return false;
    }

    /* renamed from: ̖̗̗̗̗  reason: not valid java name and contains not printable characters */
    protected boolean mo73149() {
        return true;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public void mo69077(@AbstractC22905 Context context, @AbstractC22926 C22807 r2) {
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public boolean mo69075(C22807 r1, C22817 r2) {
        return false;
    }

    /* renamed from: ̗̖ */
    public abstract void mo69085(C22807 r1);

    /* renamed from: ̙̗̗  reason: not valid java name and contains not printable characters */
    public abstract void mo73151(boolean z);

    /* renamed from: ̗̗ */
    public void m69121(Rect rect) {
        this.f68857 = rect;
    }

    /* renamed from: ̗̖̙̖̖̗  reason: not valid java name and contains not printable characters */
    public Rect m73150() {
        return this.f68857;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖̙ */
    public AbstractC22755 mo69078(ViewGroup viewGroup) {
        throw new UnsupportedOperationException(CryptoBox.decrypt("356E0E0818E99571C9BAF33876C60153C9F9897A2772381FA1F9724D5B5796DAE0620B4641C1C31D"));
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m69123(listAdapter).f69029.m69063((MenuItem) listAdapter.getItem(i), this, mo73149() ? 0 : 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̗ */
    public static int m69122(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        ViewGroup viewGroup2 = viewGroup;
        View view = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (viewGroup2 == null) {
                viewGroup2 = new FrameLayout(context);
            }
            view = listAdapter.getView(i4, view, viewGroup2);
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
    /* renamed from: ̗ */
    public static C22808 m69123(ListAdapter listAdapter) {
        if (listAdapter instanceof HeaderViewListAdapter) {
            return (C22808) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter();
        }
        return (C22808) listAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̖̗ */
    public static boolean m69124(C22807 r5) {
        int size = r5.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = r5.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }
}
