package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter */
/* loaded from: classes2.dex */
public class RVDividerGiftAdapter extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7689a;

    /* renamed from: b */
    public int f7690b;

    /* renamed from: c */
    public float f7691c;

    /* renamed from: d */
    public boolean f7692d;

    public RVDividerGiftAdapter(Context context, @ColorRes int i) {
        this(context, i, false);
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (this.f7692d) {
            if (i != 0 && i != 1 && i != 2 && i != 3) {
                int i2 = i % 4;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            Y_DividerBuilder cVar = new Y_DividerBuilder();
                            cVar.m3322b(true, ContextCompat.getColor(this.f7689a, this.f7690b), 0.0f, 0.0f, 0.0f);
                            cVar.m3321c(true, ContextCompat.getColor(this.f7689a, this.f7690b), 0.0f, 0.0f, 0.0f);
                            cVar.m3323a(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                            return cVar.m3324a();
                        } else if (i2 != 3) {
                            return null;
                        }
                    }
                    Y_DividerBuilder cVar2 = new Y_DividerBuilder();
                    cVar2.m3322b(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                    cVar2.m3321c(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                    cVar2.m3323a(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                    return cVar2.m3324a();
                }
                Y_DividerBuilder cVar3 = new Y_DividerBuilder();
                cVar3.m3322b(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                cVar3.m3323a(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                return cVar3.m3324a();
            } else if (i == 0) {
                Y_DividerBuilder cVar4 = new Y_DividerBuilder();
                cVar4.m3322b(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                cVar4.m3320d(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                cVar4.m3323a(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                return cVar4.m3324a();
            } else if (i == 3) {
                Y_DividerBuilder cVar5 = new Y_DividerBuilder();
                cVar5.m3320d(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                cVar5.m3322b(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                cVar5.m3323a(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                cVar5.m3321c(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                return cVar5.m3324a();
            } else {
                Y_DividerBuilder cVar6 = new Y_DividerBuilder();
                cVar6.m3320d(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                cVar6.m3322b(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                cVar6.m3323a(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                return cVar6.m3324a();
            }
        } else if (i != 0 && i != 1 && i != 2 && i != 3) {
            int i3 = i % 4;
            if (i3 == 0) {
                Y_DividerBuilder cVar7 = new Y_DividerBuilder();
                cVar7.m3323a(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                return cVar7.m3324a();
            } else if (i3 != 1 && i3 != 2 && i3 != 3) {
                return null;
            } else {
                Y_DividerBuilder cVar8 = new Y_DividerBuilder();
                cVar8.m3322b(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                cVar8.m3323a(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
                return cVar8.m3324a();
            }
        } else if (i == 0) {
            Y_DividerBuilder cVar9 = new Y_DividerBuilder();
            cVar9.m3320d(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
            cVar9.m3323a(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
            return cVar9.m3324a();
        } else {
            Y_DividerBuilder cVar10 = new Y_DividerBuilder();
            cVar10.m3320d(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
            cVar10.m3322b(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
            cVar10.m3323a(true, ContextCompat.getColor(this.f7689a, this.f7690b), this.f7691c, 0.0f, 0.0f);
            return cVar10.m3324a();
        }
    }

    public RVDividerGiftAdapter(Context context, @ColorRes int i, boolean z) {
        super(context);
        this.f7691c = 0.8f;
        this.f7692d = false;
        this.f7689a = context;
        this.f7690b = i;
        this.f7692d = z;
    }
}
