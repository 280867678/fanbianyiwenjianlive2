package com.beloo.widget.chipslayoutmanager.anchor;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.p.g;
import java.util.Iterator;

/* compiled from: ColumnsAnchorFactory.java */
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    private com.beloo.widget.chipslayoutmanager.b f3243c;

    public b(RecyclerView.m mVar, g gVar) {
        super(mVar, gVar);
        this.f3243c = new com.beloo.widget.chipslayoutmanager.b(mVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.a, com.beloo.widget.chipslayoutmanager.anchor.c
    public /* bridge */ /* synthetic */ AnchorViewState a() {
        return super.a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.c
    public AnchorViewState b() {
        AnchorViewState e = AnchorViewState.e();
        Iterator<View> it = this.f3243c.iterator();
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            View next = it.next();
            AnchorViewState a2 = a(next);
            int position = this.f3241a.getPosition(next);
            int decoratedLeft = this.f3241a.getDecoratedLeft(next);
            int decoratedRight = this.f3241a.getDecoratedRight(next);
            if (c().a(new Rect(a2.a())) && !a2.d()) {
                if (i3 > position) {
                    e = a2;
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
        if (!e.c()) {
            e.a().left = i;
            e.a().right = i2;
            e.a(Integer.valueOf(i3));
        }
        return e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.c
    public void a(AnchorViewState anchorViewState) {
        if (!anchorViewState.c()) {
            Rect a2 = anchorViewState.a();
            a2.top = c().c();
            a2.bottom = c().e();
        }
    }
}
