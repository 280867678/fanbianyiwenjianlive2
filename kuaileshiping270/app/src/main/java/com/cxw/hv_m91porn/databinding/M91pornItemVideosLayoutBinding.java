package com.cxw.hv_m91porn.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_m91porn.R$id;
import com.cxw.hv_m91porn.R$layout;
import com.noober.background.view.BLFrameLayout;

/* loaded from: classes7.dex */
public final class M91pornItemVideosLayoutBinding implements ViewBinding {
    @NonNull
    public final BLFrameLayout OooO00o;
    @NonNull
    public final CustomRoundAngleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;

    public M91pornItemVideosLayoutBinding(@NonNull BLFrameLayout bLFrameLayout, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.OooO00o = bLFrameLayout;
        this.OooO0O0 = customRoundAngleImageView;
        this.OooO0OO = textView;
        this.OooO0Oo = textView2;
    }

    @NonNull
    public static M91pornItemVideosLayoutBinding bind(@NonNull View view) {
        int i = R$id.thumb;
        CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
        if (customRoundAngleImageView != null) {
            i = R$id.time;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R$id.title;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    return new M91pornItemVideosLayoutBinding((BLFrameLayout) view, customRoundAngleImageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static M91pornItemVideosLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public BLFrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static M91pornItemVideosLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.m91porn_item_videos_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
