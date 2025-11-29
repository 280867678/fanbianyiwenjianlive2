package com.beloo.widget.chipslayoutmanager.anchor;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChildViewsIterable;
import com.beloo.widget.chipslayoutmanager.p117b.ICanvas;
import java.util.Iterator;

/* renamed from: com.beloo.widget.chipslayoutmanager.anchor.d */
/* loaded from: classes.dex */
public class RowsAnchorFactory extends AbstractAnchorFactory {

    /* renamed from: b */
    private ChildViewsIterable f10236b;

    @Override // com.beloo.widget.chipslayoutmanager.anchor.AbstractAnchorFactory, com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory
    /* renamed from: b */
    public /* bridge */ /* synthetic */ AnchorViewState mo28381b() {
        return super.mo28381b();
    }

    public RowsAnchorFactory(RecyclerView.AbstractC0811g gVar, ICanvas gVar2) {
        super(gVar, gVar2);
        this.f10236b = new ChildViewsIterable(gVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory
    /* renamed from: c */
    public AnchorViewState mo28380c() {
        AnchorViewState a = AnchorViewState.m28393a();
        Iterator<View> it = this.f10236b.iterator();
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            View next = it.next();
            AnchorViewState a2 = m28383a(next);
            int e = this.f10233a.m32746e(next);
            int p = this.f10233a.m32725p(next);
            if (m28384a().mo28313a(new Rect(a2.m28388d())) && !a2.m28387e()) {
                if (i2 > e) {
                    a = a2;
                    i2 = e;
                }
                if (i > p) {
                    i = p;
                }
            }
        }
        if (!a.m28390b()) {
            a.m28388d().top = i;
            a.m28391a(Integer.valueOf(i2));
        }
        return a;
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory
    /* renamed from: a */
    public void mo28382a(AnchorViewState anchorViewState) {
        if (!anchorViewState.m28390b()) {
            Rect d = anchorViewState.m28388d();
            d.left = m28384a().mo28145c();
            d.right = m28384a().mo28147a();
        }
    }
}
