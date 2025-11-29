package com.googlecode.mp4parser.p235b.p242g.p243a;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Logger;

/* renamed from: com.googlecode.mp4parser.b.g.a.p */
/* loaded from: classes4.dex */
public class C7409p extends AbstractC7395b {

    /* renamed from: b */
    private static Logger f24707b = Logger.getLogger(C7409p.class.getName());

    /* renamed from: a */
    private ByteBuffer f24708a;

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    /* renamed from: a */
    public void mo45343a(ByteBuffer byteBuffer) throws IOException {
        this.f24708a = (ByteBuffer) byteBuffer.slice().limit(m45406j());
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    public String toString() {
        return "UnknownDescriptor{tag=" + this.f24651U + ", sizeOfInstance=" + this.f24652V + ", data=" + this.f24708a + '}';
    }
}
