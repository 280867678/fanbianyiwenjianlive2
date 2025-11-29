package com.cxw.hv_khsp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.R$layout;
import com.noober.background.view.BLTextView;

/* loaded from: classes4.dex */
public final class KhspItemColumnLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final CustomRoundAngleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final BLTextView OooO0Oo;
    @NonNull
    public final CustomRoundAngleImageView OooO0o;
    @NonNull
    public final CustomRoundAngleImageView OooO0o0;
    @NonNull
    public final CustomRoundAngleImageView OooO0oO;
    @NonNull
    public final TextView OooO0oo;

    public KhspItemColumnLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull TextView textView, @NonNull BLTextView bLTextView, @NonNull CustomRoundAngleImageView customRoundAngleImageView2, @NonNull CustomRoundAngleImageView customRoundAngleImageView3, @NonNull CustomRoundAngleImageView customRoundAngleImageView4, @NonNull TextView textView2) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = customRoundAngleImageView;
        this.OooO0OO = textView;
        this.OooO0Oo = bLTextView;
        this.OooO0o0 = customRoundAngleImageView2;
        this.OooO0o = customRoundAngleImageView3;
        this.OooO0oO = customRoundAngleImageView4;
        this.OooO0oo = textView2;
    }

    @NonNull
    public static KhspItemColumnLayoutBinding bind(@NonNull View view) {
        int i = R$id.f390bg;
        CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
        if (customRoundAngleImageView != null) {
            i = R$id.count;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R$id.more;
                BLTextView bLTextView = (BLTextView) view.findViewById(i);
                if (bLTextView != null) {
                    i = R$id.thumb1;
                    CustomRoundAngleImageView customRoundAngleImageView2 = (CustomRoundAngleImageView) view.findViewById(i);
                    if (customRoundAngleImageView2 != null) {
                        i = R$id.thumb2;
                        CustomRoundAngleImageView customRoundAngleImageView3 = (CustomRoundAngleImageView) view.findViewById(i);
                        if (customRoundAngleImageView3 != null) {
                            i = R$id.thumb3;
                            CustomRoundAngleImageView customRoundAngleImageView4 = (CustomRoundAngleImageView) view.findViewById(i);
                            if (customRoundAngleImageView4 != null) {
                                i = R$id.title;
                                TextView textView2 = (TextView) view.findViewById(i);
                                if (textView2 != null) {
                                    return new KhspItemColumnLayoutBinding((FrameLayout) view, customRoundAngleImageView, textView, bLTextView, customRoundAngleImageView2, customRoundAngleImageView3, customRoundAngleImageView4, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static KhspItemColumnLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static KhspItemColumnLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.khsp_item_column_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
