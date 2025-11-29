package com.gg.ssp.ui.view;

import android.graphics.drawable.Drawable;
import com.gg.ssp.config.c;
import com.gg.ssp.config.h;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.net.x.a.d;
import com.gg.ssp.net.x.a.g;

/* access modifiers changed from: package-private */
/* compiled from: SspIInteractionDialog */
public class b implements g<Drawable> {
    final /* synthetic */ SspEntity.BidsBean.NativeBean a;
    final /* synthetic */ SspIInteractionDialog b;

    @Override // com.gg.ssp.net.x.a.g
    public void a() {
    }

    @Override // com.gg.ssp.net.x.a.g
    public void a(long j, long j2, boolean z) {
    }

    @Override // com.gg.ssp.net.x.a.e
    public void a(d dVar) {
    }

    @Override // com.gg.ssp.net.x.a.g
    public void b() {
    }

    @Override // com.gg.ssp.net.x.a.e
    public void c() {
    }

    b(SspIInteractionDialog sspIInteractionDialog, SspEntity.BidsBean.NativeBean nativeBean) {
        this.b = sspIInteractionDialog;
        this.a = nativeBean;
    }

    public void a(Drawable drawable) {
        if (this.b.i != null) {
            this.b.i.setVisibility(8);
        }
        if (this.b.j != null) {
            this.b.j.setVisibility(0);
        }
        if (this.b.l != null) {
            this.b.l.onReceiv();
        }
        SspEntity.BidsBean.NativeBean nativeBean = this.a;
        if (nativeBean != null) {
            h.a().a(nativeBean.getImptrackers());
        }
    }

    @Override // com.gg.ssp.net.x.a.e
    public void a(Throwable th) {
        if (this.b.i != null) {
            this.b.i.setVisibility(8);
        }
        if (this.b.l != null) {
            this.b.l.onError(c.i());
        }
    }
}
