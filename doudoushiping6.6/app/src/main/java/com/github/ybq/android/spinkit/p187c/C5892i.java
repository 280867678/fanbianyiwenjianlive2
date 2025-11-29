package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.C5860b;

/* renamed from: com.github.ybq.android.spinkit.c.i */
/* loaded from: classes4.dex */
public class C5892i extends C5860b {
    public C5892i() {
        m51370c(0.0f);
    }

    @Override // com.github.ybq.android.spinkit.p186b.C5860b, com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: a */
    public ValueAnimator mo51311a() {
        float[] fArr = {0.0f, 1.0f};
        return new C5853d(this).m51392a(fArr, Float.valueOf(0.0f), Float.valueOf(1.0f)).m51391a(fArr, 255, 0).m51397a(1000L).m51395a(fArr).m51400a();
    }
}
