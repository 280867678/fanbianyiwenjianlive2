package com.tencent.liteav.d;

import android.graphics.Bitmap;
import com.tencent.liteav.i.a;

/* compiled from: WaterMark.java */
/* loaded from: classes3.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private Bitmap f1006a;

    /* renamed from: b  reason: collision with root package name */
    private a.g f1007b;

    public j(Bitmap bitmap, a.g gVar) {
        this.f1006a = bitmap;
        this.f1007b = gVar;
    }

    public Bitmap c() {
        return this.f1006a;
    }

    public a.g d() {
        return this.f1007b;
    }

    public void b() {
        Bitmap bitmap = this.f1006a;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f1006a.recycle();
            this.f1006a = null;
        }
        this.f1007b = null;
    }
}
