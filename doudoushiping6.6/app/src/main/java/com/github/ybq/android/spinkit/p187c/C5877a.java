package com.github.ybq.android.spinkit.p187c;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.animation.LinearInterpolator;
import com.github.ybq.android.spinkit.p184a.C5853d;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.github.ybq.android.spinkit.p186b.AbstractC5876g;
import com.github.ybq.android.spinkit.p186b.C5860b;
import com.google.android.exoplayer2.trackselection.C6676a;

/* renamed from: com.github.ybq.android.spinkit.c.a */
/* loaded from: classes4.dex */
public class C5877a extends AbstractC5876g {
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: t */
    public AbstractC5864f[] mo51312t() {
        return new AbstractC5864f[]{new C5878a(), new C5878a()};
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

    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g, com.github.ybq.android.spinkit.p186b.AbstractC5864f
    /* renamed from: a */
    public ValueAnimator mo51311a() {
        return new C5853d(this).m51381f(new float[]{0.0f, 1.0f}, 0, 360).m51397a(C6676a.f21793f).m51396a(new LinearInterpolator()).m51400a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g, com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect b = m51371b(rect);
        int width = (int) (b.width() * 0.6f);
        m51316h(0).m51375a(b.right - width, b.top, b.right, b.top + width);
        m51316h(1).m51375a(b.right - width, b.bottom - width, b.right, b.bottom);
    }

    /* renamed from: com.github.ybq.android.spinkit.c.a$a */
    /* loaded from: classes4.dex */
    private class C5878a extends C5860b {
        C5878a() {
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
