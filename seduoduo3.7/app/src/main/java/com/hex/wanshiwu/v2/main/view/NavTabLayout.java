package com.hex.wanshiwu.v2.main.view;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.main.NavTab;
import com.hex.wanshiwu.v2.repository.SPRepo;

/* renamed from: com.hex.wanshiwu.v2.main.view.NavTabLayout */
/* loaded from: classes2.dex */
public class NavTabLayout extends BottomNavigationView {

    /* renamed from: h */
    public SPRepo f29267h;

    public NavTabLayout(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public final void m14381c() {
        setItemIconTintList(null);
        boolean W = this.f29267h.m9030W();
        int f = W ? NavTab.m14479f() : NavTab.m14479f() - 1;
        for (int i = 0; i < f; i++) {
            NavTab a = NavTab.m14481a(i);
            if (!W && i == 2) {
                a = NavTab.m14481a(3);
            }
            getMenu().add(0, a.m14480d(), i, a.m14478g()).setIcon(a.m14480d());
        }
    }

    public NavTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29267h = SPRepo.m9034S();
        m14381c();
    }
}
