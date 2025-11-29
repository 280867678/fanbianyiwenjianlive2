package com.cxw.hv_m91.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_m91.R$layout;

/* loaded from: classes4.dex */
public final class M91ActivityPlayShortVideoBinding implements ViewBinding {
    @NonNull
    public final PlayVideo OooO00o;
    @NonNull
    public final PlayVideo OooO0O0;

    public M91ActivityPlayShortVideoBinding(@NonNull PlayVideo playVideo, @NonNull PlayVideo playVideo2) {
        this.OooO00o = playVideo;
        this.OooO0O0 = playVideo2;
    }

    @NonNull
    public static M91ActivityPlayShortVideoBinding bind(@NonNull View view) {
        if (view != null) {
            PlayVideo playVideo = (PlayVideo) view;
            return new M91ActivityPlayShortVideoBinding(playVideo, playVideo);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static M91ActivityPlayShortVideoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public PlayVideo getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static M91ActivityPlayShortVideoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.m91_activity_play_short_video, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
