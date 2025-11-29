package com.googlecode.mp4parser.p235b.p242g.p243a;

import com.amazonaws.services.p092s3.internal.Constants;
import com.p117c.p118a.C3926e;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

@AbstractC7400g(m45378a = {5})
/* renamed from: com.googlecode.mp4parser.b.g.a.f */
/* loaded from: classes4.dex */
public class C7399f extends AbstractC7395b {

    /* renamed from: a */
    byte[] f24672a;

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    /* renamed from: a */
    public void mo45343a(ByteBuffer byteBuffer) throws IOException {
        if (this.f24652V > 0) {
            this.f24672a = new byte[this.f24652V];
            byteBuffer.get(this.f24672a);
        }
    }

    /* renamed from: a */
    public int m45380a() {
        return this.f24672a.length;
    }

    /* renamed from: b */
    public ByteBuffer m45379b() {
        return ByteBuffer.wrap(this.f24672a);
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DecoderSpecificInfo");
        sb.append("{bytes=");
        byte[] bArr = this.f24672a;
        sb.append(bArr == null ? Constants.f8361n : C3926e.m57290a(bArr));
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Arrays.equals(this.f24672a, ((C7399f) obj).f24672a);
    }

    public int hashCode() {
        byte[] bArr = this.f24672a;
        if (bArr != null) {
            return Arrays.hashCode(bArr);
        }
        return 0;
    }
}
