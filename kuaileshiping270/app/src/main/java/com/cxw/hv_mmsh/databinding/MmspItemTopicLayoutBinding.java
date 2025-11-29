package com.cxw.hv_mmsh.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_mmsh.R$id;
import com.cxw.hv_mmsh.R$layout;

/* loaded from: classes5.dex */
public final class MmspItemTopicLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final CustomRoundAngleImageView OooO0OO;

    public MmspItemTopicLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull CustomRoundAngleImageView customRoundAngleImageView) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = customRoundAngleImageView;
    }

    @NonNull
    public static MmspItemTopicLayoutBinding bind(@NonNull View view) {
        int i = R$id.name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.thumb;
            CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
            if (customRoundAngleImageView != null) {
                return new MmspItemTopicLayoutBinding((FrameLayout) view, textView, customRoundAngleImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MmspItemTopicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmspItemTopicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmsp_item_topic_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
