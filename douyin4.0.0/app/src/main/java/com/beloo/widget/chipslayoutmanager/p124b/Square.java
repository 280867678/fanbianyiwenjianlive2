package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChildViewsIterable;
import java.util.Iterator;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.ad */
/* loaded from: classes.dex */
abstract class Square implements ICanvas {

    /* renamed from: a */
    RecyclerView.AbstractC0938f f11815a;

    /* renamed from: b */
    private ChildViewsIterable f11816b;

    /* renamed from: c */
    private View f11817c;

    /* renamed from: d */
    private View f11818d;

    /* renamed from: e */
    private View f11819e;

    /* renamed from: f */
    private View f11820f;

    /* renamed from: g */
    private Integer f11821g;

    /* renamed from: h */
    private Integer f11822h;

    /* renamed from: i */
    private boolean f11823i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Square(RecyclerView.AbstractC0938f fVar) {
        this.f11815a = fVar;
        this.f11816b = new ChildViewsIterable(fVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: e */
    public Rect mo32156e() {
        return new Rect(mo31994c(), mo31993d(), mo31996a(), mo31995b());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: a */
    public Rect mo32160a(View view) {
        return new Rect(this.f11815a.getDecoratedLeft(view), this.f11815a.getDecoratedTop(view), this.f11815a.getDecoratedRight(view), this.f11815a.getDecoratedBottom(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: a */
    public boolean mo32161a(Rect rect) {
        return mo32156e().intersect(new Rect(rect));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: b */
    public boolean mo32158b(View view) {
        return mo32161a(mo32160a(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: c */
    public boolean mo32157c(View view) {
        return mo32159b(mo32160a(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: b */
    public boolean mo32159b(Rect rect) {
        return rect.top >= mo31993d() && rect.bottom <= mo31995b() && rect.left >= mo31994c() && rect.right <= mo31996a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: f */
    public void mo32155f() {
        this.f11817c = null;
        this.f11818d = null;
        this.f11819e = null;
        this.f11820f = null;
        this.f11821g = -1;
        this.f11822h = -1;
        this.f11823i = false;
        if (this.f11815a.getChildCount() > 0) {
            View childAt = this.f11815a.getChildAt(0);
            this.f11817c = childAt;
            this.f11818d = childAt;
            this.f11819e = childAt;
            this.f11820f = childAt;
            Iterator<View> it = this.f11816b.iterator();
            while (it.hasNext()) {
                View next = it.next();
                int position = this.f11815a.getPosition(next);
                if (mo32158b(next)) {
                    if (this.f11815a.getDecoratedTop(next) < this.f11815a.getDecoratedTop(this.f11817c)) {
                        this.f11817c = next;
                    }
                    if (this.f11815a.getDecoratedBottom(next) > this.f11815a.getDecoratedBottom(this.f11818d)) {
                        this.f11818d = next;
                    }
                    if (this.f11815a.getDecoratedLeft(next) < this.f11815a.getDecoratedLeft(this.f11819e)) {
                        this.f11819e = next;
                    }
                    if (this.f11815a.getDecoratedRight(next) > this.f11815a.getDecoratedRight(this.f11820f)) {
                        this.f11820f = next;
                    }
                    if (this.f11821g.intValue() == -1 || position < this.f11821g.intValue()) {
                        this.f11821g = Integer.valueOf(position);
                    }
                    if (this.f11822h.intValue() == -1 || position > this.f11822h.intValue()) {
                        this.f11822h = Integer.valueOf(position);
                    }
                    if (position == 0) {
                        this.f11823i = true;
                    }
                }
            }
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: g */
    public View mo32154g() {
        return this.f11817c;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: h */
    public View mo32153h() {
        return this.f11818d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: i */
    public View mo32152i() {
        return this.f11819e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: j */
    public View mo32151j() {
        return this.f11820f;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: k */
    public Integer mo32150k() {
        return this.f11821g;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: l */
    public Integer mo32149l() {
        return this.f11822h;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ICanvas
    /* renamed from: m */
    public boolean mo32148m() {
        return this.f11823i;
    }
}
