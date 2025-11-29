package com.cxw.hv_fulao2.databinding;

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
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;
import com.google.android.gms.ads.AdView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes4.dex */
public final class Fl2ActivitySearchBinding implements ViewBinding {
    @NonNull
    public final SmartRefreshLayout OooO;
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final AdView OooO0O0;
    @NonNull
    public final ImageView OooO0OO;
    @NonNull
    public final FrameLayout OooO0Oo;
    @NonNull
    public final EditText OooO0o;
    @NonNull
    public final TextView OooO0o0;
    @NonNull
    public final RecyclerView OooO0oO;
    @NonNull
    public final TextView OooO0oo;
    @NonNull
    public final LinearLayout OooOO0;
    @NonNull
    public final TextView OooOO0O;

    public Fl2ActivitySearchBinding(@NonNull LinearLayout linearLayout, @NonNull AdView adView, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull EditText editText, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull SmartRefreshLayout smartRefreshLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView3) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = adView;
        this.OooO0OO = imageView;
        this.OooO0Oo = frameLayout;
        this.OooO0o0 = textView;
        this.OooO0o = editText;
        this.OooO0oO = recyclerView;
        this.OooO0oo = textView2;
        this.OooO = smartRefreshLayout;
        this.OooOO0 = linearLayout2;
        this.OooOO0O = textView3;
    }

    @NonNull
    public static Fl2ActivitySearchBinding bind(@NonNull View view) {
        int i = R$id.ad_view;
        AdView adView = (AdView) view.findViewById(i);
        if (adView != null) {
            i = R$id.back;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = R$id.bar;
                FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                if (frameLayout != null) {
                    i = R$id.column;
                    TextView textView = (TextView) view.findViewById(i);
                    if (textView != null) {
                        i = R$id.key_word;
                        EditText editText = (EditText) view.findViewById(i);
                        if (editText != null) {
                            i = R$id.f298rv;
                            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                            if (recyclerView != null) {
                                i = R$id.search;
                                TextView textView2 = (TextView) view.findViewById(i);
                                if (textView2 != null) {
                                    i = R$id.srl;
                                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(i);
                                    if (smartRefreshLayout != null) {
                                        i = R$id.tab;
                                        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                                        if (linearLayout != null) {
                                            i = R$id.video;
                                            TextView textView3 = (TextView) view.findViewById(i);
                                            if (textView3 != null) {
                                                return new Fl2ActivitySearchBinding((LinearLayout) view, adView, imageView, frameLayout, textView, editText, recyclerView, textView2, smartRefreshLayout, linearLayout, textView3);
                                            }
                                        }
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
    public static Fl2ActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static Fl2ActivitySearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.fl2_activity_search, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
