package com.googlecode.mp4parser.p235b.p242g.p243a;

import com.p117c.p118a.C3928g;
import java.io.IOException;
import java.nio.ByteBuffer;

@AbstractC7400g(m45378a = {0})
/* renamed from: com.googlecode.mp4parser.b.g.a.b */
/* loaded from: classes4.dex */
public abstract class AbstractC7395b {

    /* renamed from: X */
    static final /* synthetic */ boolean f24650X = !AbstractC7395b.class.desiredAssertionStatus();

    /* renamed from: U */
    int f24651U;

    /* renamed from: V */
    int f24652V;

    /* renamed from: W */
    int f24653W;

    /* renamed from: a */
    public abstract void mo45343a(ByteBuffer byteBuffer) throws IOException;

    /* renamed from: h */
    public int m45408h() {
        return this.f24651U;
    }

    /* renamed from: i */
    public int m45407i() {
        return this.f24652V + 1 + this.f24653W;
    }

    /* renamed from: j */
    public int m45406j() {
        return this.f24652V;
    }

    /* renamed from: k */
    public int m45405k() {
        return this.f24653W;
    }

    /* renamed from: a */
    public final void m45409a(int i, ByteBuffer byteBuffer) throws IOException {
        this.f24651U = i;
        int f = C3928g.m57276f(byteBuffer);
        this.f24652V = f & 127;
        int i2 = 1;
        while ((f >>> 7) == 1) {
            f = C3928g.m57276f(byteBuffer);
            i2++;
            this.f24652V = (this.f24652V << 7) | (f & 127);
        }
        this.f24653W = i2;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(this.f24652V);
        mo45343a(slice);
        if (f24650X || slice.remaining() == 0) {
            byteBuffer.position(byteBuffer.position() + this.f24652V);
            return;
        }
        throw new AssertionError(getClass().getSimpleName() + " has not been fully parsed");
    }

    public String toString() {
        return "BaseDescriptor{tag=" + this.f24651U + ", sizeOfInstance=" + this.f24652V + '}';
    }
}
