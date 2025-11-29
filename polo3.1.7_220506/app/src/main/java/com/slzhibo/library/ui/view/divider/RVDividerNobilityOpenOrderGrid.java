package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerNobilityOpenOrderGrid */
/* loaded from: classes2.dex */
public class RVDividerNobilityOpenOrderGrid extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7722a;

    /* renamed from: b */
    public int f7723b;

    public RVDividerNobilityOpenOrderGrid(Context context, @ColorRes int i) {
        super(context);
        this.f7722a = context;
        this.f7723b = i;
    }

    /* renamed from: a */
    public final float m14635a() {
        return 7.5f;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (i == 0) {
            Y_DividerBuilder cVar = new Y_DividerBuilder();
            cVar.m3321c(true, ContextCompat.getColor(this.f7722a, this.f7723b), 0.0f, 0.0f, 0.0f);
            cVar.m3322b(true, ContextCompat.getColor(this.f7722a, this.f7723b), 0.0f, 0.0f, 0.0f);
            cVar.m3320d(true, ContextCompat.getColor(this.f7722a, this.f7723b), 0.0f, 0.0f, 0.0f);
            cVar.m3323a(false, ContextCompat.getColor(this.f7722a, this.f7723b), 0.0f, 0.0f, 0.0f);
            return cVar.m3324a();
        }
        int i2 = i % 3;
        if (i2 == 0) {
            Y_DividerBuilder cVar2 = new Y_DividerBuilder();
            cVar2.m3321c(true, ContextCompat.getColor(this.f7722a, this.f7723b), 15.0f, 0.0f, 0.0f);
            cVar2.m3322b(true, ContextCompat.getColor(this.f7722a, this.f7723b), m14635a(), 0.0f, 0.0f);
            cVar2.m3323a(true, ContextCompat.getColor(this.f7722a, this.f7723b), 15.0f, 0.0f, 0.0f);
            return cVar2.m3324a();
        } else if (i2 == 1) {
            Y_DividerBuilder cVar3 = new Y_DividerBuilder();
            cVar3.m3322b(true, ContextCompat.getColor(this.f7722a, this.f7723b), 15.0f, 0.0f, 0.0f);
            cVar3.m3321c(true, ContextCompat.getColor(this.f7722a, this.f7723b), m14635a(), 0.0f, 0.0f);
            cVar3.m3323a(true, ContextCompat.getColor(this.f7722a, this.f7723b), 15.0f, 0.0f, 0.0f);
            return cVar3.m3324a();
        } else if (i2 != 2) {
            return null;
        } else {
            Y_DividerBuilder cVar4 = new Y_DividerBuilder();
            cVar4.m3322b(true, ContextCompat.getColor(this.f7722a, this.f7723b), m14635a(), 0.0f, 0.0f);
            cVar4.m3321c(true, ContextCompat.getColor(this.f7722a, this.f7723b), m14635a(), 0.0f, 0.0f);
            cVar4.m3323a(true, ContextCompat.getColor(this.f7722a, this.f7723b), 15.0f, 0.0f, 0.0f);
            return cVar4.m3324a();
        }
    }
}
