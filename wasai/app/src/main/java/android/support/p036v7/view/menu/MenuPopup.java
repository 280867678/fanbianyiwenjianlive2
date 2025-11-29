package android.support.p036v7.view.menu;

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
/* renamed from: android.support.v7.view.menu.m */
/* loaded from: classes.dex */
public abstract class MenuPopup implements MenuPresenter, ShowableListMenu, AdapterView.OnItemClickListener {

    /* renamed from: a */
    private Rect f3301a;

    /* renamed from: a */
    public abstract void mo22903a(int i);

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo21888a(Context context, MenuBuilder hVar) {
    }

    /* renamed from: a */
    public abstract void mo22902a(MenuBuilder hVar);

    /* renamed from: a */
    public abstract void mo22901a(View view);

    /* renamed from: a */
    public abstract void mo22900a(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: a */
    public abstract void mo22899a(boolean z);

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo22436a(MenuBuilder hVar, MenuItemImpl jVar) {
        return false;
    }

    /* renamed from: b */
    public abstract void mo22898b(int i);

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo22434b(MenuBuilder hVar, MenuItemImpl jVar) {
        return false;
    }

    /* renamed from: c */
    public abstract void mo22897c(int i);

    /* renamed from: c */
    public abstract void mo22896c(boolean z);

    /* renamed from: f */
    protected boolean mo22923f() {
        return true;
    }

    /* renamed from: a */
    public void m22927a(Rect rect) {
        this.f3301a = rect;
    }

    /* renamed from: g */
    public Rect m22922g() {
        return this.f3301a;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m22926a(listAdapter).f3224a.m23003a((MenuItem) listAdapter.getItem(i), this, mo22923f() ? 0 : 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static int m22925a(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i) {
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
    /* renamed from: a */
    public static MenuAdapter m22926a(ListAdapter listAdapter) {
        if (listAdapter instanceof HeaderViewListAdapter) {
            return (MenuAdapter) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter();
        }
        return (MenuAdapter) listAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static boolean m22924b(MenuBuilder hVar) {
        int size = hVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = hVar.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }
}
