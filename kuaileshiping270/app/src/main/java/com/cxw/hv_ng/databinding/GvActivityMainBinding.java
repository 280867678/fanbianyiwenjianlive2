package com.cxw.hv_ng.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_ng.R$id;
import com.cxw.hv_ng.R$layout;

/* loaded from: classes5.dex */
public final class GvActivityMainBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final ImageView OooO0O0;
    @NonNull
    public final RecyclerView OooO0OO;

    public GvActivityMainBinding(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = imageView;
        this.OooO0OO = recyclerView;
    }

    @NonNull
    public static GvActivityMainBinding bind(@NonNull View view) {
        int i = R$id.change;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R$id.f828rv;
            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
            if (recyclerView != null) {
                return new GvActivityMainBinding((FrameLayout) view, imageView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static GvActivityMainBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static GvActivityMainBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.gv_activity_main, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
