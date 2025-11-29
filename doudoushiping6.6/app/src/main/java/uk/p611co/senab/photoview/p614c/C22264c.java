package uk.p611co.senab.photoview.p614c;

import android.content.Context;
import android.widget.Scroller;

/* renamed from: uk.co.senab.photoview.c.c */
/* loaded from: classes.dex */
public class C22264c extends AbstractC22265d {

    /* renamed from: a */
    private final Scroller f67749a;

    public C22264c(Context context) {
        this.f67749a = new Scroller(context);
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: a */
    public boolean mo126a() {
        return this.f67749a.computeScrollOffset();
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: a */
    public void mo125a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f67749a.fling(i, i2, i3, i4, i5, i6, i7, i8);
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: a */
    public void mo123a(boolean z) {
        this.f67749a.forceFinished(z);
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: b */
    public boolean mo122b() {
        return this.f67749a.isFinished();
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: c */
    public int mo121c() {
        return this.f67749a.getCurrX();
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: d */
    public int mo120d() {
        return this.f67749a.getCurrY();
    }
}
