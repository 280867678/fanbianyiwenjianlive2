package com.cxw.hv_mmmh.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;
import com.noober.background.view.BLTextView;

/* loaded from: classes5.dex */
public final class MmmhItemNovelSectionContentLayoutBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final BLTextView OooO0O0;
    @NonNull
    public final TextView OooO0OO;

    public MmmhItemNovelSectionContentLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull BLTextView bLTextView, @NonNull TextView textView) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = bLTextView;
        this.OooO0OO = textView;
    }

    @NonNull
    public static MmmhItemNovelSectionContentLayoutBinding bind(@NonNull View view) {
        int i = R$id.desc;
        BLTextView bLTextView = (BLTextView) view.findViewById(i);
        if (bLTextView != null) {
            i = R$id.title;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                return new MmmhItemNovelSectionContentLayoutBinding((FrameLayout) view, bLTextView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MmmhItemNovelSectionContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmmhItemNovelSectionContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmmh_item_novel_section_content_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
