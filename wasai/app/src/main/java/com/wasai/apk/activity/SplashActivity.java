package com.wasai.apk.activity;

import android.content.Intent;
import android.os.CountDownTimer;
import android.support.p025v4.app.FragmentActivity;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.tencent.connect.common.Constants;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.AdBean;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.log.C6080Ls;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.NasiBugly;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.VerifyDevice;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.List;

/* loaded from: classes2.dex */
public class SplashActivity extends BaseActivity {
    private AdBean adBean;
    private boolean backIntent;
    private ChatUserInfo chatUserInfo;
    private CountDownTimer countDownTimer;
    private ImageView ivAd;
    private WebView mWebView;
    private TextView tvCountTime;
    private boolean mHasLightSensor = true;
    private boolean mBeenShutDown = false;
    private byte countTime = 5;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_splash_layout);
    }

    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.backIntent) {
            toIntent();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        this.chatUserInfo = SharedPreferenceHelper.m4355a(getApplicationContext());
        needHeader(false);
        try {
            this.mHasLightSensor = !VerifyDevice.m3817a(getApplicationContext());
            if (!this.mHasLightSensor) {
                NasiBugly.m4378a(new Throwable("模拟器"));
            }
        } catch (Exception e) {
            NasiBugly.m4378a(e);
            this.mHasLightSensor = false;
        }
        C6080Ls.clearFile();
        getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.wasai.apk.activity.SplashActivity.1
            @Override // java.lang.Runnable
            public void run() {
                SplashActivity.this.toIntent();
            }
        }, 2500L);
    }

    private void loadAd() {
        OkHttpUtils.m388d().m380a(ChatApi.f21925co).m383a("userId", AppManager.m4489h().m4491f().t_id + "").m383a("type", "1").m383a("page", "1").m383a("size", Constants.VIA_REPORT_TYPE_SHARE_TO_QQ).m384a().m350b(new AjaxCallback<BaseResponse<List<AdBean>>>() { // from class: com.wasai.apk.activity.SplashActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse<List<AdBean>> baseResponse, int i) {
                if (!SplashActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && baseResponse.m_object != null && baseResponse.m_object.size() > 0) {
                    SplashActivity.this.adBean = baseResponse.m_object.get(0);
                    Glide.m11477a((FragmentActivity) SplashActivity.this).m11132a("https://bidong-1305233065.cos.ap-shenzhen-fsi.myqcloud.com/backstage/20210408/202104080948231826.png").m11167a(SplashActivity.this.ivAd);
                    SplashActivity.this.mWebView.loadUrl(SplashActivity.this.adBean.t_ad_table_target);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toIntent() {
        C6080Ls.log(Boolean.valueOf(this.mHasLightSensor), Boolean.valueOf(this.mBeenShutDown));
        if (this.mHasLightSensor && !this.mBeenShutDown) {
            ChatUserInfo chatUserInfo = this.chatUserInfo;
            if (chatUserInfo == null || chatUserInfo.t_id <= 0) {
                startActivity(new Intent(getApplicationContext(), PhoneLoginActivity.class));
            } else {
                C6080Ls.log(Integer.valueOf(this.chatUserInfo.t_sex));
                if (this.chatUserInfo.t_sex == 2) {
                    startActivity(new Intent(getApplicationContext(), ChooseGenderActivity.class));
                } else {
                    startActivity(new Intent(getApplicationContext(), MainActivity.class));
                }
            }
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity
    public void beenShutDown() {
        super.beenShutDown();
        this.mBeenShutDown = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.destroy();
        }
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}
