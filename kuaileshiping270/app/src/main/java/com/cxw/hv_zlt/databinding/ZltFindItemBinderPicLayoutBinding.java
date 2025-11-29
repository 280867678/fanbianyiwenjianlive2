package com.cxw.hv_zlt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_zlt.R$layout;

/* loaded from: classes6.dex */
public final class ZltFindItemBinderPicLayoutBinding implements ViewBinding {
    @NonNull
    public final CustomRoundAngleImageView OooO00o;
    @NonNull
    public final CustomRoundAngleImageView OooO0O0;

    public ZltFindItemBinderPicLayoutBinding(@NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull CustomRoundAngleImageView customRoundAngleImageView2) {
        this.OooO00o = customRoundAngleImageView;
        this.OooO0O0 = customRoundAngleImageView2;
    }

    @NonNull
    public static ZltFindItemBinderPicLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view;
            return new ZltFindItemBinderPicLayoutBinding(customRoundAngleImageView, customRoundAngleImageView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ZltFindItemBinderPicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public CustomRoundAngleImageView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZltFindItemBinderPicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zlt_find_item_binder_pic_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
