package com.tencent.liteav.p373d;

import android.graphics.Bitmap;

/* renamed from: com.tencent.liteav.d.h */
/* loaded from: classes5.dex */
public class C12589h {

    /* renamed from: a */
    private Bitmap f43458a;

    /* renamed from: a */
    public void m29301a() {
        Bitmap bitmap = this.f43458a;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f43458a.recycle();
            this.f43458a = null;
        }
    }
}
