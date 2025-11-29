package com.cxw.hv_yxfm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_yxfm.R$layout;

/* loaded from: classes7.dex */
public final class YxfmItemAutherListLayoutBinding implements ViewBinding {
    @NonNull
    public final ConstraintLayout OooO00o;

    public YxfmItemAutherListLayoutBinding(@NonNull ConstraintLayout constraintLayout) {
        this.OooO00o = constraintLayout;
    }

    @NonNull
    public static YxfmItemAutherListLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            return new YxfmItemAutherListLayoutBinding((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static YxfmItemAutherListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ConstraintLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static YxfmItemAutherListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.yxfm_item_auther_list_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
