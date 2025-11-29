package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import android.os.Build;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.github.ybq.android.spinkit.p186b.AbstractC5876g;
import com.github.ybq.android.spinkit.p186b.C5860b;
import com.google.android.exoplayer2.trackselection.C6676a;

/* renamed from: com.github.ybq.android.spinkit.c.d */
/* loaded from: classes4.dex */
public class C5884d extends AbstractC5876g {
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: t */
    public AbstractC5864f[] mo51312t() {
        return new AbstractC5864f[]{new C5885a(), new C5885a()};
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: a */
    public void mo51313a(AbstractC5864f... fVarArr) {
        super.mo51313a(fVarArr);
        if (Build.VERSION.SDK_INT >= 24) {
            fVarArr[1].m51357g(1000);
        } else {
            fVarArr[1].m51357g(-1000);
        }
    }

    /* renamed from: com.github.ybq.android.spinkit.c.d$a */
    /* loaded from: classes4.dex */
    private class C5885a extends C5860b {
        C5885a() {
            setAlpha(153);
            m51370c(0.0f);
        }

        @Override // com.github.ybq.android.spinkit.p186b.C5860b, com.github.ybq.android.spinkit.p186b.AbstractC5864f
        /* renamed from: a */
        public ValueAnimator mo51311a() {
            float[] fArr = {0.0f, 0.5f, 1.0f};
            C5853d dVar = new C5853d(this);
            Float valueOf = Float.valueOf(0.0f);
            return dVar.m51392a(fArr, valueOf, Float.valueOf(1.0f), valueOf).m51397a(C6676a.f21793f).m51395a(fArr).m51400a();
        }
    }
}
