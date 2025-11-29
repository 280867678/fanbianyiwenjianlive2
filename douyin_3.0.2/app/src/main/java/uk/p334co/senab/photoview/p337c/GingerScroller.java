package uk.p334co.senab.photoview.p337c;

import android.annotation.TargetApi;
import android.content.Context;
import android.widget.OverScroller;

@TargetApi(9)
/* renamed from: uk.co.senab.photoview.c.a */
/* loaded from: classes2.dex */
public class GingerScroller extends ScrollerProxy {

    /* renamed from: a */
    protected final OverScroller f34573a;

    public GingerScroller(Context context) {
        this.f34573a = new OverScroller(context);
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: a */
    public boolean mo71a() {
        return this.f34573a.computeScrollOffset();
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: a */
    public void mo70a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f34573a.fling(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: a */
    public void mo68a(boolean z) {
        this.f34573a.forceFinished(z);
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: b */
    public boolean mo67b() {
        return this.f34573a.isFinished();
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: c */
    public int mo66c() {
        return this.f34573a.getCurrX();
    }

    @Override // uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: d */
    public int mo65d() {
        return this.f34573a.getCurrY();
    }
}
