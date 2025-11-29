package com.cxw.hv_mmsh.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_mmsh.R$layout;

/* loaded from: classes5.dex */
public final class MmspActivityVideoBinding implements ViewBinding {
    @NonNull
    public final ConstraintLayout OooO00o;

    public MmspActivityVideoBinding(@NonNull ConstraintLayout constraintLayout) {
        this.OooO00o = constraintLayout;
    }

    @NonNull
    public static MmspActivityVideoBinding bind(@NonNull View view) {
        if (view != null) {
            return new MmspActivityVideoBinding((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static MmspActivityVideoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ConstraintLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmspActivityVideoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmsp_activity_video, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
