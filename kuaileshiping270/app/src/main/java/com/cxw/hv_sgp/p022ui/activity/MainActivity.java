package com.cxw.hv_sgp.p022ui.activity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_sgp.R$id;
import com.cxw.hv_sgp.R$mipmap;
import com.cxw.hv_sgp.bean.TokenEntity;
import com.cxw.hv_sgp.databinding.SgpActivityMainBinding;
import com.cxw.hv_sgp.net.SgpViewModel;
import com.cxw.hv_sgp.p022ui.fragment.AnchorFragment;
import com.cxw.hv_sgp.p022ui.fragment.FindFragment;
import com.cxw.hv_sgp.p022ui.fragment.HomeFragment;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2095z0;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.s40;
import java.util.Arrays;
import me.majiajie.pagerbottomtabstrip.PageNavigationView;

@Router(path = "/Sgp/MainActivity")
/* renamed from: com.cxw.hv_sgp.ui.activity.MainActivity */
/* loaded from: classes5.dex */
public final class MainActivity extends BaseActivity<SgpViewModel, SgpActivityMainBinding> {
    public Fragment OooO0oO;

    /* renamed from: com.cxw.hv_sgp.ui.activity.MainActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends TokenEntity>> {

        /* renamed from: com.cxw.hv_sgp.ui.activity.MainActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2952OooO00o extends AbstractC1943uw implements AbstractC2015wv<TokenEntity, C2122zs> {
            public C2952OooO00o() {
                super(1);
            }

            public final void OooO0O0(TokenEntity tokenEntity) {
                C1907tw.OooO0o0(tokenEntity, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                C1450h1.OooO0O0.OooO0o0("SgpToken", tokenEntity.getUserToken());
                MainActivity.this.OooOOO0();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(TokenEntity tokenEntity) {
                OooO0O0(tokenEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_sgp.ui.activity.MainActivity$OooO00o$OooO0O0 */
        /* loaded from: classes5.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final OooO0O0 OooO0Oo = new OooO0O0();

            public OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                C1387f8.OooO0o(yVar.OooO00o(), new Object[0]);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C2057y yVar) {
                OooO0O0(yVar);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<TokenEntity> v0Var) {
            MainActivity mainActivity = MainActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(mainActivity, v0Var, new C2952OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.activity.MainActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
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

    /* renamed from: com.cxw.hv_sgp.ui.activity.MainActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements s40 {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.s40
        public final void OooO00o(int i, int i2) {
            if (i == 0) {
                MainActivity.this.OooOOO(HomeFragment.class);
            } else if (i == 1) {
                MainActivity.this.OooOOO(FindFragment.class);
            } else if (i == 2) {
                MainActivity.this.OooOOO(AnchorFragment.class);
            }
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOO0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooOOOO();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        LinearLayout linearLayout = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(linearLayout, "binding.bar");
        C1768q.OooO0O0(linearLayout, 0L, new OooO0O0(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        SgpActivityMainBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0O0);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        PageNavigationView.OooO0OO OooO0oo = OooO0Oo.OooO0Oo.OooO0oo();
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.sgp_ic_home_uncheck, R$mipmap.sgp_ic_home_check, "首页", Color.parseColor("#707070"), Color.parseColor("#53A063")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.sgp_ic_discover_uncheck, R$mipmap.sgp_ic_discover_check, "发现", Color.parseColor("#707070"), Color.parseColor("#53A063")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.sgp_ic_anchor_uncheck, R$mipmap.sgp_ic_anchor_check, "主播", Color.parseColor("#707070"), Color.parseColor("#53A063")));
        OooO0oo.OooO0O0().OooO0O0(new OooO0OO());
    }

    public final void OooOOO(Class<?> cls) {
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

    public final void OooOOO0() {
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
