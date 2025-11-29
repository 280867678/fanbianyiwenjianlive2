package com.cxw.hv_m91.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.HorizontalRecyclerview;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$layout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes4.dex */
public final class M91ItemHotActressLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final CircleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;
    @NonNull
    public final HorizontalRecyclerview OooO0o0;

    public M91ItemHotActressLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull CircleImageView circleImageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull HorizontalRecyclerview horizontalRecyclerview) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = circleImageView;
        this.OooO0OO = textView;
        this.OooO0Oo = textView2;
        this.OooO0o0 = horizontalRecyclerview;
    }

    @NonNull
    public static M91ItemHotActressLayoutBinding bind(@NonNull View view) {
        int i = R$id.f631ci;
        CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
        if (circleImageView != null) {
            i = R$id.count;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R$id.name;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    i = R$id.f633rv;
                    HorizontalRecyclerview horizontalRecyclerview = (HorizontalRecyclerview) view.findViewById(i);
                    if (horizontalRecyclerview != null) {
                        return new M91ItemHotActressLayoutBinding((LinearLayout) view, circleImageView, textView, textView2, horizontalRecyclerview);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static M91ItemHotActressLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static M91ItemHotActressLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.m91_item_hot_actress_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
