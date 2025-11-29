package com.github.penfeizhou.animation.gif.p322io;

import com.github.penfeizhou.animation.p323io.AbstractC4327e;
import java.nio.IntBuffer;

/* renamed from: com.github.penfeizhou.animation.gif.io.a */
/* loaded from: classes.dex */
public class C4322a implements AbstractC4327e {

    /* renamed from: a */
    protected IntBuffer f16074a;

    public C4322a() {
        m13177c(10240);
    }

    /* renamed from: a */
    public IntBuffer m13179a() {
        return this.f16074a;
    }

    /* renamed from: b */
    public int[] m13178b() {
        return this.f16074a.array();
    }

    /* renamed from: c */
    public void m13177c(int i) {
        IntBuffer intBuffer = this.f16074a;
        if (intBuffer == null || i > intBuffer.capacity()) {
            this.f16074a = IntBuffer.allocate(i);
        }
        this.f16074a.clear();
        this.f16074a.limit(i);
        this.f16074a.position(0);
    }

    @Override // com.github.penfeizhou.animation.p323io.AbstractC4327e
    public void close() {
    }
}
