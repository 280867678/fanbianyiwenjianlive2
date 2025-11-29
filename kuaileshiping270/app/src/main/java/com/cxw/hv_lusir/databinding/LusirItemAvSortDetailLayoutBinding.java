package com.cxw.hv_lusir.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_lusir.R$id;
import com.cxw.hv_lusir.R$layout;
import com.noober.background.view.BLLinearLayout;

/* loaded from: classes4.dex */
public final class LusirItemAvSortDetailLayoutBinding implements ViewBinding {
    @NonNull
    public final BLLinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final CustomRoundAngleImageView OooO0OO;

    public LusirItemAvSortDetailLayoutBinding(@NonNull BLLinearLayout bLLinearLayout, @NonNull TextView textView, @NonNull CustomRoundAngleImageView customRoundAngleImageView) {
        this.OooO00o = bLLinearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = customRoundAngleImageView;
    }

    @NonNull
    public static LusirItemAvSortDetailLayoutBinding bind(@NonNull View view) {
        int i = R$id.name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.thumb;
            CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
            if (customRoundAngleImageView != null) {
                return new LusirItemAvSortDetailLayoutBinding((BLLinearLayout) view, textView, customRoundAngleImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LusirItemAvSortDetailLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public BLLinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LusirItemAvSortDetailLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lusir_item_av_sort_detail_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
