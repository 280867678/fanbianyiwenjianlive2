package com.cxw.hv_mmmh.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;
import com.google.android.gms.ads.AdView;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes5.dex */
public final class MmmhActivitySearchBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final AdView OooO0O0;
    @NonNull
    public final ImageView OooO0OO;
    @NonNull
    public final FrameLayout OooO0Oo;
    @NonNull
    public final TextView OooO0o;
    @NonNull
    public final EditText OooO0o0;
    @NonNull
    public final TabLayout OooO0oO;
    @NonNull
    public final ViewPager2 OooO0oo;

    public MmmhActivitySearchBinding(@NonNull LinearLayout linearLayout, @NonNull AdView adView, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout, @NonNull EditText editText, @NonNull TextView textView, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = adView;
        this.OooO0OO = imageView;
        this.OooO0Oo = frameLayout;
        this.OooO0o0 = editText;
        this.OooO0o = textView;
        this.OooO0oO = tabLayout;
        this.OooO0oo = viewPager2;
    }

    @NonNull
    public static MmmhActivitySearchBinding bind(@NonNull View view) {
        int i = R$id.ad_view;
        AdView adView = (AdView) view.findViewById(i);
        if (adView != null) {
            i = R$id.back;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = R$id.bar;
                FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                if (frameLayout != null) {
                    i = R$id.key_word;
                    EditText editText = (EditText) view.findViewById(i);
                    if (editText != null) {
                        i = R$id.search;
                        TextView textView = (TextView) view.findViewById(i);
                        if (textView != null) {
                            i = R$id.tabLayout;
                            TabLayout tabLayout = (TabLayout) view.findViewById(i);
                            if (tabLayout != null) {
                                i = R$id.vp2;
                                ViewPager2 viewPager2 = (ViewPager2) view.findViewById(i);
                                if (viewPager2 != null) {
                                    return new MmmhActivitySearchBinding((LinearLayout) view, adView, imageView, frameLayout, editText, textView, tabLayout, viewPager2);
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
    public static MmmhActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmmhActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmmh_activity_search, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
