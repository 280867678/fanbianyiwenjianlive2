package com.cxw.hv_fulao2.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;
import com.noober.background.view.BLTextView;

/* loaded from: classes4.dex */
public final class Fl2BinderRecRvLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final BLTextView OooO0O0;
    @NonNull
    public final RecyclerView OooO0OO;

    public Fl2BinderRecRvLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull BLTextView bLTextView, @NonNull RecyclerView recyclerView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = bLTextView;
        this.OooO0OO = recyclerView;
    }

    @NonNull
    public static Fl2BinderRecRvLayoutBinding bind(@NonNull View view) {
        int i = R$id.change;
        BLTextView bLTextView = (BLTextView) view.findViewById(i);
        if (bLTextView != null) {
            i = R$id.f298rv;
            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
            if (recyclerView != null) {
                return new Fl2BinderRecRvLayoutBinding((LinearLayout) view, bLTextView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static Fl2BinderRecRvLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static Fl2BinderRecRvLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.fl2_binder_rec_rv_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
