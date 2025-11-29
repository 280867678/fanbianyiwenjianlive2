package com.cxw.hv_sgp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_sgp.R$layout;

/* loaded from: classes5.dex */
public final class SgpSectionItemFindTitleBinding implements ViewBinding {
    @NonNull
    public final TextView OooO00o;
    @NonNull
    public final TextView OooO0O0;

    public SgpSectionItemFindTitleBinding(@NonNull TextView textView, @NonNull TextView textView2) {
        this.OooO00o = textView;
        this.OooO0O0 = textView2;
    }

    @NonNull
    public static SgpSectionItemFindTitleBinding bind(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new SgpSectionItemFindTitleBinding(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static SgpSectionItemFindTitleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public TextView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static SgpSectionItemFindTitleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.sgp_section_item_find_title, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
