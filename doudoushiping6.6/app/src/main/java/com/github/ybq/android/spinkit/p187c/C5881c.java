package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.github.ybq.android.spinkit.p186b.AbstractC5876g;
import com.github.ybq.android.spinkit.p186b.C5861c;

/* renamed from: com.github.ybq.android.spinkit.c.c */
/* loaded from: classes4.dex */
public class C5881c extends AbstractC5876g {
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: t */
    public AbstractC5864f[] mo51312t() {
        int[] iArr = {200, 300, 400, 100, 200, 300, 0, 100, 200};
        C5883a[] aVarArr = new C5883a[9];
        for (int i = 0; i < aVarArr.length; i++) {
            aVarArr[i] = new C5883a();
            aVarArr[i].m51357g(iArr[i]);
        }
        return aVarArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g, com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect b = m51371b(rect);
        int width = (int) (b.width() * 0.33f);
        int height = (int) (b.height() * 0.33f);
        for (int i = 0; i < m51317c(); i++) {
            int i2 = b.left + ((i % 3) * width);
            int i3 = b.top + ((i / 3) * height);
            m51316h(i).m51375a(i2, i3, i2 + width, i3 + height);
        }
    }

    /* renamed from: com.github.ybq.android.spinkit.c.c$a */
    /* loaded from: classes4.dex */
    private class C5883a extends C5861c {
        private C5883a() {
        }

        @Override // com.github.ybq.android.spinkit.p186b.C5861c, com.github.ybq.android.spinkit.p186b.AbstractC5864f
        /* renamed from: a */
        public ValueAnimator mo51311a() {
            float[] fArr = {0.0f, 0.35f, 0.7f, 1.0f};
            C5853d dVar = new C5853d(this);
            Float valueOf = Float.valueOf(1.0f);
            return dVar.m51392a(fArr, valueOf, Float.valueOf(0.0f), valueOf, valueOf).m51397a(1300L).m51395a(fArr).m51400a();
        }
    }
}
