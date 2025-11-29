package uk.p611co.senab.photoview.p614c;

import android.annotation.TargetApi;
import android.content.Context;
import android.widget.OverScroller;

@TargetApi(9)
/* renamed from: uk.co.senab.photoview.c.a */
/* loaded from: classes.dex */
public class C22262a extends AbstractC22265d {

    /* renamed from: a */
    protected final OverScroller f67747a;

    /* renamed from: b */
    private boolean f67748b = false;

    public C22262a(Context context) {
        this.f67747a = new OverScroller(context);
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: a */
    public boolean mo126a() {
        if (this.f67748b) {
            this.f67747a.computeScrollOffset();
            this.f67748b = false;
        }
        return this.f67747a.computeScrollOffset();
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: a */
    public void mo125a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f67747a.fling(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: a */
    public void mo123a(boolean z) {
        this.f67747a.forceFinished(z);
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: b */
    public boolean mo122b() {
        return this.f67747a.isFinished();
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: c */
    public int mo121c() {
        return this.f67747a.getCurrX();
    }

    @Override // uk.p611co.senab.photoview.p614c.AbstractC22265d
    /* renamed from: d */
    public int mo120d() {
        return this.f67747a.getCurrY();
    }
}
