package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.animation.LinearInterpolator;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.github.ybq.android.spinkit.p186b.AbstractC5876g;
import com.github.ybq.android.spinkit.p186b.C5861c;

/* renamed from: com.github.ybq.android.spinkit.c.f */
/* loaded from: classes4.dex */
public class C5888f extends AbstractC5876g {

    /* renamed from: m */
    private boolean f16953m = false;

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: t */
    public AbstractC5864f[] mo51312t() {
        C5889a[] aVarArr = new C5889a[4];
        for (int i = 0; i < aVarArr.length; i++) {
            aVarArr[i] = new C5889a();
            if (Build.VERSION.SDK_INT >= 24) {
                aVarArr[i].m51357g(i * 300);
            } else {
                aVarArr[i].m51357g((i * 300) - 1200);
            }
        }
        return aVarArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g, com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect b = m51371b(rect);
        int min = Math.min(b.width(), b.height());
        if (this.f16953m) {
            min = (int) Math.sqrt((min * min) / 2);
            int width = (b.width() - min) / 2;
            int height = (b.height() - min) / 2;
            b = new Rect(b.left + width, b.top + height, b.right - width, b.bottom - height);
        }
        int i = min / 2;
        int i2 = b.left + i + 1;
        int i3 = b.top + i + 1;
        for (int i4 = 0; i4 < m51317c(); i4++) {
            AbstractC5864f h = m51316h(i4);
            h.m51375a(b.left, b.top, i2, i3);
            h.m51361f(h.m51345s().right);
            h.m51358g(h.m51345s().bottom);
        }
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: a */
    public void mo51314a(Canvas canvas) {
        Rect b = m51371b(getBounds());
        for (int i = 0; i < m51317c(); i++) {
            int save = canvas.save();
            canvas.rotate((i * 90) + 45, b.centerX(), b.centerY());
            m51316h(i).draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    /* renamed from: com.github.ybq.android.spinkit.c.f$a */
    /* loaded from: classes4.dex */
    private class C5889a extends C5861c {
        C5889a() {
            setAlpha(0);
            m51363e(-180);
        }

        @Override // com.github.ybq.android.spinkit.p186b.C5861c, com.github.ybq.android.spinkit.p186b.AbstractC5864f
        /* renamed from: a */
        public ValueAnimator mo51311a() {
            float[] fArr = {0.0f, 0.1f, 0.25f, 0.75f, 0.9f, 1.0f};
            return new C5853d(this).m51391a(fArr, 0, 0, 255, 255, 0, 0).m51388b(fArr, -180, -180, 0, 0, 0, 0).m51386c(fArr, 0, 0, 0, 0, 180, 180).m51397a(2400L).m51396a(new LinearInterpolator()).m51400a();
        }
    }
}
