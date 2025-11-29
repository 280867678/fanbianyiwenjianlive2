package org.eclipse.jetty.server.p565c;

import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.server.AbstractC20662a;

/* renamed from: org.eclipse.jetty.server.c.a */
/* loaded from: classes.dex */
public abstract class AbstractC20685a extends AbstractC20662a implements AbstractC20690d {
    public AbstractC20685a() {
        this.f64194w_.m5748a(Buffers.Type.DIRECT);
        this.f64194w_.m5747b(Buffers.Type.INDIRECT);
        this.f64194w_.m5746c(Buffers.Type.DIRECT);
        this.f64194w_.m5745d(Buffers.Type.INDIRECT);
    }

    @Override // org.eclipse.jetty.server.p565c.AbstractC20690d
    /* renamed from: ag */
    public boolean mo4949ag() {
        return mo5163C() == Buffers.Type.DIRECT;
    }

    /* renamed from: e */
    public void m4963e(boolean z) {
        this.f64194w_.m5748a(z ? Buffers.Type.DIRECT : Buffers.Type.INDIRECT);
        this.f64194w_.m5746c(z ? Buffers.Type.DIRECT : Buffers.Type.INDIRECT);
    }
}
