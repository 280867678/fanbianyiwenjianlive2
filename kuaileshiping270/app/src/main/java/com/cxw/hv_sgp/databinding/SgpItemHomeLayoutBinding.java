package com.cxw.hv_sgp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_sgp.R$id;
import com.cxw.hv_sgp.R$layout;
import com.noober.background.view.BLLinearLayout;

/* loaded from: classes5.dex */
public final class SgpItemHomeLayoutBinding implements ViewBinding {
    @NonNull
    public final BLLinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final RecyclerView OooO0OO;
    @NonNull
    public final CustomRoundAngleImageView OooO0Oo;
    @NonNull
    public final TextView OooO0o;
    @NonNull
    public final TextView OooO0o0;

    public SgpItemHomeLayoutBinding(@NonNull BLLinearLayout bLLinearLayout, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.OooO00o = bLLinearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = recyclerView;
        this.OooO0Oo = customRoundAngleImageView;
        this.OooO0o0 = textView2;
        this.OooO0o = textView3;
    }

    @NonNull
    public static SgpItemHomeLayoutBinding bind(@NonNull View view) {
        int i = R$id.des;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.label;
            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
            if (recyclerView != null) {
                i = R$id.thumb;
                CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
                if (customRoundAngleImageView != null) {
                    i = R$id.time;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        i = R$id.title;
                        TextView textView3 = (TextView) view.findViewById(i);
                        if (textView3 != null) {
                            return new SgpItemHomeLayoutBinding((BLLinearLayout) view, textView, recyclerView, customRoundAngleImageView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static SgpItemHomeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public BLLinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static SgpItemHomeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.sgp_item_home_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
