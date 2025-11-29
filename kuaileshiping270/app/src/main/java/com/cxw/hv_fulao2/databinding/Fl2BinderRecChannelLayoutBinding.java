package com.cxw.hv_fulao2.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.util.NestedScrollableHost;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;

/* loaded from: classes4.dex */
public final class Fl2BinderRecChannelLayoutBinding implements ViewBinding {
    @NonNull
    public final NestedScrollableHost OooO00o;
    @NonNull
    public final RecyclerView OooO0O0;

    public Fl2BinderRecChannelLayoutBinding(@NonNull NestedScrollableHost nestedScrollableHost, @NonNull RecyclerView recyclerView) {
        this.OooO00o = nestedScrollableHost;
        this.OooO0O0 = recyclerView;
    }

    @NonNull
    public static Fl2BinderRecChannelLayoutBinding bind(@NonNull View view) {
        int i = R$id.f298rv;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
        if (recyclerView != null) {
            return new Fl2BinderRecChannelLayoutBinding((NestedScrollableHost) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static Fl2BinderRecChannelLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public NestedScrollableHost getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static Fl2BinderRecChannelLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.fl2_binder_rec_channel_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
