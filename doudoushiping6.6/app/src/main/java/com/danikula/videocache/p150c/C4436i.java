package com.danikula.videocache.p150c;

import java.io.File;

/* renamed from: com.danikula.videocache.c.i */
/* loaded from: classes2.dex */
public class C4436i extends AbstractC4432f {

    /* renamed from: a */
    private final int f12951a;

    public C4436i(int i) {
        if (i > 0) {
            this.f12951a = i;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    @Override // com.danikula.videocache.p150c.AbstractC4432f
    /* renamed from: a */
    protected boolean mo55788a(File file, long j, int i) {
        return i <= this.f12951a;
    }
}
