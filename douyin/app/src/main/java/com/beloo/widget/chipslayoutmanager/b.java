package com.beloo.widget.chipslayoutmanager;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* compiled from: ChildViewsIterable.java */
/* loaded from: classes.dex */
public class b implements Iterable<View> {
    private RecyclerView.m o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChildViewsIterable.java */
    /* loaded from: classes.dex */
    public class a implements Iterator<View> {
        int o0 = 0;

        a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.o0 < b.this.o0.getChildCount();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public View next() {
            RecyclerView.m mVar = b.this.o0;
            int i = this.o0;
            this.o0 = i + 1;
            return mVar.getChildAt(i);
        }
    }

    public b(RecyclerView.m mVar) {
        this.o0 = mVar;
    }

    @Override // java.lang.Iterable
    public Iterator<View> iterator() {
        return new a();
    }

    public int size() {
        return this.o0.getChildCount();
    }
}
