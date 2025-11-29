package com.cxw.hv_lf.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_lf.R$id;
import com.cxw.hv_lf.R$layout;
import com.noober.background.view.BLLinearLayout;

/* loaded from: classes4.dex */
public final class LfItemActorLayoutBinding implements ViewBinding {
    @NonNull
    public final BLLinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final CustomRoundAngleImageView OooO0Oo;
    @NonNull
    public final TextView OooO0o;
    @NonNull
    public final TextView OooO0o0;

    public LfItemActorLayoutBinding(@NonNull BLLinearLayout bLLinearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.OooO00o = bLLinearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = textView2;
        this.OooO0Oo = customRoundAngleImageView;
        this.OooO0o0 = textView3;
        this.OooO0o = textView4;
    }

    @NonNull
    public static LfItemActorLayoutBinding bind(@NonNull View view) {
        int i = R$id.city;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.desc;
            TextView textView2 = (TextView) view.findViewById(i);
            if (textView2 != null) {
                i = R$id.thumb;
                CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
                if (customRoundAngleImageView != null) {
                    i = R$id.time;
                    TextView textView3 = (TextView) view.findViewById(i);
                    if (textView3 != null) {
                        i = R$id.title;
                        TextView textView4 = (TextView) view.findViewById(i);
                        if (textView4 != null) {
                            return new LfItemActorLayoutBinding((BLLinearLayout) view, textView, textView2, customRoundAngleImageView, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LfItemActorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public BLLinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LfItemActorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lf_item_actor_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
