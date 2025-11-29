package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerNobilityOpenRecord */
/* loaded from: classes2.dex */
public class RVDividerNobilityOpenRecord extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7724a;

    /* renamed from: b */
    public int f7725b;

    /* renamed from: c */
    public float f7726c = 15.0f;

    public RVDividerNobilityOpenRecord(Context context, @ColorRes int i) {
        super(context);
        this.f7724a = context;
        this.f7725b = i;
    }

    /* renamed from: a */
    public final float m14634a() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        Y_DividerBuilder cVar = new Y_DividerBuilder();
        cVar.m3320d(true, ContextCompat.getColor(this.f7724a, this.f7725b), this.f7726c, m14634a(), m14634a());
        return cVar.m3324a();
    }
}
