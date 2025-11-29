package com.cxw.hv_xj.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_xj.R$id;
import com.cxw.hv_xj.R$layout;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes5.dex */
public final class XjItemClassifyHeaderLayoutBinding implements ViewBinding {
    @NonNull
    public final TabLayout OooO;
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TabLayout OooO0O0;
    @NonNull
    public final TabLayout OooO0OO;
    @NonNull
    public final TabLayout OooO0Oo;
    @NonNull
    public final TabLayout OooO0o;
    @NonNull
    public final TabLayout OooO0o0;
    @NonNull
    public final TabLayout OooO0oO;
    @NonNull
    public final TabLayout OooO0oo;

    public XjItemClassifyHeaderLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull TabLayout tabLayout, @NonNull TabLayout tabLayout2, @NonNull TabLayout tabLayout3, @NonNull TabLayout tabLayout4, @NonNull TabLayout tabLayout5, @NonNull TabLayout tabLayout6, @NonNull TabLayout tabLayout7, @NonNull TabLayout tabLayout8) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = tabLayout;
        this.OooO0OO = tabLayout2;
        this.OooO0Oo = tabLayout3;
        this.OooO0o0 = tabLayout4;
        this.OooO0o = tabLayout5;
        this.OooO0oO = tabLayout6;
        this.OooO0oo = tabLayout7;
        this.OooO = tabLayout8;
    }

    @NonNull
    public static XjItemClassifyHeaderLayoutBinding bind(@NonNull View view) {
        int i = R$id.tl_areas;
        TabLayout tabLayout = (TabLayout) view.findViewById(i);
        if (tabLayout != null) {
            i = R$id.tl_category;
            TabLayout tabLayout2 = (TabLayout) view.findViewById(i);
            if (tabLayout2 != null) {
                i = R$id.tl_definitions;
                TabLayout tabLayout3 = (TabLayout) view.findViewById(i);
                if (tabLayout3 != null) {
                    i = R$id.tl_durations;
                    TabLayout tabLayout4 = (TabLayout) view.findViewById(i);
                    if (tabLayout4 != null) {
                        i = R$id.tl_language;
                        TabLayout tabLayout5 = (TabLayout) view.findViewById(i);
                        if (tabLayout5 != null) {
                            i = R$id.tl_mosaics;
                            TabLayout tabLayout6 = (TabLayout) view.findViewById(i);
                            if (tabLayout6 != null) {
                                i = R$id.tl_orders;
                                TabLayout tabLayout7 = (TabLayout) view.findViewById(i);
                                if (tabLayout7 != null) {
                                    i = R$id.tl_years;
                                    TabLayout tabLayout8 = (TabLayout) view.findViewById(i);
                                    if (tabLayout8 != null) {
                                        return new XjItemClassifyHeaderLayoutBinding((LinearLayout) view, tabLayout, tabLayout2, tabLayout3, tabLayout4, tabLayout5, tabLayout6, tabLayout7, tabLayout8);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static XjItemClassifyHeaderLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static XjItemClassifyHeaderLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.xj_item_classify_header_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
