package com.beloo.widget.chipslayoutmanager.p;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.b;
import java.util.Iterator;

/* compiled from: Square.java */
/* loaded from: classes.dex */
abstract class d0 implements g {

    /* renamed from: a  reason: collision with root package name */
    RecyclerView.m f3286a;

    /* renamed from: b  reason: collision with root package name */
    private b f3287b;

    /* renamed from: c  reason: collision with root package name */
    private View f3288c;

    /* renamed from: d  reason: collision with root package name */
    private View f3289d;
    private View e;
    private View f;
    private Integer g;
    private Integer h;
    private boolean i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(RecyclerView.m mVar) {
        this.f3286a = mVar;
        this.f3287b = new b(mVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public boolean a(Rect rect) {
        return d().intersect(new Rect(rect));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public boolean b(View view) {
        return b(c(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public Rect c(View view) {
        return new Rect(this.f3286a.getDecoratedLeft(view), this.f3286a.getDecoratedTop(view), this.f3286a.getDecoratedRight(view), this.f3286a.getDecoratedBottom(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public Rect d() {
        return new Rect(f(), c(), k(), e());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public Integer g() {
        return this.g;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public View h() {
        return this.f;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public View i() {
        return this.f3289d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public View j() {
        return this.f3288c;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public void l() {
        this.f3288c = null;
        this.f3289d = null;
        this.e = null;
        this.f = null;
        this.g = -1;
        this.h = -1;
        this.i = false;
        if (this.f3286a.getChildCount() > 0) {
            View childAt = this.f3286a.getChildAt(0);
            this.f3288c = childAt;
            this.f3289d = childAt;
            this.e = childAt;
            this.f = childAt;
            Iterator<View> it = this.f3287b.iterator();
            while (it.hasNext()) {
                View next = it.next();
                int position = this.f3286a.getPosition(next);
                if (a(next)) {
                    if (this.f3286a.getDecoratedTop(next) < this.f3286a.getDecoratedTop(this.f3288c)) {
                        this.f3288c = next;
                    }
                    if (this.f3286a.getDecoratedBottom(next) > this.f3286a.getDecoratedBottom(this.f3289d)) {
                        this.f3289d = next;
                    }
                    if (this.f3286a.getDecoratedLeft(next) < this.f3286a.getDecoratedLeft(this.e)) {
                        this.e = next;
                    }
                    if (this.f3286a.getDecoratedRight(next) > this.f3286a.getDecoratedRight(this.f)) {
                        this.f = next;
                    }
                    if (this.g.intValue() == -1 || position < this.g.intValue()) {
                        this.g = Integer.valueOf(position);
                    }
                    if (this.h.intValue() == -1 || position > this.h.intValue()) {
                        this.h = Integer.valueOf(position);
                    }
                    if (position == 0) {
                        this.i = true;
                    }
                }
            }
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public Integer m() {
        return this.h;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public boolean a(View view) {
        return a(c(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public boolean b(Rect rect) {
        return rect.top >= c() && rect.bottom <= e() && rect.left >= f() && rect.right <= k();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public boolean a() {
        return this.i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g
    public View b() {
        return this.e;
    }
}
