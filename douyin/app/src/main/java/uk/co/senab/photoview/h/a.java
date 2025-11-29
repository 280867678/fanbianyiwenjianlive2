package uk.co.senab.photoview.h;

import android.annotation.TargetApi;
import android.content.Context;
import android.widget.OverScroller;

/* compiled from: GingerScroller.java */
@TargetApi(9)
/* loaded from: classes2.dex */
public class a extends d {

    /* renamed from: a  reason: collision with root package name */
    protected final OverScroller f10748a;

    public a(Context context) {
        this.f10748a = new OverScroller(context);
    }

    @Override // uk.co.senab.photoview.h.d
    public boolean a() {
        return this.f10748a.computeScrollOffset();
    }

    @Override // uk.co.senab.photoview.h.d
    public int b() {
        return this.f10748a.getCurrX();
    }

    @Override // uk.co.senab.photoview.h.d
    public int c() {
        return this.f10748a.getCurrY();
    }

    @Override // uk.co.senab.photoview.h.d
    public boolean d() {
        return this.f10748a.isFinished();
    }

    @Override // uk.co.senab.photoview.h.d
    public void a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f10748a.fling(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    @Override // uk.co.senab.photoview.h.d
    public void a(boolean z) {
        this.f10748a.forceFinished(z);
    }
}
