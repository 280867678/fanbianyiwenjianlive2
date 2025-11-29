package com.cxw.hv_zlt.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;

/* loaded from: classes6.dex */
public final class ZltActivityMainBinding implements ViewBinding {
    @NonNull
    public final TextView OooO;
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final LinearLayout OooO0O0;
    @NonNull
    public final FrameLayout OooO0OO;
    @NonNull
    public final LinearLayout OooO0Oo;
    @NonNull
    public final LottieAnimationView OooO0o;
    @NonNull
    public final LottieAnimationView OooO0o0;
    @NonNull
    public final LottieAnimationView OooO0oO;
    @NonNull
    public final LinearLayout OooO0oo;
    @NonNull
    public final TextView OooOO0;
    @NonNull
    public final TextView OooOO0O;

    public ZltActivityMainBinding(@NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout2, @NonNull LottieAnimationView lottieAnimationView, @NonNull LottieAnimationView lottieAnimationView2, @NonNull LottieAnimationView lottieAnimationView3, @NonNull LinearLayout linearLayout3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = linearLayout;
        this.OooO0OO = frameLayout2;
        this.OooO0Oo = linearLayout2;
        this.OooO0o0 = lottieAnimationView;
        this.OooO0o = lottieAnimationView2;
        this.OooO0oO = lottieAnimationView3;
        this.OooO0oo = linearLayout3;
        this.OooO = textView;
        this.OooOO0 = textView2;
        this.OooOO0O = textView3;
    }

    @NonNull
    public static ZltActivityMainBinding bind(@NonNull View view) {
        int i = R$id.find_layout;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = R$id.fragment_container;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
            if (frameLayout != null) {
                i = R$id.home_layout;
                LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                if (linearLayout2 != null) {
                    i = R$id.lottie_find;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(i);
                    if (lottieAnimationView != null) {
                        i = R$id.lottie_home;
                        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) view.findViewById(i);
                        if (lottieAnimationView2 != null) {
                            i = R$id.lottie_short_video;
                            LottieAnimationView lottieAnimationView3 = (LottieAnimationView) view.findViewById(i);
                            if (lottieAnimationView3 != null) {
                                i = R$id.short_video_layout;
                                LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                                if (linearLayout3 != null) {
                                    i = R$id.tv_find;
                                    TextView textView = (TextView) view.findViewById(i);
                                    if (textView != null) {
                                        i = R$id.tv_home;
                                        TextView textView2 = (TextView) view.findViewById(i);
                                        if (textView2 != null) {
                                            i = R$id.tv_short_video;
                                            TextView textView3 = (TextView) view.findViewById(i);
                                            if (textView3 != null) {
                                                return new ZltActivityMainBinding((FrameLayout) view, linearLayout, frameLayout, linearLayout2, lottieAnimationView, lottieAnimationView2, lottieAnimationView3, linearLayout3, textView, textView2, textView3);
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
    public static ZltActivityMainBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static ZltActivityMainBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.zlt_activity_main, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
