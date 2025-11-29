package uk.p611co.senab2.photoview2.p617c;

import android.content.Context;
import android.widget.Scroller;

/* renamed from: uk.co.senab2.photoview2.c.c */
/* loaded from: classes.dex */
public class C22293c extends AbstractC22294d {

    /* renamed from: a */
    private final Scroller f67826a;

    public C22293c(Context context) {
        this.f67826a = new Scroller(context);
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: a */
    public boolean mo53a() {
        return this.f67826a.computeScrollOffset();
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: a */
    public void mo52a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f67826a.fling(i, i2, i3, i4, i5, i6, i7, i8);
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: a */
    public void mo50a(boolean z) {
        this.f67826a.forceFinished(z);
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: b */
    public boolean mo49b() {
        return this.f67826a.isFinished();
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: c */
    public int mo48c() {
        return this.f67826a.getCurrX();
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: d */
    public int mo47d() {
        return this.f67826a.getCurrY();
    }
}
