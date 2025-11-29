package com.cxw.hv_ng.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_ng.R$layout;

/* loaded from: classes5.dex */
public final class GvItemVideoLayoutBinding implements ViewBinding {
    @NonNull
    public final TikTokPlayer OooO00o;
    @NonNull
    public final TikTokPlayer OooO0O0;

    public GvItemVideoLayoutBinding(@NonNull TikTokPlayer tikTokPlayer, @NonNull TikTokPlayer tikTokPlayer2) {
        this.OooO00o = tikTokPlayer;
        this.OooO0O0 = tikTokPlayer2;
    }

    @NonNull
    public static GvItemVideoLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            TikTokPlayer tikTokPlayer = (TikTokPlayer) view;
            return new GvItemVideoLayoutBinding(tikTokPlayer, tikTokPlayer);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static GvItemVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public TikTokPlayer getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static GvItemVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.gv_item_video_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
