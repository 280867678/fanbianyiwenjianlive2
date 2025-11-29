package com.cxw.hv_zlt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes6.dex */
public final class ZltPlayShortVideoBinding implements ViewBinding {
    @NonNull
    public final SmartRefreshLayout OooO00o;
    @NonNull
    public final SmartRefreshLayout OooO0O0;
    @NonNull
    public final ViewPager2 OooO0OO;

    public ZltPlayShortVideoBinding(@NonNull SmartRefreshLayout smartRefreshLayout, @NonNull SmartRefreshLayout smartRefreshLayout2, @NonNull ViewPager2 viewPager2) {
        this.OooO00o = smartRefreshLayout;
        this.OooO0O0 = smartRefreshLayout2;
        this.OooO0OO = viewPager2;
    }

    @NonNull
    public static ZltPlayShortVideoBinding bind(@NonNull View view) {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view;
        int i = R$id.vp2;
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(i);
        if (viewPager2 != null) {
            return new ZltPlayShortVideoBinding(smartRefreshLayout, smartRefreshLayout, viewPager2);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ZltPlayShortVideoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public SmartRefreshLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZltPlayShortVideoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zlt_play_short_video, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
