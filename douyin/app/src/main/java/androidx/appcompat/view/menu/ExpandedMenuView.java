package androidx.appcompat.view.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.f0;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements f.b, n, AdapterView.OnItemClickListener {
    private static final int[] q0 = {16842964, 16843049};
    private f o0;
    private int p0;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842868);
    }

    @Override // androidx.appcompat.view.menu.n
    public void a(f fVar) {
        this.o0 = fVar;
    }

    @Override // androidx.appcompat.view.menu.n
    public int getWindowAnimations() {
        return this.p0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((i) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        f0 a2 = f0.a(context, attributeSet, q0, i, 0);
        if (a2.j(0)) {
            setBackgroundDrawable(a2.b(0));
        }
        if (a2.j(1)) {
            setDivider(a2.b(1));
        }
        a2.g();
    }

    @Override // androidx.appcompat.view.menu.f.b
    public boolean a(i iVar) {
        return this.o0.a(iVar, 0);
    }
}
