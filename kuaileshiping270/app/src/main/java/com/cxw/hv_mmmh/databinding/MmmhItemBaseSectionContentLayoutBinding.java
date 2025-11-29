package com.cxw.hv_mmmh.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;
import com.noober.background.view.BLTextView;

/* loaded from: classes5.dex */
public final class MmmhItemBaseSectionContentLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final BLTextView OooO0OO;
    @NonNull
    public final ImageView OooO0Oo;
    @NonNull
    public final TextView OooO0o0;

    public MmmhItemBaseSectionContentLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull BLTextView bLTextView, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = bLTextView;
        this.OooO0Oo = imageView;
        this.OooO0o0 = textView2;
    }

    @NonNull
    public static MmmhItemBaseSectionContentLayoutBinding bind(@NonNull View view) {
        int i = R$id.chapter;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.status;
            BLTextView bLTextView = (BLTextView) view.findViewById(i);
            if (bLTextView != null) {
                i = R$id.thumb;
                ImageView imageView = (ImageView) view.findViewById(i);
                if (imageView != null) {
                    i = R$id.title;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        return new MmmhItemBaseSectionContentLayoutBinding((LinearLayout) view, textView, bLTextView, imageView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MmmhItemBaseSectionContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmmhItemBaseSectionContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmmh_item_base_section_content_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
