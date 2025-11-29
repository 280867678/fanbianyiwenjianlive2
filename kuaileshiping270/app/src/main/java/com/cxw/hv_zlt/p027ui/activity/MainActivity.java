package com.cxw.hv_zlt.p027ui.activity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.airbnb.lottie.LottieAnimationView;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.databinding.ZltActivityMainBinding;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.cxw.hv_zlt.p027ui.fragment.FindFragment;
import com.cxw.hv_zlt.p027ui.fragment.HomeFragment;
import com.cxw.hv_zlt.p027ui.fragment.ShortVideoFragment;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2095z0;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oo00;

@Router(path = "/Zlt/MainActivity")
/* renamed from: com.cxw.hv_zlt.ui.activity.MainActivity */
/* loaded from: classes6.dex */
public final class MainActivity extends BaseActivity<ZltViewModel, ZltActivityMainBinding> {
    public Fragment OooO0oO;

    /* renamed from: com.cxw.hv_zlt.ui.activity.MainActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ ZltActivityMainBinding OooO0Oo;
        public final /* synthetic */ MainActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(ZltActivityMainBinding zltActivityMainBinding, MainActivity mainActivity) {
            super(1);
            this.OooO0Oo = zltActivityMainBinding;
            this.OooO0o0 = mainActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0o0.OooOOO0(HomeFragment.class);
            this.OooO0Oo.OooO0o.OooOOOo();
            LottieAnimationView lottieAnimationView = this.OooO0Oo.OooO0o0;
            C1907tw.OooO0Oo(lottieAnimationView, "lottieFind");
            lottieAnimationView.setProgress(0.0f);
            LottieAnimationView lottieAnimationView2 = this.OooO0Oo.OooO0oO;
            C1907tw.OooO0Oo(lottieAnimationView2, "lottieShortVideo");
            lottieAnimationView2.setProgress(0.0f);
            this.OooO0Oo.OooOO0.setTextColor(Color.parseColor("#FD654E"));
            this.OooO0Oo.OooO.setTextColor(Color.parseColor("#75787C"));
            this.OooO0Oo.OooOO0O.setTextColor(Color.parseColor("#75787C"));
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.MainActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ ZltActivityMainBinding OooO0Oo;
        public final /* synthetic */ MainActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(ZltActivityMainBinding zltActivityMainBinding, MainActivity mainActivity) {
            super(1);
            this.OooO0Oo = zltActivityMainBinding;
            this.OooO0o0 = mainActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            LottieAnimationView lottieAnimationView = this.OooO0Oo.OooO0o;
            C1907tw.OooO0Oo(lottieAnimationView, "lottieHome");
            lottieAnimationView.setProgress(0.0f);
            this.OooO0o0.OooOOO0(FindFragment.class);
            this.OooO0Oo.OooO0o0.OooOOOo();
            LottieAnimationView lottieAnimationView2 = this.OooO0Oo.OooO0oO;
            C1907tw.OooO0Oo(lottieAnimationView2, "lottieShortVideo");
            lottieAnimationView2.setProgress(0.0f);
            this.OooO0Oo.OooOO0.setTextColor(Color.parseColor("#75787C"));
            this.OooO0Oo.OooO.setTextColor(Color.parseColor("#FD654E"));
            this.OooO0Oo.OooOO0O.setTextColor(Color.parseColor("#75787C"));
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.MainActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ ZltActivityMainBinding OooO0Oo;
        public final /* synthetic */ MainActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(ZltActivityMainBinding zltActivityMainBinding, MainActivity mainActivity) {
            super(1);
            this.OooO0Oo = zltActivityMainBinding;
            this.OooO0o0 = mainActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            LottieAnimationView lottieAnimationView = this.OooO0Oo.OooO0o;
            C1907tw.OooO0Oo(lottieAnimationView, "lottieHome");
            lottieAnimationView.setProgress(0.0f);
            LottieAnimationView lottieAnimationView2 = this.OooO0Oo.OooO0o0;
            C1907tw.OooO0Oo(lottieAnimationView2, "lottieFind");
            lottieAnimationView2.setProgress(0.0f);
            this.OooO0o0.OooOOO0(ShortVideoFragment.class);
            this.OooO0Oo.OooO0oO.OooOOOo();
            this.OooO0Oo.OooOO0.setTextColor(Color.parseColor("#75787C"));
            this.OooO0Oo.OooO.setTextColor(Color.parseColor("#75787C"));
            this.OooO0Oo.OooOO0O.setTextColor(Color.parseColor("#FD654E"));
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        oo00.OooO0O0(oo00.OooO00o, this, null, null, null, 14, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ZltActivityMainBinding OooO0Oo = OooO0Oo();
        LinearLayout linearLayout = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(linearLayout, "homeLayout");
        C1768q.OooO0O0(linearLayout, 0L, new OooO00o(OooO0Oo, this), 1, null);
        LinearLayout linearLayout2 = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(linearLayout2, "findLayout");
        C1768q.OooO0O0(linearLayout2, 0L, new OooO0O0(OooO0Oo, this), 1, null);
        LinearLayout linearLayout3 = OooO0Oo.OooO0oo;
        C1907tw.OooO0Oo(linearLayout3, "shortVideoLayout");
        C1768q.OooO0O0(linearLayout3, 0L, new OooO0OO(OooO0Oo, this), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        OooOO0o();
        OooO0Oo().OooO0o.OooOOOo();
    }

    public final void OooOO0o() {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        this.OooO0oO = C2095z0.OooO0Oo.OooO00o().OooO0O0(HomeFragment.class);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R$id.fragment_container;
        Fragment fragment = this.OooO0oO;
        if (fragment != null) {
            beginTransaction.add(i, fragment).commit();
        } else {
            C1907tw.OooOo00("mCurrentFragment");
            throw null;
        }
    }

    public final void OooOOO0(Class<?> cls) {
        Fragment OooO0O02 = C2095z0.OooO0Oo.OooO00o().OooO0O0(cls);
        if (OooO0O02.isAdded()) {
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            Fragment fragment = this.OooO0oO;
            if (fragment != null) {
                beginTransaction.hide(fragment).show(OooO0O02).commitAllowingStateLoss();
            } else {
                C1907tw.OooOo00("mCurrentFragment");
                throw null;
            }
        } else {
            FragmentTransaction beginTransaction2 = getSupportFragmentManager().beginTransaction();
            Fragment fragment2 = this.OooO0oO;
            if (fragment2 != null) {
                beginTransaction2.hide(fragment2).add(R$id.fragment_container, OooO0O02).commitAllowingStateLoss();
            } else {
                C1907tw.OooOo00("mCurrentFragment");
                throw null;
            }
        }
        this.OooO0oO = OooO0O02;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C2095z0.OooO0Oo.OooO00o().OooO0OO().clear();
        super.onDestroy();
    }
}
