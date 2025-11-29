package com.airbnb.lottie.p048a.p050b;

import android.graphics.Path;
import android.graphics.PointF;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.p053d.C2520f;
import com.airbnb.lottie.p054e.C2523a;

/* renamed from: com.airbnb.lottie.a.b.h */
/* loaded from: classes2.dex */
public class C2460h extends C2523a<PointF> {
    @AbstractC0209ag

    /* renamed from: h */
    private Path f4731h;

    public C2460h(C2535f fVar, C2523a<PointF> aVar) {
        super(fVar, aVar.f4805a, aVar.f4806b, aVar.f4807c, aVar.f4808d, aVar.f4809e);
        boolean z = (this.f4806b == 0 || this.f4805a == 0 || !((PointF) this.f4805a).equals(((PointF) this.f4806b).x, ((PointF) this.f4806b).y)) ? false : true;
        if (this.f4806b != 0 && !z) {
            this.f4731h = C2520f.m67527a((PointF) this.f4805a, (PointF) this.f4806b, aVar.f4810f, aVar.f4811g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    /* renamed from: a */
    public Path m67683a() {
        return this.f4731h;
    }
}
