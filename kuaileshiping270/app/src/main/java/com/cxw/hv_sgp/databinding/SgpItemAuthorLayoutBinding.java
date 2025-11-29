package com.cxw.hv_sgp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_sgp.R$id;
import com.cxw.hv_sgp.R$layout;
import com.noober.background.view.BLFrameLayout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes5.dex */
public final class SgpItemAuthorLayoutBinding implements ViewBinding {
    @NonNull
    public final BLFrameLayout OooO00o;
    @NonNull
    public final CircleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;

    public SgpItemAuthorLayoutBinding(@NonNull BLFrameLayout bLFrameLayout, @NonNull CircleImageView circleImageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.OooO00o = bLFrameLayout;
        this.OooO0O0 = circleImageView;
        this.OooO0OO = textView;
        this.OooO0Oo = textView2;
    }

    @NonNull
    public static SgpItemAuthorLayoutBinding bind(@NonNull View view) {
        int i = R$id.f897ci;
        CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
        if (circleImageView != null) {
            i = R$id.des;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R$id.name;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    return new SgpItemAuthorLayoutBinding((BLFrameLayout) view, circleImageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static SgpItemAuthorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public BLFrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static SgpItemAuthorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.sgp_item_author_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
