package com.cxw.hv_mhsp.p017ui.activity;

import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.R$mipmap;
import com.cxw.hv_mhsp.bean.InfoEntity;
import com.cxw.hv_mhsp.databinding.MhspActivityMainBinding;
import com.cxw.hv_mhsp.net.MhSpViewModel;
import com.cxw.hv_mhsp.p017ui.fragment.ColumnFragment;
import com.cxw.hv_mhsp.p017ui.fragment.HomeFragment;
import com.cxw.hv_mhsp.p017ui.fragment.ShortVideoFragment;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1582ku;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.AbstractC2056xz;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2093yz;
import com.google.android.exoplayer2.util.C2095z0;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.s40;
import me.majiajie.pagerbottomtabstrip.PageNavigationView;

@Router(path = "/MhSp/MainActivity")
/* renamed from: com.cxw.hv_mhsp.ui.activity.MainActivity */
/* loaded from: classes5.dex */
public final class MainActivity extends BaseActivity<MhSpViewModel, MhspActivityMainBinding> implements AbstractC2056xz {
    public Fragment OooO0oO;
    public final /* synthetic */ AbstractC2056xz OooO0oo = C2093yz.OooO00o();

    /* renamed from: com.cxw.hv_mhsp.ui.activity.MainActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends InfoEntity>> {

        /* renamed from: com.cxw.hv_mhsp.ui.activity.MainActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2906OooO00o extends AbstractC1943uw implements AbstractC2015wv<InfoEntity, C2122zs> {
            public C2906OooO00o() {
                super(1);
            }

            public final void OooO0O0(InfoEntity infoEntity) {
                C1907tw.OooO0o0(infoEntity, WebvttCueParser.TAG_ITALIC);
                MainActivity.this.OooOOO0();
                C1450h1.OooO0O0.OooO0o0("MhSpUrl", infoEntity.getApi());
                C1450h1.OooO0O0.OooO0o0("MhSpImageKey", infoEntity.getKey());
                C1450h1.OooO0O0.OooO0o0("MhSpVideoUrl", infoEntity.getVideo());
                C1450h1.OooO0O0.OooO0o0("MhSpImageUrl", infoEntity.getImage());
                C1450h1.OooO0O0.OooO0o0("MhSpShortVideoUrl", infoEntity.getTran_domain());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(InfoEntity infoEntity) {
                OooO0O0(infoEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mhsp.ui.activity.MainActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<InfoEntity> v0Var) {
            MainActivity mainActivity = MainActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(mainActivity, v0Var, new C2906OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.activity.MainActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements s40 {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.s40
        public final void OooO00o(int i, int i2) {
            if (i == 0) {
                MainActivity.this.OooOOO(HomeFragment.class);
            } else if (i == 1) {
                MainActivity.this.OooOOO(ShortVideoFragment.class);
            } else if (i == 2) {
                MainActivity.this.OooOOO(ColumnFragment.class);
            }
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0o().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooO0oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
        PageNavigationView.OooO0OO OooO0oo = OooO0Oo().OooO0OO.OooO0oo();
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.plum_menu_home_normal, R$mipmap.plum_menu_home_press, "首页", Color.parseColor("#707070"), Color.parseColor("#FFC107")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.plum_menu_mini_normal, R$mipmap.plum_menu_mini_press, "短视频", Color.parseColor("#707070"), Color.parseColor("#FFC107")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.plum_menu_column_normal, R$mipmap.plum_menu_column_press, "专栏", Color.parseColor("#707070"), Color.parseColor("#FFC107")));
        OooO0oo.OooO0O0().OooO0O0(new OooO0O0());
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

    @Override // com.google.android.exoplayer2.util.AbstractC2056xz
    public AbstractC1582ku getCoroutineContext() {
        return this.OooO0oo.getCoroutineContext();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C2095z0.OooO0Oo.OooO00o().OooO0OO().clear();
        super.onDestroy();
    }
}
