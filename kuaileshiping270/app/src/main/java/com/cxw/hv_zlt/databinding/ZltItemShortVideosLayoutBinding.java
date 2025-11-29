package com.cxw.hv_zlt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes6.dex */
public final class ZltItemShortVideosLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final CircleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final TikTokPlayer OooO0Oo;
    @NonNull
    public final TextView OooO0o0;

    public ZltItemShortVideosLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull CircleImageView circleImageView, @NonNull TextView textView, @NonNull TikTokPlayer tikTokPlayer, @NonNull TextView textView2) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = circleImageView;
        this.OooO0OO = textView;
        this.OooO0Oo = tikTokPlayer;
        this.OooO0o0 = textView2;
    }

    @NonNull
    public static ZltItemShortVideosLayoutBinding bind(@NonNull View view) {
        int i = R$id.f1068ci;
        CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
        if (circleImageView != null) {
            i = R$id.nick_name;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R$id.vod;
                TikTokPlayer tikTokPlayer = (TikTokPlayer) view.findViewById(i);
                if (tikTokPlayer != null) {
                    i = R$id.vod_title;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        return new ZltItemShortVideosLayoutBinding((FrameLayout) view, circleImageView, textView, tikTokPlayer, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ZltItemShortVideosLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZltItemShortVideosLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zlt_item_short_videos_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
