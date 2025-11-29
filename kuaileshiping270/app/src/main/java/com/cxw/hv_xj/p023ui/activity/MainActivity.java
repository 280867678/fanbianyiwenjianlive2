package com.cxw.hv_xj.p023ui.activity;

import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_xj.R$id;
import com.cxw.hv_xj.R$mipmap;
import com.cxw.hv_xj.databinding.XjActivityMainBinding;
import com.cxw.hv_xj.net.XjViewModel;
import com.cxw.hv_xj.p023ui.fragment.ChannelFragment;
import com.cxw.hv_xj.p023ui.fragment.HomeFragment;
import com.cxw.hv_xj.p023ui.fragment.HotSpotFragment;
import com.cxw.hv_xj.p023ui.fragment.SmallVideoFragment;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2095z0;
import com.google.android.exoplayer2.util.s40;
import me.majiajie.pagerbottomtabstrip.PageNavigationView;

@Router(path = "/Xj/MainActivity")
/* renamed from: com.cxw.hv_xj.ui.activity.MainActivity */
/* loaded from: classes5.dex */
public final class MainActivity extends BaseActivity<XjViewModel, XjActivityMainBinding> {
    public Fragment OooO0oO;

    /* renamed from: com.cxw.hv_xj.ui.activity.MainActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements s40 {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.s40
        public final void OooO00o(int i, int i2) {
            if (i == 0) {
                MainActivity.this.OooOOO0(HomeFragment.class);
            } else if (i == 1) {
                MainActivity.this.OooOOO0(ChannelFragment.class);
            } else if (i == 2) {
                MainActivity.this.OooOOO0(SmallVideoFragment.class);
            } else if (i == 3) {
                MainActivity.this.OooOOO0(HotSpotFragment.class);
            }
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        OooOO0o();
        PageNavigationView.OooO0OO OooO0oo = OooO0Oo().OooO0OO.OooO0oo();
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.xj_ic_shouye, R$mipmap.xj_ic_shouye_sel, "首页", Color.parseColor("#707070"), Color.parseColor("#F93D6D")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.xj_ic_fenlei, R$mipmap.xj_ic_fenlei_sel, "频道", Color.parseColor("#707070"), Color.parseColor("#F93D6D")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.xj_ic_short_video, R$mipmap.xj_ic_short_video_sel, "小视频", Color.parseColor("#707070"), Color.parseColor("#F93D6D")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.xj_ic_redian, R$mipmap.xj_ic_redian_sel, "热点", Color.parseColor("#707070"), Color.parseColor("#F93D6D")));
        OooO0oo.OooO0O0().OooO0O0(new OooO00o());
    }

    public final void OooOO0o() {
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
        Fragment OooO0O0 = C2095z0.OooO0Oo.OooO00o().OooO0O0(cls);
        if (OooO0O0.isAdded()) {
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            Fragment fragment = this.OooO0oO;
            if (fragment != null) {
                beginTransaction.hide(fragment).show(OooO0O0).commitAllowingStateLoss();
            } else {
                C1907tw.OooOo00("mCurrentFragment");
                throw null;
            }
        } else {
            FragmentTransaction beginTransaction2 = getSupportFragmentManager().beginTransaction();
            Fragment fragment2 = this.OooO0oO;
            if (fragment2 != null) {
                beginTransaction2.hide(fragment2).add(R$id.fragment_container, OooO0O0).commitAllowingStateLoss();
            } else {
                C1907tw.OooOo00("mCurrentFragment");
                throw null;
            }
        }
        this.OooO0oO = OooO0O0;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C2095z0.OooO0Oo.OooO00o().OooO0OO().clear();
        super.onDestroy();
    }
}
