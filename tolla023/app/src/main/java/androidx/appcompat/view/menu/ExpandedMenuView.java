package androidx.appcompat.view.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.widget.C0242g0;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements C0126g.AbstractC0128b, AbstractC0143n, AdapterView.OnItemClickListener {

    /* renamed from: a */
    private static final int[] f429a = {16842964, 16843049};

    /* renamed from: b */
    private C0126g f430b;

    /* renamed from: c */
    private int f431c;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842868);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0242g0 m26735v = C0242g0.m26735v(context, attributeSet, f429a, i, 0);
        if (m26735v.m26738s(0)) {
            setBackgroundDrawable(m26735v.m26750g(0));
        }
        if (m26735v.m26738s(1)) {
            setDivider(m26735v.m26750g(1));
        }
        m26735v.m26734w();
    }

    @Override // androidx.appcompat.view.menu.C0126g.AbstractC0128b
    /* renamed from: a */
    public boolean mo27068a(C0130i c0130i) {
        return this.f430b.m27220N(c0130i, 0);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n
    /* renamed from: b */
    public void mo10379b(C0126g c0126g) {
        this.f430b = c0126g;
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
        mo27068a((C0130i) getAdapter().getItem(i));
    }
}
