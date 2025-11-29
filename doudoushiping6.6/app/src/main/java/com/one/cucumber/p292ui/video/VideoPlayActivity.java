package com.one.cucumber.p292ui.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.event.CloseWonderfulDetailEvent;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p286f.C8964d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10714r;
import com.shuyu.gsyvideoplayer.C11665e;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.net.dplus.C16398a;
import de.greenrobot.event.EventBus;

/* renamed from: com.one.cucumber.ui.video.VideoPlayActivity */
/* loaded from: classes4.dex */
public class VideoPlayActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f35416a = "movid";

    /* renamed from: b */
    public static final String f35417b = "movieName";

    /* renamed from: c */
    public static final String f35418c = "movUrl";

    /* renamed from: d */
    private static final long f35419d = 1000;

    /* renamed from: e */
    private static long f35420e;

    /* renamed from: f */
    private VideoPlayFragment f35421f;

    /* renamed from: g */
    private int f35422g;

    /* renamed from: h */
    private String f35423h;

    /* renamed from: i */
    private AddressBean f35424i;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static void m37182a(Context context, int i) {
        m37181a(context, i, null, null);
    }

    /* renamed from: a */
    public static void m37181a(Context context, int i, String str, AddressBean addressBean) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f35420e > 1000) {
            f35420e = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt("movid", i);
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("movieName", str);
            }
            Intent intent = new Intent();
            intent.setClass(context, VideoPlayActivity.class);
            intent.setFlags(C16398a.f51297ad);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initExtras() {
        super.initExtras();
        Intent intent = getIntent();
        if (intent != null) {
            this.f35422g = intent.getIntExtra("movid", 0);
            this.f35423h = intent.getStringExtra("movieName");
        }
    }

    /* renamed from: a */
    private void m37183a() {
        C7741b.m43974d(this, (View) null);
        C7741b.m43971f(this);
        setBlackNavigationBarColor();
        View findViewById = findViewById(C8607R.C8610id.fake_status_bar);
        int statusBarHeight = CommonUtil.getStatusBarHeight(this);
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        layoutParams.height = statusBarHeight;
        findViewById.setLayoutParams(layoutParams);
        View findViewById2 = findViewById(C8607R.C8610id.view_fake_play_content);
        int b = (int) C10714r.m36109b();
        findViewById2.setLayoutParams(new RelativeLayout.LayoutParams(b, ((b * 9) / 16) + statusBarHeight));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m37183a();
        this.f35421f = new VideoPlayFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("movid", this.f35422g);
        bundle2.putString("movieName", this.f35423h);
        this.f35421f.setArguments(bundle2);
        C8932e.m41311a("视频详情", C9025c.C9044an.C9049e.f29850a, C9025c.C9044an.C9049e.f29851b);
        new Handler().post(new Runnable() { // from class: com.one.cucumber.ui.video.VideoPlayActivity.1
            @Override // java.lang.Runnable
            public void run() {
                VideoPlayActivity.this.getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.video_fragment_contrain, VideoPlayActivity.this.f35421f).commit();
            }
        });
        C10633an.m36595a().m36584a(C8911g.f29060au, -99);
        setRequestedOrientation(1);
        m37179b();
        C8961a.m41243a().m41238c(C8964d.f29584b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    @TargetApi(19)
    public void onDestroy() {
        super.onDestroy();
        m37178c();
        C11665e.m33025b();
        VideoPlayFragment videoPlayFragment = this.f35421f;
        if (videoPlayFragment != null) {
            if (videoPlayFragment.m36990q() != null) {
                this.f35421f.m36990q().releaseListener();
            }
            this.f35421f = null;
        }
    }

    /* renamed from: b */
    private void m37179b() {
        if (getWindow() != null) {
            getWindow().addFlags(128);
        }
    }

    /* renamed from: c */
    private void m37178c() {
        if (getWindow() != null) {
            getWindow().clearFlags(128);
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        VideoPlayFragment videoPlayFragment = this.f35421f;
        if (videoPlayFragment != null && videoPlayFragment.mo36858a()) {
            return;
        }
        if (!this.f35421f.m36993o().getIsFullScreen() || this.f35421f.m36990q() == null || this.f35421f.m36990q().getScreenType() != 0) {
            EventBus.getDefault().post(new CloseWonderfulDetailEvent(true));
            this.f35421f.m36993o().getCurrentPlayer().onVideoPause();
            this.f35421f.m36993o().setVideoAllCallBack(null);
            this.f35421f.m36988r();
            super.onBackPressed();
            return;
        }
        this.f35421f.m36990q().setScreenType(1);
        setRequestedOrientation(1);
        C11665e.m33029a((Context) this);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_video_play;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        UMShareAPI.get(this).onActivityResult(i, i2, intent);
    }
}
