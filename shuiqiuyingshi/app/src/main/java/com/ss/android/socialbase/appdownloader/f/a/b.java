package com.ss.android.socialbase.appdownloader.f.a;

import com.alibaba.android.arouter.utils.Consts;
import java.io.IOException;

/* compiled from: ChunkUtil.java */
/* loaded from: classes6.dex */
public class b {
    public static final void a(d dVar, int i) throws IOException {
        int b2 = dVar.b();
        if (b2 == i) {
            return;
        }
        throw new IOException("Expected chunk of type 0x" + Integer.toHexString(i) + ", read 0x" + Integer.toHexString(b2) + Consts.DOT);
    }
}
