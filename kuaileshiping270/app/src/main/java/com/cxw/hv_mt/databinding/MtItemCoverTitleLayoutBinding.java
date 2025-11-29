package com.cxw.hv_mt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$layout;

/* loaded from: classes5.dex */
public final class MtItemCoverTitleLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final CustomRoundAngleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;

    public MtItemCoverTitleLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull TextView textView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = customRoundAngleImageView;
        this.OooO0OO = textView;
    }

    @NonNull
    public static MtItemCoverTitleLayoutBinding bind(@NonNull View view) {
        int i = R$id.thumb;
        CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
        if (customRoundAngleImageView != null) {
            i = R$id.title;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                return new MtItemCoverTitleLayoutBinding((LinearLayout) view, customRoundAngleImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MtItemCoverTitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MtItemCoverTitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mt_item_cover_title_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
