package com.github.penfeizhou.animation.gif.p317io;

import com.github.penfeizhou.animation.p318io.AbstractC4254e;
import java.nio.IntBuffer;

/* renamed from: com.github.penfeizhou.animation.gif.io.a */
/* loaded from: classes.dex */
public class C4249a implements AbstractC4254e {

    /* renamed from: a */
    protected IntBuffer f15901a;

    public C4249a() {
        m12267c(10240);
    }

    /* renamed from: a */
    public IntBuffer m12269a() {
        return this.f15901a;
    }

    /* renamed from: b */
    public int[] m12268b() {
        return this.f15901a.array();
    }

    /* renamed from: c */
    public void m12267c(int i) {
        IntBuffer intBuffer = this.f15901a;
        if (intBuffer == null || i > intBuffer.capacity()) {
            this.f15901a = IntBuffer.allocate(i);
        }
        this.f15901a.clear();
        this.f15901a.limit(i);
        this.f15901a.position(0);
    }

    @Override // com.github.penfeizhou.animation.p318io.AbstractC4254e
    public void close() {
    }
}
