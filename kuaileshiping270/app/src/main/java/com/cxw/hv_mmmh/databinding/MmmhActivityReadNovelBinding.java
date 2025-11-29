package com.cxw.hv_mmmh.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;

/* loaded from: classes5.dex */
public final class MmmhActivityReadNovelBinding implements ViewBinding {
    @NonNull
    public final NestedScrollView OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final NestedScrollView OooO0OO;

    public MmmhActivityReadNovelBinding(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull NestedScrollView nestedScrollView2) {
        this.OooO00o = nestedScrollView;
        this.OooO0O0 = textView;
        this.OooO0OO = nestedScrollView2;
    }

    @NonNull
    public static MmmhActivityReadNovelBinding bind(@NonNull View view) {
        int i = R$id.content;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            return new MmmhActivityReadNovelBinding(nestedScrollView, textView, nestedScrollView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MmmhActivityReadNovelBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public NestedScrollView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmmhActivityReadNovelBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmmh_activity_read_novel, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
