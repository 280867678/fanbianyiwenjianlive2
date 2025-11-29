package com.cxw.hv_m91porn.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_m91porn.R$id;
import com.cxw.hv_m91porn.R$layout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes7.dex */
public final class M91pornFragmentVideosBinding implements ViewBinding {
    @NonNull
    public final SmartRefreshLayout OooO00o;
    @NonNull
    public final RecyclerView OooO0O0;
    @NonNull
    public final SmartRefreshLayout OooO0OO;

    public M91pornFragmentVideosBinding(@NonNull SmartRefreshLayout smartRefreshLayout, @NonNull RecyclerView recyclerView, @NonNull SmartRefreshLayout smartRefreshLayout2) {
        this.OooO00o = smartRefreshLayout;
        this.OooO0O0 = recyclerView;
        this.OooO0OO = smartRefreshLayout2;
    }

    @NonNull
    public static M91pornFragmentVideosBinding bind(@NonNull View view) {
        int i = R$id.f663rv;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
        if (recyclerView != null) {
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view;
            return new M91pornFragmentVideosBinding(smartRefreshLayout, recyclerView, smartRefreshLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static M91pornFragmentVideosBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public SmartRefreshLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static M91pornFragmentVideosBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.m91porn_fragment_videos, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
