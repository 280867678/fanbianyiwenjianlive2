package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.C5860b;

/* renamed from: com.github.ybq.android.spinkit.c.k */
/* loaded from: classes4.dex */
public class C5894k extends C5860b {
    @Override // com.github.ybq.android.spinkit.p186b.C5860b, com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: a */
    public ValueAnimator mo51311a() {
        float[] fArr = {0.0f, 0.5f, 1.0f};
        return new C5853d(this).m51388b(fArr, 0, -180, -180).m51386c(fArr, 0, 0, -180).m51397a(1200L).m51395a(fArr).m51400a();
    }
}
