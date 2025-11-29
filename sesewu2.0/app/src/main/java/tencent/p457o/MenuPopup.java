package tencent.p457o;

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

/* renamed from: tencent.o.k */
/* loaded from: classes.dex */
public abstract class MenuPopup implements ShowableListMenu, MenuPresenter, AdapterView.OnItemClickListener {

    /* renamed from: a */
    public Rect f15190a;

    /* renamed from: n */
    public static int m6634n(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        MenuAdapter fVar = (MenuAdapter) listAdapter;
        int count = fVar.getCount();
        int i2 = 0;
        int i3 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = fVar.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = fVar.getView(i4, view, frameLayout);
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

    /* renamed from: v */
    public static boolean m6633v(MenuBuilder gVar) {
        int size = gVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = gVar.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: b */
    public void mo5231b(Context context, MenuBuilder gVar) {
    }

    @Override // tencent.p457o.MenuPresenter
    public int getId() {
        return 0;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: i */
    public boolean mo6627i(MenuBuilder gVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: j */
    public boolean mo6626j(MenuBuilder gVar, MenuItemImpl iVar) {
        return false;
    }

    /* renamed from: l */
    public abstract void mo6622l(MenuBuilder gVar);

    /* renamed from: m */
    public boolean mo6635m() {
        return true;
    }

    /* renamed from: o */
    public abstract void mo6621o(View view);

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        MenuAdapter fVar;
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        if (listAdapter instanceof HeaderViewListAdapter) {
            fVar = (MenuAdapter) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter();
        } else {
            fVar = (MenuAdapter) listAdapter;
        }
        fVar.f15119a.m6662s((MenuItem) listAdapter.getItem(i), this, mo6635m() ? 0 : 4);
    }

    /* renamed from: p */
    public abstract void mo6620p(boolean z);

    /* renamed from: q */
    public abstract void mo6619q(int i);

    /* renamed from: r */
    public abstract void mo6618r(int i);

    /* renamed from: s */
    public abstract void mo6617s(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: t */
    public abstract void mo6616t(boolean z);

    /* renamed from: u */
    public abstract void mo6615u(int i);
}
