package com.google.android.exoplayer2.util;

import java.util.Random;

/* renamed from: com.google.android.exoplayer2.util.ax */
/* loaded from: classes5.dex */
public abstract class AbstractC1228ax extends AbstractC1302cx {
    @Override // com.google.android.exoplayer2.util.AbstractC1302cx
    public int OooO0O0(int i) {
        return C1338dx.OooO0o0(OooO0o0().nextInt(), i);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1302cx
    public int OooO0OO() {
        return OooO0o0().nextInt();
    }

    public abstract Random OooO0o0();
}
