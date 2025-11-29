package com.beloo.widget.chipslayoutmanager.anchor;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChildViewsIterable;
import com.beloo.widget.chipslayoutmanager.p124b.ICanvas;
import java.util.Iterator;

/* renamed from: com.beloo.widget.chipslayoutmanager.anchor.b */
/* loaded from: classes.dex */
public class ColumnsAnchorFactory extends AbstractAnchorFactory {

    /* renamed from: b */
    private ChildViewsIterable f11765b;

    @Override // com.beloo.widget.chipslayoutmanager.anchor.AbstractAnchorFactory, com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory
    /* renamed from: b */
    public /* bridge */ /* synthetic */ AnchorViewState mo32229b() {
        return super.mo32229b();
    }

    public ColumnsAnchorFactory(RecyclerView.AbstractC0938f fVar, ICanvas gVar) {
        super(fVar, gVar);
        this.f11765b = new ChildViewsIterable(fVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory
    /* renamed from: c */
    public AnchorViewState mo32228c() {
        AnchorViewState a = AnchorViewState.m32241a();
        Iterator<View> it = this.f11765b.iterator();
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            View next = it.next();
            AnchorViewState a2 = m32231a(next);
            int position = this.f11763a.getPosition(next);
            int decoratedLeft = this.f11763a.getDecoratedLeft(next);
            int decoratedRight = this.f11763a.getDecoratedRight(next);
            if (m32232a().mo32161a(new Rect(a2.m32236d())) && !a2.m32235e()) {
                if (i3 > position) {
                    a = a2;
                    i3 = position;
                }
                if (i > decoratedLeft) {
                    i2 = decoratedRight;
                    i = decoratedLeft;
                } else if (i == decoratedLeft) {
                    i2 = Math.max(i2, decoratedRight);
                }
            }
        }
        if (!a.m32238b()) {
            a.m32236d().left = i;
            a.m32236d().right = i2;
            a.m32239a(Integer.valueOf(i3));
        }
        return a;
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory
    /* renamed from: a */
    public void mo32230a(AnchorViewState anchorViewState) {
        if (!anchorViewState.m32238b()) {
            Rect d = anchorViewState.m32236d();
            d.top = m32232a().mo31993d();
            d.bottom = m32232a().mo31995b();
        }
    }
}
