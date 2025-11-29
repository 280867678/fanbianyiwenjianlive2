package com.cxw.hv_aq.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_aq.R$id;
import com.cxw.hv_aq.R$layout;

/* loaded from: classes3.dex */
public final class AqItemHomeSectionContentLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final ImageView OooO0OO;

    public AqItemHomeSectionContentLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = imageView;
    }

    @NonNull
    public static AqItemHomeSectionContentLayoutBinding bind(@NonNull View view) {
        int i = R$id.name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.thumb;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                return new AqItemHomeSectionContentLayoutBinding((LinearLayout) view, textView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static AqItemHomeSectionContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static AqItemHomeSectionContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.aq_item_home_section_content_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
