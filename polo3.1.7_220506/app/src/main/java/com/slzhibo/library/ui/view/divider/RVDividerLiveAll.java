package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerLiveAll */
/* loaded from: classes2.dex */
public class RVDividerLiveAll extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7709a;

    /* renamed from: b */
    public int f7710b;

    /* renamed from: e */
    public int f7713e;

    /* renamed from: c */
    public boolean f7711c = false;

    /* renamed from: d */
    public boolean f7712d = true;

    /* renamed from: f */
    public boolean f7714f = false;

    public RVDividerLiveAll(Context context, @ColorRes int i) {
        super(context);
        this.f7709a = context;
        this.f7710b = i;
    }

    /* renamed from: a */
    public void m14639a(int i) {
        this.f7713e = i;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (this.f7711c) {
            if (i == 0) {
                Y_DividerBuilder cVar = new Y_DividerBuilder();
                cVar.m3321c(true, ContextCompat.getColor(this.f7709a, this.f7710b), getHeadViewWidthDp(), 0.0f, 0.0f);
                cVar.m3322b(true, ContextCompat.getColor(this.f7709a, this.f7710b), getHeadViewWidthDp(), 0.0f, 0.0f);
                cVar.m3320d(true, ContextCompat.getColor(this.f7709a, this.f7710b), getHeadViewWidthDp(), 0.0f, 0.0f);
                cVar.m3323a(false, ContextCompat.getColor(this.f7709a, this.f7710b), 0.0f, 0.0f, 0.0f);
                return cVar.m3324a();
            }
            int i2 = i % 2;
            if (i2 == 0) {
                Y_DividerBuilder cVar2 = new Y_DividerBuilder();
                cVar2.m3322b(true, ContextCompat.getColor(this.f7709a, this.f7710b), 5.0f, 0.0f, 0.0f);
                cVar2.m3321c(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                cVar2.m3323a(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                cVar2.m3320d(true, ContextCompat.getColor(this.f7709a, this.f7710b), getTopDp(i), 0.0f, 0.0f);
                return cVar2.m3324a();
            } else if (i2 == 1) {
                Y_DividerBuilder cVar3 = new Y_DividerBuilder();
                cVar3.m3321c(true, ContextCompat.getColor(this.f7709a, this.f7710b), 5.0f, 0.0f, 0.0f);
                cVar3.m3322b(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                cVar3.m3323a(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                cVar3.m3320d(true, ContextCompat.getColor(this.f7709a, this.f7710b), getTopDp(i), 0.0f, 0.0f);
                return cVar3.m3324a();
            }
        } else if (!this.f7714f) {
            int i3 = i % 2;
            if (i3 == 0) {
                Y_DividerBuilder cVar4 = new Y_DividerBuilder();
                cVar4.m3321c(true, ContextCompat.getColor(this.f7709a, this.f7710b), 5.0f, 0.0f, 0.0f);
                cVar4.m3322b(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                cVar4.m3323a(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                cVar4.m3320d(true, ContextCompat.getColor(this.f7709a, this.f7710b), getTopDp(i), 0.0f, 0.0f);
                return cVar4.m3324a();
            } else if (i3 == 1) {
                Y_DividerBuilder cVar5 = new Y_DividerBuilder();
                cVar5.m3322b(true, ContextCompat.getColor(this.f7709a, this.f7710b), 5.0f, 0.0f, 0.0f);
                cVar5.m3321c(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                cVar5.m3323a(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                cVar5.m3320d(true, ContextCompat.getColor(this.f7709a, this.f7710b), getTopDp(i), 0.0f, 0.0f);
                return cVar5.m3324a();
            }
        } else {
            int i4 = this.f7713e;
            if (i < i4) {
                int i5 = i % 2;
                if (i5 == 0) {
                    Y_DividerBuilder cVar6 = new Y_DividerBuilder();
                    cVar6.m3321c(true, ContextCompat.getColor(this.f7709a, this.f7710b), 5.0f, 0.0f, 0.0f);
                    cVar6.m3322b(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                    cVar6.m3323a(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                    cVar6.m3320d(true, ContextCompat.getColor(this.f7709a, this.f7710b), getTopDp(i), 0.0f, 0.0f);
                    return cVar6.m3324a();
                } else if (i5 == 1) {
                    Y_DividerBuilder cVar7 = new Y_DividerBuilder();
                    cVar7.m3322b(true, ContextCompat.getColor(this.f7709a, this.f7710b), 5.0f, 0.0f, 0.0f);
                    cVar7.m3321c(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                    cVar7.m3323a(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                    cVar7.m3320d(true, ContextCompat.getColor(this.f7709a, this.f7710b), getTopDp(i), 0.0f, 0.0f);
                    return cVar7.m3324a();
                }
            } else if (i > i4) {
                int i6 = i % 2;
                if (i6 == 0) {
                    Y_DividerBuilder cVar8 = new Y_DividerBuilder();
                    cVar8.m3322b(true, ContextCompat.getColor(this.f7709a, this.f7710b), 5.0f, 0.0f, 0.0f);
                    cVar8.m3321c(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                    cVar8.m3323a(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                    cVar8.m3320d(true, ContextCompat.getColor(this.f7709a, this.f7710b), getTopDp(i), 0.0f, 0.0f);
                    return cVar8.m3324a();
                } else if (i6 == 1) {
                    Y_DividerBuilder cVar9 = new Y_DividerBuilder();
                    cVar9.m3321c(true, ContextCompat.getColor(this.f7709a, this.f7710b), 5.0f, 0.0f, 0.0f);
                    cVar9.m3322b(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                    cVar9.m3323a(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                    cVar9.m3320d(true, ContextCompat.getColor(this.f7709a, this.f7710b), getTopDp(i), 0.0f, 0.0f);
                    return cVar9.m3324a();
                }
            } else {
                Y_DividerBuilder cVar10 = new Y_DividerBuilder();
                cVar10.m3321c(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                cVar10.m3322b(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                cVar10.m3323a(true, ContextCompat.getColor(this.f7709a, this.f7710b), 10.0f, 0.0f, 0.0f);
                cVar10.m3320d(true, ContextCompat.getColor(this.f7709a, this.f7710b), getTopDp(i), 0.0f, 0.0f);
                return cVar10.m3324a();
            }
        }
        return null;
    }

    public final float getHeadViewWidthDp() {
        return this.f7712d ? 10.0f : 0.0f;
    }

    public final float getTopDp(int i) {
        return this.f7711c ? (i == 1 || i == 2) ? 10.0f : 0.0f : (i == 0 || i == 1) ? 10.0f : 0.0f;
    }

    /* renamed from: a */
    public void m14638a(boolean z) {
        this.f7714f = z;
    }
}
