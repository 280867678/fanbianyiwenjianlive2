package com.cxw.hv_mt.p020ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$mipmap;
import com.cxw.hv_mt.bean.UserEntity;
import com.cxw.hv_mt.databinding.MtActivityMainBinding;
import com.cxw.hv_mt.net.MtViewModel;
import com.cxw.hv_mt.p020ui.fragment.FindFragment;
import com.cxw.hv_mt.p020ui.fragment.HomeFragment;
import com.cxw.hv_mt.p020ui.fragment.OriginalFragment;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1582ku;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.AbstractC2056xz;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2093yz;
import com.google.android.exoplayer2.util.C2095z0;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.exoplayer2.util.u50;
import java.util.LinkedHashMap;
import java.util.Map;

@Router(path = "/MT/MainActivity")
/* renamed from: com.cxw.hv_mt.ui.activity.MainActivity */
/* loaded from: classes5.dex */
public final class MainActivity extends BaseActivity<MtViewModel, MtActivityMainBinding> implements AbstractC2056xz {
    public final /* synthetic */ AbstractC2056xz OooO = C2093yz.OooO00o();
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public Fragment OooO0oo;

    /* renamed from: com.cxw.hv_mt.ui.activity.MainActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends UserEntity>> {

        /* renamed from: com.cxw.hv_mt.ui.activity.MainActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2932OooO00o extends AbstractC1943uw implements AbstractC2015wv<UserEntity, C2122zs> {
            public C2932OooO00o() {
                super(1);
            }

            public final void OooO0O0(UserEntity userEntity) {
                C1907tw.OooO0o0(userEntity, WebvttCueParser.TAG_UNDERLINE);
                MainActivity.this.OooOOO0();
                C1450h1.OooO0O0.OooO0o0("M3U8", 1);
                C1450h1.OooO0O0.OooO0o0("LLMToken", userEntity.getToken());
                C1450h1.OooO0O0.OooO0o0("MtImgUrl", userEntity.getImgDomain());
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
            C1268c.OooO0OO(mainActivity, v0Var, new C2932OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.MainActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ MtActivityMainBinding OooO0Oo;
        public final /* synthetic */ MainActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(MtActivityMainBinding mtActivityMainBinding, MainActivity mainActivity) {
            super(1);
            this.OooO0Oo = mtActivityMainBinding;
            this.OooO0o0 = mainActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0Oo.OooO0Oo.setBackgroundResource(R$mipmap.mt_ic_main_recommend);
            this.OooO0Oo.OooO0o0.setBackgroundResource(R$mipmap.mt_ic_main_original_no);
            this.OooO0Oo.OooO0O0.setBackgroundResource(R$mipmap.mt_ic_main_find_no);
            this.OooO0o0.OooOOO(HomeFragment.class);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.MainActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ MtActivityMainBinding OooO0Oo;
        public final /* synthetic */ MainActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(MtActivityMainBinding mtActivityMainBinding, MainActivity mainActivity) {
            super(1);
            this.OooO0Oo = mtActivityMainBinding;
            this.OooO0o0 = mainActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0Oo.OooO0Oo.setBackgroundResource(R$mipmap.mt_ic_main_recommend_no);
            this.OooO0Oo.OooO0o0.setBackgroundResource(R$mipmap.mt_ic_main_original);
            this.OooO0Oo.OooO0O0.setBackgroundResource(R$mipmap.mt_ic_main_find_no);
            this.OooO0o0.OooOOO(OriginalFragment.class);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.MainActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ MtActivityMainBinding OooO0Oo;
        public final /* synthetic */ MainActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(MtActivityMainBinding mtActivityMainBinding, MainActivity mainActivity) {
            super(1);
            this.OooO0Oo = mtActivityMainBinding;
            this.OooO0o0 = mainActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0Oo.OooO0Oo.setBackgroundResource(R$mipmap.mt_ic_main_recommend_no);
            this.OooO0Oo.OooO0o0.setBackgroundResource(R$mipmap.mt_ic_main_original_no);
            this.OooO0Oo.OooO0O0.setBackgroundResource(R$mipmap.mt_ic_main_find);
            this.OooO0o0.OooOOO(FindFragment.class);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOo0O().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        this.OooO0oO.clear();
        this.OooO0oO.put("deviceId", C1450h1.OooO0Oo(C1450h1.OooO0O0, "OAID", null, 2, null));
        this.OooO0oO.put("code", "mt");
        this.OooO0oO.put(TtmlNode.TAG_DIV, "mt");
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooO0oO));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO0o0().OooOOO(OooO0OO2);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        MtActivityMainBinding OooO0Oo = OooO0Oo();
        ImageView imageView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(imageView, "home");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(OooO0Oo, this), 1, null);
        ImageView imageView2 = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(imageView2, "original");
        C1768q.OooO0O0(imageView2, 0L, new OooO0OO(OooO0Oo, this), 1, null);
        ImageView imageView3 = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(imageView3, "find");
        C1768q.OooO0O0(imageView3, 0L, new OooO0o(OooO0Oo, this), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
    }

    public final void OooOOO(Class<?> cls) {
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

    @Override // com.google.android.exoplayer2.util.AbstractC2056xz
    public AbstractC1582ku getCoroutineContext() {
        return this.OooO.getCoroutineContext();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C2095z0.OooO0Oo.OooO00o().OooO0OO().clear();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        o000O00.releaseAllVideos();
    }
}
