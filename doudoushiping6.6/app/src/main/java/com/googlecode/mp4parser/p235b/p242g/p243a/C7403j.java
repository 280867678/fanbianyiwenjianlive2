package com.googlecode.mp4parser.p235b.p242g.p243a;

import com.amazonaws.services.p092s3.internal.Constants;
import com.p117c.p118a.C3926e;
import java.io.IOException;
import java.nio.ByteBuffer;

@AbstractC7400g(m45378a = {19})
/* renamed from: com.googlecode.mp4parser.b.g.a.j */
/* loaded from: classes4.dex */
public class C7403j extends AbstractC7395b {

    /* renamed from: a */
    byte[] f24689a;

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    /* renamed from: a */
    public void mo45343a(ByteBuffer byteBuffer) throws IOException {
        if (m45407i() > 0) {
            this.f24689a = new byte[m45407i()];
            byteBuffer.get(this.f24689a);
        }
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ExtensionDescriptor");
        sb.append("{bytes=");
        byte[] bArr = this.f24689a;
        sb.append(bArr == null ? Constants.f8361n : C3926e.m57290a(bArr));
        sb.append('}');
        return sb.toString();
    }
}
