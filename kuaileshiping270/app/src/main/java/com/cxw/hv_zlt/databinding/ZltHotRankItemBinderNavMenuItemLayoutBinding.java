package com.cxw.hv_zlt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_zlt.R$layout;

/* loaded from: classes6.dex */
public final class ZltHotRankItemBinderNavMenuItemLayoutBinding implements ViewBinding {
    @NonNull
    public final RecyclerView OooO00o;
    @NonNull
    public final RecyclerView OooO0O0;

    public ZltHotRankItemBinderNavMenuItemLayoutBinding(@NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.OooO00o = recyclerView;
        this.OooO0O0 = recyclerView2;
    }

    @NonNull
    public static ZltHotRankItemBinderNavMenuItemLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            RecyclerView recyclerView = (RecyclerView) view;
            return new ZltHotRankItemBinderNavMenuItemLayoutBinding(recyclerView, recyclerView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ZltHotRankItemBinderNavMenuItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public RecyclerView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZltHotRankItemBinderNavMenuItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zlt_hot_rank_item_binder_nav_menu_item_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
