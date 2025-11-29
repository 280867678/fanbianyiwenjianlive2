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
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes6.dex */
public final class ZyItemActressInfoLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final CircleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;

    public ZyItemActressInfoLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull CircleImageView circleImageView, @NonNull TextView textView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = circleImageView;
        this.OooO0OO = textView;
    }

    @NonNull
    public static ZyItemActressInfoLayoutBinding bind(@NonNull View view) {
        int i = R$id.header_img;
        CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
        if (circleImageView != null) {
            i = R$id.name;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                return new ZyItemActressInfoLayoutBinding((LinearLayout) view, circleImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ZyItemActressInfoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZyItemActressInfoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zy_item_actress_info_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
