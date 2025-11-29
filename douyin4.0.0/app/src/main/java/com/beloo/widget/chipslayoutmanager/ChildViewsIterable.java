package com.beloo.widget.chipslayoutmanager;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* renamed from: com.beloo.widget.chipslayoutmanager.b */
/* loaded from: classes.dex */
public class ChildViewsIterable implements Iterable<View> {

    /* renamed from: a */
    private RecyclerView.AbstractC0938f f11767a;

    public ChildViewsIterable(RecyclerView.AbstractC0938f fVar) {
        this.f11767a = fVar;
    }

    @Override // java.lang.Iterable
    public Iterator<View> iterator() {
        return new Iterator<View>() { // from class: com.beloo.widget.chipslayoutmanager.b.1

            /* renamed from: a */
            int f11768a = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f11768a < ChildViewsIterable.this.f11767a.getChildCount();
            }

            /* renamed from: a */
            public View next() {
                RecyclerView.AbstractC0938f fVar = ChildViewsIterable.this.f11767a;
                int i = this.f11768a;
                this.f11768a = i + 1;
                return fVar.getChildAt(i);
            }
        };
    }

    /* renamed from: a */
    public int m32227a() {
        return this.f11767a.getChildCount();
    }
}
