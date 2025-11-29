package com.beloo.widget.chipslayoutmanager.p;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LTRUpLayouter.java */
/* loaded from: classes.dex */
public class s extends com.beloo.widget.chipslayoutmanager.p.a implements h {

    /* compiled from: LTRUpLayouter.java */
    /* loaded from: classes.dex */
    public static final class b extends a.AbstractC0122a {
        private b() {
        }

        @Override // com.beloo.widget.chipslayoutmanager.p.a.AbstractC0122a
        @NonNull
        public s b() {
            return new s(this);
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
        return k() - this.g;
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
        this.g = k();
        this.e = this.f;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    void L() {
        int f = this.g - f();
        this.h = 0;
        for (Pair<Rect, View> pair : this.f3279d) {
            Rect rect = (Rect) pair.first;
            rect.left -= f;
            rect.right -= f;
            this.h = Math.max(rect.right, this.h);
            this.f = Math.min(this.f, rect.top);
            this.e = Math.max(this.e, rect.bottom);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    Rect f(View view) {
        Rect rect = new Rect(this.g - z(), this.e - x(), this.g, this.e);
        this.g = rect.left;
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    boolean g(View view) {
        return this.f >= B().getDecoratedBottom(view) && B().getDecoratedRight(view) > this.g;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    public void h(View view) {
        if (this.g == k() || this.g - z() >= f()) {
            this.g = B().getDecoratedLeft(view);
        } else {
            this.g = k();
            this.e = this.f;
        }
        this.f = Math.min(this.f, B().getDecoratedTop(view));
    }

    private s(b bVar) {
        super(bVar);
    }
}
