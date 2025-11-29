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
import com.noober.background.view.BLFrameLayout;

/* loaded from: classes4.dex */
public final class LusirItemSmallVideoLayoutBinding implements ViewBinding {
    @NonNull
    public final BLFrameLayout OooO00o;
    @NonNull
    public final CustomRoundAngleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;

    public LusirItemSmallVideoLayoutBinding(@NonNull BLFrameLayout bLFrameLayout, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull TextView textView) {
        this.OooO00o = bLFrameLayout;
        this.OooO0O0 = customRoundAngleImageView;
        this.OooO0OO = textView;
    }

    @NonNull
    public static LusirItemSmallVideoLayoutBinding bind(@NonNull View view) {
        int i = R$id.thumb;
        CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
        if (customRoundAngleImageView != null) {
            i = R$id.title;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                return new LusirItemSmallVideoLayoutBinding((BLFrameLayout) view, customRoundAngleImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LusirItemSmallVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public BLFrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LusirItemSmallVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lusir_item_small_video_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
