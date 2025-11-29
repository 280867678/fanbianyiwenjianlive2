package com.cxw.hv_zlt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.noober.background.view.BLLinearLayout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes6.dex */
public final class ZltItemVideosLayoutBinding implements ViewBinding {
    @NonNull
    public final BLLinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final CircleImageView OooO0OO;
    @NonNull
    public final CustomRoundAngleImageView OooO0Oo;
    @NonNull
    public final TextView OooO0o;
    @NonNull
    public final TextView OooO0o0;

    public ZltItemVideosLayoutBinding(@NonNull BLLinearLayout bLLinearLayout, @NonNull TextView textView, @NonNull CircleImageView circleImageView, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.OooO00o = bLLinearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = circleImageView;
        this.OooO0Oo = customRoundAngleImageView;
        this.OooO0o0 = textView2;
        this.OooO0o = textView3;
    }

    @NonNull
    public static ZltItemVideosLayoutBinding bind(@NonNull View view) {
        int i = R$id.author_name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.head_img;
            CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
            if (circleImageView != null) {
                i = R$id.thumb;
                CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
                if (customRoundAngleImageView != null) {
                    i = R$id.title;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        i = R$id.vod_time_length;
                        TextView textView3 = (TextView) view.findViewById(i);
                        if (textView3 != null) {
                            return new ZltItemVideosLayoutBinding((BLLinearLayout) view, textView, circleImageView, customRoundAngleImageView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ZltItemVideosLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public BLLinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZltItemVideosLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zlt_item_videos_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
