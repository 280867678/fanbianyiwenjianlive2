package com.cxw.comment.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.R$id;
import com.cxw.comment.R$layout;
import com.cxw.comment.video.PlayVideo;

/* loaded from: classes3.dex */
public final class BasePlayVideoLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final PlayVideo OooO0O0;

    public BasePlayVideoLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull PlayVideo playVideo) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = playVideo;
    }

    @NonNull
    public static BasePlayVideoLayoutBinding bind(@NonNull View view) {
        int i = R$id.video;
        PlayVideo playVideo = (PlayVideo) view.findViewById(i);
        if (playVideo != null) {
            return new BasePlayVideoLayoutBinding((FrameLayout) view, playVideo);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static BasePlayVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static BasePlayVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.base_play_video_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
