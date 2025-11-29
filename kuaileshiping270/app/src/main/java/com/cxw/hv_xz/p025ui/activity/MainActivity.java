package com.cxw.hv_xz.p025ui.activity;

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
import com.cxw.hv_xz.R$id;
import com.cxw.hv_xz.R$mipmap;
import com.cxw.hv_xz.bean.SettingEntity;
import com.cxw.hv_xz.databinding.XzActivityMainBinding;
import com.cxw.hv_xz.net.XzViewModel;
import com.cxw.hv_xz.p025ui.fragment.ActorFragment;
import com.cxw.hv_xz.p025ui.fragment.HomeFragment;
import com.cxw.hv_xz.p025ui.fragment.TopicFragment;
import com.didi.drouter.annotation.Router;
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

@Router(path = "/Xz/MainActivity")
/* renamed from: com.cxw.hv_xz.ui.activity.MainActivity */
/* loaded from: classes5.dex */
public final class MainActivity extends BaseActivity<XzViewModel, XzActivityMainBinding> {
    public Fragment OooO0oO;

    /* renamed from: com.cxw.hv_xz.ui.activity.MainActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends SettingEntity>> {

        /* renamed from: com.cxw.hv_xz.ui.activity.MainActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2973OooO00o extends AbstractC1943uw implements AbstractC2015wv<SettingEntity, C2122zs> {
            public C2973OooO00o() {
                super(1);
            }

            public final void OooO0O0(SettingEntity settingEntity) {
                C1907tw.OooO0o0(settingEntity, "s");
                C1450h1.OooO0O0.OooO0o0("XzCdnHost", settingEntity.getCdn_hosts().get(0));
                C1450h1.OooO0O0.OooO0o0("XZ", settingEntity.getApi_host());
                MainActivity.this.OooOOO0();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(SettingEntity settingEntity) {
                OooO0O0(settingEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_xz.ui.activity.MainActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<SettingEntity> v0Var) {
            MainActivity mainActivity = MainActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(mainActivity, v0Var, new C2973OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_xz.ui.activity.MainActivity$OooO0O0 */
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

    /* renamed from: com.cxw.hv_xz.ui.activity.MainActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements s40 {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.s40
        public final void OooO00o(int i, int i2) {
            if (i == 0) {
                MainActivity.this.OooOOO(HomeFragment.class);
            } else if (i == 1) {
                MainActivity.this.OooOOO(ActorFragment.class);
            } else if (i == 2) {
                MainActivity.this.OooOOO(TopicFragment.class);
            }
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0Oo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooOO0o();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        LinearLayout linearLayout = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(linearLayout, "binding.bar");
        C1768q.OooO0O0(linearLayout, 0L, new OooO0O0(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        XzActivityMainBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0O0);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        PageNavigationView.OooO0OO OooO0oo = OooO0Oo.OooO0Oo.OooO0oo();
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.ic_home_n, R$mipmap.ic_home_y, "首页", Color.parseColor("#707070"), Color.parseColor("#ff5c38")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.ic_rank_n, R$mipmap.ic_rank_y, "排行", Color.parseColor("#707070"), Color.parseColor("#ff5c38")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.ic_find_n, R$mipmap.ic_find_y, "女优", Color.parseColor("#707070"), Color.parseColor("#ff5c38")));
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
        C2095z0.OooO0Oo.OooO00o().OooO0OO().clear();
        super.onDestroy();
    }
}
