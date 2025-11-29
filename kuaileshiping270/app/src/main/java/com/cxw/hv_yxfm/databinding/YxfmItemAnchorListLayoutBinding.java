package com.cxw.hv_yxfm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_yxfm.R$id;
import com.cxw.hv_yxfm.R$layout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes7.dex */
public final class YxfmItemAnchorListLayoutBinding implements ViewBinding {
    @NonNull
    public final ConstraintLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final CircleImageView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;

    public YxfmItemAnchorListLayoutBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull CircleImageView circleImageView, @NonNull TextView textView2) {
        this.OooO00o = constraintLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = circleImageView;
        this.OooO0Oo = textView2;
    }

    @NonNull
    public static YxfmItemAnchorListLayoutBinding bind(@NonNull View view) {
        int i = R$id.author_name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.civ;
            CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
            if (circleImageView != null) {
                i = R$id.desc;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    return new YxfmItemAnchorListLayoutBinding((ConstraintLayout) view, textView, circleImageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static YxfmItemAnchorListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ConstraintLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static YxfmItemAnchorListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.yxfm_item_anchor_list_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
