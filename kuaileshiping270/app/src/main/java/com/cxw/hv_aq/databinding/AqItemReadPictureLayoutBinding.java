package com.cxw.hv_aq.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.ResizableImageView;
import com.cxw.hv_aq.R$layout;

/* loaded from: classes3.dex */
public final class AqItemReadPictureLayoutBinding implements ViewBinding {
    @NonNull
    public final ResizableImageView OooO00o;
    @NonNull
    public final ResizableImageView OooO0O0;

    public AqItemReadPictureLayoutBinding(@NonNull ResizableImageView resizableImageView, @NonNull ResizableImageView resizableImageView2) {
        this.OooO00o = resizableImageView;
        this.OooO0O0 = resizableImageView2;
    }

    @NonNull
    public static AqItemReadPictureLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            ResizableImageView resizableImageView = (ResizableImageView) view;
            return new AqItemReadPictureLayoutBinding(resizableImageView, resizableImageView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static AqItemReadPictureLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ResizableImageView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static AqItemReadPictureLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.aq_item_read_picture_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
