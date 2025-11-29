package com.smartcity.commonbase.widget.pagestatus.p330a;

import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* renamed from: com.smartcity.commonbase.widget.pagestatus.a.d */
/* loaded from: classes2.dex */
public class RelativeLayoutViewStatusImp extends ViewGroupViewStatusImp {
    @Override // com.smartcity.commonbase.widget.pagestatus.p330a.ViewGroupViewStatusImp
    /* renamed from: a */
    protected void mo4935a(ViewGroup.LayoutParams layoutParams) {
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        int[] rules = ((RelativeLayout.LayoutParams) this.f34282b.getLayoutParams()).getRules();
        for (int i = 0; i < rules.length; i++) {
            layoutParams2.addRule(i, rules[i]);
        }
    }
}
