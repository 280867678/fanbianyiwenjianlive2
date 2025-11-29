package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.github.ybq.android.spinkit.p186b.AbstractC5876g;
import com.github.ybq.android.spinkit.p186b.C5861c;

/* renamed from: com.github.ybq.android.spinkit.c.n */
/* loaded from: classes4.dex */
public class C5898n extends AbstractC5876g {
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: t */
    public AbstractC5864f[] mo51312t() {
        return new AbstractC5864f[]{new C5899a(0), new C5899a(3)};
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: a */
    public void mo51313a(AbstractC5864f... fVarArr) {
        super.mo51313a(fVarArr);
        if (Build.VERSION.SDK_INT < 24) {
            fVarArr[1].m51357g(-900);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g, com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Rect b = m51371b(rect);
        super.onBoundsChange(b);
        for (int i = 0; i < m51317c(); i++) {
            m51316h(i).m51375a(b.left, b.top, b.left + (b.width() / 4), b.top + (b.height() / 4));
        }
    }

    /* renamed from: com.github.ybq.android.spinkit.c.n$a */
    /* loaded from: classes4.dex */
    private class C5899a extends C5861c {

        /* renamed from: m */
        int f16956m;

        public C5899a(int i) {
            this.f16956m = i;
        }

        @Override // com.github.ybq.android.spinkit.p186b.C5861c, com.github.ybq.android.spinkit.p186b.AbstractC5864f
        /* renamed from: a */
        public ValueAnimator mo51311a() {
            float[] fArr = {0.0f, 0.25f, 0.5f, 0.51f, 0.75f, 1.0f};
            C5853d f = new C5853d(this).m51381f(fArr, 0, -90, -179, -180, -270, -360);
            Float valueOf = Float.valueOf(0.0f);
            Float valueOf2 = Float.valueOf(0.75f);
            C5853d e = f.m51385d(fArr, valueOf, valueOf2, valueOf2, valueOf2, valueOf, valueOf).m51383e(fArr, valueOf, valueOf, valueOf2, valueOf2, valueOf2, valueOf);
            Float valueOf3 = Float.valueOf(1.0f);
            Float valueOf4 = Float.valueOf(0.5f);
            C5853d a = e.m51392a(fArr, valueOf3, valueOf4, valueOf3, valueOf3, valueOf4, valueOf3).m51397a(1800L).m51395a(fArr);
            if (Build.VERSION.SDK_INT >= 24) {
                a.m51390b(this.f16956m);
            }
            return a.m51400a();
        }
    }
}
