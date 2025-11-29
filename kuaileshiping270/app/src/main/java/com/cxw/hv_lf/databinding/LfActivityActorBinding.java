package com.cxw.hv_lf.databinding;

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
import com.cxw.hv_lf.R$id;
import com.cxw.hv_lf.R$layout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes4.dex */
public final class LfActivityActorBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final LinearLayout OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;
    @NonNull
    public final ImageView OooO0o;
    @NonNull
    public final RecyclerView OooO0o0;
    @NonNull
    public final SmartRefreshLayout OooO0oO;

    public LfActivityActorBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RecyclerView recyclerView, @NonNull ImageView imageView, @NonNull SmartRefreshLayout smartRefreshLayout) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = linearLayout2;
        this.OooO0OO = textView;
        this.OooO0Oo = textView2;
        this.OooO0o0 = recyclerView;
        this.OooO0o = imageView;
        this.OooO0oO = smartRefreshLayout;
    }

    @NonNull
    public static LfActivityActorBinding bind(@NonNull View view) {
        int i = R$id.bar;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = R$id.local;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R$id.province;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    i = R$id.f493rv;
                    RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                    if (recyclerView != null) {
                        i = R$id.show_city;
                        ImageView imageView = (ImageView) view.findViewById(i);
                        if (imageView != null) {
                            i = R$id.srl;
                            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(i);
                            if (smartRefreshLayout != null) {
                                return new LfActivityActorBinding((LinearLayout) view, linearLayout, textView, textView2, recyclerView, imageView, smartRefreshLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LfActivityActorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LfActivityActorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lf_activity_actor, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
