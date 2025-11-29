package com.cxw.hv_mmmh.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.ResizableImageView;
import com.cxw.hv_mmmh.R$layout;

/* loaded from: classes5.dex */
public final class MmmhItemReadComicLayoutBinding implements ViewBinding {
    @NonNull
    public final ResizableImageView OooO00o;
    @NonNull
    public final ResizableImageView OooO0O0;

    public MmmhItemReadComicLayoutBinding(@NonNull ResizableImageView resizableImageView, @NonNull ResizableImageView resizableImageView2) {
        this.OooO00o = resizableImageView;
        this.OooO0O0 = resizableImageView2;
    }

    @NonNull
    public static MmmhItemReadComicLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            ResizableImageView resizableImageView = (ResizableImageView) view;
            return new MmmhItemReadComicLayoutBinding(resizableImageView, resizableImageView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static MmmhItemReadComicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ResizableImageView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmmhItemReadComicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmmh_item_read_comic_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
