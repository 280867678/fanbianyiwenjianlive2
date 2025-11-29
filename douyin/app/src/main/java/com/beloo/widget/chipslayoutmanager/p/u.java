package com.beloo.widget.chipslayoutmanager.p;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LeftLayouter.java */
/* loaded from: classes.dex */
public class u extends com.beloo.widget.chipslayoutmanager.p.a {

    /* compiled from: LeftLayouter.java */
    /* loaded from: classes.dex */
    public static final class b extends a.AbstractC0122a {
        private b() {
        }

        @Override // com.beloo.widget.chipslayoutmanager.p.a.AbstractC0122a
        @NonNull
        public u b() {
            return new u(this);
        }
    }

    public static b M() {
        return new b();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    public int A() {
        return G();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    public int D() {
        return this.e - c();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    public int E() {
        return F();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    boolean I() {
        return true;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    void K() {
        this.e = e();
        this.g = this.h;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    void L() {
        int c2 = this.e - c();
        this.e = 0;
        for (Pair<Rect, View> pair : this.f3279d) {
            Rect rect = (Rect) pair.first;
            rect.top -= c2;
            rect.bottom -= c2;
            this.e = Math.max(this.e, rect.bottom);
            this.h = Math.min(this.h, rect.left);
            this.g = Math.max(this.g, rect.right);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    Rect f(View view) {
        Rect rect = new Rect(this.g - z(), this.e - x(), this.g, this.e);
        this.e = rect.top;
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    boolean g(View view) {
        return this.h >= B().getDecoratedRight(view) && B().getDecoratedBottom(view) > this.e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    void h(View view) {
        if (this.e == e() || this.e - x() >= c()) {
            this.e = B().getDecoratedTop(view);
        } else {
            this.e = e();
            this.g = this.h;
        }
        this.h = Math.min(this.h, B().getDecoratedLeft(view));
    }

    private u(b bVar) {
        super(bVar);
    }
}
