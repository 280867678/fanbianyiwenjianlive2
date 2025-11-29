package com.cxw.hv_hhlz.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_hhlz.R$id;
import com.cxw.hv_hhlz.R$layout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes4.dex */
public final class HhlzActivityBaseDetailBinding implements ViewBinding {
    @NonNull
    public final ImageView OooO;
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final ImageView OooO0O0;
    @NonNull
    public final FrameLayout OooO0OO;
    @NonNull
    public final ImageView OooO0Oo;
    @NonNull
    public final RecyclerView OooO0o;
    @NonNull
    public final TextView OooO0o0;
    @NonNull
    public final SmartRefreshLayout OooO0oO;
    @NonNull
    public final TextView OooO0oo;
    @NonNull
    public final TextView OooOO0;

    public HhlzActivityBaseDetailBinding(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout2, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull SmartRefreshLayout smartRefreshLayout, @NonNull TextView textView2, @NonNull ImageView imageView3, @NonNull TextView textView3) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = imageView;
        this.OooO0OO = frameLayout2;
        this.OooO0Oo = imageView2;
        this.OooO0o0 = textView;
        this.OooO0o = recyclerView;
        this.OooO0oO = smartRefreshLayout;
        this.OooO0oo = textView2;
        this.OooO = imageView3;
        this.OooOO0 = textView3;
    }

    @NonNull
    public static HhlzActivityBaseDetailBinding bind(@NonNull View view) {
        int i = R$id.back;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R$id.bar;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
            if (frameLayout != null) {
                i = R$id.cover;
                ImageView imageView2 = (ImageView) view.findViewById(i);
                if (imageView2 != null) {
                    i = R$id.description;
                    TextView textView = (TextView) view.findViewById(i);
                    if (textView != null) {
                        i = R$id.f329rv;
                        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                        if (recyclerView != null) {
                            i = R$id.srl;
                            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(i);
                            if (smartRefreshLayout != null) {
                                i = R$id.state;
                                TextView textView2 = (TextView) view.findViewById(i);
                                if (textView2 != null) {
                                    i = R$id.thumb;
                                    ImageView imageView3 = (ImageView) view.findViewById(i);
                                    if (imageView3 != null) {
                                        i = R$id.title;
                                        TextView textView3 = (TextView) view.findViewById(i);
                                        if (textView3 != null) {
                                            return new HhlzActivityBaseDetailBinding((FrameLayout) view, imageView, frameLayout, imageView2, textView, recyclerView, smartRefreshLayout, textView2, imageView3, textView3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static HhlzActivityBaseDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static HhlzActivityBaseDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.hhlz_activity_base_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
