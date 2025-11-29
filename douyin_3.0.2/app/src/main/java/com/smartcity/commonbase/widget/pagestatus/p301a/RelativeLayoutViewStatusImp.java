package com.smartcity.commonbase.widget.pagestatus.p301a;

import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* renamed from: com.smartcity.commonbase.widget.pagestatus.a.d */
/* loaded from: classes2.dex */
public class RelativeLayoutViewStatusImp extends ViewGroupViewStatusImp {
    @Override // com.smartcity.commonbase.widget.pagestatus.p301a.ViewGroupViewStatusImp
    /* renamed from: a */
    protected void mo5019a(ViewGroup.LayoutParams layoutParams) {
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        int[] rules = ((RelativeLayout.LayoutParams) this.f30649b.getLayoutParams()).getRules();
        for (int i = 0; i < rules.length; i++) {
            layoutParams2.addRule(i, rules[i]);
        }
    }
}
