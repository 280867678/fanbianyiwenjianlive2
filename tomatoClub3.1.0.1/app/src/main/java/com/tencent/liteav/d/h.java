package com.tencent.liteav.d;

import android.graphics.Bitmap;

/* compiled from: StaticFilter.java */
/* loaded from: classes2.dex */
public class h {
    private Bitmap a;

    public void a() {
        Bitmap bitmap = this.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.a.recycle();
            this.a = null;
        }
    }
}
