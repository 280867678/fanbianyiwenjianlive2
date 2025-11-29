package com.limit.cache.p342ui.page.web;

import android.annotation.SuppressLint;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.Auth;
import com.gyf.immersionbar.C5087h;
import com.gyf.immersionbar.EnumC5079b;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p340h.C5535l;
import com.limit.cache.p342ui.fragment.web.AppWebFragment;
import com.p391yw.game.floatmenu.C6891a;
import com.p391yw.game.floatmenu.C6892b;
import com.p391yw.game.floatmenu.FloatMenuView;
import com.p481cw.p482x173d658.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import p063c.p089d.p090a.p093l.C1472q;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.web.AppWebSportActivity */
/* loaded from: classes.dex */
public final class AppWebSportActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f24434u;

    /* renamed from: w */
    private C6892b f24436w;

    /* renamed from: v */
    private String f24435v = "";

    /* renamed from: x */
    private final String f24437x = "16C1FE2D48425D12EAD3D624F3F4633F";

    /* renamed from: com.limit.cache.ui.page.web.AppWebSportActivity$a */
    /* loaded from: classes.dex */
    public static final class C6111a implements FloatMenuView.AbstractC6890d {
        C6111a() {
        }

        @Override // com.p391yw.game.floatmenu.FloatMenuView.AbstractC6890d
        /* renamed from: a */
        public void mo2492a(int i, String str) {
            C7261l.m1863e(str, "title");
            if (C7261l.m1867a(C5535l.f23197c, str)) {
                AppWebSportActivity.this.finish();
            } else if (C7261l.m1867a(C5535l.f23198d, str)) {
                AppWebSportActivity.this.m5345H0();
            } else if (!C7261l.m1867a(C5535l.f23199e, str)) {
            } else {
                C5535l.m6976a();
                C5535l.m6975b();
                C5377i.m7517U(AppWebSportActivity.this);
            }
        }

        @Override // com.p391yw.game.floatmenu.FloatMenuView.AbstractC6890d
        public void dismiss() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public final void m5345H0() {
        ConfigEntity m7464f = C5379k.m7464f();
        String km_sport_url = m7464f == null ? null : m7464f.getKm_sport_url();
        if (TextUtils.isEmpty(km_sport_url)) {
            finish();
            return;
        }
        Auth m14607b = ApplicationC5344b.f22811h.m14607b();
        StringBuilder sb = new StringBuilder();
        sb.append("userId=");
        sb.append((Object) m14607b.getUser_id());
        sb.append("&nickName=");
        sb.append((Object) ApplicationC5344b.f22811h.m14601h().getNick_name());
        sb.append("&isLogin=");
        sb.append(!ApplicationC5344b.f22811h.m14597l());
        String sb2 = sb.toString();
        String m20637d = C1472q.m20637d("key=" + this.f24437x + '&' + sb2);
        this.f24435v = ((Object) km_sport_url) + '?' + sb2 + "&token=" + ((Object) m14607b.getToken()) + "&sign=" + ((Object) m20637d);
        this.f24434u = new AppWebFragment(this.f24435v, true, false);
        AbstractC0579r m24163i = m24335c0().m24163i();
        C7261l.m1864d(m24163i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f24434u;
        C7261l.m1865c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f24434u;
        C7261l.m1865c(appWebFragment2);
        m24163i.m24063c(R.id.fl, appWebFragment, appWebFragment2.getClass().getSimpleName());
        m24163i.mo24058h();
        m5344I0();
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* renamed from: I0 */
    private final void m5344I0() {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {C5535l.f23198d, C5535l.f23197c, C5535l.f23199e};
        int[] iArr = {R.mipmap.ic_rotate_easy_photos, R.mipmap.icon_float_logo, R.drawable.icon_float_recharge, R.drawable.icon_float_browser};
        int i = 0;
        while (true) {
            int i2 = i + 1;
            arrayList.add(new C6891a(strArr[i], -1, -1442840576, BitmapFactory.decodeResource(getResources(), iArr[i]), C7261l.m1867a(C5535l.f23199e, strArr[i]) ? SdkVersion.MINI_VERSION : ""));
            if (i2 > 3) {
                break;
            }
            i = i2;
        }
        C6892b m2475q = new C6892b.C6903k().m2474r(this).m2478n(BitmapFactory.decodeResource(getResources(), R.mipmap.icon_float_logo)).m2480l(true).m2482j(Color.parseColor("#70000000")).m2477o(getDrawable(R.drawable.yw_game_float_menu_bg)).m2476p(arrayList).m2481k(0).m2479m(false).m2475q(new C6111a());
        this.f24436w = m2475q;
        if (m2475q == null) {
            return;
        }
        m2475q.m2520O();
    }

    @Override // android.app.Activity
    public void finish() {
        C6892b c6892b = this.f24436w;
        if (c6892b != null) {
            c6892b.m2495x();
        }
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f24434u;
        boolean z = false;
        if (appWebFragment != null && !appWebFragment.m6400Q()) {
            z = true;
        }
        if (z) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_sport_webview);
        C5087h.m8391q0(this).m8405j0(true).m8446D(EnumC5079b.FLAG_SHOW_BAR).m8435O(R.color.white).m8433Q(true).m8445E();
        m5345H0();
    }
}
