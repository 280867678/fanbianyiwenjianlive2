package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.github.ybq.android.spinkit.p186b.AbstractC5876g;
import com.github.ybq.android.spinkit.p186b.C5860b;

/* renamed from: com.github.ybq.android.spinkit.c.m */
/* loaded from: classes4.dex */
public class C5896m extends AbstractC5876g {
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: t */
    public AbstractC5864f[] mo51312t() {
        return new AbstractC5864f[]{new C5897a(), new C5897a(), new C5897a()};
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: a */
    public void mo51313a(AbstractC5864f... fVarArr) {
        super.mo51313a(fVarArr);
        fVarArr[1].m51357g(160);
        fVarArr[2].m51357g(320);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g, com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect b = m51371b(rect);
        int width = b.width() / 8;
        int centerY = b.centerY() - width;
        int centerY2 = b.centerY() + width;
        for (int i = 0; i < m51317c(); i++) {
            int width2 = ((b.width() * i) / 3) + b.left;
            m51316h(i).m51375a(width2, centerY, (width * 2) + width2, centerY2);
        }
    }

    /* renamed from: com.github.ybq.android.spinkit.c.m$a */
    /* loaded from: classes4.dex */
    private class C5897a extends C5860b {
        C5897a() {
            m51370c(0.0f);
        }

        @Override // com.github.ybq.android.spinkit.p186b.C5860b, com.github.ybq.android.spinkit.p186b.AbstractC5864f
        /* renamed from: a */
        public ValueAnimator mo51311a() {
            float[] fArr = {0.0f, 0.4f, 0.8f, 1.0f};
            C5853d dVar = new C5853d(this);
            Float valueOf = Float.valueOf(0.0f);
            return dVar.m51392a(fArr, valueOf, Float.valueOf(1.0f), valueOf, valueOf).m51397a(1400L).m51395a(fArr).m51400a();
        }
    }
}
