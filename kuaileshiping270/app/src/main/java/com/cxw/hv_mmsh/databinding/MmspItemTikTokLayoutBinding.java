package com.cxw.hv_mmsh.databinding;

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
import com.cxw.hv_mmsh.R$id;
import com.cxw.hv_mmsh.R$layout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes5.dex */
public final class MmspItemTikTokLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final CircleImageView OooO0O0;
    @NonNull
    public final RecyclerView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;
    @NonNull
    public final TextView OooO0o;
    @NonNull
    public final TikTokPlayer OooO0o0;

    public MmspItemTikTokLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull CircleImageView circleImageView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TikTokPlayer tikTokPlayer, @NonNull TextView textView2) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = circleImageView;
        this.OooO0OO = recyclerView;
        this.OooO0Oo = textView;
        this.OooO0o0 = tikTokPlayer;
        this.OooO0o = textView2;
    }

    @NonNull
    public static MmspItemTikTokLayoutBinding bind(@NonNull View view) {
        int i = R$id.header_img;
        CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
        if (circleImageView != null) {
            i = R$id.label;
            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
            if (recyclerView != null) {
                i = R$id.nick_name;
                TextView textView = (TextView) view.findViewById(i);
                if (textView != null) {
                    i = R$id.tik_tok;
                    TikTokPlayer tikTokPlayer = (TikTokPlayer) view.findViewById(i);
                    if (tikTokPlayer != null) {
                        i = R$id.vod_title;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            return new MmspItemTikTokLayoutBinding((FrameLayout) view, circleImageView, recyclerView, textView, tikTokPlayer, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MmspItemTikTokLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmspItemTikTokLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmsp_item_tik_tok_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
