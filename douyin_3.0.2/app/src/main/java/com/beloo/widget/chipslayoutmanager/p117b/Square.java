package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChildViewsIterable;
import java.util.Iterator;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.ad */
/* loaded from: classes.dex */
abstract class Square implements ICanvas {

    /* renamed from: a */
    RecyclerView.AbstractC0811g f10285a;

    /* renamed from: b */
    private ChildViewsIterable f10286b;

    /* renamed from: c */
    private View f10287c;

    /* renamed from: d */
    private View f10288d;

    /* renamed from: e */
    private View f10289e;

    /* renamed from: f */
    private View f10290f;

    /* renamed from: g */
    private Integer f10291g;

    /* renamed from: h */
    private Integer f10292h;

    /* renamed from: i */
    private boolean f10293i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Square(RecyclerView.AbstractC0811g gVar) {
        this.f10285a = gVar;
        this.f10286b = new ChildViewsIterable(gVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: e */
    public Rect mo28308e() {
        return new Rect(mo28145c(), mo28144d(), mo28147a(), mo28146b());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: a */
    public Rect mo28312a(View view) {
        return new Rect(this.f10285a.m32726o(view), this.f10285a.m32725p(view), this.f10285a.m32724q(view), this.f10285a.m32723r(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: a */
    public boolean mo28313a(Rect rect) {
        return mo28308e().intersect(new Rect(rect));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: b */
    public boolean mo28310b(View view) {
        return mo28313a(mo28312a(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: c */
    public boolean mo28309c(View view) {
        return mo28311b(mo28312a(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: b */
    public boolean mo28311b(Rect rect) {
        return rect.top >= mo28144d() && rect.bottom <= mo28146b() && rect.left >= mo28145c() && rect.right <= mo28147a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: f */
    public void mo28307f() {
        this.f10287c = null;
        this.f10288d = null;
        this.f10289e = null;
        this.f10290f = null;
        this.f10291g = -1;
        this.f10292h = -1;
        this.f10293i = false;
        if (this.f10285a.m32825G() > 0) {
            View j = this.f10285a.m32732j(0);
            this.f10287c = j;
            this.f10288d = j;
            this.f10289e = j;
            this.f10290f = j;
            Iterator<View> it = this.f10286b.iterator();
            while (it.hasNext()) {
                View next = it.next();
                int e = this.f10285a.m32746e(next);
                if (mo28310b(next)) {
                    if (this.f10285a.m32725p(next) < this.f10285a.m32725p(this.f10287c)) {
                        this.f10287c = next;
                    }
                    if (this.f10285a.m32723r(next) > this.f10285a.m32723r(this.f10288d)) {
                        this.f10288d = next;
                    }
                    if (this.f10285a.m32726o(next) < this.f10285a.m32726o(this.f10289e)) {
                        this.f10289e = next;
                    }
                    if (this.f10285a.m32724q(next) > this.f10285a.m32724q(this.f10290f)) {
                        this.f10290f = next;
                    }
                    if (this.f10291g.intValue() == -1 || e < this.f10291g.intValue()) {
                        this.f10291g = Integer.valueOf(e);
                    }
                    if (this.f10292h.intValue() == -1 || e > this.f10292h.intValue()) {
                        this.f10292h = Integer.valueOf(e);
                    }
                    if (e == 0) {
                        this.f10293i = true;
                    }
                }
            }
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: g */
    public View mo28306g() {
        return this.f10287c;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: h */
    public View mo28305h() {
        return this.f10288d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: i */
    public View mo28304i() {
        return this.f10289e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: j */
    public View mo28303j() {
        return this.f10290f;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: k */
    public Integer mo28302k() {
        return this.f10291g;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: l */
    public Integer mo28301l() {
        return this.f10292h;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ICanvas
    /* renamed from: m */
    public boolean mo28300m() {
        return this.f10293i;
    }
}
