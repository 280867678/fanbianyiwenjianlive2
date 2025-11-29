package androidx.appcompat.view.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.widget.C0231g0;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements C0116g.AbstractC0118b, AbstractC0133n, AdapterView.OnItemClickListener {

    /* renamed from: a */
    private static final int[] f429a = {16842964, 16843049};

    /* renamed from: b */
    private C0116g f430b;

    /* renamed from: c */
    private int f431c;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842868);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0231g0 m1193v = C0231g0.m1193v(context, attributeSet, f429a, i, 0);
        if (m1193v.mo1718s(0)) {
            setBackgroundDrawable(m1193v.mo1706g(0));
        }
        if (m1193v.mo1718s(1)) {
            setDivider(m1193v.mo1706g(1));
        }
        m1193v.mo1719w();
    }

    @Override // androidx.appcompat.view.menu.C0116g.AbstractC0118b
    /* renamed from: a */
    public boolean mo462a(C0120i c0120i) {
        return this.f430b.mo616N(c0120i, 0);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n
    /* renamed from: b */
    public void mo463b(C0116g c0116g) {
        this.f430b = c0116g;
    }

    public int getWindowAnimations() {
        return this.f431c;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        mo462a((C0120i) getAdapter().getItem(i));
    }
}
