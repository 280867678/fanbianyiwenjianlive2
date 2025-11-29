package com.github.ybq.android.spinkit.p187c;

import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.github.ybq.android.spinkit.p186b.AbstractC5876g;

/* renamed from: com.github.ybq.android.spinkit.c.g */
/* loaded from: classes4.dex */
public class C5890g extends AbstractC5876g {
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: t */
    public AbstractC5864f[] mo51312t() {
        return new AbstractC5864f[]{new C5892i(), new C5892i(), new C5892i()};
    }

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: a */
    public void mo51313a(AbstractC5864f... fVarArr) {
        int i = 0;
        while (i < fVarArr.length) {
            AbstractC5864f fVar = fVarArr[i];
            i++;
            fVar.m51357g(i * 200);
        }
    }
}
