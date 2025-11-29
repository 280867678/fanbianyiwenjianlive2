package com.cxw.hv_lf.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_lf.R$id;
import com.cxw.hv_lf.R$layout;

/* loaded from: classes4.dex */
public final class LfActivityActorDetailBinding implements ViewBinding {
    @NonNull
    public final NestedScrollView OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;
    @NonNull
    public final RecyclerView OooO0o0;

    public LfActivityActorDetailBinding(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull RecyclerView recyclerView) {
        this.OooO00o = nestedScrollView;
        this.OooO0O0 = textView;
        this.OooO0OO = textView2;
        this.OooO0Oo = textView3;
        this.OooO0o0 = recyclerView;
    }

    @NonNull
    public static LfActivityActorDetailBinding bind(@NonNull View view) {
        int i = R$id.actor_info;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.contact_info;
            TextView textView2 = (TextView) view.findViewById(i);
            if (textView2 != null) {
                i = R$id.des;
                TextView textView3 = (TextView) view.findViewById(i);
                if (textView3 != null) {
                    i = R$id.f493rv;
                    RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                    if (recyclerView != null) {
                        return new LfActivityActorDetailBinding((NestedScrollView) view, textView, textView2, textView3, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LfActivityActorDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public NestedScrollView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LfActivityActorDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.lf_activity_actor_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
