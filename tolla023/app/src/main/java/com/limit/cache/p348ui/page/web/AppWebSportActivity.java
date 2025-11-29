package com.limit.cache.p348ui.page.web;

import android.annotation.SuppressLint;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.Auth;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p346h.C5678q;
import com.limit.cache.p348ui.fragment.web.AppWebFragment;
import com.p396yw.game.floatmenu.C7233a;
import com.p396yw.game.floatmenu.C7234b;
import com.p396yw.game.floatmenu.FloatMenuView;
import com.p490wr.p491xf0493707.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import p063c.p089d.p090a.p093l.C1488r;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.web.AppWebSportActivity */
/* loaded from: classes.dex */
public final class AppWebSportActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f25180u;

    /* renamed from: w */
    private C7234b f25182w;

    /* renamed from: v */
    private String f25181v = "";

    /* renamed from: x */
    private final String f25183x = "16C1FE2D48425D12EAD3D624F3F4633F";

    /* renamed from: com.limit.cache.ui.page.web.AppWebSportActivity$a */
    /* loaded from: classes.dex */
    public static final class C6452a implements FloatMenuView.AbstractC7232d {
        C6452a() {
        }

        @Override // com.p396yw.game.floatmenu.FloatMenuView.AbstractC7232d
        /* renamed from: a */
        public void mo2621a(int i, String str) {
            C7603l.m1980e(str, "title");
            if (C7603l.m1984a(C5678q.f23542c, str)) {
                AppWebSportActivity.this.finish();
            } else if (C7603l.m1984a(C5678q.f23543d, str)) {
                AppWebSportActivity.this.m5476R0();
            } else if (!C7603l.m1984a(C5678q.f23544e, str)) {
            } else {
                C5678q.m7631a();
                C5678q.m7630b();
                C5477j.m8315a0(AppWebSportActivity.this, -1.0d);
            }
        }

        @Override // com.p396yw.game.floatmenu.FloatMenuView.AbstractC7232d
        public void dismiss() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public final void m5476R0() {
        ConfigEntity m8256f = C5479l.m8256f();
        String km_sport_url = m8256f == null ? null : m8256f.getKm_sport_url();
        if (TextUtils.isEmpty(km_sport_url)) {
            finish();
            return;
        }
        Auth m15544b = ApplicationC5437b.f23061h.m15544b();
        StringBuilder sb = new StringBuilder();
        sb.append("userId=");
        sb.append((Object) m15544b.getUser_id());
        sb.append("&nickName=");
        sb.append((Object) ApplicationC5437b.f23061h.m15538h().getNick_name());
        sb.append("&isLogin=");
        sb.append(!ApplicationC5437b.f23061h.m15534l());
        String sb2 = sb.toString();
        String m21651d = C1488r.m21651d("key=" + this.f25183x + '&' + sb2);
        this.f25181v = ((Object) km_sport_url) + '?' + sb2 + "&token=" + ((Object) m15544b.getToken()) + "&sign=" + ((Object) m21651d);
        this.f25180u = new AppWebFragment(this.f25181v, true, false);
        AbstractC0579r m25198i = m25370m0().m25198i();
        C7603l.m1981d(m25198i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f25180u;
        C7603l.m1982c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f25180u;
        C7603l.m1982c(appWebFragment2);
        m25198i.m25098c(R.id.fl, appWebFragment, appWebFragment2.getClass().getSimpleName());
        m25198i.mo25093h();
        m5475S0();
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* renamed from: S0 */
    private final void m5475S0() {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {C5678q.f23543d, C5678q.f23542c, C5678q.f23544e};
        int[] iArr = {R.mipmap.ic_rotate_easy_photos, R.drawable.icon_float_logo, R.drawable.icon_float_recharge, R.drawable.icon_float_browser};
        int i = 0;
        while (true) {
            int i2 = i + 1;
            arrayList.add(new C7233a(strArr[i], -1, -1442840576, BitmapFactory.decodeResource(getResources(), iArr[i]), C7603l.m1984a(C5678q.f23544e, strArr[i]) ? SdkVersion.MINI_VERSION : ""));
            if (i2 > 3) {
                break;
            }
            i = i2;
        }
        C7234b m2604q = new C7234b.C7245k().m2603r(this).m2607n(BitmapFactory.decodeResource(getResources(), R.drawable.icon_float_logo)).m2609l(true).m2611j(Color.parseColor("#70000000")).m2606o(getDrawable(R.drawable.yw_game_float_menu_bg)).m2605p(arrayList).m2610k(0).m2608m(false).m2604q(new C6452a());
        this.f25182w = m2604q;
        if (m2604q == null) {
            return;
        }
        m2604q.m2649O();
    }

    @Override // android.app.Activity
    public void finish() {
        C7234b c7234b = this.f25182w;
        if (c7234b != null) {
            c7234b.m2624x();
        }
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f25180u;
        boolean z = false;
        if (appWebFragment != null && !appWebFragment.m6839V()) {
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
        C5160h.m9301q0(this).m9315j0(true).m9356D(EnumC5152b.FLAG_SHOW_BAR).m9345O(R.color.white).m9343Q(true).m9355E();
        m5476R0();
    }
}
