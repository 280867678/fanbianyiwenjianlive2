package com.cxw.hv_mhsp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.R$layout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes5.dex */
public final class MhspItemActorLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final FrameLayout OooO0OO;
    @NonNull
    public final TextView OooO0Oo;
    @NonNull
    public final RecyclerView OooO0o;
    @NonNull
    public final CircleImageView OooO0o0;

    public MhspItemActorLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull FrameLayout frameLayout, @NonNull TextView textView2, @NonNull CircleImageView circleImageView, @NonNull RecyclerView recyclerView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = frameLayout;
        this.OooO0Oo = textView2;
        this.OooO0o0 = circleImageView;
        this.OooO0o = recyclerView;
    }

    @NonNull
    public static MhspItemActorLayoutBinding bind(@NonNull View view) {
        int i = R$id.actor_intro;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.actor_layout;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
            if (frameLayout != null) {
                i = R$id.actor_name;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    i = R$id.f691ci;
                    CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
                    if (circleImageView != null) {
                        i = R$id.f694rv;
                        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                        if (recyclerView != null) {
                            return new MhspItemActorLayoutBinding((LinearLayout) view, textView, frameLayout, textView2, circleImageView, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MhspItemActorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MhspItemActorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mhsp_item_actor_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
