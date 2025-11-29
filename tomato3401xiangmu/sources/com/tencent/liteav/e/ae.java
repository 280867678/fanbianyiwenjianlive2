package com.tencent.liteav.e;

import android.content.Context;
import com.tencent.liteav.c.h;

/* compiled from: VideoRecordGenerate.java */
/* loaded from: classes3.dex */
public class ae extends ad {
    public ae(Context context) {
        super(context);
        this.c = new w();
    }

    @Override // com.tencent.liteav.e.ad, com.tencent.liteav.e.e
    public void a() {
        super.a();
        if (!h.a().e()) {
            this.c.a(h.a().b());
        }
    }
}
