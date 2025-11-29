package com.cxw.hv_ng.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_ng.R$id;
import com.cxw.hv_ng.R$layout;
import com.noober.background.view.BLTextView;

/* loaded from: classes5.dex */
public final class GvChangeDialogLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final BLTextView OooO0O0;
    @NonNull
    public final BLTextView OooO0OO;
    @NonNull
    public final BLTextView OooO0Oo;
    @NonNull
    public final BLTextView OooO0o0;

    public GvChangeDialogLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull BLTextView bLTextView, @NonNull BLTextView bLTextView2, @NonNull BLTextView bLTextView3, @NonNull BLTextView bLTextView4) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = bLTextView;
        this.OooO0OO = bLTextView2;
        this.OooO0Oo = bLTextView3;
        this.OooO0o0 = bLTextView4;
    }

    @NonNull
    public static GvChangeDialogLayoutBinding bind(@NonNull View view) {
        int i = R$id.line1;
        BLTextView bLTextView = (BLTextView) view.findViewById(i);
        if (bLTextView != null) {
            i = R$id.line2;
            BLTextView bLTextView2 = (BLTextView) view.findViewById(i);
            if (bLTextView2 != null) {
                i = R$id.line3;
                BLTextView bLTextView3 = (BLTextView) view.findViewById(i);
                if (bLTextView3 != null) {
                    i = R$id.line4;
                    BLTextView bLTextView4 = (BLTextView) view.findViewById(i);
                    if (bLTextView4 != null) {
                        return new GvChangeDialogLayoutBinding((FrameLayout) view, bLTextView, bLTextView2, bLTextView3, bLTextView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static GvChangeDialogLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static GvChangeDialogLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.gv_change_dialog_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
