package androidx.appcompat.view.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.TintTypedArray;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements MenuBuilder.ItemInvoker, MenuView, AdapterView.OnItemClickListener {

    /* renamed from: a */
    public static final int[] f643a = {16842964, 16843049};

    /* renamed from: b */
    public MenuBuilder f644b;

    /* renamed from: c */
    public int f645c;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842868);
    }

    @Override // androidx.appcompat.view.menu.MenuView
    /* renamed from: a */
    public void mo20446a(MenuBuilder menuBuilder) {
        this.f644b = menuBuilder;
    }

    public int getWindowAnimations() {
        return this.f645c;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        mo42135a((MenuItemImpl) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        TintTypedArray a = TintTypedArray.m41679a(context, attributeSet, f643a, i, 0);
        if (a.m41666g(0)) {
            setBackgroundDrawable(a.m41677b(0));
        }
        if (a.m41666g(1)) {
            setDivider(a.m41677b(1));
        }
        a.m41678b();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.ItemInvoker
    /* renamed from: a */
    public boolean mo42135a(MenuItemImpl menuItemImpl) {
        return this.f644b.m42299a(menuItemImpl, 0);
    }
}
