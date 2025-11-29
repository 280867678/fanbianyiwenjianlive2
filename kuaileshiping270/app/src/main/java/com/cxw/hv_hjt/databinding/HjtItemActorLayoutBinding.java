package com.cxw.hv_hjt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_hjt.R$id;
import com.cxw.hv_hjt.R$layout;
import com.noober.background.view.BLLinearLayout;

/* loaded from: classes4.dex */
public final class HjtItemActorLayoutBinding implements ViewBinding {
    @NonNull
    public final BLLinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final CustomRoundAngleImageView OooO0OO;

    public HjtItemActorLayoutBinding(@NonNull BLLinearLayout bLLinearLayout, @NonNull TextView textView, @NonNull CustomRoundAngleImageView customRoundAngleImageView) {
        this.OooO00o = bLLinearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = customRoundAngleImageView;
    }

    @NonNull
    public static HjtItemActorLayoutBinding bind(@NonNull View view) {
        int i = R$id.info;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.thumb;
            CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
            if (customRoundAngleImageView != null) {
                return new HjtItemActorLayoutBinding((BLLinearLayout) view, textView, customRoundAngleImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static HjtItemActorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public BLLinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static HjtItemActorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.hjt_item_actor_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
