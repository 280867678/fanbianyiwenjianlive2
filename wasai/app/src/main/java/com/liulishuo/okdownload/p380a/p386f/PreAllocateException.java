package com.liulishuo.okdownload.p380a.p386f;

import java.io.IOException;

/* renamed from: com.liulishuo.okdownload.a.f.e */
/* loaded from: classes.dex */
public class PreAllocateException extends IOException {

    /* renamed from: a */
    private final long f16866a;

    /* renamed from: b */
    private final long f16867b;

    public PreAllocateException(long j, long j2) {
        super("There is Free space less than Require space: " + j2 + " < " + j);
        this.f16866a = j;
        this.f16867b = j2;
    }
}
