package com.cxw.hv_livebox.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_livebox.R$id;
import com.cxw.hv_livebox.R$layout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes4.dex */
public final class LiveboxItemLivePlatformLayoutBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final TextView OooO0O0;
    @NonNull
    public final TextView OooO0OO;
    @NonNull
    public final CircleImageView OooO0Oo;

    public LiveboxItemLivePlatformLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull CircleImageView circleImageView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = textView;
        this.OooO0OO = textView2;
        this.OooO0Oo = circleImageView;
    }

    @NonNull
    public static LiveboxItemLivePlatformLayoutBinding bind(@NonNull View view) {
        int i = R$id.count;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R$id.name;
            TextView textView2 = (TextView) view.findViewById(i);
            if (textView2 != null) {
                i = R$id.thumb;
                CircleImageView circleImageView = (CircleImageView) view.findViewById(i);
                if (circleImageView != null) {
                    return new LiveboxItemLivePlatformLayoutBinding((LinearLayout) view, textView, textView2, circleImageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LiveboxItemLivePlatformLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LiveboxItemLivePlatformLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.livebox_item_live_platform_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
