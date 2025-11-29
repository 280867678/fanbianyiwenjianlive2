package uk.p611co.senab2.photoview2.p617c;

import android.annotation.TargetApi;
import android.content.Context;
import android.widget.OverScroller;

@TargetApi(9)
/* renamed from: uk.co.senab2.photoview2.c.a */
/* loaded from: classes.dex */
public class C22291a extends AbstractC22294d {

    /* renamed from: a */
    protected final OverScroller f67825a;

    public C22291a(Context context) {
        this.f67825a = new OverScroller(context);
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: a */
    public boolean mo53a() {
        return this.f67825a.computeScrollOffset();
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: a */
    public void mo52a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f67825a.fling(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: a */
    public void mo50a(boolean z) {
        this.f67825a.forceFinished(z);
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: b */
    public boolean mo49b() {
        return this.f67825a.isFinished();
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: c */
    public int mo48c() {
        return this.f67825a.getCurrX();
    }

    @Override // uk.p611co.senab2.photoview2.p617c.AbstractC22294d
    /* renamed from: d */
    public int mo47d() {
        return this.f67825a.getCurrY();
    }
}
