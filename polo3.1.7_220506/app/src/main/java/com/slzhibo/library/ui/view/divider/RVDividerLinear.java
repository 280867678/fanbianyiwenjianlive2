package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerLinear */
/* loaded from: classes2.dex */
public class RVDividerLinear extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7701a;

    /* renamed from: b */
    public int f7702b;

    /* renamed from: c */
    public float f7703c;

    public RVDividerLinear(Context context, @ColorRes int i) {
        super(context);
        this.f7703c = 0.8f;
        this.f7701a = context;
        this.f7702b = i;
    }

    /* renamed from: a */
    public final float m14640a() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (i == 0) {
            return new Y_DividerBuilder().m3324a();
        }
        if (i == 1) {
            Y_DividerBuilder cVar = new Y_DividerBuilder();
            cVar.m3320d(true, ContextCompat.getColor(this.f7701a, this.f7702b), this.f7703c, m14640a(), m14640a());
            cVar.m3323a(true, ContextCompat.getColor(this.f7701a, this.f7702b), this.f7703c, m14640a(), m14640a());
            return cVar.m3324a();
        }
        Y_DividerBuilder cVar2 = new Y_DividerBuilder();
        cVar2.m3323a(true, ContextCompat.getColor(this.f7701a, this.f7702b), this.f7703c, m14640a(), m14640a());
        return cVar2.m3324a();
    }

    public RVDividerLinear(Context context, @ColorRes int i, float f) {
        super(context);
        this.f7703c = 0.8f;
        this.f7701a = context;
        this.f7702b = i;
        this.f7703c = f;
    }
}
