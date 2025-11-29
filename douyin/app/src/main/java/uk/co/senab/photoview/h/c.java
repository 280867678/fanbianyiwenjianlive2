package uk.co.senab.photoview.h;

import android.content.Context;
import android.widget.Scroller;

/* compiled from: PreGingerScroller.java */
/* loaded from: classes2.dex */
public class c extends d {

    /* renamed from: a  reason: collision with root package name */
    private final Scroller f10749a;

    public c(Context context) {
        this.f10749a = new Scroller(context);
    }

    @Override // uk.co.senab.photoview.h.d
    public boolean a() {
        return this.f10749a.computeScrollOffset();
    }

    @Override // uk.co.senab.photoview.h.d
    public int b() {
        return this.f10749a.getCurrX();
    }

    @Override // uk.co.senab.photoview.h.d
    public int c() {
        return this.f10749a.getCurrY();
    }

    @Override // uk.co.senab.photoview.h.d
    public boolean d() {
        return this.f10749a.isFinished();
    }

    @Override // uk.co.senab.photoview.h.d
    public void a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f10749a.fling(i, i2, i3, i4, i5, i6, i7, i8);
    }

    @Override // uk.co.senab.photoview.h.d
    public void a(boolean z) {
        this.f10749a.forceFinished(z);
    }
}
