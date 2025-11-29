package com.cxw.hv_zlt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;

/* loaded from: classes6.dex */
public final class ZltHotRankAlbumDetailHeaderLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final ImageView OooO0OO;

    public ZltHotRankAlbumDetailHeaderLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull ImageView imageView) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = imageView;
    }

    @NonNull
    public static ZltHotRankAlbumDetailHeaderLayoutBinding bind(@NonNull View view) {
        int i = R$id.album_name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.thumb;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                return new ZltHotRankAlbumDetailHeaderLayoutBinding((FrameLayout) view, textView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ZltHotRankAlbumDetailHeaderLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZltHotRankAlbumDetailHeaderLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zlt_hot_rank_album_detail_header_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
