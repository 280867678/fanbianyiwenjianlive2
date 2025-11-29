package com.cxw.hv_mhsp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.R$layout;
import me.majiajie.pagerbottomtabstrip.PageNavigationView;

/* loaded from: classes5.dex */
public final class MhspActivityMainBinding implements ViewBinding {
    @NonNull
    public final LinearLayout OooO00o;
    @NonNull
    public final FrameLayout OooO0O0;
    @NonNull
    public final PageNavigationView OooO0OO;

    public MhspActivityMainBinding(@NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull PageNavigationView pageNavigationView) {
        this.OooO00o = linearLayout;
        this.OooO0O0 = frameLayout;
        this.OooO0OO = pageNavigationView;
    }

    @NonNull
    public static MhspActivityMainBinding bind(@NonNull View view) {
        int i = R$id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
        if (frameLayout != null) {
            i = R$id.tab;
            PageNavigationView pageNavigationView = (PageNavigationView) view.findViewById(i);
            if (pageNavigationView != null) {
                return new MhspActivityMainBinding((LinearLayout) view, frameLayout, pageNavigationView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MhspActivityMainBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public LinearLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static MhspActivityMainBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.mhsp_activity_main, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
