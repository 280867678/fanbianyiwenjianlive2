package com.cxw.hv_zy.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_zy.R$id;
import com.cxw.hv_zy.R$layout;
import com.noober.background.view.BLTextView;

/* loaded from: classes6.dex */
public final class ZyItemChoiceTopicLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final BLTextView OooO0O0;
    @NonNull
    public final RecyclerView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;
    @NonNull
    public final LinearLayout OooO0o;
    @NonNull
    public final TextView OooO0o0;
    @NonNull
    public final ImageView OooO0oO;
    @NonNull
    public final TextView OooO0oo;

    public ZyItemChoiceTopicLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull BLTextView bLTextView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull TextView textView3) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = bLTextView;
        this.OooO0OO = recyclerView;
        this.OooO0Oo = textView;
        this.OooO0o0 = textView2;
        this.OooO0o = linearLayout2;
        this.OooO0oO = imageView;
        this.OooO0oo = textView3;
    }

    @NonNull
    public static ZyItemChoiceTopicLayoutBinding bind(@NonNull View view) {
        int i = R$id.count;
        BLTextView bLTextView = (BLTextView) view.findViewById(i);
        if (bLTextView != null) {
            i = R$id.f1108rv;
            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
            if (recyclerView != null) {
                i = R$id.time;
                TextView textView = (TextView) view.findViewById(i);
                if (textView != null) {
                    i = R$id.title;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        i = R$id.top;
                        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                        if (linearLayout != null) {
                            i = R$id.topic_bg;
                            ImageView imageView = (ImageView) view.findViewById(i);
                            if (imageView != null) {
                                i = R$id.topic_title;
                                TextView textView3 = (TextView) view.findViewById(i);
                                if (textView3 != null) {
                                    return new ZyItemChoiceTopicLayoutBinding((LinearLayout) view, bLTextView, recyclerView, textView, textView2, linearLayout, imageView, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ZyItemChoiceTopicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZyItemChoiceTopicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zy_item_choice_topic_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
