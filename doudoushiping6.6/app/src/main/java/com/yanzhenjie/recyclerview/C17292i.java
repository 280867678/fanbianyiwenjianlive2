package com.yanzhenjie.recyclerview;

import android.view.View;
import android.widget.OverScroller;
import com.yanzhenjie.recyclerview.AbstractC17286d;

/* renamed from: com.yanzhenjie.recyclerview.i */
/* loaded from: classes5.dex */
class C17292i extends AbstractC17286d {
    public C17292i(View view) {
        super(-1, view);
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17286d
    /* renamed from: b */
    public boolean mo18924b(int i) {
        int b = (-m18931c().getWidth()) * m18932b();
        return i >= b && b != 0;
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17286d
    /* renamed from: c */
    public boolean mo18922c(int i) {
        return i > (-m18931c().getWidth()) * m18932b();
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17286d
    /* renamed from: a */
    public void mo18925a(OverScroller overScroller, int i, int i2) {
        overScroller.startScroll(Math.abs(i), 0, m18931c().getWidth() - Math.abs(i), 0, i2);
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17286d
    /* renamed from: b */
    public void mo18923b(OverScroller overScroller, int i, int i2) {
        overScroller.startScroll(-Math.abs(i), 0, Math.abs(i), 0, i2);
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17286d
    /* renamed from: a */
    public AbstractC17286d.C17287a mo18926a(int i, int i2) {
        this.f54952a.f54955a = i;
        this.f54952a.f54956b = i2;
        this.f54952a.f54957c = false;
        if (this.f54952a.f54955a == 0) {
            this.f54952a.f54957c = true;
        }
        if (this.f54952a.f54955a < 0) {
            this.f54952a.f54955a = 0;
        }
        if (this.f54952a.f54955a > m18931c().getWidth()) {
            this.f54952a.f54955a = m18931c().getWidth();
        }
        return this.f54952a;
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17286d
    /* renamed from: a */
    public boolean mo18927a(int i, float f) {
        return f < ((float) (i - m18931c().getWidth()));
    }
}
