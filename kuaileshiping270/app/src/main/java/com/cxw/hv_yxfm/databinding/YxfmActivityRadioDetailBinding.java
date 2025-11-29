package com.cxw.hv_yxfm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_yxfm.R$id;
import com.cxw.hv_yxfm.R$layout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes7.dex */
public final class YxfmActivityRadioDetailBinding implements ViewBinding {
    @NonNull
    public final RecyclerView OooO;
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final CircleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final ImageView OooO0Oo;
    @NonNull
    public final TextView OooO0o;
    @NonNull
    public final FrameLayout OooO0o0;
    @NonNull
    public final ImageView OooO0oO;
    @NonNull
    public final TextView OooO0oo;
    @NonNull
    public final CustomRoundAngleImageView OooOO0;

    public YxfmActivityRadioDetailBinding(@NonNull FrameLayout frameLayout, @NonNull CircleImageView circleImageView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout2, @NonNull TextView textView2, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull RecyclerView recyclerView, @NonNull CustomRoundAngleImageView customRoundAngleImageView) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = circleImageView;
        this.OooO0OO = textView;
        this.OooO0Oo = imageView;
        this.OooO0o0 = frameLayout2;
        this.OooO0o = textView2;
        this.OooO0oO = imageView2;
        this.OooO0oo = textView3;
        this.OooO = recyclerView;
        this.OooOO0 = customRoundAngleImageView;
    }

    @NonNull
    public static YxfmActivityRadioDetailBinding bind(@NonNull View view) {
        int i = R$id.author_img;
        CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
        if (circleImageView != null) {
            i = R$id.author_name;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R$id.back;
                ImageView imageView = (ImageView) view.findViewById(i);
                if (imageView != null) {
                    i = R$id.bar;
                    FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                    if (frameLayout != null) {
                        i = R$id.desc;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            i = R$id.radio_head_bg;
                            ImageView imageView2 = (ImageView) view.findViewById(i);
                            if (imageView2 != null) {
                                i = R$id.radio_name;
                                TextView textView3 = (TextView) view.findViewById(i);
                                if (textView3 != null) {
                                    i = R$id.f1035rv;
                                    RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                                    if (recyclerView != null) {
                                        i = R$id.thumb;
                                        CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
                                        if (customRoundAngleImageView != null) {
                                            return new YxfmActivityRadioDetailBinding((FrameLayout) view, circleImageView, textView, imageView, frameLayout, textView2, imageView2, textView3, recyclerView, customRoundAngleImageView);
                                        }
                                    }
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
    public static YxfmActivityRadioDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static YxfmActivityRadioDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.yxfm_activity_radio_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
