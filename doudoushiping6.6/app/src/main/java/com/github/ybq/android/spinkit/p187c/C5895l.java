package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.C5861c;

/* renamed from: com.github.ybq.android.spinkit.c.l */
/* loaded from: classes4.dex */
public class C5895l extends C5861c {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        m51374a(m51371b(rect));
    }

    @Override // com.github.ybq.android.spinkit.p186b.C5861c, com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: a */
    public ValueAnimator mo51311a() {
        float[] fArr = {0.0f, 0.5f, 1.0f};
        return new C5853d(this).m51388b(fArr, 0, -180, -180).m51386c(fArr, 0, 0, -180).m51397a(1200L).m51395a(fArr).m51400a();
    }
}
