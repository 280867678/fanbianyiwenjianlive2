package org.eclipse.jetty.p561io.p562a;

import java.nio.ByteBuffer;
import org.eclipse.jetty.p561io.C20599j;

/* renamed from: org.eclipse.jetty.io.a.d */
/* loaded from: classes.dex */
public class C20566d extends C20599j implements AbstractC20567e {

    /* renamed from: w */
    protected final ByteBuffer f63857w;

    @Override // org.eclipse.jetty.p561io.p562a.AbstractC20567e
    /* renamed from: C */
    public boolean mo5585C() {
        return false;
    }

    public C20566d(int i) {
        super(i, 2, false);
        this.f63857w = ByteBuffer.wrap(this.f63987v);
        this.f63857w.position(0);
        ByteBuffer byteBuffer = this.f63857w;
        byteBuffer.limit(byteBuffer.capacity());
    }

    public C20566d(ByteBuffer byteBuffer, boolean z) {
        super(byteBuffer.array(), 0, 0, z ? 0 : 2, false);
        if (!byteBuffer.isDirect()) {
            this.f63857w = byteBuffer;
            this.f63834g = byteBuffer.position();
            this.f63835h = byteBuffer.limit();
            byteBuffer.position(0);
            byteBuffer.limit(byteBuffer.capacity());
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // org.eclipse.jetty.p561io.p562a.AbstractC20567e
    /* renamed from: D */
    public ByteBuffer mo5584D() {
        return this.f63857w;
    }
}
