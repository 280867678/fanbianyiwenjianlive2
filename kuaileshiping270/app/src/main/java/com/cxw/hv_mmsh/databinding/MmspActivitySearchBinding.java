package com.cxw.hv_mmsh.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_mmsh.R$id;
import com.cxw.hv_mmsh.R$layout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes5.dex */
public final class MmspActivitySearchBinding implements ViewBinding {
    @NonNull
    public final TextView OooO;
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final ImageView OooO0O0;
    @NonNull
    public final FrameLayout OooO0OO;
    @NonNull
    public final EditText OooO0Oo;
    @NonNull
    public final TextView OooO0o;
    @NonNull
    public final RecyclerView OooO0o0;
    @NonNull
    public final TextView OooO0oO;
    @NonNull
    public final SmartRefreshLayout OooO0oo;

    public MmspActivitySearchBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout, @NonNull EditText editText, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull SmartRefreshLayout smartRefreshLayout, @NonNull TextView textView3) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = imageView;
        this.OooO0OO = frameLayout;
        this.OooO0Oo = editText;
        this.OooO0o0 = recyclerView;
        this.OooO0o = textView;
        this.OooO0oO = textView2;
        this.OooO0oo = smartRefreshLayout;
        this.OooO = textView3;
    }

    @NonNull
    public static MmspActivitySearchBinding bind(@NonNull View view) {
        int i = R$id.back;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R$id.bar;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
            if (frameLayout != null) {
                i = R$id.key_word;
                EditText editText = (EditText) view.findViewById(i);
                if (editText != null) {
                    i = R$id.f762rv;
                    RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                    if (recyclerView != null) {
                        i = R$id.search;
                        TextView textView = (TextView) view.findViewById(i);
                        if (textView != null) {
                            i = R$id.small_video;
                            TextView textView2 = (TextView) view.findViewById(i);
                            if (textView2 != null) {
                                i = R$id.srl;
                                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(i);
                                if (smartRefreshLayout != null) {
                                    i = R$id.video;
                                    TextView textView3 = (TextView) view.findViewById(i);
                                    if (textView3 != null) {
                                        return new MmspActivitySearchBinding((LinearLayout) view, imageView, frameLayout, editText, recyclerView, textView, textView2, smartRefreshLayout, textView3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MmspActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MmspActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mmsp_activity_search, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
