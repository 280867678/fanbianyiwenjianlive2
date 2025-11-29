package com.cxw.hv_xj.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_xj.R$id;
import com.cxw.hv_xj.R$layout;
import com.noober.background.view.BLLinearLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes5.dex */
public final class XjFragmentHomeBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final LinearLayout OooO0O0;
    @NonNull
    public final RecyclerView OooO0OO;
    @NonNull
    public final BLLinearLayout OooO0Oo;
    @NonNull
    public final TextView OooO0o;
    @NonNull
    public final SmartRefreshLayout OooO0o0;

    public XjFragmentHomeBinding(@NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull BLLinearLayout bLLinearLayout, @NonNull SmartRefreshLayout smartRefreshLayout, @NonNull TextView textView) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = linearLayout;
        this.OooO0OO = recyclerView;
        this.OooO0Oo = bLLinearLayout;
        this.OooO0o0 = smartRefreshLayout;
        this.OooO0o = textView;
    }

    @NonNull
    public static XjFragmentHomeBinding bind(@NonNull View view) {
        int i = R$id.bar;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = R$id.f932rv;
            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
            if (recyclerView != null) {
                i = R$id.search;
                BLLinearLayout bLLinearLayout = (BLLinearLayout) view.findViewById(i);
                if (bLLinearLayout != null) {
                    i = R$id.srl;
                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(i);
                    if (smartRefreshLayout != null) {
                        i = R$id.f934wd;
                        TextView textView = (TextView) view.findViewById(i);
                        if (textView != null) {
                            return new XjFragmentHomeBinding((FrameLayout) view, linearLayout, recyclerView, bLLinearLayout, smartRefreshLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static XjFragmentHomeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static XjFragmentHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.xj_fragment_home, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
