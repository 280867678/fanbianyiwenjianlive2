package com.beloo.widget.chipslayoutmanager.p;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RTLDownLayouter.java */
/* loaded from: classes.dex */
public class w extends com.beloo.widget.chipslayoutmanager.p.a {
    private boolean w;

    /* compiled from: RTLDownLayouter.java */
    /* loaded from: classes.dex */
    public static final class b extends a.AbstractC0122a {
        private b() {
        }

        @Override // com.beloo.widget.chipslayoutmanager.p.a.AbstractC0122a
        @NonNull
        public w b() {
            return new w(this);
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
        return false;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    void K() {
        this.g = k();
        this.f = this.e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    void L() {
        if (!this.f3279d.isEmpty()) {
            if (!this.w) {
                this.w = true;
                w().f(B().getPosition((View) this.f3279d.get(0).second));
            }
            w().a(this.f3279d);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    Rect f(View view) {
        int z = this.g - z();
        int i = this.f;
        Rect rect = new Rect(z, i, this.g, x() + i);
        this.g = rect.left;
        this.e = Math.max(this.e, rect.bottom);
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    boolean g(View view) {
        return this.e <= B().getDecoratedTop(view) && B().getDecoratedRight(view) > this.g;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.a
    public void h(View view) {
        this.f = B().getDecoratedTop(view);
        this.g = B().getDecoratedLeft(view);
        this.e = Math.max(this.e, B().getDecoratedBottom(view));
    }

    private w(b bVar) {
        super(bVar);
    }
}
