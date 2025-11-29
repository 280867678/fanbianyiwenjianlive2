package com.cxw.hv_fulao2.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.CustomRoundAngleImageView;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;

/* loaded from: classes4.dex */
public final class Fl2ItemVideosLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final CustomRoundAngleImageView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;

    public Fl2ItemVideosLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull CustomRoundAngleImageView customRoundAngleImageView, @NonNull TextView textView2) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = customRoundAngleImageView;
        this.OooO0Oo = textView2;
    }

    @NonNull
    public static Fl2ItemVideosLayoutBinding bind(@NonNull View view) {
        int i = R$id.author;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.thumb;
            CustomRoundAngleImageView customRoundAngleImageView = (CustomRoundAngleImageView) view.findViewById(i);
            if (customRoundAngleImageView != null) {
                i = R$id.title;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    return new Fl2ItemVideosLayoutBinding((LinearLayout) view, textView, customRoundAngleImageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static Fl2ItemVideosLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static Fl2ItemVideosLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.fl2_item_videos_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
