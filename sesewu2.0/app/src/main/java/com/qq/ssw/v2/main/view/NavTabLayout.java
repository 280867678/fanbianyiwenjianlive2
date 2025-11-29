package com.qq.ssw.v2.main.view;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import tencent.p285id.NavTab;
import tencent.p762xp.SPRepo;

/* renamed from: com.qq.ssw.v2.main.view.NavTabLayout */
/* loaded from: classes.dex */
public class NavTabLayout extends BottomNavigationView {
    public NavTabLayout(Context context) {
        this(context, null);
    }

    public NavTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        SPRepo.m1193e();
        setItemIconTintList(null);
        int size = NavTab.f10839d.f6799a.size();
        for (int i = 0; i < size; i++) {
            NavTab uVar = (NavTab) NavTab.f10839d.m9377a(i);
            getMenu().add(0, uVar.m8119b(), i, uVar.m8118g()).setIcon(uVar.m8119b());
        }
    }
}
