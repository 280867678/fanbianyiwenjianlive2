package com.cxw.hv_lusir.p015ui.activity;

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
import com.cxw.hv_lusir.R$id;
import com.cxw.hv_lusir.R$mipmap;
import com.cxw.hv_lusir.bean.AppInfoEntity;
import com.cxw.hv_lusir.databinding.LusirActivityMainBinding;
import com.cxw.hv_lusir.net.LuSirViewModel;
import com.cxw.hv_lusir.p015ui.fragment.AvFragment;
import com.cxw.hv_lusir.p015ui.fragment.SmallVideoFragment;
import com.cxw.hv_lusir.p015ui.fragment.SortFragment;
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
import java.util.LinkedHashMap;
import java.util.Map;
import me.majiajie.pagerbottomtabstrip.PageNavigationView;

@Router(path = "/luSir/MainActivity")
/* renamed from: com.cxw.hv_lusir.ui.activity.MainActivity */
/* loaded from: classes4.dex */
public final class MainActivity extends BaseActivity<LuSirViewModel, LusirActivityMainBinding> {
    public Fragment OooO0oO;
    public final Map<String, Object> OooO0oo = new LinkedHashMap();

    /* renamed from: com.cxw.hv_lusir.ui.activity.MainActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends AppInfoEntity>> {

        /* renamed from: com.cxw.hv_lusir.ui.activity.MainActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2874OooO00o extends AbstractC1943uw implements AbstractC2015wv<AppInfoEntity, C2122zs> {
            public C2874OooO00o() {
                super(1);
            }

            public final void OooO0O0(AppInfoEntity appInfoEntity) {
                C1907tw.OooO0o0(appInfoEntity, "d");
                MainActivity.this.OooOOO0();
                C1450h1.OooO0O0.OooO0o0("k", appInfoEntity.getData().getK());
                C1450h1.OooO0O0.OooO0o0("h", appInfoEntity.getData().getH());
                C1450h1.OooO0O0.OooO0o0(SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT, appInfoEntity.getData().getR());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(AppInfoEntity appInfoEntity) {
                OooO0O0(appInfoEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lusir.ui.activity.MainActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<AppInfoEntity> v0Var) {
            MainActivity mainActivity = MainActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(mainActivity, v0Var, new C2874OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.activity.MainActivity$OooO0O0 */
    /* loaded from: classes4.dex */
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

    /* renamed from: com.cxw.hv_lusir.ui.activity.MainActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements s40 {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.s40
        public final void OooO00o(int i, int i2) {
            if (i == 0) {
                MainActivity.this.OooOOOO(AvFragment.class);
            } else if (i == 1) {
                MainActivity.this.OooOOOO(SmallVideoFragment.class);
            } else if (i == 2) {
                MainActivity.this.OooOOOO(SortFragment.class);
            }
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0O0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooOOO();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        LinearLayout linearLayout = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(linearLayout, "binding.bar");
        C1768q.OooO0O0(linearLayout, 0L, new OooO0O0(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1450h1.OooO0O0.OooO0o0("M3U8", 0);
        LusirActivityMainBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0O0);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        PageNavigationView.OooO0OO OooO0oo = OooO0Oo.OooO0Oo.OooO0oo();
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.lusir_ic_av_normal, R$mipmap.lusir_ic_av_select, "AV", Color.parseColor("#707070"), Color.parseColor("#FFC107")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.lusir_ic_small_video_normal, R$mipmap.lusir_ic_small_video_select, "小视频", Color.parseColor("#707070"), Color.parseColor("#FFC107")));
        OooO0oo.OooO00o(CustomViewExtKt.OooO0o(this, R$mipmap.lusir_ic_sort_normal, R$mipmap.lusir_ic_sort_select, "分类", Color.parseColor("#707070"), Color.parseColor("#FFC107")));
        OooO0oo.OooO0O0().OooO0O0(new OooO0OO());
    }

    public final void OooOOO() {
        this.OooO0oo.clear();
        this.OooO0oo.put("code", "homePage");
        this.OooO0oo.put("mod", "down");
        OooO0o0().OooO0o0(this.OooO0oo, 9);
    }

    public final void OooOOO0() {
        this.OooO0oO = C2095z0.OooO0Oo.OooO00o().OooO0O0(AvFragment.class);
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

    public final void OooOOOO(Class<?> cls) {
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
