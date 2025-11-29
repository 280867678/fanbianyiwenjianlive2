package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerHorizontalLinear */
/* loaded from: classes2.dex */
public class RVDividerHorizontalLinear extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7697a;

    /* renamed from: b */
    public int f7698b;

    /* renamed from: c */
    public float f7699c;

    /* renamed from: d */
    public boolean f7700d;

    public RVDividerHorizontalLinear(Context context, @ColorRes int i, float f) {
        super(context);
        this.f7699c = 0.8f;
        this.f7700d = true;
        this.f7697a = context;
        this.f7698b = i;
        this.f7699c = f;
    }

    /* renamed from: a */
    public final float m14641a() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (i == 0 && this.f7700d) {
            Y_DividerBuilder cVar = new Y_DividerBuilder();
            cVar.m3322b(true, ContextCompat.getColor(this.f7697a, this.f7698b), this.f7699c, m14641a(), m14641a());
            return cVar.m3324a();
        } else if (i == 1) {
            Y_DividerBuilder cVar2 = new Y_DividerBuilder();
            cVar2.m3322b(true, ContextCompat.getColor(this.f7697a, this.f7698b), this.f7699c, m14641a(), m14641a());
            cVar2.m3321c(true, ContextCompat.getColor(this.f7697a, this.f7698b), this.f7699c, m14641a(), m14641a());
            return cVar2.m3324a();
        } else {
            Y_DividerBuilder cVar3 = new Y_DividerBuilder();
            cVar3.m3321c(true, ContextCompat.getColor(this.f7697a, this.f7698b), this.f7699c, m14641a(), m14641a());
            return cVar3.m3324a();
        }
    }

    public RVDividerHorizontalLinear(Context context, @ColorRes int i, float f, boolean z) {
        super(context);
        this.f7699c = 0.8f;
        this.f7700d = true;
        this.f7697a = context;
        this.f7698b = i;
        this.f7699c = f;
        this.f7700d = z;
    }
}
