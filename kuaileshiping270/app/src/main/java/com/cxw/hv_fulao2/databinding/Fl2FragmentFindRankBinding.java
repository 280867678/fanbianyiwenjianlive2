package com.cxw.hv_fulao2.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;

/* loaded from: classes4.dex */
public final class Fl2FragmentFindRankBinding implements ViewBinding {
    @NonNull
    public final NestedScrollView OooO00o;
    @NonNull
    public final FrameLayout OooO0O0;
    @NonNull
    public final FrameLayout OooO0OO;
    @NonNull
    public final FrameLayout OooO0Oo;
    @NonNull
    public final FrameLayout OooO0o;
    @NonNull
    public final NestedScrollView OooO0o0;
    @NonNull
    public final FrameLayout OooO0oO;

    public Fl2FragmentFindRankBinding(@NonNull NestedScrollView nestedScrollView, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull NestedScrollView nestedScrollView2, @NonNull FrameLayout frameLayout4, @NonNull FrameLayout frameLayout5) {
        this.OooO00o = nestedScrollView;
        this.OooO0O0 = frameLayout;
        this.OooO0OO = frameLayout2;
        this.OooO0Oo = frameLayout3;
        this.OooO0o0 = nestedScrollView2;
        this.OooO0o = frameLayout4;
        this.OooO0oO = frameLayout5;
    }

    @NonNull
    public static Fl2FragmentFindRankBinding bind(@NonNull View view) {
        int i = R$id.five;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
        if (frameLayout != null) {
            i = R$id.fore;
            FrameLayout frameLayout2 = (FrameLayout) view.findViewById(i);
            if (frameLayout2 != null) {
                i = R$id.one;
                FrameLayout frameLayout3 = (FrameLayout) view.findViewById(i);
                if (frameLayout3 != null) {
                    NestedScrollView nestedScrollView = (NestedScrollView) view;
                    i = R$id.three;
                    FrameLayout frameLayout4 = (FrameLayout) view.findViewById(i);
                    if (frameLayout4 != null) {
                        i = R$id.two;
                        FrameLayout frameLayout5 = (FrameLayout) view.findViewById(i);
                        if (frameLayout5 != null) {
                            return new Fl2FragmentFindRankBinding(nestedScrollView, frameLayout, frameLayout2, frameLayout3, nestedScrollView, frameLayout4, frameLayout5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static Fl2FragmentFindRankBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public NestedScrollView getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static Fl2FragmentFindRankBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.fl2_fragment_find_rank, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
