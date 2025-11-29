package com.beloo.widget.chipslayoutmanager.anchor;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChildViewsIterable;
import com.beloo.widget.chipslayoutmanager.p124b.ICanvas;
import java.util.Iterator;

/* renamed from: com.beloo.widget.chipslayoutmanager.anchor.d */
/* loaded from: classes.dex */
public class RowsAnchorFactory extends AbstractAnchorFactory {

    /* renamed from: b */
    private ChildViewsIterable f11766b;

    @Override // com.beloo.widget.chipslayoutmanager.anchor.AbstractAnchorFactory, com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory
    /* renamed from: b */
    public /* bridge */ /* synthetic */ AnchorViewState mo32229b() {
        return super.mo32229b();
    }

    public RowsAnchorFactory(RecyclerView.AbstractC0938f fVar, ICanvas gVar) {
        super(fVar, gVar);
        this.f11766b = new ChildViewsIterable(fVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory
    /* renamed from: c */
    public AnchorViewState mo32228c() {
        AnchorViewState a = AnchorViewState.m32241a();
        Iterator<View> it = this.f11766b.iterator();
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            View next = it.next();
            AnchorViewState a2 = m32231a(next);
            int position = this.f11763a.getPosition(next);
            int decoratedTop = this.f11763a.getDecoratedTop(next);
            if (m32232a().mo32161a(new Rect(a2.m32236d())) && !a2.m32235e()) {
                if (i2 > position) {
                    a = a2;
                    i2 = position;
                }
                if (i > decoratedTop) {
                    i = decoratedTop;
                }
            }
        }
        if (!a.m32238b()) {
            a.m32236d().top = i;
            a.m32239a(Integer.valueOf(i2));
        }
        return a;
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory
    /* renamed from: a */
    public void mo32230a(AnchorViewState anchorViewState) {
        if (!anchorViewState.m32238b()) {
            Rect d = anchorViewState.m32236d();
            d.left = m32232a().mo31994c();
            d.right = m32232a().mo31996a();
        }
    }
}
