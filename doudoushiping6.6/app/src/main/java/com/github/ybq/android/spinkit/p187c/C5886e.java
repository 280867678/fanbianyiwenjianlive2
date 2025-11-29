package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import android.os.Build;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.AbstractC5859a;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.github.ybq.android.spinkit.p186b.C5860b;

/* renamed from: com.github.ybq.android.spinkit.c.e */
/* loaded from: classes4.dex */
public class C5886e extends AbstractC5859a {
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: t */
    public AbstractC5864f[] mo51312t() {
        C5887a[] aVarArr = new C5887a[12];
        for (int i = 0; i < aVarArr.length; i++) {
            aVarArr[i] = new C5887a();
            if (Build.VERSION.SDK_INT >= 24) {
                aVarArr[i].m51357g(i * 100);
            } else {
                aVarArr[i].m51357g((i * 100) - 1200);
            }
        }
        return aVarArr;
    }

    /* renamed from: com.github.ybq.android.spinkit.c.e$a */
    /* loaded from: classes4.dex */
    private class C5887a extends C5860b {
        C5887a() {
            setAlpha(0);
        }

        @Override // com.github.ybq.android.spinkit.p186b.C5860b, com.github.ybq.android.spinkit.p186b.AbstractC5864f
        /* renamed from: a */
        public ValueAnimator mo51311a() {
            float[] fArr = {0.0f, 0.39f, 0.4f, 1.0f};
            return new C5853d(this).m51391a(fArr, 0, 0, 255, 0).m51397a(1200L).m51395a(fArr).m51400a();
        }
    }
}
