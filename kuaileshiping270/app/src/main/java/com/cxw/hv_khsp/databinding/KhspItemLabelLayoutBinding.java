package com.cxw.hv_khsp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_khsp.R$layout;
import com.noober.background.view.BLTextView;

/* loaded from: classes4.dex */
public final class KhspItemLabelLayoutBinding implements ViewBinding {
    @NonNull
    public final BLTextView OooO00o;
    @NonNull
    public final BLTextView OooO0O0;

    public KhspItemLabelLayoutBinding(@NonNull BLTextView bLTextView, @NonNull BLTextView bLTextView2) {
        this.OooO00o = bLTextView;
        this.OooO0O0 = bLTextView2;
    }

    @NonNull
    public static KhspItemLabelLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            BLTextView bLTextView = (BLTextView) view;
            return new KhspItemLabelLayoutBinding(bLTextView, bLTextView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static KhspItemLabelLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public BLTextView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static KhspItemLabelLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.khsp_item_label_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
