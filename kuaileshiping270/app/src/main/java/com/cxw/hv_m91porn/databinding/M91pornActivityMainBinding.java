package com.cxw.hv_m91porn.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.hv_m91porn.R$id;
import com.cxw.hv_m91porn.R$layout;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes7.dex */
public final class M91pornActivityMainBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final View OooO0O0;
    @NonNull
    public final TabLayout OooO0OO;
    @NonNull
    public final ViewPager2 OooO0Oo;

    public M91pornActivityMainBinding(@NonNull LinearLayout linearLayout, @NonNull View view, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = view;
        this.OooO0OO = tabLayout;
        this.OooO0Oo = viewPager2;
    }

    @NonNull
    public static M91pornActivityMainBinding bind(@NonNull View view) {
        int i = R$id.line;
        View findViewById = view.findViewById(i);
        if (findViewById != null) {
            i = R$id.tabLayout;
            TabLayout tabLayout = (TabLayout) view.findViewById(i);
            if (tabLayout != null) {
                i = R$id.vp2;
                ViewPager2 viewPager2 = (ViewPager2) view.findViewById(i);
                if (viewPager2 != null) {
                    return new M91pornActivityMainBinding((LinearLayout) view, findViewById, tabLayout, viewPager2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static M91pornActivityMainBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static M91pornActivityMainBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.m91porn_activity_main, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
