package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerLotteryResultGrid */
/* loaded from: classes2.dex */
public class RVDividerLotteryResultGrid extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7718a;

    /* renamed from: b */
    public int f7719b;

    public RVDividerLotteryResultGrid(Context context, @ColorRes int i) {
        super(context);
        this.f7718a = context;
        this.f7719b = i;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        int i2 = i % 3;
        if (i2 == 0) {
            Y_DividerBuilder cVar = new Y_DividerBuilder();
            cVar.m3321c(true, ContextCompat.getColor(this.f7718a, this.f7719b), 10.0f, 0.0f, 0.0f);
            cVar.m3322b(true, ContextCompat.getColor(this.f7718a, this.f7719b), 10.0f, 0.0f, 0.0f);
            cVar.m3320d(true, ContextCompat.getColor(this.f7718a, this.f7719b), 2.0f, 0.0f, 0.0f);
            return cVar.m3324a();
        } else if (i2 == 1) {
            Y_DividerBuilder cVar2 = new Y_DividerBuilder();
            cVar2.m3322b(true, ContextCompat.getColor(this.f7718a, this.f7719b), 10.0f, 0.0f, 0.0f);
            cVar2.m3321c(true, ContextCompat.getColor(this.f7718a, this.f7719b), 10.0f, 0.0f, 0.0f);
            cVar2.m3320d(true, ContextCompat.getColor(this.f7718a, this.f7719b), 2.0f, 0.0f, 0.0f);
            return cVar2.m3324a();
        } else if (i2 != 2) {
            return null;
        } else {
            Y_DividerBuilder cVar3 = new Y_DividerBuilder();
            cVar3.m3322b(true, ContextCompat.getColor(this.f7718a, this.f7719b), 10.0f, 0.0f, 0.0f);
            cVar3.m3321c(true, ContextCompat.getColor(this.f7718a, this.f7719b), 10.0f, 0.0f, 0.0f);
            cVar3.m3320d(true, ContextCompat.getColor(this.f7718a, this.f7719b), 2.0f, 0.0f, 0.0f);
            return cVar3.m3324a();
        }
    }
}
