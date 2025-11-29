package com.cxw.hv_zy.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_zy.R$id;
import com.cxw.hv_zy.R$layout;

/* loaded from: classes6.dex */
public final class ZyItemVideosLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final PlayVideo OooO0OO;

    public ZyItemVideosLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull PlayVideo playVideo) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = playVideo;
    }

    @NonNull
    public static ZyItemVideosLayoutBinding bind(@NonNull View view) {
        int i = R$id.name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.video;
            PlayVideo playVideo = (PlayVideo) view.findViewById(i);
            if (playVideo != null) {
                return new ZyItemVideosLayoutBinding((LinearLayout) view, textView, playVideo);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ZyItemVideosLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZyItemVideosLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zy_item_videos_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
