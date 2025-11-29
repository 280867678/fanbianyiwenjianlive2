package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p184a.p185a.animationInterpolatorC5846b;
import com.github.ybq.android.spinkit.p186b.C5862d;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;

/* renamed from: com.github.ybq.android.spinkit.c.j */
/* loaded from: classes4.dex */
public class C5893j extends C5862d {
    public C5893j() {
        m51370c(0.0f);
    }

    @Override // com.github.ybq.android.spinkit.p186b.C5862d, com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: a */
    public ValueAnimator mo51311a() {
        float[] fArr = {0.0f, 0.7f, 1.0f};
        C5853d dVar = new C5853d(this);
        Float valueOf = Float.valueOf(1.0f);
        return dVar.m51392a(fArr, Float.valueOf(0.0f), valueOf, valueOf).m51391a(fArr, 255, Integer.valueOf((int) Opcodes.MUL_INT_2ADDR), 0).m51397a(1000L).m51396a(animationInterpolatorC5846b.m51416a(0.21f, 0.53f, 0.56f, 0.8f, fArr)).m51400a();
    }
}
