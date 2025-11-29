package com.cxw.hv_xj.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_xj.R$id;
import com.cxw.hv_xj.R$layout;
import com.google.android.gms.ads.AdView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes5.dex */
public final class XjActivitySearchBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final AdView OooO0O0;
    @NonNull
    public final FrameLayout OooO0OO;
    @NonNull
    public final RecyclerView OooO0Oo;
    @NonNull
    public final SmartRefreshLayout OooO0o;
    @NonNull
    public final TextView OooO0o0;
    @NonNull
    public final EditText OooO0oO;

    public XjActivitySearchBinding(@NonNull LinearLayout linearLayout, @NonNull AdView adView, @NonNull FrameLayout frameLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull SmartRefreshLayout smartRefreshLayout, @NonNull EditText editText) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = adView;
        this.OooO0OO = frameLayout;
        this.OooO0Oo = recyclerView;
        this.OooO0o0 = textView;
        this.OooO0o = smartRefreshLayout;
        this.OooO0oO = editText;
    }

    @NonNull
    public static XjActivitySearchBinding bind(@NonNull View view) {
        int i = R$id.ad_view;
        AdView adView = (AdView) view.findViewById(i);
        if (adView != null) {
            i = R$id.bar;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
            if (frameLayout != null) {
                i = R$id.f932rv;
                RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                if (recyclerView != null) {
                    i = R$id.search;
                    TextView textView = (TextView) view.findViewById(i);
                    if (textView != null) {
                        i = R$id.srl;
                        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(i);
                        if (smartRefreshLayout != null) {
                            i = R$id.f934wd;
                            EditText editText = (EditText) view.findViewById(i);
                            if (editText != null) {
                                return new XjActivitySearchBinding((LinearLayout) view, adView, frameLayout, recyclerView, textView, smartRefreshLayout, editText);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static XjActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static XjActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.xj_activity_search, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
