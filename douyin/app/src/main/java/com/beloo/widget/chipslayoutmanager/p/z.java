package com.beloo.widget.chipslayoutmanager.p;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RTLUpLayouter.java */
/* loaded from: classes.dex */
public class z extends com.beloo.widget.chipslayoutmanager.p.a implements h {
    private static final String w = "z";

    /* compiled from: RTLUpLayouter.java */
    /* loaded from: classes.dex */
    public static final class b extends a.AbstractC0122a {
        private b() {
        }

        @Override // com.beloo.widget.chipslayoutmanager.p.a.AbstractC0122a
        @NonNull
        public z b() {
            return new z(this);
        }
    }

    public static b M() {
        return new b();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    public int A() {
        return r();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    public int D() {
        return k() - this.h;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    public int E() {
        return t();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    boolean I() {
        return true;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    void K() {
        this.h = f();
        this.e = this.f;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    void L() {
        int i = -(k() - this.h);
        this.h = this.f3279d.size() > 0 ? Integer.MAX_VALUE : 0;
        for (Pair<Rect, View> pair : this.f3279d) {
            Rect rect = (Rect) pair.first;
            rect.left -= i;
            rect.right -= i;
            this.h = Math.min(this.h, rect.left);
            this.f = Math.min(this.f, rect.top);
            this.e = Math.max(this.e, rect.bottom);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    Rect f(View view) {
        int z = this.h + z();
        Rect rect = new Rect(this.h, this.e - x(), z, this.e);
        this.h = rect.right;
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    boolean g(View view) {
        return this.f >= B().getDecoratedBottom(view) && B().getDecoratedLeft(view) < this.h;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    public void h(View view) {
        if (this.h == f() || this.h + z() <= k()) {
            this.h = B().getDecoratedRight(view);
        } else {
            this.h = f();
            this.e = this.f;
        }
        this.f = Math.min(this.f, B().getDecoratedTop(view));
    }

    private z(b bVar) {
        super(bVar);
    }
}
