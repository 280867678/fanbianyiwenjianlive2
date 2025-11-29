package com.googlecode.mp4parser.p235b.p242g.p243a;

import com.p117c.p118a.C3928g;
import java.io.IOException;
import java.nio.ByteBuffer;

@AbstractC7400g(m45378a = {20})
/* renamed from: com.googlecode.mp4parser.b.g.a.n */
/* loaded from: classes4.dex */
public class C7407n extends AbstractC7395b {

    /* renamed from: a */
    int f24705a;

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    /* renamed from: a */
    public void mo45343a(ByteBuffer byteBuffer) throws IOException {
        this.f24705a = C3928g.m57276f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    public String toString() {
        return "ProfileLevelIndicationDescriptor{profileLevelIndicationIndex=" + Integer.toHexString(this.f24705a) + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f24705a == ((C7407n) obj).f24705a;
    }

    public int hashCode() {
        return this.f24705a;
    }
}
