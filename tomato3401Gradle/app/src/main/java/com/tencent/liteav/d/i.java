package com.tencent.liteav.d;

import android.graphics.Bitmap;
import com.tencent.liteav.i.a;

/* compiled from: TailWaterMark.java */
/* loaded from: classes3.dex */
public class i extends j {

    /* renamed from: a  reason: collision with root package name */
    private final int f1004a = 3000;

    /* renamed from: b  reason: collision with root package name */
    private int f1005b;

    public i(Bitmap bitmap, a.g gVar, int i) {
        super(bitmap, gVar);
        this.f1005b = i;
    }

    public int a() {
        return this.f1005b;
    }

    @Override // com.tencent.liteav.d.j
    public void b() {
        super.b();
        this.f1005b = 0;
    }
}
