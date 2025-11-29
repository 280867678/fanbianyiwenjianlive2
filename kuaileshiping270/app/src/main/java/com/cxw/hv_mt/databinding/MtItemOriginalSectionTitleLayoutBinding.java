package com.cxw.hv_mt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$layout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes5.dex */
public final class MtItemOriginalSectionTitleLayoutBinding implements ViewBinding {
    @NonNull
    public final ConstraintLayout OooO00o;
    @NonNull
    public final CircleImageView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final TextView OooO0Oo;

    public MtItemOriginalSectionTitleLayoutBinding(@NonNull ConstraintLayout constraintLayout, @NonNull CircleImageView circleImageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.OooO00o = constraintLayout;
        this.OooO0O0 = circleImageView;
        this.OooO0OO = textView;
        this.OooO0Oo = textView2;
    }

    @NonNull
    public static MtItemOriginalSectionTitleLayoutBinding bind(@NonNull View view) {
        int i = R$id.author_header_img;
        CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
        if (circleImageView != null) {
            i = R$id.desc;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R$id.name;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    return new MtItemOriginalSectionTitleLayoutBinding((ConstraintLayout) view, circleImageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MtItemOriginalSectionTitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ConstraintLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MtItemOriginalSectionTitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mt_item_original_section_title_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
