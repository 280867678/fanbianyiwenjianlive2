package tencent.p023a3;

import android.graphics.drawable.Drawable;
import tencent.p118d3.C1479j;
import tencent.p583s1.outline;
import tencent.p801z2.AbstractC7120c;
import tencent.p801z2.SingleRequest;

/* renamed from: tencent.a3.c */
/* loaded from: classes.dex */
public abstract class CustomTarget<T> implements Target<T> {

    /* renamed from: a */
    public final int f5321a;

    /* renamed from: b */
    public final int f5322b;

    /* renamed from: c */
    public AbstractC7120c f5323c;

    public CustomTarget() {
        if (C1479j.m9247j(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            this.f5321a = Integer.MIN_VALUE;
            this.f5322b = Integer.MIN_VALUE;
            return;
        }
        throw new IllegalArgumentException(outline.m3590z("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", Integer.MIN_VALUE, " and height: ", Integer.MIN_VALUE));
    }

    @Override // tencent.p023a3.Target
    /* renamed from: a */
    public final void mo9922a(SizeReadyCallback gVar) {
    }

    @Override // tencent.p023a3.Target
    /* renamed from: c */
    public void mo9923c(Drawable drawable) {
    }

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: d */
    public void mo1905d() {
    }

    @Override // tencent.p023a3.Target
    /* renamed from: e */
    public void mo9921e(Drawable drawable) {
    }

    @Override // tencent.p023a3.Target
    /* renamed from: f */
    public final AbstractC7120c mo9920f() {
        return this.f5323c;
    }

    @Override // tencent.p023a3.Target
    /* renamed from: h */
    public final void mo9919h(SizeReadyCallback gVar) {
        ((SingleRequest) gVar).mo406b(this.f5321a, this.f5322b);
    }

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: i */
    public void mo1904i() {
    }

    @Override // tencent.p023a3.Target
    /* renamed from: j */
    public final void mo9918j(AbstractC7120c cVar) {
        this.f5323c = cVar;
    }

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: k */
    public void mo1903k() {
    }
}
