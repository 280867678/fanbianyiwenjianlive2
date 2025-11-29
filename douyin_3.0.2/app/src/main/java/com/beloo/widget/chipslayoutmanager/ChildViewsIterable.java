package com.beloo.widget.chipslayoutmanager;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* renamed from: com.beloo.widget.chipslayoutmanager.b */
/* loaded from: classes.dex */
public class ChildViewsIterable implements Iterable<View> {

    /* renamed from: a */
    private RecyclerView.AbstractC0811g f10237a;

    public ChildViewsIterable(RecyclerView.AbstractC0811g gVar) {
        this.f10237a = gVar;
    }

    @Override // java.lang.Iterable
    public Iterator<View> iterator() {
        return new Iterator<View>() { // from class: com.beloo.widget.chipslayoutmanager.b.1

            /* renamed from: a */
            int f10238a = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f10238a < ChildViewsIterable.this.f10237a.m32825G();
            }

            /* renamed from: a */
            public View next() {
                RecyclerView.AbstractC0811g gVar = ChildViewsIterable.this.f10237a;
                int i = this.f10238a;
                this.f10238a = i + 1;
                return gVar.m32732j(i);
            }
        };
    }

    /* renamed from: a */
    public int m28379a() {
        return this.f10237a.m32825G();
    }
}
