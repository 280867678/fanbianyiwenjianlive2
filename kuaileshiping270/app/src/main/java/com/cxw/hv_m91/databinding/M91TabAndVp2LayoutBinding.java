package com.cxw.hv_m91.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$layout;
import com.google.android.material.tabs.TabLayout;
import com.noober.background.view.BLTextView;

/* loaded from: classes4.dex */
public final class M91TabAndVp2LayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final ImageView OooO0O0;
    @NonNull
    public final BLTextView OooO0OO;
    @NonNull
    public final LinearLayout OooO0Oo;
    @NonNull
    public final ViewPager2 OooO0o;
    @NonNull
    public final TabLayout OooO0o0;

    public M91TabAndVp2LayoutBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull BLTextView bLTextView, @NonNull LinearLayout linearLayout2, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = imageView;
        this.OooO0OO = bLTextView;
        this.OooO0Oo = linearLayout2;
        this.OooO0o0 = tabLayout;
        this.OooO0o = viewPager2;
    }

    @NonNull
    public static M91TabAndVp2LayoutBinding bind(@NonNull View view) {
        int i = R$id.more;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R$id.search;
            BLTextView bLTextView = (BLTextView) view.findViewById(i);
            if (bLTextView != null) {
                i = R$id.tab;
                LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                if (linearLayout != null) {
                    i = R$id.tabLayout;
                    TabLayout tabLayout = (TabLayout) view.findViewById(i);
                    if (tabLayout != null) {
                        i = R$id.vp2;
                        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(i);
                        if (viewPager2 != null) {
                            return new M91TabAndVp2LayoutBinding((LinearLayout) view, imageView, bLTextView, linearLayout, tabLayout, viewPager2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static M91TabAndVp2LayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static M91TabAndVp2LayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.m91_tab_and_vp2_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
