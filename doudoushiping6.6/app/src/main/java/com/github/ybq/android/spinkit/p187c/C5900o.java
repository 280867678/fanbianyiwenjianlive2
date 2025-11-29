package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.github.ybq.android.spinkit.p186b.AbstractC5876g;
import com.github.ybq.android.spinkit.p186b.C5861c;

/* renamed from: com.github.ybq.android.spinkit.c.o */
/* loaded from: classes4.dex */
public class C5900o extends AbstractC5876g {
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: t */
    public AbstractC5864f[] mo51312t() {
        C5901a[] aVarArr = new C5901a[5];
        for (int i = 0; i < aVarArr.length; i++) {
            aVarArr[i] = new C5901a();
            if (Build.VERSION.SDK_INT >= 24) {
                aVarArr[i].m51357g((i * 100) + 600);
            } else {
                aVarArr[i].m51357g((i * 100) - 1200);
            }
        }
        return aVarArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g, com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect b = m51371b(rect);
        int width = b.width() / m51317c();
        int width2 = ((b.width() / 5) * 3) / 5;
        for (int i = 0; i < m51317c(); i++) {
            AbstractC5864f h = m51316h(i);
            int i2 = b.left + (i * width) + (width / 5);
            h.m51375a(i2, b.top, i2 + width2, b.bottom);
        }
    }

    /* renamed from: com.github.ybq.android.spinkit.c.o$a */
    /* loaded from: classes4.dex */
    private class C5901a extends C5861c {
        C5901a() {
            m51364e(0.4f);
        }

        @Override // com.github.ybq.android.spinkit.p186b.C5861c, com.github.ybq.android.spinkit.p186b.AbstractC5864f
        /* renamed from: a */
        public ValueAnimator mo51311a() {
            float[] fArr = {0.0f, 0.2f, 0.4f, 1.0f};
            C5853d dVar = new C5853d(this);
            Float valueOf = Float.valueOf(0.4f);
            return dVar.m51387c(fArr, valueOf, Float.valueOf(1.0f), valueOf, valueOf).m51397a(1200L).m51395a(fArr).m51400a();
        }
    }
}
