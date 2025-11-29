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
public final class HhlzItemBaseTitleLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;

    public HhlzItemBaseTitleLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
    }

    @NonNull
    public static HhlzItemBaseTitleLayoutBinding bind(@NonNull View view) {
        int i = R$id.title;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            return new HhlzItemBaseTitleLayoutBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static HhlzItemBaseTitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static HhlzItemBaseTitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.hhlz_item_base_title_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
