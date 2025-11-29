package com.cxw.hv_yxfm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_yxfm.R$id;
import com.cxw.hv_yxfm.R$layout;

/* loaded from: classes7.dex */
public final class YxfmItemBaseRadioLayoutBinding implements ViewBinding {
    @NonNull
    public final ConstraintLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final CustomRoundAngleImageView OooO0Oo;
    @NonNull
    public final TextView OooO0o0;

    public YxfmItemBaseRadioLayoutBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull TextView textView3) {
        this.OooO00o = constraintLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = textView2;
        this.OooO0Oo = customRoundAngleImageView;
        this.OooO0o0 = textView3;
    }

    @NonNull
    public static YxfmItemBaseRadioLayoutBinding bind(@NonNull View view) {
        int i = R$id.author_name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.episodes;
            TextView textView2 = (TextView) view.findViewById(i);
            if (textView2 != null) {
                i = R$id.thumb;
                CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
                if (customRoundAngleImageView != null) {
                    i = R$id.title;
                    TextView textView3 = (TextView) view.findViewById(i);
                    if (textView3 != null) {
                        return new YxfmItemBaseRadioLayoutBinding((ConstraintLayout) view, textView, textView2, customRoundAngleImageView, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static YxfmItemBaseRadioLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ConstraintLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static YxfmItemBaseRadioLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.yxfm_item_base_radio_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
