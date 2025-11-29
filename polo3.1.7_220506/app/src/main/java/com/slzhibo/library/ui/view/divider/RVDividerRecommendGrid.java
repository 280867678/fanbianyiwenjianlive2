package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerRecommendGrid */
/* loaded from: classes2.dex */
public class RVDividerRecommendGrid extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7730a;

    /* renamed from: b */
    public int f7731b;

    public RVDividerRecommendGrid(Context context, @ColorRes int i) {
        super(context);
        this.f7730a = context;
        this.f7731b = i;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (i == 0) {
            Y_DividerBuilder cVar = new Y_DividerBuilder();
            cVar.m3321c(false, ContextCompat.getColor(this.f7730a, this.f7731b), 0.0f, 0.0f, 0.0f);
            cVar.m3322b(false, ContextCompat.getColor(this.f7730a, this.f7731b), 0.0f, 0.0f, 0.0f);
            cVar.m3320d(false, ContextCompat.getColor(this.f7730a, this.f7731b), 0.0f, 0.0f, 0.0f);
            cVar.m3323a(false, ContextCompat.getColor(this.f7730a, this.f7731b), 0.0f, 0.0f, 0.0f);
            return cVar.m3324a();
        }
        int i2 = i % 3;
        if (i2 == 0) {
            Y_DividerBuilder cVar2 = new Y_DividerBuilder();
            cVar2.m3321c(true, ContextCompat.getColor(this.f7730a, this.f7731b), 16.0f, 0.0f, 0.0f);
            return cVar2.m3324a();
        } else if (i2 == 1) {
            Y_DividerBuilder cVar3 = new Y_DividerBuilder();
            cVar3.m3322b(true, ContextCompat.getColor(this.f7730a, this.f7731b), 16.0f, 0.0f, 0.0f);
            return cVar3.m3324a();
        } else if (i2 != 2) {
            Y_DividerBuilder cVar4 = new Y_DividerBuilder();
            cVar4.m3321c(false, ContextCompat.getColor(this.f7730a, this.f7731b), 0.0f, 0.0f, 0.0f);
            cVar4.m3322b(false, ContextCompat.getColor(this.f7730a, this.f7731b), 0.0f, 0.0f, 0.0f);
            cVar4.m3320d(false, ContextCompat.getColor(this.f7730a, this.f7731b), 0.0f, 0.0f, 0.0f);
            cVar4.m3323a(false, ContextCompat.getColor(this.f7730a, this.f7731b), 0.0f, 0.0f, 0.0f);
            return cVar4.m3324a();
        } else {
            Y_DividerBuilder cVar5 = new Y_DividerBuilder();
            cVar5.m3322b(true, ContextCompat.getColor(this.f7730a, this.f7731b), 8.0f, 0.0f, 0.0f);
            cVar5.m3321c(true, ContextCompat.getColor(this.f7730a, this.f7731b), 8.0f, 0.0f, 0.0f);
            return cVar5.m3324a();
        }
    }
}
