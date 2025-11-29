package com.cxw.hv_zlt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_zlt.R$layout;

/* loaded from: classes6.dex */
public final class ZltActivitySearchBinding implements ViewBinding {
    @NonNull
    public final ConstraintLayout OooO00o;

    public ZltActivitySearchBinding(@NonNull ConstraintLayout constraintLayout) {
        this.OooO00o = constraintLayout;
    }

    @NonNull
    public static ZltActivitySearchBinding bind(@NonNull View view) {
        if (view != null) {
            return new ZltActivitySearchBinding((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ZltActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ConstraintLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZltActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zlt_activity_search, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
