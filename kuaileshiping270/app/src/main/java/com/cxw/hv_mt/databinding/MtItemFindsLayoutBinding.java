package com.cxw.hv_mt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$layout;

/* loaded from: classes5.dex */
public final class MtItemFindsLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final PlayVideo OooO0O0;
    @NonNull
    public final TextView OooO0OO;

    public MtItemFindsLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull PlayVideo playVideo, @NonNull TextView textView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = playVideo;
        this.OooO0OO = textView;
    }

    @NonNull
    public static MtItemFindsLayoutBinding bind(@NonNull View view) {
        int i = R$id.player;
        PlayVideo playVideo = (PlayVideo) view.findViewById(i);
        if (playVideo != null) {
            i = R$id.vod_title;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                return new MtItemFindsLayoutBinding((LinearLayout) view, playVideo, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MtItemFindsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MtItemFindsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mt_item_finds_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
