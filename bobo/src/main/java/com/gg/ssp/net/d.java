package com.gg.ssp.net;

import android.graphics.drawable.Drawable;
import com.gg.ssp.ggs.listener.SspLoadImageListener;
import com.gg.ssp.net.x.a.g;

/* access modifiers changed from: package-private */
/* compiled from: SspImageLoader */
public final class d implements g<Drawable> {
    final /* synthetic */ SspLoadImageListener a;

    @Override // com.gg.ssp.net.x.a.g
    public void a() {
    }

    @Override // com.gg.ssp.net.x.a.g
    public void a(long j, long j2, boolean z) {
    }

    @Override // com.gg.ssp.net.x.a.e
    public void a(com.gg.ssp.net.x.a.d dVar) {
    }

    @Override // com.gg.ssp.net.x.a.g
    public void b() {
    }

    @Override // com.gg.ssp.net.x.a.e
    public void c() {
    }

    d(SspLoadImageListener sspLoadImageListener) {
        this.a = sspLoadImageListener;
    }

    public void a(Drawable drawable) {
        SspLoadImageListener sspLoadImageListener = this.a;
        if (sspLoadImageListener != null) {
            sspLoadImageListener.onSuccess();
        }
    }

    @Override // com.gg.ssp.net.x.a.e
    public void a(Throwable th) {
        SspLoadImageListener sspLoadImageListener = this.a;
        if (sspLoadImageListener != null) {
            sspLoadImageListener.onFailed();
        }
    }
}
