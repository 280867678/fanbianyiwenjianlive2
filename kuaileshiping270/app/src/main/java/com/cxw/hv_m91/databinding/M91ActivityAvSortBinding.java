package com.cxw.hv_m91.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$layout;
import com.google.android.material.tabs.TabLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes4.dex */
public final class M91ActivityAvSortBinding implements ViewBinding {
    @NonNull
    public final SmartRefreshLayout OooO;
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final ImageView OooO0O0;
    @NonNull
    public final FrameLayout OooO0OO;
    @NonNull
    public final TabLayout OooO0Oo;
    @NonNull
    public final TabLayout OooO0o;
    @NonNull
    public final TabLayout OooO0o0;
    @NonNull
    public final RecyclerView OooO0oO;
    @NonNull
    public final TabLayout OooO0oo;

    public M91ActivityAvSortBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout, @NonNull TabLayout tabLayout, @NonNull TabLayout tabLayout2, @NonNull TabLayout tabLayout3, @NonNull RecyclerView recyclerView, @NonNull TabLayout tabLayout4, @NonNull SmartRefreshLayout smartRefreshLayout) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = imageView;
        this.OooO0OO = frameLayout;
        this.OooO0Oo = tabLayout;
        this.OooO0o0 = tabLayout2;
        this.OooO0o = tabLayout3;
        this.OooO0oO = recyclerView;
        this.OooO0oo = tabLayout4;
        this.OooO = smartRefreshLayout;
    }

    @NonNull
    public static M91ActivityAvSortBinding bind(@NonNull View view) {
        int i = R$id.back;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R$id.bar;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
            if (frameLayout != null) {
                i = R$id.category;
                TabLayout tabLayout = (TabLayout) view.findViewById(i);
                if (tabLayout != null) {
                    i = R$id.chinese;
                    TabLayout tabLayout2 = (TabLayout) view.findViewById(i);
                    if (tabLayout2 != null) {
                        i = R$id.coded;
                        TabLayout tabLayout3 = (TabLayout) view.findViewById(i);
                        if (tabLayout3 != null) {
                            i = R$id.f633rv;
                            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                            if (recyclerView != null) {
                                i = R$id.sort;
                                TabLayout tabLayout4 = (TabLayout) view.findViewById(i);
                                if (tabLayout4 != null) {
                                    i = R$id.srl;
                                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(i);
                                    if (smartRefreshLayout != null) {
                                        return new M91ActivityAvSortBinding((LinearLayout) view, imageView, frameLayout, tabLayout, tabLayout2, tabLayout3, recyclerView, tabLayout4, smartRefreshLayout);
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
    public static M91ActivityAvSortBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static M91ActivityAvSortBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.m91_activity_av_sort, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
