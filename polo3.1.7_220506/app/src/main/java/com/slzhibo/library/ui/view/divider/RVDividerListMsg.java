package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerListMsg */
/* loaded from: classes2.dex */
public class RVDividerListMsg extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7704a;

    /* renamed from: b */
    public int f7705b;

    public RVDividerListMsg(Context context, @ColorRes int i) {
        super(context);
        this.f7704a = context;
        this.f7705b = i;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        Y_DividerBuilder cVar = new Y_DividerBuilder();
        cVar.m3323a(true, ContextCompat.getColor(this.f7704a, this.f7705b), 6.0f, 0.0f, 0.0f);
        return cVar.m3324a();
    }
}
