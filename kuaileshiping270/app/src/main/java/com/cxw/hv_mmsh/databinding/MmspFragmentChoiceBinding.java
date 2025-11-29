package com.cxw.hv_mmsh.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.ResizableImageView;
import com.cxw.hv_mmsh.R$id;
import com.cxw.hv_mmsh.R$layout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes5.dex */
public final class MmspFragmentChoiceBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final LinearLayout OooO0O0;
    @NonNull
    public final ResizableImageView OooO0OO;
    @NonNull
    public final ResizableImageView OooO0Oo;
    @NonNull
    public final SmartRefreshLayout OooO0o;
    @NonNull
    public final RecyclerView OooO0o0;

    public MmspFragmentChoiceBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ResizableImageView resizableImageView, @NonNull ResizableImageView resizableImageView2, @NonNull RecyclerView recyclerView, @NonNull SmartRefreshLayout smartRefreshLayout) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = linearLayout2;
        this.OooO0OO = resizableImageView;
        this.OooO0Oo = resizableImageView2;
        this.OooO0o0 = recyclerView;
        this.OooO0o = smartRefreshLayout;
    }

    @NonNull
    public static MmspFragmentChoiceBinding bind(@NonNull View view) {
        int i = R$id.bar;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = R$id.gold;
            ResizableImageView resizableImageView = (ResizableImageView) view.findViewById(i);
            if (resizableImageView != null) {
                i = R$id.new_video;
                ResizableImageView resizableImageView2 = (ResizableImageView) view.findViewById(i);
                if (resizableImageView2 != null) {
                    i = R$id.f762rv;
                    RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                    if (recyclerView != null) {
                        i = R$id.srl;
                        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(i);
                        if (smartRefreshLayout != null) {
                            return new MmspFragmentChoiceBinding((LinearLayout) view, linearLayout, resizableImageView, resizableImageView2, recyclerView, smartRefreshLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MmspFragmentChoiceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmspFragmentChoiceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmsp_fragment_choice, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
