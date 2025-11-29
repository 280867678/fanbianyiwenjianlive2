package com.cxw.hv_lsj.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.R$layout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes4.dex */
public final class LsjActivityActorVodListBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final ImageView OooO0OO;
    @NonNull
    public final FrameLayout OooO0Oo;
    @NonNull
    public final SmartRefreshLayout OooO0o;
    @NonNull
    public final RecyclerView OooO0o0;

    public LsjActivityActorVodListBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout, @NonNull RecyclerView recyclerView, @NonNull SmartRefreshLayout smartRefreshLayout) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = imageView;
        this.OooO0Oo = frameLayout;
        this.OooO0o0 = recyclerView;
        this.OooO0o = smartRefreshLayout;
    }

    @NonNull
    public static LsjActivityActorVodListBinding bind(@NonNull View view) {
        int i = R$id.actor_name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.back;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = R$id.bar;
                FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                if (frameLayout != null) {
                    i = R$id.f556rv;
                    RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                    if (recyclerView != null) {
                        i = R$id.srl;
                        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(i);
                        if (smartRefreshLayout != null) {
                            return new LsjActivityActorVodListBinding((LinearLayout) view, textView, imageView, frameLayout, recyclerView, smartRefreshLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LsjActivityActorVodListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LsjActivityActorVodListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lsj_activity_actor_vod_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
