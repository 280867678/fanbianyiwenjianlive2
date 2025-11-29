package androidx.appcompat.view.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.TintTypedArray;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements AdapterView.OnItemClickListener, MenuBuilder.AbstractC0151b, MenuView {

    /* renamed from: a */
    private static final int[] f692a = {16842964, 16843049};

    /* renamed from: b */
    private MenuBuilder f693b;

    /* renamed from: c */
    private int f694c;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842868);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        TintTypedArray a = TintTypedArray.m37787a(context, attributeSet, f692a, i, 0);
        if (a.m37766j(0)) {
            setBackgroundDrawable(a.m37797a(0));
        }
        if (a.m37766j(1)) {
            setDivider(a.m37797a(1));
        }
        a.m37776e();
    }

    @Override // androidx.appcompat.view.menu.MenuView
    /* renamed from: a */
    public void mo14761a(MenuBuilder fVar) {
        this.f693b = fVar;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0151b
    /* renamed from: a */
    public boolean mo38122a(MenuItemImpl iVar) {
        return this.f693b.m38301a(iVar, 0);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        mo38122a((MenuItemImpl) getAdapter().getItem(i));
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public int getWindowAnimations() {
        return this.f694c;
    }
}
