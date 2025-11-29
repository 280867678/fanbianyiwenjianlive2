package com.kwad.sdk.core.video.videoview;

import android.content.Context;
import android.widget.FrameLayout;

/* loaded from: classes6.dex */
public abstract class b extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private Runnable f3465a;
    protected final c h;

    public b(Context context, c cVar) {
        super(context);
        this.h = cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void a(int i);

    public void a(int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void e();

    protected abstract void k();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void p() {
        q();
        if (this.f3465a == null) {
            this.f3465a = new Runnable() { // from class: com.kwad.sdk.core.video.videoview.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.k();
                    if (b.this.f3465a != null) {
                        b bVar = b.this;
                        bVar.postDelayed(bVar.f3465a, 1000L);
                    }
                }
            };
        }
        post(this.f3465a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void q() {
        Runnable runnable = this.f3465a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f3465a = null;
        }
    }
}
