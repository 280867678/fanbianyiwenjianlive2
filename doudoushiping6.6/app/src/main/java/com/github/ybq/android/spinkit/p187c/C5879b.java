package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import android.os.Build;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.AbstractC5859a;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.github.ybq.android.spinkit.p186b.C5860b;

/* renamed from: com.github.ybq.android.spinkit.c.b */
/* loaded from: classes4.dex */
public class C5879b extends AbstractC5859a {
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: t */
    public AbstractC5864f[] mo51312t() {
        C5880a[] aVarArr = new C5880a[12];
        for (int i = 0; i < aVarArr.length; i++) {
            aVarArr[i] = new C5880a();
            if (Build.VERSION.SDK_INT >= 24) {
                aVarArr[i].m51357g(i * 100);
            } else {
                aVarArr[i].m51357g((i * 100) - 1200);
            }
        }
        return aVarArr;
    }

    /* renamed from: com.github.ybq.android.spinkit.c.b$a */
    /* loaded from: classes4.dex */
    private class C5880a extends C5860b {
        C5880a() {
            m51370c(0.0f);
        }

        @Override // com.github.ybq.android.spinkit.p186b.C5860b, com.github.ybq.android.spinkit.p186b.AbstractC5864f
        /* renamed from: a */
        public ValueAnimator mo51311a() {
            float[] fArr = {0.0f, 0.5f, 1.0f};
            C5853d dVar = new C5853d(this);
            Float valueOf = Float.valueOf(0.0f);
            return dVar.m51392a(fArr, valueOf, Float.valueOf(1.0f), valueOf).m51397a(1200L).m51395a(fArr).m51400a();
        }
    }
}
