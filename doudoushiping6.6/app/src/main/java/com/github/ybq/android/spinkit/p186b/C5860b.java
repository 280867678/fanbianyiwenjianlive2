package com.github.ybq.android.spinkit.p186b;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;

/* renamed from: com.github.ybq.android.spinkit.b.b */
/* loaded from: classes4.dex */
public class C5860b extends AbstractC5863e {
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: a */
    public ValueAnimator mo51311a() {
        return null;
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5863e
    /* renamed from: a */
    public void mo51379a(Canvas canvas, Paint paint) {
        if (m51345s() != null) {
            canvas.drawCircle(m51345s().centerX(), m51345s().centerY(), Math.min(m51345s().width(), m51345s().height()) / 2, paint);
        }
    }
}
