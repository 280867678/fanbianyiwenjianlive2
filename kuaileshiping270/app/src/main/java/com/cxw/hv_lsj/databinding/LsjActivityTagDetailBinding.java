package com.cxw.hv_lsj.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.R$layout;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes4.dex */
public final class LsjActivityTagDetailBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final ImageView OooO0O0;
    @NonNull
    public final FrameLayout OooO0OO;
    @NonNull
    public final TabLayout OooO0Oo;
    @NonNull
    public final ViewPager2 OooO0o;
    @NonNull
    public final TextView OooO0o0;

    public LsjActivityTagDetailBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout, @NonNull TabLayout tabLayout, @NonNull TextView textView, @NonNull ViewPager2 viewPager2) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = imageView;
        this.OooO0OO = frameLayout;
        this.OooO0Oo = tabLayout;
        this.OooO0o0 = textView;
        this.OooO0o = viewPager2;
    }

    @NonNull
    public static LsjActivityTagDetailBinding bind(@NonNull View view) {
        int i = R$id.back;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R$id.bar;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
            if (frameLayout != null) {
                i = R$id.tabLayout;
                TabLayout tabLayout = (TabLayout) view.findViewById(i);
                if (tabLayout != null) {
                    i = R$id.tag_name;
                    TextView textView = (TextView) view.findViewById(i);
                    if (textView != null) {
                        i = R$id.vp2;
                        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(i);
                        if (viewPager2 != null) {
                            return new LsjActivityTagDetailBinding((LinearLayout) view, imageView, frameLayout, tabLayout, textView, viewPager2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LsjActivityTagDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LsjActivityTagDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lsj_activity_tag_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
