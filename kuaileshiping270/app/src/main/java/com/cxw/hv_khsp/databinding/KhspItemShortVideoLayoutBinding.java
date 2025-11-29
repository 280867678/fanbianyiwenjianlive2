package com.cxw.hv_khsp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.R$layout;

/* loaded from: classes4.dex */
public final class KhspItemShortVideoLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final TikTokPlayer OooO0O0;

    public KhspItemShortVideoLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull TikTokPlayer tikTokPlayer) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = tikTokPlayer;
    }

    @NonNull
    public static KhspItemShortVideoLayoutBinding bind(@NonNull View view) {
        int i = R$id.video;
        TikTokPlayer tikTokPlayer = (TikTokPlayer) view.findViewById(i);
        if (tikTokPlayer != null) {
            return new KhspItemShortVideoLayoutBinding((FrameLayout) view, tikTokPlayer);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static KhspItemShortVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static KhspItemShortVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.khsp_item_short_video_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
