package com.cxw.hv_zy.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_zy.R$id;
import com.cxw.hv_zy.R$layout;

/* loaded from: classes6.dex */
public final class ZyItemSectionTitleLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;

    public ZyItemSectionTitleLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
    }

    @NonNull
    public static ZyItemSectionTitleLayoutBinding bind(@NonNull View view) {
        int i = R$id.title;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            return new ZyItemSectionTitleLayoutBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ZyItemSectionTitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZyItemSectionTitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zy_item_section_title_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
