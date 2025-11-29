package com.cxw.hv_km.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_km.R$layout;

/* loaded from: classes4.dex */
public final class KmItemVideoListLayoutBinding implements ViewBinding {
    @NonNull
    public final ImageView OooO00o;
    @NonNull
    public final ImageView OooO0O0;

    public KmItemVideoListLayoutBinding(@NonNull ImageView imageView, @NonNull ImageView imageView2) {
        this.OooO00o = imageView;
        this.OooO0O0 = imageView2;
    }

    @NonNull
    public static KmItemVideoListLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            ImageView imageView = (ImageView) view;
            return new KmItemVideoListLayoutBinding(imageView, imageView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static KmItemVideoListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ImageView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static KmItemVideoListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.km_item_video_list_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
