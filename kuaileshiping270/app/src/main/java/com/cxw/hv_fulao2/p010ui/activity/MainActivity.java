package com.cxw.hv_fulao2.p010ui.activity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$mipmap;
import com.cxw.hv_fulao2.databinding.Fl2ActivityMainBinding;
import com.cxw.hv_fulao2.net.Fl2ViewModel;
import com.cxw.hv_fulao2.p010ui.fragment.CavalryFragment;
import com.cxw.hv_fulao2.p010ui.fragment.FindFragment;
import com.cxw.hv_fulao2.p010ui.fragment.InfantryIFragment;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2095z0;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.s40;
import java.util.Arrays;
import me.majiajie.pagerbottomtabstrip.PageNavigationView;

@Router(path = "/Fl2/MainActivity")
/* renamed from: com.cxw.hv_fulao2.ui.activity.MainActivity */
/* loaded from: classes4.dex */
public final class MainActivity extends BaseActivity<Fl2ViewModel, Fl2ActivityMainBinding> {
    public Fragment OooO0oO;

    /* renamed from: com.cxw.hv_fulao2.ui.activity.MainActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            MainActivity mainActivity = MainActivity.this;
            Intent intent = new Intent(mainActivity, SearchActivity.class);
            C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(new C1795qs[0], 0));
            mainActivity.startActivity(intent);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.MainActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements s40 {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.s40
        public final void OooO00o(int i, int i2) {
            if (i == 0) {
                MainActivity.this.OooOOO0(InfantryIFragment.class);
            } else if (i == 1) {
                MainActivity.this.OooOOO0(CavalryFragment.class);
            } else if (i == 2) {
                MainActivity.this.OooOOO0(FindFragment.class);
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
        LinearLayout linearLayout = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(linearLayout, "binding.bar");
        C1768q.OooO0O0(linearLayout, 0L, new OooO00o(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        OooOO0o();
        Fl2ActivityMainBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0O0);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        PageNavigationView.OooO0OO OooO0oo = OooO0Oo.OooO0Oo.OooO0oo();
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.fl2_ic_infantryi, R$mipmap.fl2_ic_infantryi_active, "无码", Color.parseColor("#707070"), Color.parseColor("#F3656E")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.fl2_ic_cavalry, R$mipmap.fl2_ic_cavalry_active, "有码", Color.parseColor("#707070"), Color.parseColor("#F3656E")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.fl2_ic_category, R$mipmap.fl2_ic_category_active, "发现", Color.parseColor("#707070"), Color.parseColor("#F3656E")));
        OooO0oo.OooO0O0().OooO0O0(new OooO0O0());
    }

    public final void OooOO0o() {
        this.OooO0oO = C2095z0.OooO0Oo.OooO00o().OooO0O0(InfantryIFragment.class);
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
