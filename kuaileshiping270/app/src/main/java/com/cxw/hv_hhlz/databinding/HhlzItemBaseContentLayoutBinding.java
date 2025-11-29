package com.cxw.hv_hhlz.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_hhlz.R$id;
import com.cxw.hv_hhlz.R$layout;

/* loaded from: classes4.dex */
public final class HhlzItemBaseContentLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final CustomRoundAngleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;

    public HhlzItemBaseContentLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = customRoundAngleImageView;
        this.OooO0OO = textView;
        this.OooO0Oo = textView2;
    }

    @NonNull
    public static HhlzItemBaseContentLayoutBinding bind(@NonNull View view) {
        int i = R$id.cover;
        CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
        if (customRoundAngleImageView != null) {
            i = R$id.label;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R$id.name;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    return new HhlzItemBaseContentLayoutBinding((LinearLayout) view, customRoundAngleImageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static HhlzItemBaseContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static HhlzItemBaseContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.hhlz_item_base_content_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
