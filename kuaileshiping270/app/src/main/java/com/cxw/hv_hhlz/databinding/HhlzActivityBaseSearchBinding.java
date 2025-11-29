package com.cxw.hv_hhlz.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_hhlz.R$id;
import com.cxw.hv_hhlz.R$layout;

/* loaded from: classes4.dex */
public final class HhlzActivityBaseSearchBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final RecyclerView OooO0O0;
    @NonNull
    public final EditText OooO0OO;
    @NonNull
    public final RecyclerView OooO0Oo;
    @NonNull
    public final RecyclerView OooO0o0;

    public HhlzActivityBaseSearchBinding(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull EditText editText, @NonNull RecyclerView recyclerView2, @NonNull RecyclerView recyclerView3) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = recyclerView;
        this.OooO0OO = editText;
        this.OooO0Oo = recyclerView2;
        this.OooO0o0 = recyclerView3;
    }

    @NonNull
    public static HhlzActivityBaseSearchBinding bind(@NonNull View view) {
        int i = R$id.hot;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
        if (recyclerView != null) {
            i = R$id.keyword;
            EditText editText = (EditText) view.findViewById(i);
            if (editText != null) {
                i = R$id.rank_rv;
                RecyclerView recyclerView2 = (RecyclerView) view.findViewById(i);
                if (recyclerView2 != null) {
                    i = R$id.search_rv;
                    RecyclerView recyclerView3 = (RecyclerView) view.findViewById(i);
                    if (recyclerView3 != null) {
                        return new HhlzActivityBaseSearchBinding((LinearLayout) view, recyclerView, editText, recyclerView2, recyclerView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static HhlzActivityBaseSearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static HhlzActivityBaseSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.hhlz_activity_base_search, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
