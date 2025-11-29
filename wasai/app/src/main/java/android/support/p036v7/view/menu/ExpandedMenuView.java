package android.support.p036v7.view.menu;

import android.content.Context;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.widget.TintTypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* renamed from: android.support.v7.view.menu.ExpandedMenuView */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements MenuBuilder.AbstractC0606b, MenuView, AdapterView.OnItemClickListener {

    /* renamed from: a */
    private static final int[] f3119a = {16842964, 16843049};

    /* renamed from: b */
    private MenuBuilder f3120b;

    /* renamed from: c */
    private int f3121c;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842868);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        TintTypedArray a = TintTypedArray.m22005a(context, attributeSet, f3119a, i, 0);
        if (a.m21994g(0)) {
            setBackgroundDrawable(a.m22012a(0));
        }
        if (a.m21994g(1)) {
            setDivider(a.m22012a(1));
        }
        a.m22013a();
    }

    @Override // android.support.p036v7.view.menu.MenuView
    /* renamed from: a */
    public void mo22855a(MenuBuilder hVar) {
        this.f3120b = hVar;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0606b
    /* renamed from: a */
    public boolean mo22854a(MenuItemImpl jVar) {
        return this.f3120b.m23004a(jVar, 0);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        mo22854a((MenuItemImpl) getAdapter().getItem(i));
    }

    public int getWindowAnimations() {
        return this.f3121c;
    }
}
