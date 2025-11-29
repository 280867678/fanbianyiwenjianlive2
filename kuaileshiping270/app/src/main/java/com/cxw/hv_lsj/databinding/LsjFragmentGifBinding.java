package com.cxw.hv_lsj.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.R$layout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes4.dex */
public final class LsjFragmentGifBinding implements ViewBinding {
    @NonNull
    public final SmartRefreshLayout OooO00o;
    @NonNull
    public final RecyclerView OooO0O0;
    @NonNull
    public final SmartRefreshLayout OooO0OO;

    public LsjFragmentGifBinding(@NonNull SmartRefreshLayout smartRefreshLayout, @NonNull RecyclerView recyclerView, @NonNull SmartRefreshLayout smartRefreshLayout2) {
        this.OooO00o = smartRefreshLayout;
        this.OooO0O0 = recyclerView;
        this.OooO0OO = smartRefreshLayout2;
    }

    @NonNull
    public static LsjFragmentGifBinding bind(@NonNull View view) {
        int i = R$id.f556rv;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
        if (recyclerView != null) {
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view;
            return new LsjFragmentGifBinding(smartRefreshLayout, recyclerView, smartRefreshLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LsjFragmentGifBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public SmartRefreshLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LsjFragmentGifBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lsj_fragment_gif, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
