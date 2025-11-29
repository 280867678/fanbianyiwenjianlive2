package com.cxw.hv_hhlz.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_hhlz.R$layout;

/* loaded from: classes4.dex */
public final class HhlzActivityReadComicBinding implements ViewBinding {
    @NonNull
    public final RecyclerView OooO00o;
    @NonNull
    public final RecyclerView OooO0O0;

    public HhlzActivityReadComicBinding(@NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.OooO00o = recyclerView;
        this.OooO0O0 = recyclerView2;
    }

    @NonNull
    public static HhlzActivityReadComicBinding bind(@NonNull View view) {
        if (view != null) {
            RecyclerView recyclerView = (RecyclerView) view;
            return new HhlzActivityReadComicBinding(recyclerView, recyclerView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static HhlzActivityReadComicBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public RecyclerView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static HhlzActivityReadComicBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.hhlz_activity_read_comic, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
