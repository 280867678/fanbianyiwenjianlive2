package com.limit.cache.p343ui.page.web;

import android.annotation.SuppressLint;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.AbstractC0568r;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.Auth;
import com.gyf.immersionbar.C5062h;
import com.gyf.immersionbar.EnumC5054b;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p341h.C5509l;
import com.limit.cache.p343ui.fragment.web.AppWebFragment;
import com.p392yw.game.floatmenu.C6864a;
import com.p392yw.game.floatmenu.C6865b;
import com.p392yw.game.floatmenu.FloatMenuView;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import p063c.p089d.p090a.p093l.C1454q;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.web.AppWebSportActivity */
/* loaded from: classes.dex */
public final class AppWebSportActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f22282u;

    /* renamed from: w */
    private C6865b f22284w;

    /* renamed from: v */
    private String f22283v = "";

    /* renamed from: x */
    private final String f22285x = "16C1FE2D48425D12EAD3D624F3F4633F";

    /* renamed from: com.limit.cache.ui.page.web.AppWebSportActivity$a */
    /* loaded from: classes.dex */
    public static final class C6084a implements FloatMenuView.AbstractC6863d {
        C6084a() {
        }

        @Override // com.p392yw.game.floatmenu.FloatMenuView.AbstractC6863d
        /* renamed from: a */
        public void mo21394a(int i, String str) {
            C7234l.m30617e(str, "title");
            if (C7234l.m30613a(C5509l.f21045c, str)) {
                AppWebSportActivity.this.finish();
            } else if (C7234l.m30613a(C5509l.f21046d, str)) {
                AppWebSportActivity.this.m26589H0();
            } else if (!C7234l.m30613a(C5509l.f21047e, str)) {
            } else {
                C5509l.m24465a();
                C5509l.m24466b();
                C5352i.m23819U(AppWebSportActivity.this);
            }
        }

        @Override // com.p392yw.game.floatmenu.FloatMenuView.AbstractC6863d
        public void dismiss() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public final void m26589H0() {
        ConfigEntity m23866f = C5354k.m23866f();
        String km_sport_url = m23866f == null ? null : m23866f.getKm_sport_url();
        if (TextUtils.isEmpty(km_sport_url)) {
            finish();
            return;
        }
        Auth mo12199b = ApplicationC5319b.f20658h.mo12199b();
        StringBuilder sb = new StringBuilder();
        sb.append("userId=");
        sb.append((Object) mo12199b.getUser_id());
        sb.append("&nickName=");
        sb.append((Object) ApplicationC5319b.f20658h.mo12205h().getNick_name());
        sb.append("&isLogin=");
        sb.append(!ApplicationC5319b.f20658h.mo12209l());
        String sb2 = sb.toString();
        String m7408d = C1454q.m7408d("key=" + this.f22285x + '&' + sb2);
        this.f22283v = ((Object) km_sport_url) + '?' + sb2 + "&token=" + ((Object) mo12199b.getToken()) + "&sign=" + ((Object) m7408d);
        this.f22282u = new AppWebFragment(this.f22283v, true, false);
        AbstractC0568r mo3359i = mo3155c0().mo3359i();
        C7234l.m30616d(mo3359i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f22282u;
        C7234l.m30615c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f22282u;
        C7234l.m30615c(appWebFragment2);
        mo3359i.mo3470c(R.id.fl, appWebFragment, appWebFragment2.getClass().getSimpleName());
        mo3359i.mo3233h();
        m26590I0();
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* renamed from: I0 */
    private final void m26590I0() {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {C5509l.f21046d, C5509l.f21045c, C5509l.f21047e};
        int[] iArr = {R.mipmap.ic_rotate_easy_photos, R.mipmap.icon_float_logo, R.drawable.icon_float_recharge, R.drawable.icon_float_browser};
        int i = 0;
        while (true) {
            int i2 = i + 1;
            arrayList.add(new C6864a(strArr[i], -1, -1442840576, BitmapFactory.decodeResource(getResources(), iArr[i]), C7234l.m30613a(C5509l.f21047e, strArr[i]) ? SdkVersion.MINI_VERSION : ""));
            if (i2 > 3) {
                break;
            }
            i = i2;
        }
        C6865b mo24582q = new C6865b.C6876k().mo24583r(this).mo24579n(BitmapFactory.decodeResource(getResources(), R.mipmap.icon_float_logo)).mo24577l(true).mo24575j(Color.parseColor("#70000000")).mo24580o(getDrawable(R.drawable.yw_game_float_menu_bg)).mo24581p(arrayList).mo24576k(0).mo24578m(false).mo24582q(new C6084a());
        this.f22284w = mo24582q;
        if (mo24582q == null) {
            return;
        }
        mo24582q.mo24557O();
    }

    @Override // android.app.Activity
    public void finish() {
        C6865b c6865b = this.f22284w;
        if (c6865b != null) {
            c6865b.mo24558x();
        }
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f22282u;
        boolean z = false;
        if (appWebFragment != null && !appWebFragment.mo21393Q()) {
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
        C5062h.m22686q0(this).mo18449j0(true).mo18431D(EnumC5054b.FLAG_SHOW_BAR).mo18437O(R.color.white).mo18439Q(true).mo18432E();
        m26589H0();
    }
}
