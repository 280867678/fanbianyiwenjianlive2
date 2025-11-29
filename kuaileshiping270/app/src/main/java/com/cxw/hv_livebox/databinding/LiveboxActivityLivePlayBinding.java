package com.cxw.hv_livebox.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.hv_livebox.R$layout;

/* loaded from: classes4.dex */
public final class LiveboxActivityLivePlayBinding implements ViewBinding {
    @NonNull
    public final ViewPager2 OooO00o;
    @NonNull
    public final ViewPager2 OooO0O0;

    public LiveboxActivityLivePlayBinding(@NonNull ViewPager2 viewPager2, @NonNull ViewPager2 viewPager22) {
        this.OooO00o = viewPager2;
        this.OooO0O0 = viewPager22;
    }

    @NonNull
    public static LiveboxActivityLivePlayBinding bind(@NonNull View view) {
        if (view != null) {
            ViewPager2 viewPager2 = (ViewPager2) view;
            return new LiveboxActivityLivePlayBinding(viewPager2, viewPager2);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LiveboxActivityLivePlayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    /* renamed from: OooO00o */
    public ViewPager2 getRoot() {
        return this.OooO00o;
    }

    @NonNull
    public static LiveboxActivityLivePlayBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R$layout.livebox_activity_live_play, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }
}
