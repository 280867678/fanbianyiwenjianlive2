package com.cxw.hv_mmsh.p019ui.activity;

import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mmsh.R$id;
import com.cxw.hv_mmsh.R$mipmap;
import com.cxw.hv_mmsh.bean.UserEntity;
import com.cxw.hv_mmsh.databinding.MmspActivityMainBinding;
import com.cxw.hv_mmsh.net.MmSpViewModel;
import com.cxw.hv_mmsh.p019ui.fragment.AvFragment;
import com.cxw.hv_mmsh.p019ui.fragment.ChoiceFragment;
import com.cxw.hv_mmsh.p019ui.fragment.HomeFragment;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2095z0;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.s40;
import com.google.android.exoplayer2.util.u50;
import java.util.LinkedHashMap;
import java.util.Map;
import me.majiajie.pagerbottomtabstrip.PageNavigationView;

@Router(path = "/MmSp/MainActivity")
/* renamed from: com.cxw.hv_mmsh.ui.activity.MainActivity */
/* loaded from: classes5.dex */
public final class MainActivity extends BaseActivity<MmSpViewModel, MmspActivityMainBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public Fragment OooO0oo;

    /* renamed from: com.cxw.hv_mmsh.ui.activity.MainActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends UserEntity>> {

        /* renamed from: com.cxw.hv_mmsh.ui.activity.MainActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2926OooO00o extends AbstractC1943uw implements AbstractC2015wv<UserEntity, C2122zs> {
            public C2926OooO00o() {
                super(1);
            }

            public final void OooO0O0(UserEntity userEntity) {
                C1907tw.OooO0o0(userEntity, WebvttCueParser.TAG_UNDERLINE);
                MainActivity.this.OooOOO0();
                C1450h1.OooO0O0.OooO0o0("LLMToken", userEntity.getToken());
                C1450h1.OooO0O0.OooO0o0("MmSpImgUrl", userEntity.getImgDomain());
                C1450h1.OooO0O0.OooO0o0("M3U8", 1);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(UserEntity userEntity) {
                OooO0O0(userEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<UserEntity> v0Var) {
            MainActivity mainActivity = MainActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(mainActivity, v0Var, new C2926OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.MainActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements s40 {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.s40
        public final void OooO00o(int i, int i2) {
            if (i == 0) {
                MainActivity.this.OooOOOO(HomeFragment.class);
            } else if (i == 1) {
                MainActivity.this.OooOOOO(AvFragment.class);
            } else if (i == 2) {
                MainActivity.this.OooOOOO(ChoiceFragment.class);
            }
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOOo0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooOOO();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        PageNavigationView.OooO0OO OooO0oo = OooO0Oo().OooO0OO.OooO0oo();
        int i = R$mipmap.ic_find_n;
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, i, i, "首页", Color.parseColor("#707070"), Color.parseColor("#FFC107")));
        int i2 = R$mipmap.ic_find_n;
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, i2, i2, "AV", Color.parseColor("#707070"), Color.parseColor("#FFC107")));
        int i3 = R$mipmap.ic_find_n;
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, i3, i3, "精选", Color.parseColor("#707070"), Color.parseColor("#FFC107")));
        OooO0oo.OooO0O0().OooO0O0(new OooO0O0());
    }

    public final void OooOOO() {
        this.OooO0oO.clear();
        this.OooO0oO.put("deviceId", C1450h1.OooO0Oo(C1450h1.OooO0O0, "OAID", null, 2, null));
        this.OooO0oO.put("code", "");
        a60 OooO0OO = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooO0oO));
        C1907tw.OooO0Oo(OooO0OO, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO0o0().OooOOO0(OooO0OO);
    }

    public final void OooOOO0() {
        this.OooO0oo = C2095z0.OooO0Oo.OooO00o().OooO0O0(HomeFragment.class);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R$id.fragment_container;
        Fragment fragment = this.OooO0oo;
        if (fragment != null) {
            beginTransaction.add(i, fragment).commit();
        } else {
            C1907tw.OooOo00("mCurrentFragment");
            throw null;
        }
    }

    public final void OooOOOO(Class<?> cls) {
        Fragment OooO0O02 = C2095z0.OooO0Oo.OooO00o().OooO0O0(cls);
        if (OooO0O02.isAdded()) {
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            Fragment fragment = this.OooO0oo;
            if (fragment != null) {
                beginTransaction.hide(fragment).show(OooO0O02).commitAllowingStateLoss();
            } else {
                C1907tw.OooOo00("mCurrentFragment");
                throw null;
            }
        } else {
            FragmentTransaction beginTransaction2 = getSupportFragmentManager().beginTransaction();
            Fragment fragment2 = this.OooO0oo;
            if (fragment2 != null) {
                beginTransaction2.hide(fragment2).add(R$id.fragment_container, OooO0O02).commitAllowingStateLoss();
            } else {
                C1907tw.OooOo00("mCurrentFragment");
                throw null;
            }
        }
        this.OooO0oo = OooO0O02;
    }
}
