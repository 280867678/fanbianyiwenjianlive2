package com.cxw.hv_mmmh.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;

/* loaded from: classes5.dex */
public final class MmmhItemAnimSectionContentLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final ImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;

    public MmmhItemAnimSectionContentLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = imageView;
        this.OooO0OO = textView;
        this.OooO0Oo = textView2;
    }

    @NonNull
    public static MmmhItemAnimSectionContentLayoutBinding bind(@NonNull View view) {
        int i = R$id.thumb;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R$id.time;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R$id.title;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    return new MmmhItemAnimSectionContentLayoutBinding((FrameLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MmmhItemAnimSectionContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmmhItemAnimSectionContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmmh_item_anim_section_content_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
