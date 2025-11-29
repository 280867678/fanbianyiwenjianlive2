package uk.p334co.senab.photoview.p337c;

import android.content.Context;
import android.widget.Scroller;

/* renamed from: uk.co.senab.photoview.c.c */
/* loaded from: classes2.dex */
public class PreGingerScroller extends ScrollerProxy {

    /* renamed from: a */
    private final Scroller f34574a;

    public PreGingerScroller(Context context) {
        this.f34574a = new Scroller(context);
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: a */
    public boolean mo71a() {
        return this.f34574a.computeScrollOffset();
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: a */
    public void mo70a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f34574a.fling(i, i2, i3, i4, i5, i6, i7, i8);
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: a */
    public void mo68a(boolean z) {
        this.f34574a.forceFinished(z);
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: b */
    public boolean mo67b() {
        return this.f34574a.isFinished();
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: c */
    public int mo66c() {
        return this.f34574a.getCurrX();
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: d */
    public int mo65d() {
        return this.f34574a.getCurrY();
    }
}
