package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.navigation.NavigationBarView;
import com.qq.ssw6.R;
import tencent.p342k8.ThemeEnforcement;
import tencent.p488p.TintTypedArray;
import tencent.p651u7.C5582a;

/* loaded from: classes.dex */
public class BottomNavigationView extends NavigationBarView {

    @Deprecated
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$a */
    /* loaded from: classes.dex */
    public interface AbstractC0357a extends NavigationBarView.AbstractC0407b {
    }

    @Deprecated
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0358b extends NavigationBarView.AbstractC0408c {
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    /* renamed from: a */
    public NavigationBarMenuView mo11737a(Context context) {
        return new BottomNavigationMenuView(context);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 5;
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        BottomNavigationMenuView bottomNavigationMenuView = (BottomNavigationMenuView) getMenuView();
        if (bottomNavigationMenuView.f2041A != z) {
            bottomNavigationMenuView.setItemHorizontalTranslationEnabled(z);
            getPresenter().mo5227f(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(AbstractC0357a aVar) {
        setOnItemReselectedListener(aVar);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(AbstractC0358b bVar) {
        setOnItemSelectedListener(bVar);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomNavigationStyle);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 2131755715);
        TintTypedArray e = ThemeEnforcement.m7400e(getContext(), attributeSet, C5582a.f21244f, i, 2131755715, new int[0]);
        setItemHorizontalTranslationEnabled(e.m5174a(0, true));
        e.f16731b.recycle();
    }
}
