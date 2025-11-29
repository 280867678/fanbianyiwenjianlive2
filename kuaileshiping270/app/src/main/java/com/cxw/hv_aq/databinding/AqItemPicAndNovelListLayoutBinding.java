package com.cxw.hv_aq.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_aq.R$id;
import com.cxw.hv_aq.R$layout;

/* loaded from: classes3.dex */
public final class AqItemPicAndNovelListLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;

    public AqItemPicAndNovelListLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = textView;
    }

    @NonNull
    public static AqItemPicAndNovelListLayoutBinding bind(@NonNull View view) {
        int i = R$id.name;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            return new AqItemPicAndNovelListLayoutBinding((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static AqItemPicAndNovelListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static AqItemPicAndNovelListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.aq_item_pic_and_novel_list_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
