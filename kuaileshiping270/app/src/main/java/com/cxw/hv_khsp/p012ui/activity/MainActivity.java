package com.cxw.hv_khsp.p012ui.activity;

import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.R$mipmap;
import com.cxw.hv_khsp.bean.ConfigEntity;
import com.cxw.hv_khsp.databinding.KhspActivityMainBinding;
import com.cxw.hv_khsp.net.KhSpViewModel;
import com.cxw.hv_khsp.p012ui.fragment.HomeFragment;
import com.cxw.hv_khsp.p012ui.fragment.ShortVideoFragment;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2095z0;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.s40;
import java.util.LinkedHashMap;
import java.util.Map;
import me.majiajie.pagerbottomtabstrip.PageNavigationView;

@Router(path = "/KhSp/MainActivity")
/* renamed from: com.cxw.hv_khsp.ui.activity.MainActivity */
/* loaded from: classes4.dex */
public final class MainActivity extends BaseActivity<KhSpViewModel, KhspActivityMainBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public Fragment OooO0oo;

    /* renamed from: com.cxw.hv_khsp.ui.activity.MainActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends String>> {

        /* renamed from: com.cxw.hv_khsp.ui.activity.MainActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2833OooO00o extends AbstractC1943uw implements AbstractC2015wv<String, C2122zs> {
            public C2833OooO00o() {
                super(1);
            }

            public final void OooO0O0(String str) {
                C1907tw.OooO0o0(str, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                C1450h1.OooO0O0.OooO0o0("QuestTime", Long.valueOf(Long.parseLong(str)));
                C1450h1.OooO0O0.OooO0o0("QuestCurrTime", Long.valueOf(System.currentTimeMillis() / 100));
                MainActivity.this.OooO0oO.clear();
                MainActivity.this.OooO0oO.put("appServerVersion", "9.0");
                MainActivity.this.OooO0oO.put("codeServerVersion", 90);
                MainActivity.this.OooO0o0().OooOO0(MainActivity.this.OooO0oO);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(String str) {
                OooO0O0(str);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_khsp.ui.activity.MainActivity$OooO00o$OooO0O0 */
        /* loaded from: classes4.dex */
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
        public final void onChanged(AbstractC1948v0<String> v0Var) {
            MainActivity mainActivity = MainActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(mainActivity, v0Var, new C2833OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.MainActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends ConfigEntity>> {

        /* renamed from: com.cxw.hv_khsp.ui.activity.MainActivity$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ConfigEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ConfigEntity configEntity) {
                C1907tw.OooO0o0(configEntity, "c");
                C1450h1.OooO0O0.OooO0o0("KhSpM3u8Url", configEntity.getNewMultiChannel().get(0).getUrlM3u8());
                C1450h1.OooO0O0.OooO0o0("KhSpImgUrl", configEntity.getNewMultiChannel().get(0).getUrlPicture());
                C1450h1.OooO0O0.OooO0o0("KhSpTsUrl", configEntity.getNewMultiChannel().get(0).getUrlTs());
                MainActivity.this.OooOOO();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ConfigEntity configEntity) {
                OooO0O0(configEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_khsp.ui.activity.MainActivity$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2834OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2834OooO0O0 OooO0Oo = new C2834OooO0O0();

            public C2834OooO0O0() {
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

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<ConfigEntity> v0Var) {
            MainActivity mainActivity = MainActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(mainActivity, v0Var, new OooO00o(), C2834OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.MainActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements s40 {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.s40
        public final void OooO00o(int i, int i2) {
            if (i == 0) {
                MainActivity.this.OooOOOO(HomeFragment.class);
            } else if (i == 1) {
                MainActivity.this.OooOOOO(ShortVideoFragment.class);
            }
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOo().observe(this, new OooO00o());
        OooO0o0().OooO0Oo().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooOo0o();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        PageNavigationView.OooO0OO OooO0oo = OooO0Oo().OooO0OO.OooO0oo();
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.khsp_ic_main_normal, R$mipmap.khsp_ic_main_select, "首页", Color.parseColor("#707070"), Color.parseColor("#FF4369")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.khsp_ic_short_video_normal, R$mipmap.khsp_ic_short_video_select, "短视频", Color.parseColor("#707070"), Color.parseColor("#FF4369")));
        OooO0oo.OooO0O0().OooO0O0(new OooO0OO());
    }

    public final void OooOOO() {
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C2095z0.OooO0Oo.OooO00o().OooO0OO().clear();
        super.onDestroy();
    }
}
