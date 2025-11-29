package com.hex.wanshiwu.v2.main.fragment;

import android.app.Dialog;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.aiyouni.sdd67.R;
import com.bumptech.glide.request.RequestOptions;
import com.fanchen.imovie.util.SystemUtil;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: HotADDialogFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.main.fragment.HotADDialogFragment */
/* loaded from: classes2.dex */
public final class HotADDialogFragment extends AppCompatDialogFragment {
    @NotNull

    /* renamed from: ra */
    public static final Companion f29252ra = new Companion(null);
    @NotNull

    /* renamed from: sa */
    public String f29253sa = "";
    @NotNull

    /* renamed from: ta */
    public String f29254ta = "";

    /* compiled from: HotADDialogFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.main.fragment.HotADDialogFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HotADDialogFragment m14410a(@NotNull String imgUrl, @NotNull String actionUrl) {
            Intrinsics.m3923c(imgUrl, "imgUrl");
            Intrinsics.m3923c(actionUrl, "actionUrl");
            HotADDialogFragment hotADDialogFragment = new HotADDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", imgUrl);
            bundle.putString("key_activity_param_2", actionUrl);
            hotADDialogFragment.m38703m(bundle);
            return hotADDialogFragment;
        }
    }

    /* renamed from: b */
    public static final void m14411b(HotADDialogFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38834Ia();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    /* renamed from: a */
    public View mo9145a(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.m3923c(inflater, "inflater");
        return inflater.inflate(R.layout.hot_ad_dialog, viewGroup);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m38822n(false);
        Bundle j = m38714j();
        if (j != null) {
            String string = j.getString("key_activity_param_1");
            if (string == null) {
                string = "";
            }
            this.f29253sa = string;
            String string2 = j.getString("key_activity_param_2");
            if (string2 == null) {
                string2 = "";
            }
            this.f29254ta = string2;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NotNull
    /* renamed from: n */
    public Dialog mo363n(@Nullable Bundle bundle) {
        Dialog n = super.mo363n(bundle);
        Intrinsics.m3926b(n, "super.onCreateDialog(savedInstanceState)");
        Window window = n.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.requestFeature(1);
        }
        return n;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        Dialog Ka = m38833Ka();
        Intrinsics.m3934a(Ka);
        Window window = Ka.getWindow();
        Intrinsics.m3934a(window);
        Intrinsics.m3926b(window, "dialog!!.window!!");
        Point point = new Point();
        Display defaultDisplay = window.getWindowManager().getDefaultDisplay();
        Intrinsics.m3926b(defaultDisplay, "window.windowManager.defaultDisplay");
        defaultDisplay.getSize(point);
        window.setLayout((int) (point.x * 0.95d), -2);
        window.setGravity(17);
        super.mo360oa();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.m3923c(view, "view");
        super.mo9235a(view, bundle);
        view.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HotADDialogFragment.m14412a(HotADDialogFragment.this, view2);
            }
        });
        RequestOptions requestOptions = AppConst.MaoMiConfig.f28863b;
        View R = m38794R();
        View view2 = null;
        GlideUtil.m14701a(this, requestOptions, (ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.hot_ad_img)), this.f29253sa);
        View R2 = m38794R();
        if (R2 != null) {
            view2 = R2.findViewById(C5413R.C5417id.hot_ad_close_btn);
        }
        ((ImageView) view2).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                HotADDialogFragment.m14411b(HotADDialogFragment.this, view3);
            }
        });
    }

    /* renamed from: a */
    public static final void m14412a(HotADDialogFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        SystemUtil.m31506a(this$0.m38814Ca(), this$0.f29254ta);
    }
}
