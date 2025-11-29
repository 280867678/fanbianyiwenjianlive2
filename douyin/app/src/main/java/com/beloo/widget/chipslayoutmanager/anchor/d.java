package com.beloo.widget.chipslayoutmanager.anchor;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.b;
import com.beloo.widget.chipslayoutmanager.p.g;
import java.util.Iterator;

/* compiled from: RowsAnchorFactory.java */
/* loaded from: classes.dex */
public class d extends a {

    /* renamed from: c  reason: collision with root package name */
    private b f3244c;

    public d(RecyclerView.m mVar, g gVar) {
        super(mVar, gVar);
        this.f3244c = new b(mVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.a, com.beloo.widget.chipslayoutmanager.anchor.c
    public /* bridge */ /* synthetic */ AnchorViewState a() {
        return super.a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.c
    public AnchorViewState b() {
        AnchorViewState e = AnchorViewState.e();
        Iterator<View> it = this.f3244c.iterator();
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            View next = it.next();
            AnchorViewState a2 = a(next);
            int position = this.f3241a.getPosition(next);
            int decoratedTop = this.f3241a.getDecoratedTop(next);
            if (c().a(new Rect(a2.a())) && !a2.d()) {
                if (i2 > position) {
                    e = a2;
                    i2 = position;
                }
                if (i > decoratedTop) {
                    i = decoratedTop;
                }
            }
        }
        if (!e.c()) {
            e.a().top = i;
            e.a(Integer.valueOf(i2));
        }
        return e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.anchor.c
    public void a(AnchorViewState anchorViewState) {
        if (!anchorViewState.c()) {
            Rect a2 = anchorViewState.a();
            a2.left = c().f();
            a2.right = c().k();
        }
    }
}
