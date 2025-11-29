package cd;

import android.support.p022v7.widget.ScrollingTabContainerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

/* renamed from: cd.̖̙̙̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22660 extends BaseAdapter {

    /* renamed from: ̗̗̗̙̗̖̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ScrollingTabContainerView f68565;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C22660(ScrollingTabContainerView scrollingTabContainerView) {
        this.f68565 = scrollingTabContainerView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f68565.̗̗̗̖̙̙̖.getChildCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return ((ScrollingTabContainerView.TabView) this.f68565.̗̗̗̖̙̙̖.getChildAt(i)).̗̙̙̗̙̗();
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            return this.f68565.̖((AbstractC23042) getItem(i), true);
        }
        ((ScrollingTabContainerView.TabView) view).̗̗((AbstractC23042) getItem(i));
        return view;
    }
}
