package com.cxw.hv_lsj.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.R$layout;
import com.noober.background.view.BLFrameLayout;

/* loaded from: classes4.dex */
public final class LsjItemMoreExcitingLayoutBinding implements ViewBinding {
    @NonNull
    public final BLFrameLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final CustomRoundAngleImageView OooO0OO;

    public LsjItemMoreExcitingLayoutBinding(@NonNull BLFrameLayout bLFrameLayout, @NonNull TextView textView, @NonNull CustomRoundAngleImageView customRoundAngleImageView) {
        this.OooO00o = bLFrameLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = customRoundAngleImageView;
    }

    @NonNull
    public static LsjItemMoreExcitingLayoutBinding bind(@NonNull View view) {
        int i = R$id.label;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.thumb;
            CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
            if (customRoundAngleImageView != null) {
                return new LsjItemMoreExcitingLayoutBinding((BLFrameLayout) view, textView, customRoundAngleImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LsjItemMoreExcitingLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public BLFrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LsjItemMoreExcitingLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lsj_item_more_exciting_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
