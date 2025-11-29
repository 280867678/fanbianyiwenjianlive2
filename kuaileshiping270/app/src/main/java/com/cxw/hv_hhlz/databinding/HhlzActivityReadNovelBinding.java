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

/* loaded from: classes4.dex */
public final class HhlzActivityReadNovelBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final TextView OooO0OO;

    public HhlzActivityReadNovelBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = textView2;
    }

    @NonNull
    public static HhlzActivityReadNovelBinding bind(@NonNull View view) {
        int i = R$id.chapter;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.content;
            TextView textView2 = (TextView) view.findViewById(i);
            if (textView2 != null) {
                return new HhlzActivityReadNovelBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static HhlzActivityReadNovelBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static HhlzActivityReadNovelBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.hhlz_activity_read_novel, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
