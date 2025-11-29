package com.tencent.liteav.d;

import android.graphics.Bitmap;
import android.support.graphics.drawable.PathInterpolatorCompat;
import com.tencent.liteav.i.a;

/* compiled from: TailWaterMark.java */
/* loaded from: classes2.dex */
public class i extends j {
    private final int a = PathInterpolatorCompat.MAX_NUM_POINTS;
    private int b;

    public i(Bitmap bitmap, a.g gVar, int i) {
        super(bitmap, gVar);
        this.b = i;
    }

    public int a() {
        return this.b;
    }

    @Override // com.tencent.liteav.d.j
    public void b() {
        super.b();
        this.b = 0;
    }
}
