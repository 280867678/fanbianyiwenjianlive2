package com.cxw.hv_lsj.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_lsj.R$layout;

/* loaded from: classes4.dex */
public final class LsjItemReadImageLayoutBinding implements ViewBinding {
    @NonNull
    public final ImageView OooO00o;
    @NonNull
    public final ImageView OooO0O0;

    public LsjItemReadImageLayoutBinding(@NonNull ImageView imageView, @NonNull ImageView imageView2) {
        this.OooO00o = imageView;
        this.OooO0O0 = imageView2;
    }

    @NonNull
    public static LsjItemReadImageLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            ImageView imageView = (ImageView) view;
            return new LsjItemReadImageLayoutBinding(imageView, imageView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LsjItemReadImageLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ImageView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LsjItemReadImageLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lsj_item_read_image_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
