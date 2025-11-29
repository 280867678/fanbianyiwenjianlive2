package com.cxw.hv_m91.p016ui.activity;

import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$mipmap;
import com.cxw.hv_m91.databinding.M91ActivityMainBinding;
import com.cxw.hv_m91.net.M91ViewModel;
import com.cxw.hv_m91.p016ui.fragment.AvFragment;
import com.cxw.hv_m91.p016ui.fragment.ChoiceFragment;
import com.cxw.hv_m91.p016ui.fragment.ShortVideoFragment;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.util.C1232b0;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2095z0;
import com.google.android.exoplayer2.util.s40;
import me.majiajie.pagerbottomtabstrip.PageNavigationView;

@Router(path = "/M91/MainActivity")
/* renamed from: com.cxw.hv_m91.ui.activity.MainActivity */
/* loaded from: classes4.dex */
public final class MainActivity extends BaseActivity<M91ViewModel, M91ActivityMainBinding> {
    public Fragment OooO0oO;

    /* renamed from: com.cxw.hv_m91.ui.activity.MainActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o implements s40 {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.s40
        public final void OooO00o(int i, int i2) {
            if (i == 0) {
                MainActivity.this.OooOOO0(ChoiceFragment.class);
            } else if (i == 1) {
                MainActivity.this.OooOOO0(AvFragment.class);
            } else if (i == 2) {
                MainActivity.this.OooOOO0(ShortVideoFragment.class);
            }
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        C1232b0.OooOoO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        OooOO0o();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        PageNavigationView.OooO0OO OooO0oo = OooO0Oo().OooO0OO.OooO0oo();
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.ic_home_n, R$mipmap.ic_home_y, "精选", Color.parseColor("#707070"), Color.parseColor("#ff5c38")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.ic_rank_n, R$mipmap.ic_rank_y, "AV", Color.parseColor("#707070"), Color.parseColor("#ff5c38")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.ic_find_n, R$mipmap.ic_find_y, "短视频", Color.parseColor("#707070"), Color.parseColor("#ff5c38")));
        OooO0oo.OooO0O0().OooO0O0(new OooO00o());
    }

    public final void OooOO0o() {
        this.OooO0oO = C2095z0.OooO0Oo.OooO00o().OooO0O0(ChoiceFragment.class);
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
        C1232b0.OooOoO();
        super.onDestroy();
    }
}
