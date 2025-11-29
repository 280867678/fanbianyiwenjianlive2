package com.cxw.hv_yxfm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_yxfm.R$id;
import com.cxw.hv_yxfm.R$layout;
import com.github.mmin18.widget.RealtimeBlurView;

/* loaded from: classes7.dex */
public final class YxfmPlayerBarLayoutBinding implements ViewBinding {
    @NonNull
    public final ConstraintLayout OooO00o;
    @NonNull
    public final RealtimeBlurView OooO0O0;
    @NonNull
    public final ConstraintLayout OooO0OO;
    @NonNull
    public final ImageView OooO0Oo;
    @NonNull
    public final CustomRoundAngleImageView OooO0o;
    @NonNull
    public final TextView OooO0o0;

    public YxfmPlayerBarLayoutBinding(@NonNull ConstraintLayout constraintLayout, @NonNull RealtimeBlurView realtimeBlurView, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull CustomRoundAngleImageView customRoundAngleImageView) {
        this.OooO00o = constraintLayout;
        this.OooO0O0 = realtimeBlurView;
        this.OooO0OO = constraintLayout2;
        this.OooO0Oo = imageView;
        this.OooO0o0 = textView;
        this.OooO0o = customRoundAngleImageView;
    }

    @NonNull
    public static YxfmPlayerBarLayoutBinding bind(@NonNull View view) {
        int i = R$id.blurViewPlay;
        RealtimeBlurView realtimeBlurView = (RealtimeBlurView) view.findViewById(i);
        if (realtimeBlurView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R$id.ivPlay;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = R$id.radio_name;
                TextView textView = (TextView) view.findViewById(i);
                if (textView != null) {
                    i = R$id.thumb;
                    CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
                    if (customRoundAngleImageView != null) {
                        return new YxfmPlayerBarLayoutBinding(constraintLayout, realtimeBlurView, constraintLayout, imageView, textView, customRoundAngleImageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static YxfmPlayerBarLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ConstraintLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static YxfmPlayerBarLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.yxfm_player_bar_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
