package com.github.penfeizhou.animation.gif.p318io;

import com.github.penfeizhou.animation.p319io.AbstractC4232e;
import java.nio.IntBuffer;

/* renamed from: com.github.penfeizhou.animation.gif.io.a */
/* loaded from: classes.dex */
public class C4227a implements AbstractC4232e {

    /* renamed from: a */
    protected IntBuffer f15888a;

    public C4227a() {
        mo15012c(10240);
    }

    /* renamed from: a */
    public IntBuffer mo15010a() {
        return this.f15888a;
    }

    /* renamed from: b */
    public int[] mo15011b() {
        return this.f15888a.array();
    }

    /* renamed from: c */
    public void mo15012c(int i) {
        IntBuffer intBuffer = this.f15888a;
        if (intBuffer == null || i > intBuffer.capacity()) {
            this.f15888a = IntBuffer.allocate(i);
        }
        this.f15888a.clear();
        this.f15888a.limit(i);
        this.f15888a.position(0);
    }

    @Override // com.github.penfeizhou.animation.p319io.AbstractC4232e
    public void close() {
    }
}
