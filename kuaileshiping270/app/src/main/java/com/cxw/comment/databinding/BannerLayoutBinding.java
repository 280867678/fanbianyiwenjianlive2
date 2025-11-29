package com.cxw.comment.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.R$layout;
import com.youth.banner.Banner;

/* loaded from: classes3.dex */
public final class BannerLayoutBinding implements ViewBinding {
    @NonNull
    public final Banner OooO00o;
    @NonNull
    public final Banner OooO0O0;

    public BannerLayoutBinding(@NonNull Banner banner, @NonNull Banner banner2) {
        this.OooO00o = banner;
        this.OooO0O0 = banner2;
    }

    @NonNull
    public static BannerLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            Banner banner = (Banner) view;
            return new BannerLayoutBinding(banner, banner);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static BannerLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public Banner getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static BannerLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.banner_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
