package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerListShortcutMsg */
/* loaded from: classes2.dex */
public class RVDividerListShortcutMsg extends Y_DividerItemDecoration {

    /* renamed from: a */
    public Context f7706a;

    /* renamed from: b */
    public int f7707b;

    /* renamed from: c */
    public float f7708c = 1.0f;

    public RVDividerListShortcutMsg(Context context, @ColorRes int i) {
        super(context);
        this.f7706a = context;
        this.f7707b = i;
    }

    @Override // com.slzhibo.library.p018ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (i == 0) {
            Y_DividerBuilder cVar = new Y_DividerBuilder();
            cVar.m3323a(false, ContextCompat.getColor(this.f7706a, this.f7707b), 0.0f, 0.0f, 0.0f);
            return cVar.m3324a();
        }
        Y_DividerBuilder cVar2 = new Y_DividerBuilder();
        cVar2.m3320d(true, ContextCompat.getColor(this.f7706a, this.f7707b), this.f7708c, 0.0f, 0.0f);
        return cVar2.m3324a();
    }
}
