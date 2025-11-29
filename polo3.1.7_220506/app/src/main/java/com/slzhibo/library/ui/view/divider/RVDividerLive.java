package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerLive */
/* loaded from: classes2.dex */
public class RVDividerLive extends Y_DividerItemDecoration {
    public int colorRes;
    public Context context;
    public boolean isHeadView;
    public boolean isHeadViewWidth;
    public final float widthDp;

    public RVDividerLive(Context context, @ColorRes int i) {
        super(context);
        this.isHeadView = false;
        this.isHeadViewWidth = true;
        this.widthDp = 10.0f;
        this.context = context;
        this.colorRes = i;
    }

    private float getHeadViewWidthDp() {
        return this.isHeadViewWidth ? 10.0f : 0.0f;
    }

    private float getTopDp(int i) {
        return this.isHeadView ? (i == 1 || i == 2) ? 10.0f : 0.0f : (i == 0 || i == 1) ? 10.0f : 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (!this.isHeadView) {
            int i2 = i % 2;
            if (i2 == 0) {
                Y_DividerBuilder cVar = new Y_DividerBuilder();
                cVar.m3321c(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                cVar.m3322b(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar.m3323a(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar.m3320d(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f);
                return cVar.m3324a();
            } else if (i2 == 1) {
                Y_DividerBuilder cVar2 = new Y_DividerBuilder();
                cVar2.m3322b(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                cVar2.m3321c(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar2.m3323a(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar2.m3320d(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f);
                return cVar2.m3324a();
            }
        } else if (i == 0) {
            Y_DividerBuilder cVar3 = new Y_DividerBuilder();
            cVar3.m3321c(true, ContextCompat.getColor(this.context, this.colorRes), getHeadViewWidthDp(), 0.0f, 0.0f);
            cVar3.m3322b(true, ContextCompat.getColor(this.context, this.colorRes), getHeadViewWidthDp(), 0.0f, 0.0f);
            cVar3.m3320d(true, ContextCompat.getColor(this.context, this.colorRes), getHeadViewWidthDp(), 0.0f, 0.0f);
            cVar3.m3323a(false, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f);
            return cVar3.m3324a();
        } else {
            int i3 = i % 2;
            if (i3 == 0) {
                Y_DividerBuilder cVar4 = new Y_DividerBuilder();
                cVar4.m3322b(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                cVar4.m3321c(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar4.m3323a(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar4.m3320d(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f);
                return cVar4.m3324a();
            } else if (i3 == 1) {
                Y_DividerBuilder cVar5 = new Y_DividerBuilder();
                cVar5.m3321c(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                cVar5.m3322b(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar5.m3323a(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar5.m3320d(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f);
                return cVar5.m3324a();
            }
        }
        return null;
    }

    public RVDividerLive(Context context, @ColorRes int i, boolean z, boolean z2) {
        super(context);
        this.isHeadView = false;
        this.isHeadViewWidth = true;
        this.widthDp = 10.0f;
        this.context = context;
        this.colorRes = i;
        this.isHeadView = z;
        this.isHeadViewWidth = z2;
    }
}
