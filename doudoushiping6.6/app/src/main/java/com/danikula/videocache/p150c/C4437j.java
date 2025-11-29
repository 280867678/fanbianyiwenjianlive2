package com.danikula.videocache.p150c;

import java.io.File;

/* renamed from: com.danikula.videocache.c.j */
/* loaded from: classes2.dex */
public class C4437j extends AbstractC4432f {

    /* renamed from: a */
    private final long f12952a;

    /* renamed from: a */
    private void m55789a() {
    }

    public C4437j(long j) {
        if (j > 0) {
            this.f12952a = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // com.danikula.videocache.p150c.AbstractC4432f
    /* renamed from: a */
    protected boolean mo55788a(File file, long j, int i) {
        return j <= this.f12952a;
    }
}
