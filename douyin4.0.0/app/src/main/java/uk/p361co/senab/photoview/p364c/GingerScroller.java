package uk.p361co.senab.photoview.p364c;

import android.annotation.TargetApi;
import android.content.Context;
import android.widget.OverScroller;

@TargetApi(9)
/* renamed from: uk.co.senab.photoview.c.a */
/* loaded from: classes2.dex */
public class GingerScroller extends ScrollerProxy {

    /* renamed from: a */
    protected final OverScroller f38091a;

    public GingerScroller(Context context) {
        this.f38091a = new OverScroller(context);
    }

    @Override // uk.p361co.senab.photoview.p364c.ScrollerProxy
    /* renamed from: a */
    public boolean mo71a() {
        return this.f38091a.computeScrollOffset();
    }

    @Override // uk.p361co.senab.photoview.p364c.ScrollerProxy
    /* renamed from: a */
    public void mo70a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f38091a.fling(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    @Override // uk.p361co.senab.photoview.p364c.ScrollerProxy
    /* renamed from: a */
    public void mo68a(boolean z) {
        this.f38091a.forceFinished(z);
    }

    @Override // uk.p361co.senab.photoview.p364c.ScrollerProxy
    /* renamed from: b */
    public boolean mo67b() {
        return this.f38091a.isFinished();
    }

    @Override // uk.p361co.senab.photoview.p364c.ScrollerProxy
    /* renamed from: c */
    public int mo66c() {
        return this.f38091a.getCurrX();
    }

    @Override // uk.p361co.senab.photoview.p364c.ScrollerProxy
    /* renamed from: d */
    public int mo65d() {
        return this.f38091a.getCurrY();
    }
}
