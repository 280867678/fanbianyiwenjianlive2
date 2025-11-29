package com.cxw.hv_mhsp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.R$layout;
import com.noober.background.view.BLEditText;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes5.dex */
public final class MhspActivitySearchBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final ImageView OooO0O0;
    @NonNull
    public final LinearLayout OooO0OO;
    @NonNull
    public final BLEditText OooO0Oo;
    @NonNull
    public final TextView OooO0o;
    @NonNull
    public final RecyclerView OooO0o0;
    @NonNull
    public final SmartRefreshLayout OooO0oO;

    public MhspActivitySearchBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull BLEditText bLEditText, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull SmartRefreshLayout smartRefreshLayout) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = imageView;
        this.OooO0OO = linearLayout2;
        this.OooO0Oo = bLEditText;
        this.OooO0o0 = recyclerView;
        this.OooO0o = textView;
        this.OooO0oO = smartRefreshLayout;
    }

    @NonNull
    public static MhspActivitySearchBinding bind(@NonNull View view) {
        int i = R$id.back;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R$id.bar;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
            if (linearLayout != null) {
                i = R$id.f692k;
                BLEditText bLEditText = (BLEditText) view.findViewById(i);
                if (bLEditText != null) {
                    i = R$id.f694rv;
                    RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                    if (recyclerView != null) {
                        i = R$id.search;
                        TextView textView = (TextView) view.findViewById(i);
                        if (textView != null) {
                            i = R$id.srl;
                            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(i);
                            if (smartRefreshLayout != null) {
                                return new MhspActivitySearchBinding((LinearLayout) view, imageView, linearLayout, bLEditText, recyclerView, textView, smartRefreshLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MhspActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MhspActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mhsp_activity_search, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
