package com.cxw.hv_zy.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.ResizableImageView;
import com.cxw.hv_zy.R$id;
import com.cxw.hv_zy.R$layout;

/* loaded from: classes6.dex */
public final class ZyHeaderHomeLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final ResizableImageView OooO0O0;
    @NonNull
    public final ResizableImageView OooO0OO;
    @NonNull
    public final ResizableImageView OooO0Oo;

    public ZyHeaderHomeLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull ResizableImageView resizableImageView, @NonNull ResizableImageView resizableImageView2, @NonNull ResizableImageView resizableImageView3) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = resizableImageView;
        this.OooO0OO = resizableImageView2;
        this.OooO0Oo = resizableImageView3;
    }

    @NonNull
    public static ZyHeaderHomeLayoutBinding bind(@NonNull View view) {
        int i = R$id.actress;
        ResizableImageView resizableImageView = (ResizableImageView) view.findViewById(i);
        if (resizableImageView != null) {
            i = R$id.film;
            ResizableImageView resizableImageView2 = (ResizableImageView) view.findViewById(i);
            if (resizableImageView2 != null) {
                i = R$id.topic;
                ResizableImageView resizableImageView3 = (ResizableImageView) view.findViewById(i);
                if (resizableImageView3 != null) {
                    return new ZyHeaderHomeLayoutBinding((LinearLayout) view, resizableImageView, resizableImageView2, resizableImageView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ZyHeaderHomeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZyHeaderHomeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zy_header_home_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
