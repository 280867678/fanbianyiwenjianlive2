package com.one.cucumber.p292ui.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.shuyu.gsyvideoplayer.C11665e;
import com.umeng.socialize.UMShareAPI;

/* renamed from: com.one.cucumber.ui.video.WonderfulAreaDetailActivity */
/* loaded from: classes4.dex */
public class WonderfulAreaDetailActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f35705a = "wonderfulId";

    /* renamed from: b */
    public static final String f35706b = "shinFanId";

    /* renamed from: c */
    public static final String f35707c = "cover";

    /* renamed from: d */
    public static final String f35708d = "movieName";

    /* renamed from: e */
    public static final String f35709e = "movUrl";

    /* renamed from: f */
    public static final String f35710f = "woderful_type";

    /* renamed from: g */
    public static final String f35711g = "upload_avatar";

    /* renamed from: h */
    public static final String f35712h = "upload_name";

    /* renamed from: i */
    public static final String f35713i = "upload_inviteCode";

    /* renamed from: k */
    public static final long f35714k = 1000;

    /* renamed from: l */
    private static long f35715l;

    /* renamed from: j */
    CommunityBegNumberDetailFragment f35716j;

    /* renamed from: m */
    private Gloading.Holder f35717m;

    /* renamed from: n */
    private UserInfoBean f35718n;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static void m36964a(Context context, int i, String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f35715l > 1000) {
            f35715l = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt(f35705a, i);
            Intent intent = new Intent();
            intent.setClass(context, WonderfulAreaDetailActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m36966a(Context context, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f35715l > 1000) {
            f35715l = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt(f35705a, i);
            Intent intent = new Intent();
            intent.setClass(context, WonderfulAreaDetailActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m36965a(Context context, int i, int i2, int i3, String str, String str2, String str3, String str4, AddressBean addressBean) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f35715l > 1000) {
            f35715l = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt(f35705a, i);
            bundle.putInt("shinFanId", i2);
            bundle.putInt(f35710f, i3);
            bundle.putString(f35707c, str);
            bundle.putParcelable("movUrl", addressBean);
            bundle.putString(f35712h, str2);
            bundle.putString(f35711g, str3);
            bundle.putString(f35713i, str4);
            Intent intent = new Intent();
            intent.setClass(context, WonderfulAreaDetailActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setDefaultStatusBarStyle();
        this.f35718n = C10633an.m36595a().m36558l();
        Bundle extras = getIntent().getExtras();
        int i = extras.getInt(f35705a);
        int i2 = extras.getInt("shinFanId");
        int i3 = extras.getInt(f35710f);
        String string = extras.getString(f35707c);
        String string2 = extras.getString("movieName");
        String string3 = extras.getString(f35711g);
        String string4 = extras.getString(f35712h);
        String string5 = extras.getString(f35713i);
        this.f35716j = new CommunityBegNumberDetailFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f35705a, i);
        bundle2.putInt("shinFanId", i2);
        bundle2.putInt(f35710f, i3);
        bundle2.putString(f35707c, string);
        bundle2.putString("movieName", string2);
        bundle2.putParcelable("movUrl", (AddressBean) extras.getParcelable("movUrl"));
        bundle2.putString(f35712h, string4);
        bundle2.putString(f35711g, string3);
        bundle2.putString(f35713i, string5);
        this.f35716j.setArguments(bundle2);
        C10624ag.m36660a("TCT", "onclickMov");
        C8932e.m41311a("视频详情", C9025c.C9044an.C9049e.f29850a, C9025c.C9044an.C9049e.f29851b);
        new Handler().post(new Runnable() { // from class: com.one.cucumber.ui.video.WonderfulAreaDetailActivity.1
            @Override // java.lang.Runnable
            public void run() {
                C10624ag.m36660a("TCT", "onclickMov1");
                WonderfulAreaDetailActivity.this.getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.video_fragment_contrain, WonderfulAreaDetailActivity.this.f35716j).commit();
            }
        });
        C10633an.m36595a().m36584a(C8911g.f29060au, -99);
        setRequestedOrientation(1);
        if (getWindow() != null) {
            getWindow().addFlags(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    @TargetApi(19)
    public void onDestroy() {
        super.onDestroy();
        if (getWindow() != null) {
            getWindow().clearFlags(128);
        }
        C10624ag.m36660a("jinmu", "VideoActivity,onDestroy-WonderFUll");
        C11665e.m33025b();
        if (this.f35716j.m37736k() != null) {
            this.f35716j.m37736k().releaseListener();
        }
        this.f35716j = null;
        C10624ag.m36660a("jinmu", "VideoActivity,onDestroy1-WonderFUll");
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        CommunityBegNumberDetailFragment communityBegNumberDetailFragment = this.f35716j;
        if (communityBegNumberDetailFragment != null && communityBegNumberDetailFragment.mo36858a()) {
            return;
        }
        if (!this.f35716j.m37738j().getIsFullScreen() || this.f35716j.m37736k() == null || this.f35716j.m37736k().getScreenType() != 0) {
            C10624ag.m36660a("jinmu", "VideoActivity,onBackPressed");
            this.f35716j.m37738j().getCurrentPlayer().onVideoPause();
            this.f35716j.m37738j().setVideoAllCallBack(null);
            this.f35716j.m37734l();
            C10624ag.m36660a("jinmu", "VideoActivity,onBackPressed1");
            super.onBackPressed();
            return;
        }
        this.f35716j.m37736k().setScreenType(1);
        setRequestedOrientation(1);
        C11665e.m33029a((Context) this);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_video;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        UMShareAPI.get(this).onActivityResult(i, i2, intent);
    }
}
