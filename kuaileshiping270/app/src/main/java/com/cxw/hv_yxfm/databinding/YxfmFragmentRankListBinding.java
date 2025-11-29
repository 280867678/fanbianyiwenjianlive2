package com.cxw.hv_yxfm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.hv_yxfm.R$id;
import com.cxw.hv_yxfm.R$layout;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes7.dex */
public final class YxfmFragmentRankListBinding implements ViewBinding {
    @NonNull
    public final ConstraintLayout OooO00o;
    @NonNull
    public final TabLayout OooO0O0;
    @NonNull
    public final ViewPager2 OooO0OO;

    public YxfmFragmentRankListBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2) {
        this.OooO00o = constraintLayout;
        this.OooO0O0 = tabLayout;
        this.OooO0OO = viewPager2;
    }

    @NonNull
    public static YxfmFragmentRankListBinding bind(@NonNull View view) {
        int i = R$id.tabLayout;
        TabLayout tabLayout = (TabLayout) view.findViewById(i);
        if (tabLayout != null) {
            i = R$id.vp2;
            ViewPager2 viewPager2 = (ViewPager2) view.findViewById(i);
            if (viewPager2 != null) {
                return new YxfmFragmentRankListBinding((ConstraintLayout) view, tabLayout, viewPager2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static YxfmFragmentRankListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ConstraintLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static YxfmFragmentRankListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.yxfm_fragment_rank_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
