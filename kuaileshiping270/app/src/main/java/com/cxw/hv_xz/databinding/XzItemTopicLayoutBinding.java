package com.cxw.hv_xz.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_xz.R$id;
import com.cxw.hv_xz.R$layout;
import com.noober.background.view.BLTextView;

/* loaded from: classes5.dex */
public final class XzItemTopicLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final CustomRoundAngleImageView OooO0O0;
    @NonNull
    public final BLTextView OooO0OO;

    public XzItemTopicLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull BLTextView bLTextView) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = customRoundAngleImageView;
        this.OooO0OO = bLTextView;
    }

    @NonNull
    public static XzItemTopicLayoutBinding bind(@NonNull View view) {
        int i = R$id.thumb;
        CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
        if (customRoundAngleImageView != null) {
            i = R$id.title;
            BLTextView bLTextView = (BLTextView) view.findViewById(i);
            if (bLTextView != null) {
                return new XzItemTopicLayoutBinding((FrameLayout) view, customRoundAngleImageView, bLTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static XzItemTopicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static XzItemTopicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.xz_item_topic_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
