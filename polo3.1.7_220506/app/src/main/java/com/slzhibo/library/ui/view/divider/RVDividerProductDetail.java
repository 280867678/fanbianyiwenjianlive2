package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.R$color;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerProductDetail */
/* loaded from: classes2.dex */
public class RVDividerProductDetail extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7727a;

    /* renamed from: b */
    public int f7728b;

    /* renamed from: c */
    public boolean f7729c = true;

    public RVDividerProductDetail(Context context, @ColorRes int i) {
        super(context);
        this.f7727a = context;
        this.f7728b = i;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (i == 0) {
            Y_DividerBuilder cVar = new Y_DividerBuilder();
            cVar.m3321c(true, ContextCompat.getColor(this.f7727a, R$color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            cVar.m3322b(true, ContextCompat.getColor(this.f7727a, R$color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            cVar.m3320d(true, ContextCompat.getColor(this.f7727a, R$color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            cVar.m3323a(false, ContextCompat.getColor(this.f7727a, R$color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            return cVar.m3324a();
        }
        int i2 = i % 2;
        if (i2 == 0) {
            Y_DividerBuilder cVar2 = new Y_DividerBuilder();
            cVar2.m3322b(true, ContextCompat.getColor(this.f7727a, this.f7728b), 5.0f, 0.0f, 0.0f);
            cVar2.m3321c(true, ContextCompat.getColor(this.f7727a, this.f7728b), 10.0f, 0.0f, 0.0f);
            cVar2.m3323a(true, ContextCompat.getColor(this.f7727a, this.f7728b), 10.0f, 0.0f, 0.0f);
            cVar2.m3320d(true, ContextCompat.getColor(this.f7727a, this.f7728b), getTopDp(i), 0.0f, 0.0f);
            return cVar2.m3324a();
        } else if (i2 != 1) {
            return null;
        } else {
            Y_DividerBuilder cVar3 = new Y_DividerBuilder();
            cVar3.m3321c(true, ContextCompat.getColor(this.f7727a, this.f7728b), 5.0f, 0.0f, 0.0f);
            cVar3.m3322b(true, ContextCompat.getColor(this.f7727a, this.f7728b), 10.0f, 0.0f, 0.0f);
            cVar3.m3323a(true, ContextCompat.getColor(this.f7727a, this.f7728b), 10.0f, 0.0f, 0.0f);
            cVar3.m3320d(true, ContextCompat.getColor(this.f7727a, this.f7728b), getTopDp(i), 0.0f, 0.0f);
            return cVar3.m3324a();
        }
    }

    public final float getTopDp(int i) {
        return this.f7729c ? (i == 1 || i == 2) ? 10.0f : 0.0f : (i == 0 || i == 1) ? 10.0f : 0.0f;
    }
}
