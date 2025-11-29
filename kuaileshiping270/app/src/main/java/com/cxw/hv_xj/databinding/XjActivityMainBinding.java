package com.cxw.hv_xj.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.cxw.hv_xj.R$id;
import com.cxw.hv_xj.R$layout;
import me.majiajie.pagerbottomtabstrip.PageNavigationView;

/* loaded from: classes5.dex */
public final class XjActivityMainBinding implements ViewBinding {
    @NonNull
    public final FrameLayout OooO00o;
    @NonNull
    public final FrameLayout OooO0O0;
    @NonNull
    public final PageNavigationView OooO0OO;

    public XjActivityMainBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull PageNavigationView pageNavigationView) {
        this.OooO00o = frameLayout;
        this.OooO0O0 = frameLayout2;
        this.OooO0OO = pageNavigationView;
    }

    @NonNull
    public static XjActivityMainBinding bind(@NonNull View view) {
        int i = R$id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
        if (frameLayout != null) {
            i = R$id.tab;
            PageNavigationView pageNavigationView = (PageNavigationView) view.findViewById(i);
            if (pageNavigationView != null) {
                return new XjActivityMainBinding((FrameLayout) view, frameLayout, pageNavigationView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static XjActivityMainBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public FrameLayout getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static XjActivityMainBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.xj_activity_main, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
