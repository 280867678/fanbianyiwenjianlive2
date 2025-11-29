package com.cxw.hv_livebox.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.video.LivePlayer;
import com.cxw.hv_livebox.R$layout;

/* loaded from: classes4.dex */
public final class LiveboxItemLivePlayerLayoutBinding implements ViewBinding {
    @NonNull
    public final LivePlayer OooO00o;
    @NonNull
    public final LivePlayer OooO0O0;

    public LiveboxItemLivePlayerLayoutBinding(@NonNull LivePlayer livePlayer, @NonNull LivePlayer livePlayer2) {
        this.OooO00o = livePlayer;
        this.OooO0O0 = livePlayer2;
    }

    @NonNull
    public static LiveboxItemLivePlayerLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            LivePlayer livePlayer = (LivePlayer) view;
            return new LiveboxItemLivePlayerLayoutBinding(livePlayer, livePlayer);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LiveboxItemLivePlayerLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LivePlayer getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LiveboxItemLivePlayerLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.livebox_item_live_player_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
