package com.liulishuo.okdownload.p380a.p386f;

import java.io.IOException;

/* renamed from: com.liulishuo.okdownload.a.f.h */
/* loaded from: classes.dex */
public class ServerCanceledException extends IOException {

    /* renamed from: a */
    private final int f16869a;

    public ServerCanceledException(int i, long j) {
        super("Response code can't handled on internal " + i + " with current offset " + j);
        this.f16869a = i;
    }
}
