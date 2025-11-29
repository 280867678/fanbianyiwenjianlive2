package com.cxw.hv_mmsh.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_mmsh.R$id;
import com.cxw.hv_mmsh.R$layout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes5.dex */
public final class MmspTikTokLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final RecyclerView OooO0O0;
    @NonNull
    public final ImageView OooO0OO;
    @NonNull
    public final SmartRefreshLayout OooO0Oo;

    public MmspTikTokLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull RecyclerView recyclerView, @NonNull ImageView imageView, @NonNull SmartRefreshLayout smartRefreshLayout) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = recyclerView;
        this.OooO0OO = imageView;
        this.OooO0Oo = smartRefreshLayout;
    }

    @NonNull
    public static MmspTikTokLayoutBinding bind(@NonNull View view) {
        int i = R$id.f762rv;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
        if (recyclerView != null) {
            i = R$id.search;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = R$id.srl;
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(i);
                if (smartRefreshLayout != null) {
                    return new MmspTikTokLayoutBinding((FrameLayout) view, recyclerView, imageView, smartRefreshLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MmspTikTokLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmspTikTokLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmsp_tik_tok_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
