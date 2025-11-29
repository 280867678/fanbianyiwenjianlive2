package com.google.android.exoplayer2.util;

import javax.annotation.Nullable;
import okio.BufferedSource;

/* loaded from: classes6.dex */
public final class j70 extends c60 {
    public final long OooO0o;
    @Nullable
    public final String OooO0o0;
    public final BufferedSource OooO0oO;

    public j70(@Nullable String str, long j, BufferedSource bufferedSource) {
        this.OooO0o0 = str;
        this.OooO0o = j;
        this.OooO0oO = bufferedSource;
    }

    @Override // com.google.android.exoplayer2.util.c60
    public long OooO0oo() {
        return this.OooO0o;
    }

    @Override // com.google.android.exoplayer2.util.c60
    public u50 OooOO0() {
        String str = this.OooO0o0;
        if (str != null) {
            return u50.OooO0Oo(str);
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.util.c60
    public BufferedSource OooOOOO() {
        return this.OooO0oO;
    }
}
