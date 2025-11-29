package com.cxw.hv_lsj.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.R$layout;

/* loaded from: classes4.dex */
public final class LsjItemUpActivityLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final CustomRoundAngleImageView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;

    public LsjItemUpActivityLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull TextView textView2) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = customRoundAngleImageView;
        this.OooO0Oo = textView2;
    }

    @NonNull
    public static LsjItemUpActivityLayoutBinding bind(@NonNull View view) {
        int i = R$id.name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.thumb;
            CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
            if (customRoundAngleImageView != null) {
                i = R$id.title;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    return new LsjItemUpActivityLayoutBinding((FrameLayout) view, textView, customRoundAngleImageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LsjItemUpActivityLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LsjItemUpActivityLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lsj_item_up_activity_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
