package com.cxw.hv_lsj.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.R$layout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes4.dex */
public final class LsjActivityPlayVideoBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final CircleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final RecyclerView OooO0Oo;
    @NonNull
    public final TextView OooO0o;
    @NonNull
    public final TikTokPlayer OooO0o0;

    public LsjActivityPlayVideoBinding(@NonNull FrameLayout frameLayout, @NonNull CircleImageView circleImageView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TikTokPlayer tikTokPlayer, @NonNull TextView textView2) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = circleImageView;
        this.OooO0OO = textView;
        this.OooO0Oo = recyclerView;
        this.OooO0o0 = tikTokPlayer;
        this.OooO0o = textView2;
    }

    @NonNull
    public static LsjActivityPlayVideoBinding bind(@NonNull View view) {
        int i = R$id.f552ci;
        CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
        if (circleImageView != null) {
            i = R$id.nick_name;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R$id.tag_rv;
                RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                if (recyclerView != null) {
                    i = R$id.vod;
                    TikTokPlayer tikTokPlayer = (TikTokPlayer) view.findViewById(i);
                    if (tikTokPlayer != null) {
                        i = R$id.vod_title;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            return new LsjActivityPlayVideoBinding((FrameLayout) view, circleImageView, textView, recyclerView, tikTokPlayer, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LsjActivityPlayVideoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LsjActivityPlayVideoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lsj_activity_play_video, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
