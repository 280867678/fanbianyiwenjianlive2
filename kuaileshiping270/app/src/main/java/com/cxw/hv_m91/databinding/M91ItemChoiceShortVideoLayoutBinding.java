package com.cxw.hv_m91.databinding;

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
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$layout;

/* loaded from: classes4.dex */
public final class M91ItemChoiceShortVideoLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final RecyclerView OooO0OO;
    @NonNull
    public final TikTokPlayer OooO0Oo;
    @NonNull
    public final TextView OooO0o0;

    public M91ItemChoiceShortVideoLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TikTokPlayer tikTokPlayer, @NonNull TextView textView2) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = recyclerView;
        this.OooO0Oo = tikTokPlayer;
        this.OooO0o0 = textView2;
    }

    @NonNull
    public static M91ItemChoiceShortVideoLayoutBinding bind(@NonNull View view) {
        int i = R$id.nick_name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.tag;
            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
            if (recyclerView != null) {
                i = R$id.vod;
                TikTokPlayer tikTokPlayer = (TikTokPlayer) view.findViewById(i);
                if (tikTokPlayer != null) {
                    i = R$id.vod_title;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        return new M91ItemChoiceShortVideoLayoutBinding((FrameLayout) view, textView, recyclerView, tikTokPlayer, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static M91ItemChoiceShortVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static M91ItemChoiceShortVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.m91_item_choice_short_video_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
