package com.cxw.hv_zlt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.comment.ext.view.HorizontalRecyclerview;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;

/* loaded from: classes6.dex */
public final class ZltFindItemBinderActressRvLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final FrameLayout OooO0O0;
    @NonNull
    public final HorizontalRecyclerview OooO0OO;

    public ZltFindItemBinderActressRvLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull HorizontalRecyclerview horizontalRecyclerview) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = frameLayout;
        this.OooO0OO = horizontalRecyclerview;
    }

    @NonNull
    public static ZltFindItemBinderActressRvLayoutBinding bind(@NonNull View view) {
        int i = R$id.more;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
        if (frameLayout != null) {
            i = R$id.f1070rv;
            HorizontalRecyclerview horizontalRecyclerview = (HorizontalRecyclerview) view.findViewById(i);
            if (horizontalRecyclerview != null) {
                return new ZltFindItemBinderActressRvLayoutBinding((LinearLayout) view, frameLayout, horizontalRecyclerview);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ZltFindItemBinderActressRvLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZltFindItemBinderActressRvLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zlt_find_item_binder_actress_rv_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
