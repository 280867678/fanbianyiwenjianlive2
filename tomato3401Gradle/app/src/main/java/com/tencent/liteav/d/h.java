package com.tencent.liteav.d;

import android.graphics.Bitmap;

/* compiled from: StaticFilter.java */
/* loaded from: classes3.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private Bitmap f1003a;

    public void a() {
        Bitmap bitmap = this.f1003a;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f1003a.recycle();
            this.f1003a = null;
        }
    }
}
