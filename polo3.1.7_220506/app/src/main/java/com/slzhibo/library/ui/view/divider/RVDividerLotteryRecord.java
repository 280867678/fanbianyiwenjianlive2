package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.R$color;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerLotteryRecord */
/* loaded from: classes2.dex */
public class RVDividerLotteryRecord extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7715a;

    /* renamed from: c */
    public float f7717c = 15.0f;

    /* renamed from: b */
    public int f7716b = R$color.fq_color_transparent;

    public RVDividerLotteryRecord(Context context) {
        super(context);
        this.f7715a = context;
    }

    /* renamed from: a */
    public final float m14637a() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (i == 0) {
            Y_DividerBuilder cVar = new Y_DividerBuilder();
            cVar.m3320d(true, ContextCompat.getColor(this.f7715a, this.f7716b), 10.0f, m14637a(), m14637a());
            cVar.m3323a(true, ContextCompat.getColor(this.f7715a, this.f7716b), this.f7717c, m14637a(), m14637a());
            return cVar.m3324a();
        }
        Y_DividerBuilder cVar2 = new Y_DividerBuilder();
        cVar2.m3323a(true, ContextCompat.getColor(this.f7715a, this.f7716b), this.f7717c, m14637a(), m14637a());
        return cVar2.m3324a();
    }
}
