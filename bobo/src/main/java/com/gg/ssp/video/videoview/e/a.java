package com.gg.ssp.video.videoview.e;

import android.os.Bundle;
import com.gg.ssp.video.videoview.c.b;
import com.gg.ssp.video.videoview.c.c;

/* compiled from: BaseInternalPlayer */
public abstract class a implements b {
    private int a = 0;
    private c b;
    private b c;
    private c d;
    private int e;

    @Override // com.gg.ssp.video.videoview.e.b
    public final void setOnBufferingListener(c cVar) {
        this.d = cVar;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public final void setOnPlayerEventListener(c cVar) {
        this.b = cVar;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public final void setOnErrorEventListener(b bVar) {
        this.c = bVar;
    }

    /* access modifiers changed from: protected */
    public final void a(int i, Bundle bundle) {
        c cVar = this.b;
        if (cVar != null) {
            cVar.b(i, bundle);
        }
    }

    /* access modifiers changed from: protected */
    public final void b(int i, Bundle bundle) {
        b bVar = this.c;
        if (bVar != null) {
            bVar.a(i, bundle);
        }
    }

    /* access modifiers changed from: protected */
    public final void c(int i, Bundle bundle) {
        this.e = i;
        c cVar = this.d;
        if (cVar != null) {
            cVar.a(i, bundle);
        }
    }

    /* access modifiers changed from: protected */
    public final void b(int i) {
        this.a = i;
        Bundle a2 = com.gg.ssp.video.videoview.c.a.a();
        a2.putInt("int_data", i);
        a(-99031, a2);
    }

    public int a() {
        return this.e;
    }

    public final int b() {
        return this.a;
    }
}
