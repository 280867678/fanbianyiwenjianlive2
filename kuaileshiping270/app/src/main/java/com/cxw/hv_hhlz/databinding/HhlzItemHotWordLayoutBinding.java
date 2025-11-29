package com.cxw.hv_hhlz.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_hhlz.R$id;
import com.cxw.hv_hhlz.R$layout;
import com.noober.background.view.BLTextView;

/* loaded from: classes4.dex */
public final class HhlzItemHotWordLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final BLTextView OooO0OO;

    public HhlzItemHotWordLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull BLTextView bLTextView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = bLTextView;
    }

    @NonNull
    public static HhlzItemHotWordLayoutBinding bind(@NonNull View view) {
        int i = R$id.hot_word;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.index;
            BLTextView bLTextView = (BLTextView) view.findViewById(i);
            if (bLTextView != null) {
                return new HhlzItemHotWordLayoutBinding((LinearLayout) view, textView, bLTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static HhlzItemHotWordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static HhlzItemHotWordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.hhlz_item_hot_word_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
