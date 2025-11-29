package com.cxw.hv_aq.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_aq.R$layout;

/* loaded from: classes3.dex */
public final class AqHeaderHomeClassifyLayoutBinding implements ViewBinding {
    @NonNull
    public final RecyclerView OooO00o;
    @NonNull
    public final RecyclerView OooO0O0;

    public AqHeaderHomeClassifyLayoutBinding(@NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.OooO00o = recyclerView;
        this.OooO0O0 = recyclerView2;
    }

    @NonNull
    public static AqHeaderHomeClassifyLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            RecyclerView recyclerView = (RecyclerView) view;
            return new AqHeaderHomeClassifyLayoutBinding(recyclerView, recyclerView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static AqHeaderHomeClassifyLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public RecyclerView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static AqHeaderHomeClassifyLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.aq_header_home_classify_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
