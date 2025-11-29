package com.one.cucumber.utils;

import android.content.Context;
import android.support.p019v4.app.FragmentManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.main.CommonGridRecyclerViewFragment;
import java.util.List;

/* renamed from: com.one.cucumber.utils.l */
/* loaded from: classes4.dex */
public class C10706l {
    /* renamed from: a */
    public static void m36171a(Context context, FragmentManager fragmentManager, LinearLayout linearLayout, int i, int i2, String str, int i3, int i4, List<MovBean> list, boolean z, boolean z2, boolean z3, final CommonGridRecyclerViewFragment.AbstractC9129a aVar) {
        CommonGridRecyclerViewFragment commonGridRecyclerViewFragment;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        frameLayout.setId(i);
        linearLayout.addView(frameLayout);
        if (i4 == 0) {
            commonGridRecyclerViewFragment = CommonGridRecyclerViewFragment.m41158a(i3);
        } else {
            commonGridRecyclerViewFragment = CommonGridRecyclerViewFragment.m41157a(i3, i4);
        }
        if (z) {
            commonGridRecyclerViewFragment.m41156a(i2, str);
        }
        if (z2) {
            commonGridRecyclerViewFragment.m41159a();
        }
        commonGridRecyclerViewFragment.m41151a(z3);
        commonGridRecyclerViewFragment.m41152a(list);
        commonGridRecyclerViewFragment.setClickListener(new CommonGridRecyclerViewFragment.AbstractC9129a() { // from class: com.one.cucumber.utils.l.1
            @Override // com.one.cucumber.main.CommonGridRecyclerViewFragment.AbstractC9129a
            /* renamed from: a */
            public void mo36168a(MovBean movBean) {
                CommonGridRecyclerViewFragment.AbstractC9129a aVar2 = CommonGridRecyclerViewFragment.AbstractC9129a.this;
                if (aVar2 != null) {
                    aVar2.mo36168a(movBean);
                }
            }

            @Override // com.one.cucumber.main.CommonGridRecyclerViewFragment.AbstractC9129a
            /* renamed from: a */
            public void mo36169a() {
                CommonGridRecyclerViewFragment.AbstractC9129a aVar2 = CommonGridRecyclerViewFragment.AbstractC9129a.this;
                if (aVar2 != null) {
                    aVar2.mo36169a();
                }
            }

            @Override // com.one.cucumber.main.CommonGridRecyclerViewFragment.AbstractC9129a
            /* renamed from: b */
            public void mo36167b() {
                CommonGridRecyclerViewFragment.AbstractC9129a aVar2 = CommonGridRecyclerViewFragment.AbstractC9129a.this;
                if (aVar2 != null) {
                    aVar2.mo36167b();
                }
            }
        });
        fragmentManager.beginTransaction().replace(i, commonGridRecyclerViewFragment).commitAllowingStateLoss();
    }

    /* renamed from: a */
    public static void m36170a(Context context, FragmentManager fragmentManager, LinearLayout linearLayout, int i, String str, int i2, int i3, List<MovBean> list, boolean z, boolean z2, boolean z3, CommonGridRecyclerViewFragment.AbstractC9129a aVar) {
        m36171a(context, fragmentManager, linearLayout, i, -1, str, i2, i3, list, z, z2, z3, aVar);
    }
}
